package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class AppListActivity extends BaseActivity {

    private ImageView appListActivityAboutLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_list);

        toolTopicBarInit(true, false, getString(R.string.appListActivityTopicText));

        objectInit();

        appListActivityClickSetter();
    }

    private void objectInit() {
        appListActivityAboutLink = findViewById(R.id.appListActivityAboutLink);
    }

    private void appListActivityClickSetter() {
        appListActivityAboutLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appListActivityAboutLinkClickMethod();
            }
        });
    }

    private void appListActivityAboutLinkClickMethod() {
        imageButtonClickAnimationSetter(appListActivityAboutLink);
        goToAbout();
    }

    private void goToAbout() {
        Intent goToAbout = new Intent();
        goToAbout.setClass(this, AboutActivity.class);
        startActivity(goToAbout);
    }
}