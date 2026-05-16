package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class AboutActivity extends BaseActivity {

    private ImageView aboutActivityAuthorLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        toolTopicBarInit(true, false, getString(R.string.aboutActivityTopicText));

        objectInit();

        aboutActivityClickSetter();
    }

    private void aboutActivityClickSetter() {
        aboutActivityAuthorLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aboutActivityAuthorLinkClickMethod();
            }
        });
    }

    private void aboutActivityAuthorLinkClickMethod() {
        imageButtonClickAnimationSetter(aboutActivityAuthorLink);
        Uri uri = Uri.parse("https://blog.icloudsheep.top");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        startActivity(intent);
    }

    private void objectInit() {
        aboutActivityAuthorLink = findViewById(R.id.aboutActivityAuthorLink);
    }
}