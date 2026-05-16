package com.dires.emptyoj;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.widget.Switch;
import android.widget.Toast;

import org.jsoup.Jsoup;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends BaseActivity {

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    private Switch mainSwitch;
    private ForegroundService foregroundService;

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Intent intent = new Intent(MainActivity.this, ForegroundService.class);
        intent.setAction("android.intent.action.RESPOND_VIA_MESSAGE");
        MainActivity.this.startService(intent);

        if (!isTaskRoot()) {
            finish();
            return;
        }

        foregroundService = new ForegroundService();

        mainSwitch = findViewById(R.id.mainActivitySc1);
        mainSwitch.setOnClickListener(view -> switchClick());

        Timer timer = new Timer(true);
        timer.schedule(timerTask, 1000, 1000);

        init();
        initRecentTasks();

        initBar(false, getString(R.string.app_name), true, true);
        Timer timerRefreshAccepter = new Timer(true);
        timerRefreshAccepter.schedule(timerRefreshAccepterTask, 1000, 1000);

        initTopic(R.mipmap.oj, getString(R.string.mainActivityOJUpdateTopic));
        initTopic_2(R.mipmap.mainlist, getString(R.string.mainActivityOJListTopic));
        new Thread(networkTask).start();
    }

    TimerTask timerRefreshAccepterTask = new TimerTask() {
        @Override
        public void run() {
            Message message = new Message();
            message.what = 1;
            handler2.sendMessage(message);
        }
    };

    TimerTask timerTask = new TimerTask() { //Timer实现逻辑
        public void run() {
            //11
            Message message = new Message();
            message.what = 1;
            handler.sendMessage(message);
        }
    };

    public void init() {
        mainSwitch.setChecked(Objects.equals(FileUtil.getFile(switchConfigFilePath), "1"));
        if (Objects.equals(FileUtil.getFile(useNumberFilePath), ""))
        {
            FileUtil.saveFile("1", useNumberFilePath);
        }
        else
        {
            FileUtil.saveFile(Integer.toString(Integer.parseInt(Objects.requireNonNull(FileUtil.getFile(useNumberFilePath))) + 1), useNumberFilePath);
        }
        logSave(getString(R.string.mainActivityReadyInfo));
    }

    public void initRecentTasks() {
        List<String> Temp = new ArrayList<>();
        List<String> TempTime = new ArrayList<>();
        List<String> TempNumber = new ArrayList<>();

        if (Objects.equals(FileUtil.getFile(filterSwitchForTasksFilePath), "1")) {
            for (int i = 0; i < OJTasks.size(); i++) {
                if (OJTasks.get(i).contains(Objects.requireNonNull(FileUtil.getFile(filterRuleFilePath)))) {
                    Temp.add(OJTasks.get(i));
                    TempTime.add(OJTasksTime.get(i));
                    TempNumber.add(OJTasksNumber.get(i));
                }
            }
            if (Temp.size() >= 10) {
                initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                initRecentTaskLayout(R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7, Temp.get(6), TempTime.get(6), TempNumber.get(6));
                initRecentTaskLayout(R.id.recentTaskTitle_8, R.id.recentTaskText_8, R.id.recentTaskBack_8, R.id.recentTaskForward_8, Temp.get(7), TempTime.get(7), TempNumber.get(7));
                initRecentTaskLayout(R.id.recentTaskTitle_9, R.id.recentTaskText_9, R.id.recentTaskBack_9, R.id.recentTaskForward_9, Temp.get(8), TempTime.get(8), TempNumber.get(8));
                initRecentTaskLayout(R.id.recentTaskTitle_10, R.id.recentTaskText_10, R.id.recentTaskBack_10, R.id.recentTaskForward_10, Temp.get(9), TempTime.get(9), TempNumber.get(9));
            }
            else {
                recentTaskAllHidden();
                switch (Temp.size()) {
                    case 0:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, getString(R.string.recentTasksNullMatchInfoTopic), getString(R.string.recentTasksNullMatchInfoText), "NULL");
                        break;
                    case 1:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        break;
                    case 2:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        break;
                    case 3:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        break;
                    case 4:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        break;
                    case 5:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                        break;
                    case 6:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                        initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                        break;
                    case 7:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                        initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                        initRecentTaskLayout(R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7, Temp.get(6), TempTime.get(6), TempNumber.get(6));
                        break;
                    case 8:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                        initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                        initRecentTaskLayout(R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7, Temp.get(6), TempTime.get(6), TempNumber.get(6));
                        initRecentTaskLayout(R.id.recentTaskTitle_8, R.id.recentTaskText_8, R.id.recentTaskBack_8, R.id.recentTaskForward_8, Temp.get(7), TempTime.get(7), TempNumber.get(7));
                        break;
                    case 9:
                        initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                        initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                        initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                        initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                        initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                        initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                        initRecentTaskLayout(R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7, Temp.get(6), TempTime.get(6), TempNumber.get(6));
                        initRecentTaskLayout(R.id.recentTaskTitle_8, R.id.recentTaskText_8, R.id.recentTaskBack_8, R.id.recentTaskForward_8, Temp.get(7), TempTime.get(7), TempNumber.get(7));
                        initRecentTaskLayout(R.id.recentTaskTitle_9, R.id.recentTaskText_9, R.id.recentTaskBack_9, R.id.recentTaskForward_9, Temp.get(8), TempTime.get(8), TempNumber.get(8));
                        break;
                }
            }
        }
        else {
            Temp.addAll(OJTasks);
            TempTime.addAll(OJTasksTime);
            TempNumber.addAll(OJTasksNumber);
            if (OJTasks.size() != 0) {
                initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, Temp.get(0), TempTime.get(0), TempNumber.get(0));
                initRecentTaskLayout(R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2, Temp.get(1), TempTime.get(1), TempNumber.get(1));
                initRecentTaskLayout(R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3, Temp.get(2), TempTime.get(2), TempNumber.get(2));
                initRecentTaskLayout(R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4, Temp.get(3), TempTime.get(3), TempNumber.get(3));
                initRecentTaskLayout(R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5, Temp.get(4), TempTime.get(4), TempNumber.get(4));
                initRecentTaskLayout(R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6, Temp.get(5), TempTime.get(5), TempNumber.get(5));
                initRecentTaskLayout(R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7, Temp.get(6), TempTime.get(6), TempNumber.get(6));
                initRecentTaskLayout(R.id.recentTaskTitle_8, R.id.recentTaskText_8, R.id.recentTaskBack_8, R.id.recentTaskForward_8, Temp.get(7), TempTime.get(7), TempNumber.get(7));
                initRecentTaskLayout(R.id.recentTaskTitle_9, R.id.recentTaskText_9, R.id.recentTaskBack_9, R.id.recentTaskForward_9, Temp.get(8), TempTime.get(8), TempNumber.get(8));
                initRecentTaskLayout(R.id.recentTaskTitle_10, R.id.recentTaskText_10, R.id.recentTaskBack_10, R.id.recentTaskForward_10, Temp.get(9), TempTime.get(9), TempNumber.get(9));
            }
            else {
                recentTaskAllHidden();
                initRecentTaskLayout(R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1, getString(R.string.recentTasksNullInfoTopic), getString(R.string.recentTasksNullInfoText),"NULL");
            }
        }
    }

    public void  recentTaskAllHidden() {
        initRecentTaskLayout(false, R.id.recentTaskTitle_1, R.id.recentTaskText_1, R.id.recentTaskBack_1, R.id.recentTaskForward_1);
        initRecentTaskLayout(false, R.id.recentTaskTitle_2, R.id.recentTaskText_2, R.id.recentTaskBack_2, R.id.recentTaskForward_2);
        initRecentTaskLayout(false, R.id.recentTaskTitle_3, R.id.recentTaskText_3, R.id.recentTaskBack_3, R.id.recentTaskForward_3);
        initRecentTaskLayout(false, R.id.recentTaskTitle_4, R.id.recentTaskText_4, R.id.recentTaskBack_4, R.id.recentTaskForward_4);
        initRecentTaskLayout(false, R.id.recentTaskTitle_5, R.id.recentTaskText_5, R.id.recentTaskBack_5, R.id.recentTaskForward_5);
        initRecentTaskLayout(false, R.id.recentTaskTitle_6, R.id.recentTaskText_6, R.id.recentTaskBack_6, R.id.recentTaskForward_6);
        initRecentTaskLayout(false, R.id.recentTaskTitle_7, R.id.recentTaskText_7, R.id.recentTaskBack_7, R.id.recentTaskForward_7);
        initRecentTaskLayout(false, R.id.recentTaskTitle_8, R.id.recentTaskText_8, R.id.recentTaskBack_8, R.id.recentTaskForward_8);
        initRecentTaskLayout(false, R.id.recentTaskTitle_9, R.id.recentTaskText_9, R.id.recentTaskBack_9, R.id.recentTaskForward_9);
        initRecentTaskLayout(false, R.id.recentTaskTitle_10, R.id.recentTaskText_10, R.id.recentTaskBack_10, R.id.recentTaskForward_10);
    }

    public void switchClick() {
        File file = new File(switchConfigFilePath);
        if (mainSwitch.isChecked()) {
            if (file.exists()) {
                FileUtil.deletefile(switchConfigFilePath);
            }
            FileUtil.saveFile("1", switchConfigFilePath);
        } else {
            if (file.exists()) {
                FileUtil.deletefile(switchConfigFilePath);
            }
            FileUtil.saveFile("0", switchConfigFilePath);
        }
        logSave(getString(R.string.mainActivitySwitchChangeInfo) + "[" + mainSwitch.isChecked() + "]");
        //notifiTopic();
    }


    //CodeActivity代码

    public List<String> CodeOJTasks = new ArrayList<>();
    public List<String> CodeOJTasksTime = new ArrayList<>();
    public List<String> CodeOJTasksNumber = new ArrayList<>();

    String b;
    String bTime;
    String bNumber;

    public void aaa() {
        String reg = "<a href=\"contest.php\\?cid=\\d\\d\\d\\d\">(.+)</a>";//定义正则表达式
        String regTime = "<span class=\"green\">.+?</span>";//定义正则表达式
        // <span class="green"> 剩余 11天22小时21分51秒 </span>

        Pattern patten = Pattern.compile(reg);//编译正则表达式
        Matcher matcher = patten.matcher(b);// 指定要匹配的字符串

        Pattern pattenTime = Pattern.compile(regTime);//编译正则表达式
        Matcher matcherTime = pattenTime.matcher(b);// 指定要匹配的字符串

        List<String> matchStrs = new ArrayList<>();
        List<String> matchStrsTime = new ArrayList<>();

        while (matcher.find()) { //此处find（）每次被调用后，会偏移到下一个匹配
            matchStrs.add(matcher.group());//获取当前匹配的值
        }

        while (matcherTime.find()) { //此处find（）每次被调用后，会偏移到下一个匹配
            matchStrsTime.add(matcherTime.group());//获取当前匹配的值
        }

        b = "";
        bTime = "";
        bNumber = "";
        CodeOJTasks.clear();
        CodeOJTasksTime.clear();
        CodeOJTasksNumber.clear();
        for (int i = 0; i < matchStrs.size(); i++) {
            b += matchStrs.get(i).split("\">")[1].split("</")[0] + "\n";
            CodeOJTasks.add(matchStrs.get(i).split("\">")[1].split("</")[0] + "\n");
            //System.out.println(matchStrs.get(i));
        }
        for (int i = 0; i < matchStrsTime.size(); i++) {
            bTime += matchStrsTime.get(i).split("\">")[1].split("</")[0] + "\n";
            CodeOJTasksTime.add(matchStrsTime.get(i).split("\">")[1].split("</")[0] + "\n");
        }
        for (int i = 0; i < matchStrs.size(); i++) {
            bNumber += matchStrs.get(i).split("\">")[0].split("cid=")[1] + "\n";
            CodeOJTasksNumber.add(matchStrs.get(i).split("\">")[0].split("cid=")[1] + "\n");
        }

        if (CodeOJTasks.size() != 0) {
            OJTasks.clear();
            OJTasks.addAll(CodeOJTasks);
        }
        if (CodeOJTasksTime.size() != 0) {
            OJTasksTime.clear();
            OJTasksTime.addAll(CodeOJTasksTime);
        }
        if (CodeOJTasksNumber.size() != 0) {
            OJTasksNumber.clear();
            OJTasksNumber.addAll(CodeOJTasksNumber);
        }
    }

    Runnable networkTask = new Runnable() {

        @Override
        public void run() {

            try {
                b = Jsoup.connect("http://114.55.147.180/contest.php").get().html();

                Message msg = new Message();
                msg.what = 1;
                handlerNet.sendMessage(msg);
            } catch (Exception e) {
                logSave(getString(R.string.codeActivityDownloadError), e.toString());
            }
        }
    };

    private final Handler handlerNet = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                aaa();
            }
        }
    };

    Handler handler = new Handler() { //Timer回调逻辑
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                if (foregroundService.getResultList().size() != 0) {
                    OJTasks.clear();
                    OJTasks.addAll(foregroundService.getResultList());
                }
                if (foregroundService.getTimeResultList().size() != 0) {
                    OJTasksTime.clear();
                    OJTasksTime.addAll(foregroundService.getTimeResultList());
                }
                if (foregroundService.getNumberResultList().size() != 0) {
                    OJTasksNumber.clear();
                    OJTasksNumber.addAll(foregroundService.getNumberResultList());
                }
                initRecentTasks();
            }
        }
    };

    Handler handler2 = new Handler() { //Timer回调逻辑
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                if (isRefresh) {
                    isRefresh = false;
                    Toast.makeText(MainActivity.this, "已刷新(^-^)", Toast.LENGTH_SHORT).show();
                    new Thread(networkTask).start();
                    if (foregroundService.getResultList().size() != 0) {
                        OJTasks.clear();
                        OJTasks.addAll(foregroundService.getResultList());
                    }
                    if (foregroundService.getTimeResultList().size() != 0) {
                        OJTasksTime.clear();
                        OJTasksTime.addAll(foregroundService.getTimeResultList());
                    }
                    initRecentTasks();
                }
            }
        }
    };
}

