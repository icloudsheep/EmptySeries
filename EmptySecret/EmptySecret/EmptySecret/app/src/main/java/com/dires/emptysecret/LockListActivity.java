package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class LockListActivity extends BaseActivity {

    private ImageView lockListActivityBasicLockLink;
    private ImageView lockListActivityRandomLockLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lock_list);

        toolTopicBarInit(true, true, getString(R.string.lockListActivityTopicText));

        objectInit();
        lockListLinkClickSetter();
    }

    private void lockListLinkClickSetter() {
        lockListActivityBasicLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                basicLockLinkClickEvent();
            }
        });
        lockListActivityRandomLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                randomLockLinkClickEvent();
            }
        });
    }

    private void randomLockLinkClickEvent() {
        imageButtonClickAnimationSetter(lockListActivityRandomLockLink);
        goToLock();
    }

    private void basicLockLinkClickEvent() {
        imageButtonClickAnimationSetter(lockListActivityBasicLockLink);
        goToBasicLock();
    }

    private void objectInit() {
        lockListActivityBasicLockLink = findViewById(R.id.lockListActivityBasicLockLink);
        lockListActivityRandomLockLink = findViewById(R.id.lockListActivityRandomLockLink);
    }

    private void goToLock() {
        Intent goToLock = new Intent();
        goToLock.setClass(this, LockActivity.class);
        startActivity(goToLock);
    }

    private void goToBasicLock() {
        Intent goToBasicLock = new Intent();
        goToBasicLock.setClass(this, BasicLockActivity.class);
        startActivity(goToBasicLock);
    }
}