package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import java.lang.annotation.Repeatable;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class StartActivity extends BaseActivity {

    private int delayTime;
    private int startActivityImageEmphasizeAnimationDuration;
    private ImageView startActivityImage;
    private TextView startActivityTopic;
    private ImageView startActivityImageBack;

    private void objectInit() {
        startActivityImage = findViewById(R.id.startAcivityImage);
        startActivityImageBack = findViewById(R.id.startAcivityImageBack);
        startActivityTopic = findViewById(R.id.startAcivityTopic);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        objectInit();
        getRandomNumbers();
        objectAnimationSetter();

        Timer startActivityEndTimer = new Timer();
        startActivityEndTimer.schedule(startActivityEndTimerTask, delayTime);
    }

    private void getRandomNumbers() {
        Random startActivityEndTimerRandom = new Random(System.currentTimeMillis());
        delayTime = startActivityEndTimerRandom.nextInt
                (getResources().getInteger(R.integer.startActivityRandomBound)) + getResources().getInteger(R.integer.startActivityRandomMinBound);
        startActivityImageEmphasizeAnimationDuration = startActivityEndTimerRandom.nextInt
                (getResources().getInteger(R.integer.startActivityRandomEmAnimationBound));
    }

    private void objectAnimationSetter() {
        startActivityImageEmphasizeAnimationSetter(startActivityImage);
        startActivityImageBackEmphasizeAnimationSetter(startActivityImageBack);
        startActivityTopicEmphasizeAnimationSetter(startActivityTopic);
    }

    private void startActivityImageEmphasizeAnimationSetter(ImageView object) {
        Animation startActivityImageEmphasizeAnimation = AnimationUtils.loadAnimation(this, R.anim.control_appear);
        object.startAnimation(startActivityImageEmphasizeAnimation);
    }

    private void startActivityTopicEmphasizeAnimationSetter(TextView object) {
        Animation startActivityTopicEmphasizeAnimation = AnimationUtils.loadAnimation(this, R.anim.control_appear);
        object.startAnimation(startActivityTopicEmphasizeAnimation);
    }

    private void startActivityImageBackEmphasizeAnimationSetter(ImageView object) {
        Animation startActivityImageBackEmphasizeAnimation = AnimationUtils.loadAnimation(this, R.anim.control_rotate);
        startActivityImageBackEmphasizeAnimation.setInterpolator(new LinearInterpolator());
        startActivityImageBackEmphasizeAnimation.setDuration
                (startActivityImageEmphasizeAnimationDuration + getResources().getInteger(R.integer.startActivityRandomEmAnimationMinBound));
        object.startAnimation(startActivityImageBackEmphasizeAnimation);
    }

    TimerTask startActivityEndTimerTask = new TimerTask() {
        @Override
        public void run() {
            goToMain();
        }
    };

    private void goToMain() {
        Intent goToMain = new Intent();
        goToMain.setClass(StartActivity.this, MainActivity.class);
        startActivity(goToMain);
        StartActivity.this.finish();
    }

}