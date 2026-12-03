package vn.tan.dieukhien;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class RelayActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xFF0B0F14);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.addJavascriptInterface(new Bridge(), "App");
        web.loadUrl("file:///android_asset/relay.html");
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }

    private SharedPreferences prefs() { return getSharedPreferences("relay", MODE_PRIVATE); }

    class Bridge {
        @JavascriptInterface
        public String getCfg(String k) { return prefs().getString(k, ""); }

        @JavascriptInterface
        public boolean isRunning() { return prefs().getBoolean("running", false); }

        @JavascriptInterface
        public long lastWake() { return prefs().getLong("last", 0); }

        @JavascriptInterface
        public void startRelay(String id, String mac, String pw) {
            prefs().edit().putString("id", id).putString("mac", mac).putString("pw", pw).putBoolean("running", true).apply();
            Intent i = new Intent(RelayActivity.this, RelayService.class);
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
        }

        @JavascriptInterface
        public void stopRelay() {
            prefs().edit().putBoolean("running", false).apply();
            Intent i = new Intent(RelayActivity.this, RelayService.class);
            i.setAction("stop");
            startService(i);
        }

        @JavascriptInterface
        public void ignoreBattery() {
            try {
                Intent i = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                        Uri.parse("package:" + getPackageName()));
                startActivity(i);
            } catch (Exception e) {
                try { startActivity(new Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)); }
                catch (Exception ignore) { }
            }
        }
    }
}