class FileUtil {

    /**
     * 字符串保存到手机内存设备中
     *
     */
    public static void saveFile(String str, String fileName) {
        // 创建String对象保存文件名路径
        try {
            // 创建指定路径的文件
            File file = new File(fileName);
            // 如果文件不存在
            if (file.exists()) {
                // 创建新的空文件
                if (!file.delete()) {
                    Log.e("error","文件删除错误");
                }
            }
            if (!file.createNewFile()) {
                Log.e("error","文件创建错误");
            }
            // 获取文件的输出流对象
            FileOutputStream outStream = new FileOutputStream(file);
            // 获取字符串对象的byte数组并写入文件流
            outStream.write(str.getBytes());
            // 最后关闭文件输出流
            outStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    /**
     * 删除已存储的文件
     */
    public static void deletefile(String fileName) {
        try {
            // 找到文件所在的路径并删除该文件
            File file = new File(fileName);
            if (!file.delete()) {
                Log.e("error","文件删除错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * 读取文件里面的内容
     */
    public static String getFile(String fileName) {
        try {
            // 创建文件
            File file = new File(fileName);
            // 创建FileInputStream对象
            FileInputStream fis = new FileInputStream(file);
            // 创建字节数组 每次缓冲1M
            byte[] b = new byte[1024];
            int len;// 一次读取1024字节大小，没有数据后返回-1.
            // 创建ByteArrayOutputStream对象
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            // 一次读取1024个字节，然后往字符输出流中写读取的字节数
            while ((len = fis.read(b)) != -1) {
                baos.write(b, 0, len);
            }
            // 将读取的字节总数生成字节数组
            // 关闭字节输出流
            baos.close();
            // 关闭文件输入流
            fis.close();
            // 返回字符串对象
            return baos.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}