package com.dires.emptycarbon;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.Timer;
import java.util.TimerTask;
public class WebActivity extends BaseActivity {
    private WebView webActivityWeb;
    private ProgressBar webToolbarTopProgress;
    private ImageView webToolbarTopFavicon;
    private TextView webToolbarTopic;
    private ImageView webToolbarRefresh;
    private ImageView webToolbarAccount;
    private boolean isStartTask = false;
    private boolean isSetProgressZero = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);
        Timer progressTimer = new Timer();
        progressTimer.schedule(progressTask, 20, 20);
        objectInit();
        webInit();
        webClickMethodSetter();
        webActivityWebMethodSetter();
        webToolbarTopic.requestFocus();
        webToolbarTopProgress.setProgress(0);
        isSetProgressZero = true;
        isStartTask = true;
    }
    private void webActivityWebMethodSetter() {
        webActivityWeb.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onReceivedTitle(WebView view, String title) {
                webToolbarTopic.setText(title);
            } //浏览器接受网页标题时回调
            @Override
            public void onReceivedIcon(WebView view, Bitmap icon) {
                webToolbarTopFavicon.setImageBitmap(icon);
            } //浏览器接受网页图标时回调
        });
        webActivityWeb.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                view.loadUrl(request.getUrl().toString());
                return true;
            } //浏览器重加载网页时回调
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (isSetProgressZero) {
                    webToolbarTopProgress.setProgress(0);
                }
                isStartTask = true;
            } //浏览器网页开始加载时回调
            @Override
            public void onPageFinished(WebView view, String url) {
                webToolbarTopProgress.setProgress(100);
                Timer progressEndTimer = new Timer();
                progressEndTimer.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        isStartTask = false;
                        webToolbarTopProgress.setProgress(0);
                    }
                }, 500);
                super.onPageFinished(view, url);
                String title = view.getTitle();
                webToolbarTopic.setText(title);
            } //浏览器网页结束加载时回调
        });
    }
    private void webClickMethodSetter() {
        webToolbarRefresh.setOnClickListener(view -> {
            viewClickScaleAnimationSetter(webToolbarRefresh);
            webActivityWeb.reload();
        });
        webToolbarAccount.setOnClickListener(view -> {
            viewClickScaleAnimationSetter(webToolbarAccount);
            goToAccount();
        });
    }
    private void webInit() {
        if (!webActivityUrl.equals("")) {
            changeWebUrl(webActivityUrl);
            webActivityUrl = "";
        }
        else {
            String blogWebUrl = "https://blog.icloudsheep.top";
            changeWebUrl(blogWebUrl);
        }
    }
    private void objectInit() {
        webActivityWeb = findViewById(R.id.web_activity_web);
        webToolbarTopProgress = findViewById(R.id.web_toolbar_top_progress);
        webToolbarTopFavicon = findViewById(R.id.web_toolbar_top_favicon);
        webToolbarTopic = findViewById(R.id.web_toolbar_top_topic);
        webToolbarRefresh = findViewById(R.id.web_toolbar_top_refresh);
        webToolbarAccount = findViewById(R.id.web_toolbar_top_account);
    }
    private void goToAccount() {
        Intent goToAccount = new Intent();
        goToAccount.setClass(this, AccountActivity.class);
        startActivity(goToAccount);
    }
    private void changeWebUrl(String url) {
        webActivityWeb.loadUrl(url);
    }
    TimerTask progressTask = new TimerTask() {
        @Override
        public void run() {
            if (isStartTask) {
                int progress = webToolbarTopProgress.getProgress();
                if (progress < 90) {
                    webToolbarTopProgress.setProgress(progress + 1);
                }
            }
        }
    };
}