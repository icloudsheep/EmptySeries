package com.dires.emptyoj;

import static android.view.KeyEvent.*;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.Objects;

public class WebActivity extends BaseActivity {

    public WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);

        initBar(true, getString(R.string.webActivityBarTitle),false);
        webView = findViewById(R.id.webActivityWebWiew);

        if (Objects.equals(intendWebID, "") || Objects.equals(intendWebID, "NULL") || Objects.equals(intendWebID, "null"))
        {
            init();
        }
        else
        {
            initRanklist(intendWebID);
            intendWebID = "";
        }

    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KEYCODE_BACK && webView.canGoBack()) {
            webView.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    public void init() {
        initBar(true, getString(R.string.webActivityBarTitle) + " - 主页",false);
        webView.loadUrl(getString(R.string.foreServiceUrl));

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });
    }

    public void initRanklist(String webID) {
        initBar(true, getString(R.string.webActivityBarTitle) + " - 排名",false);
        webView.loadUrl("http://114.55.147.180/contestrank.php?cid=" + webID);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });
    }
}