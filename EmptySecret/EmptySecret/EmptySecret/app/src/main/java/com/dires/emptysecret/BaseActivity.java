package com.dires.emptysecret;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.transition.Visibility;

public class BaseActivity extends Activity {

    private TextView toolTopicBarText;
    private ImageView toolTopicBarBackImage;
    private ImageView toolTopicBarMoreImage;

    private void objectInit() {
        toolTopicBarText = findViewById(R.id.toolTopicBarText);
        toolTopicBarBackImage = findViewById(R.id.toolTopicBarBackImage);
        toolTopicBarMoreImage = findViewById(R.id.toolTopicBarMoreImage);
    }

    public void quickToast(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    public void imageButtonClickAnimationSetter(ImageView object) {
        Animation toolTopicBarImageAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_appear);
        toolTopicBarImageAppearAnimation.setDuration(getResources().getInteger(R.integer.toolTopicBarImageAnimationDuration));
        object.startAnimation(toolTopicBarImageAppearAnimation);
    }

    public void toolTopicBarInit(boolean isShowBack, boolean isShowMore, String topicText) {
        objectInit();

        toolTopicBarImageTopicAndMethodsSetter(topicText);

        if (isShowBack) { toolTopicBarBackImage.setVisibility(View.VISIBLE); }
        else { toolTopicBarBackImage.setVisibility(View.INVISIBLE); }

        if (isShowMore) { toolTopicBarMoreImage.setVisibility(View.VISIBLE); }
        else { toolTopicBarMoreImage.setVisibility(View.INVISIBLE); }
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        //getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        super.onCreate(savedInstanceState);
    }

    private void toolTopicBarImageTopicAndMethodsSetter(String topicText) {
        toolTopicBarText.setText(topicText + " " + getString(R.string.toolTopicBarDefalutText));

        toolTopicBarBackImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
                imageButtonClickAnimationSetter(toolTopicBarBackImage);
            }
        });

        toolTopicBarMoreImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageButtonClickAnimationSetter(toolTopicBarMoreImage);
                goToAppList();
            }
        });
    }

    private void goToAppList() {
        Intent goToAppList = new Intent();
        goToAppList.setClass(this, AppListActivity.class);
        startActivity(goToAppList);
    }
}
