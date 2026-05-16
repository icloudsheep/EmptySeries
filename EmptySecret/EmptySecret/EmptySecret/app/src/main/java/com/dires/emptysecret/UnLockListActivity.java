package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class UnLockListActivity extends BaseActivity {

    private ImageView UnLockListActivityBasicUnLockLink;
    private ImageView UnLockListActivityRandomUnLockLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_lock_list);

        toolTopicBarInit(true, true, getString(R.string.UnLockListActivityTopicText));

        objectInit();
        UnLockListLinkClickSetter();
    }

    private void objectInit() {
        UnLockListActivityRandomUnLockLink = findViewById(R.id.UnLockListActivityRandomUnLockLink);
        UnLockListActivityBasicUnLockLink = findViewById(R.id.UnLockListActivityBasicUnLockLink);
    }

    private void UnLockListLinkClickSetter() {
        UnLockListActivityBasicUnLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BasicUnLockLinkClickEvent();
            }
        });
        UnLockListActivityRandomUnLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RandomUnLockLinkClickEvent();
            }
        });
    }

    private void BasicUnLockLinkClickEvent() {
        imageButtonClickAnimationSetter(UnLockListActivityBasicUnLockLink);
        goToBasicUnLock();
    }

    private void RandomUnLockLinkClickEvent() {
        imageButtonClickAnimationSetter(UnLockListActivityRandomUnLockLink);
        goToUnLock();
    }

    private void goToUnLock() {
        Intent goToUnLock = new Intent();
        goToUnLock.setClass(this, UnLockActivity.class);
        startActivity(goToUnLock);
    }

    private void goToBasicUnLock() {
        Intent goToBasicUnLock = new Intent();
        goToBasicUnLock.setClass(this, BasicUnLockActivity.class);
        startActivity(goToBasicUnLock);
    }
}