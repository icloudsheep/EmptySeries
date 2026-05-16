package com.dires.emptysecret;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class MainActivity extends BaseActivity {

    private ImageView mainActivityLockLink;
    private ImageView mainActivityUnLockLink;

    private void objectInit() {
        mainActivityLockLink = findViewById(R.id.mainActivityLockLink);
        mainActivityUnLockLink = findViewById(R.id.mainActivityUnLockLink);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        objectInit();

        toolTopicBarInit(false, true, getString(R.string.mainActivityTopicText));

        lockLinkClickListenSetter();
        unLockLinkClickListenSetter();
    }

    private void lockLinkClickListenSetter() {
        mainActivityLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lockLinkClickEventSetter();
            }
        });
    }

    private void lockLinkClickEventSetter() {
        imageButtonClickAnimationSetter(mainActivityLockLink);
        goToLockList();
    }

    private void unLockLinkClickListenSetter() {
        mainActivityUnLockLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                unLockLinkClickEventSetter();
            }
        });
    }

    private void unLockLinkClickEventSetter() {
        imageButtonClickAnimationSetter(mainActivityUnLockLink);
        goToUnLockList();
    }

    private void goToLockList() {
        Intent goToLockList = new Intent();
        goToLockList.setClass(this, LockListActivity.class);
        startActivity(goToLockList);
    }

    private void goToUnLockList() {
        Intent goToUnLockList = new Intent();
        goToUnLockList.setClass(this, UnLockListActivity.class);
        startActivity(goToUnLockList);
    }
}