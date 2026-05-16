package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.File;
import java.util.Objects;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class StartActivity extends BaseActivity {

    private Timer welcomeTimer = new Timer();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        ioSafety();
        init();

        Random ra = new Random();

        ImageView welBackIv = findViewById(R.id.welcome_back_iv);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.control_rotate);
        rotate.setInterpolator(new LinearInterpolator());
        rotate.setDuration(ra.nextInt(10000));
        welBackIv.setAnimation(rotate);
        welBackIv.startAnimation(rotate);

        TextView welTitleTv = findViewById(R.id.welcome_title_tv);
        Animation rotateTitle = AnimationUtils.loadAnimation(this, R.anim.control_appear);
        welTitleTv.setAnimation(rotateTitle);
        welTitleTv.startAnimation(rotateTitle);
    }

    //初始化方法
    private void init(){
        Random ra = new Random();
        int duration;
        while (true) {
            duration = ra.nextInt(3000);
            if (duration >= 1000) {
                break;
            }
        }
        logSave(getString(R.string.startActivityReadyInfo) + "[" + duration + "]");
        welcomeTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (Objects.equals(FileUtil.getFile(useNumberFilePath), "") || Objects.equals(getString(R.string.staterActivityTest), "true"))
                {
                    JumpToStarter();
                }
                else
                {
                    int temp = Integer.parseInt(Objects.requireNonNull(FileUtil.getFile(useNumberFilePath)));
                    if (temp == 0)
                    {
                        JumpToStarter();
                    }
                    else
                    {
                        JumpToMain();
                    }
                }
            }
        }, duration);
    }

    //跳转至 MainActivity
    private void JumpToMain(){
        Intent toMain = new Intent(this, MainActivity.class);
        startActivity(toMain);
        logSave(getString(R.string.startActivityFinishInfo));
        finish();
    }

    private void JumpToStarter(){
        Intent toStarter = new Intent(this, StarterActivity.class);
        startActivity(toStarter);
        logSave(getString(R.string.startActivityFinishInfo));
        finish();
    }

    //IO Safety
    public void ioSafety() {
        File log = new File(logFilePath);
        if (!log.exists()) {
            try {
                if (log.createNewFile()) {
                    logSave(getString(R.string.IOSafetyLogTxtWarning));
                }
            } catch (Exception exception) {
                //logSave(getString(R.string.IOSafetyLogTxtError), exception.toString());
            }
        } else {
            FileUtil.saveFile("", logFilePath);
            logSave(getString(R.string.IOSafetyLogTxtInfo));
        }

        File useNumber = new File(useNumberFilePath);
        if (!useNumber.exists()) {
            try {
                if (useNumber.createNewFile()) {
                    logSave(getString(R.string.IOSafetyUseNumberTxtWarning));
                }
            } catch (Exception exception) {
                logSave(getString(R.string.IOSafetyUseNumberTxtError), exception.toString());
            }
        } else {
            logSave(getString(R.string.IOSafetyUseNumberTxtInfo));
        }

        File switchConfig = new File(switchConfigFilePath);
        if (!switchConfig.exists()) {
            try {
                if (switchConfig.createNewFile()) {
                    logSave(getString(R.string.IOSafetySwitchConfigTxtWarning));
                }
            } catch (Exception exception) {
                logSave(getString(R.string.IOSafetySwitchConfigTxtError), exception.toString());
            }
        } else {
            logSave(getString(R.string.IOSafetySwitchConfigTxtInfo));
        }

        File filterSwitch = new File(filterSwitchFilePath);
        if (!filterSwitch.exists()) {
            try {
                if (filterSwitch.createNewFile()) {
                    logSave(getString(R.string.IOSafetyFilterSwitchTxtWarning));
                }
            } catch (Exception exception) {
                logSave(getString(R.string.IOSafetyFilterSwitchTxtError), exception.toString());
            }
        } else {
            logSave(getString(R.string.IOSafetyFilterSwitchTxtInfo));
        }

        File filterRule = new File(filterRuleFilePath);
        if (!filterRule.exists()) {
            try {
                if (filterRule.createNewFile()) {
                    logSave(getString(R.string.IOSafetyFilterRuleTxtWarning));
                }
            } catch (Exception exception) {
                logSave(getString(R.string.IOSafetyFilterRuleTxtError), exception.toString());
            }
        } else {
            logSave(getString(R.string.IOSafetyFilterRuleTxtInfo));
        }

        File setFile_AUSTOJ = new File(setFile_AUSTOJ_Path);
        if (!setFile_AUSTOJ.exists()) {
            try {
                if (setFile_AUSTOJ.createNewFile()) {
                    logSave(getString(R.string.IOSafetySetFile_AUSTOJ_TxtWarning));
                }
            } catch (Exception exception) {
                logSave(getString(R.string.IOSafetySetFile_AUSTOJ_TxtError), exception.toString());
            }
        } else {
            logSave(getString(R.string.IOSafetySetFile_AUSTOJ_TxtInfo));
        }
    }
}