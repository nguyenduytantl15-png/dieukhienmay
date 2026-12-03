package vn.tan.dieukhien;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

/** Sau khi điện thoại khởi động lại, tự bật lại dịch vụ nghe lệnh nếu trước đó đang bật. */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        SharedPreferences p = ctx.getSharedPreferences("relay", Context.MODE_PRIVATE);
        if (p.getBoolean("running", false)) {
            Intent i = new Intent(ctx, RelayService.class);
            if (Build.VERSION.SDK_INT >= 26) ctx.startForegroundService(i);
            else ctx.startService(i);
        }
    }
}
