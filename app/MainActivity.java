package ru.kdotv.viewer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    // 1,5 часа = 90 минут
    private static final long REFRESH_INTERVAL_MS = 90L * 60 * 1000;
    private static final String TARGET_URL =
            "http://display.emias.mosreg.ru/MOPD/devices/KDOTV";

    private WebView webView;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable refreshTask = new Runnable() {
        @Override
        public void run() {
            if (webView != null) webView.reload();
            handler.postDelayed(this, REFRESH_INTERVAL_MS);
        }
    };

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // экран не гаснет — это дисплей
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN);
        setContentView(webView);

        webView.loadUrl(TARGET_URL);
        handler.postDelayed(refreshTask, REFRESH_INTERVAL_MS);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(refreshTask);
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
