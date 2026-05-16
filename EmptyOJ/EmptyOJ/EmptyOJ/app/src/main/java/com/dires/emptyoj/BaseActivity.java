package com.dires.emptyoj;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.opengl.Visibility;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import org.jsoup.Connection;

import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.Policy;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BaseActivity extends Activity {

    String pathFile;

    String logFilePath; //日志文件
    String useNumberFilePath; //软件使用次数记录
    String switchConfigFilePath; //储存Switch状态
    String filterRuleFilePath; //过滤规则文件
    String filterSwitchFilePath; //过滤规则文件
    String filterSwitchForTasksFilePath; //过滤规则文件
    String setFile_AUSTOJ_Path; //AUSTOJ配置文件

    static String intendWebID;
    static boolean isRefresh = false;

    //由CodeActivity以及FilterActivity使用
    static List<String> OJTasks = new ArrayList<>();
    static List<String> OJTasksTime = new ArrayList<>();
    static List<String> OJTasksNumber = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        pathFile = getFilesDir().getAbsolutePath();
        logFilePath = pathFile + "/log.txt";
        useNumberFilePath = pathFile + "/useNumber.txt";
        switchConfigFilePath = pathFile + "/mainSwitchConfig.txt";
        filterRuleFilePath = pathFile + "/filerRule.txt";
        filterSwitchFilePath = pathFile + "/filerSwitch.txt";
        filterSwitchForTasksFilePath = pathFile + "/filerSwitchForTasks.txt";
        setFile_AUSTOJ_Path = pathFile + "/setFile_AUSTOJ.txt";
    }

    enum goToWhichActivity {
        Code, Web, About, Log, Filter, Set, Policy, Donate, Data;
    }

    //初始化setButtonLayout
    public void initSetButtonLayout(int setButtonSureImageID) {
        initSetButtonLayoutSureImage();
    }

    public void initSetButtonLayout(int setButtonSchoolFlagImageID, int setButtonSureImageID,
                                    int setButtonTextID, int schoolFlagID, String text) {

        ImageView setButtonSchoolFlagImage, setButtonSureImage;
        TextView setButtonText;

        setButtonSchoolFlagImage = findViewById(setButtonSchoolFlagImageID);
        setButtonSureImage = findViewById(setButtonSureImageID);
        setButtonText = findViewById(setButtonTextID);

        setButtonText.setText(text);
        setButtonSchoolFlagImage.setImageResource(schoolFlagID);
        setButtonSureImage.setVisibility(View.VISIBLE);
    }

    public void initSetButtonLayoutSureImage() {
        ImageView setButtonSureImage_1, setButtonSureImage_2, setButtonSureImage_3, setButtonSureImage_4;
        setButtonSureImage_1 = findViewById(R.id.setButtonSureImage_1);
        setButtonSureImage_2 = findViewById(R.id.setButtonSureImage_2);
        setButtonSureImage_3 = findViewById(R.id.setButtonSureImage_3);
        setButtonSureImage_4 = findViewById(R.id.setButtonSureImage_4);

        setButtonSureImage_1.setVisibility(View.GONE);
        setButtonSureImage_2.setVisibility(View.GONE);
        setButtonSureImage_3.setVisibility(View.GONE);
        setButtonSureImage_4.setVisibility(View.GONE);
    }

    //初始化recnetTask
    public void initRecentTaskLayout(boolean isShow, int recentTaskTopicID, int recentTaskTextID, int recentTaskBackID, int recentTaskForwardID) {
        TextView recentTaskTopic, recentTaskText;
        ImageView recentTaskBack, recentTaskForward;
        recentTaskTopic = findViewById(recentTaskTopicID);
        recentTaskText = findViewById(recentTaskTextID);
        recentTaskBack = findViewById(recentTaskBackID);
        recentTaskForward = findViewById(recentTaskForwardID);

        recentTaskTopic.setVisibility(View.GONE);
        recentTaskText.setVisibility(View.GONE);
        recentTaskBack.setVisibility(View.GONE);
        recentTaskForward.setVisibility(View.GONE);
    }

    public void initRecentTaskLayout(int recentTaskTopicID, int recentTaskTextID, int recentTaskBackID, int recentTaskForwardID, String topic, String text, String intentID) {
        TextView recentTaskTopic, recentTaskText;
        ImageView recentTaskBack, recentTaskForward;
        recentTaskTopic = findViewById(recentTaskTopicID);
        recentTaskText = findViewById(recentTaskTextID);
        recentTaskBack = findViewById(recentTaskBackID);
        recentTaskForward = findViewById(recentTaskForwardID);

        recentTaskTopic.setVisibility(View.VISIBLE);
        recentTaskText.setVisibility(View.VISIBLE);
        recentTaskBack.setVisibility(View.VISIBLE);
        recentTaskForward.setVisibility(View.VISIBLE);

        recentTaskTopic.setText(topic);
        recentTaskText.setText(text);

        recentTaskForward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intendWebID = intentID;
                goToWeb();
            }
        });
    }

    //初始化ListButton
    public void initListButtonLayout(int listButtonID, int listButtonButtonID, int listButtonTextID, int pic, String title, goToWhichActivity goToWhich) {
        ImageView listButtonLayoutIv, listButtonLayoutNextIv;
        TextView listButtonLayoutTv;

        listButtonLayoutIv = findViewById(listButtonID);
        listButtonLayoutNextIv = findViewById(listButtonButtonID);
        listButtonLayoutTv = findViewById(listButtonTextID);

        listButtonLayoutTv.setText(title);
        listButtonLayoutNextIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                switch (goToWhich) {
                    case Code:
                        goToCode();
                        break;
                    case Web:
                        goToWeb();
                        break;
                    case About:
                        goToAbout();
                        break;
                    case Log:
                        goToLog();
                        break;
                    case Filter:
                        goToFilter();
                        break;
                    case Set:
                        goToSet();
                        break;
                    case Policy:
                        goToPolicy();
                        break;
                    case Donate:
                        goToDonate();
                        break;
                    case Data:
                        gotoData();
                        break;
                    default:
                        break;
                }
            }
        });

        listButtonLayoutIv.setImageResource(pic);
    }

    //初始化全局状态栏
    public void initBar(boolean isShowBack, String topicText, boolean isShowList) {

        ImageView backIv, listIv, refreshIv;
        TextView topicTv;
        refreshIv = findViewById(R.id.defaultBarRefreshIv);
        backIv = findViewById(R.id.defaultBarBackIv);
        listIv = findViewById(R.id.defaultBarListIv);
        topicTv = findViewById(R.id.defaultBarTopicTv);

        backIv.setVisibility(isShowBack ? View.VISIBLE: View.GONE);
        refreshIv.setVisibility(View.GONE);
        listIv.setVisibility(isShowList ? View.VISIBLE: View.GONE);
        topicTv.setText(String.valueOf(topicText));

        backIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        listIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToList();
            }
        });
    }

    public void initBar(boolean isShowBack, String topicText, boolean isShowRefresh, boolean isShowList) {

        ImageView backIv, listIv, refreshIv;
        TextView topicTv;
        refreshIv = findViewById(R.id.defaultBarRefreshIv);
        backIv = findViewById(R.id.defaultBarBackIv);
        listIv = findViewById(R.id.defaultBarListIv);
        topicTv = findViewById(R.id.defaultBarTopicTv);

        backIv.setVisibility(isShowBack ? View.VISIBLE: View.GONE);
        refreshIv.setVisibility(isShowRefresh ? View.VISIBLE: View.GONE);
        listIv.setVisibility(isShowList ? View.VISIBLE: View.GONE);
        topicTv.setText(String.valueOf(topicText));

        backIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        refreshIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isRefresh = true;
            }
        });

        listIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToList();
            }
        });
    }

    //初始化 标题
    public void initTopic(int srcId, String topic) {

        ImageView topicIv;
        TextView topicTv;
        topicIv = findViewById(R.id.topicLayoutIv);
        topicTv = findViewById(R.id.topicLayoutTv);

        topicIv.setImageResource(srcId);
        topicTv.setText(topic);

    }

    //初始化 标题-2
    public void initTopic_2(int srcId, String topic) {

        ImageView topicIv;
        TextView topicTv;
        topicIv = findViewById(R.id.topicLayoutIv_2);
        topicTv = findViewById(R.id.topicLayoutTv_2);

        topicIv.setImageResource(srcId);
        topicTv.setText(topic);

    }

    //跳转页面
    public void goToList() {
        Intent goToList = new Intent(this, ListActivity.class);
        startActivity(goToList);
    }

    public void goToCode() {
        Intent goToCode = new Intent(this, CodeActivity.class);
        startActivity(goToCode);
    }

    public void goToAbout() {
        Intent goToAbout = new Intent(this, AboutActivity.class);
        startActivity(goToAbout);
    }

    public void goToWeb() {
        Intent goToWeb = new Intent(this, WebActivity.class);
        startActivity(goToWeb);
    }

    public void goToLog() {
        Intent goToLog = new Intent(this, LogActivity.class);
        startActivity(goToLog);
    }

    public void goToFilter() {
        Intent goToFilter = new Intent(this, FilterActivity.class);
        startActivity(goToFilter);
    }

    public void goToSet() {
        Intent goToSet = new Intent(this, SetActivity.class);
        startActivity(goToSet);
    }

    public void goToPolicy() {
        Intent goToPolicy = new Intent(this, PolicyActivity.class);
        startActivity(goToPolicy);
    }

    public void goToDonate() {
        Intent goToDonate = new Intent(this, DonateActivity.class);
        startActivity(goToDonate);
    }

    public void gotoData() {
        Intent goToData = new Intent(this, DataActivity.class);
        startActivity(goToData);
    }

    //LogWrite
    public void logSave(String log) {
        FileUtil.saveFile(FileUtil.getFile(logFilePath) + log + "\n",logFilePath);
    }

    public void logSave(String log, String error) {
        FileUtil.saveFile(FileUtil.getFile(logFilePath) + log + "[" + error + "]" + "\n",logFilePath);
    }
}
