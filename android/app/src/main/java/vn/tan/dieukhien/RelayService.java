package vn.tan.dieukhien;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.IBinder;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Chạy nền trên điện thoại ở nhà: nghe lệnh qua ntfy.sh rồi bật máy tính bằng Wake-on-LAN. */
public class RelayService extends Service {
    static final String CH = "relay";
    static final int NOTIF_ID = 7;
    volatile boolean running = false;
    Thread worker;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && "stop".equals(intent.getAction())) {
            running = false;
            stopForeground(true);
            stopSelf();
            return START_NOT_STICKY;
        }
        startForeground(NOTIF_ID, notif("Đang chờ lệnh bật máy…"));
        if (!running) {
            running = true;
            worker = new Thread(new Runnable() { public void run() { loop(); } });
            worker.start();
        }
        return START_STICKY;
    }

    private void loop() {
        SharedPreferences p = getSharedPreferences("relay", MODE_PRIVATE);
        while (running) {
            String id = p.getString("id", "");
            String mac = p.getString("mac", "");
            String pw = p.getString("pw", "");
            String expect = pw.isEmpty() ? null : Wol.token(id, pw);
            if (id.length() != 9 || Wol.parse(mac) == null) {
                sleep(3000);
                continue;
            }
            HttpURLConnection c = null;
            try {
                URL u = new URL("https://ntfy.sh/dkm-wake-" + id + "/json");
                c = (HttpURLConnection) u.openConnection();
                c.setConnectTimeout(15000);
                c.setReadTimeout(55000);   // ntfy gửi keepalive ~45s; quá hạn thì nối lại
                c.connect();
                BufferedReader r = new BufferedReader(new InputStreamReader(c.getInputStream(), "UTF-8"));
                String line;
                while (running && (line = r.readLine()) != null) {
                    if (line.contains("\"event\":\"message\"")) {
                        String body = field(line, "message");
                        if (expect != null && !expect.equals(body)) {
                            update("Bỏ qua lệnh sai mã lúc " + nowStr());
                            continue;
                        }
                        boolean ok = Wol.send(mac);
                        p.edit().putLong("last", System.currentTimeMillis()).apply();
                        update(ok ? "Đã gửi tín hiệu bật máy lúc " + nowStr() : "Có lệnh nhưng gửi lỗi lúc " + nowStr());
                    }
                }
            } catch (Exception e) {
                // hết thời gian chờ hoặc rớt mạng -> nối lại
            } finally {
                if (c != null) try { c.disconnect(); } catch (Exception ignore) { }
            }
            sleep(5000);
        }
    }

    /** Lấy giá trị chuỗi của một khóa trong 1 dòng JSON đơn giản (nội dung không có dấu ngoặc kép). */
    private static String field(String line, String key) {
        String mark = "\"" + key + "\":\"";
        int i = line.indexOf(mark);
        if (i < 0) return "";
        i += mark.length();
        int j = line.indexOf('"', i);
        return j < 0 ? "" : line.substring(i, j);
    }

    private void sleep(long ms) { try { Thread.sleep(ms); } catch (InterruptedException ignore) { } }
    private String nowStr() { return new SimpleDateFormat("HH:mm dd/MM", Locale.US).format(new Date()); }

    private Notification notif(String text) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (nm.getNotificationChannel(CH) == null)
                nm.createNotificationChannel(new NotificationChannel(CH, "Bật máy ở nhà", NotificationManager.IMPORTANCE_LOW));
            return new Notification.Builder(this, CH)
                    .setContentTitle("Bật Máy Ở Nhà")
                    .setContentText(text)
                    .setSmallIcon(R.drawable.ic_relay)
                    .setOngoing(true)
                    .build();
        }
        return new Notification.Builder(this)
                .setContentTitle("Bật Máy Ở Nhà").setContentText(text)
                .setSmallIcon(R.drawable.ic_relay).setOngoing(true).build();
    }

    private void update(String text) {
        try {
            NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            nm.notify(NOTIF_ID, notif(text));
        } catch (Exception ignore) { }
    }

    @Override public IBinder onBind(Intent intent) { return null; }
    @Override public void onDestroy() { running = false; super.onDestroy(); }
}
