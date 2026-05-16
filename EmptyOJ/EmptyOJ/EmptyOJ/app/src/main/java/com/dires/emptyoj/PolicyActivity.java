package com.dires.emptyoj;

import static android.view.KeyEvent.KEYCODE_BACK;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class PolicyActivity extends BaseActivity {

    WebView policyActivityWeb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_policy);

        policyActivityWeb = findViewById(R.id.policyActivityWebWiew);

        initBar(true, getString(R.string.policyActivityBarTitle), false);
        init();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KEYCODE_BACK && policyActivityWeb.canGoBack()) {
            policyActivityWeb.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    public void init() {
        policyActivityWeb.loadUrl("https://blog.icloudsheep.top/policy/134.html");

        policyActivityWeb.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });
    }
}