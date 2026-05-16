package com.dires.emptyoj;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import org.jsoup.Jsoup;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ForegroundService extends Service {
    public ForegroundService() {
    }

    BaseActivity base;

    int foregroudTimerDuration = 500;
    int foregroudTimerAftDuration = 30000;

    String pathFile;

    String logFilePath; //日志文件
    String switchConfigFilePath; //储存Switch状态
    String filterRuleFilePath; //过滤规则文件
    String filterSwitchFilePath; //过滤规则文件
    String filterSwitchForTasksFilePath; //过滤规则文件
    String setFile_AUSTOJ_Path; //AUSTOJ配置文件

    int sumUpdateNum = 0;  //累计刷新次数统计
    boolean isSwitchChecked;

    Timer timer;
    Timer timerAft;
    NotificationManager importantNotification;
    NotificationChannel importantNotificationChannel;
    NotificationManager ongoingNotification;
    NotificationChannel ongoingNotificationChannel;

    @Override
    public IBinder onBind(Intent intent) { //暂无用
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public List<String> getResultList() {
        return result;
    }
    public List<String> getTimeResultList() {
        return resultTime;
    }
    public List<String> getNumberResultList() {
        return resultNumber;
    }
    @Override
    public void onCreate() {
        super.onCreate();

        pathFile = getFilesDir().getAbsolutePath();
        logFilePath = pathFile + "/log.txt";
        switchConfigFilePath = pathFile + "/mainSwitchConfig.txt";
        filterRuleFilePath = pathFile + "/filerRule.txt";
        filterSwitchFilePath = pathFile + "/filerSwitch.txt";
        filterSwitchForTasksFilePath = pathFile + "/filerSwitchForTasks.txt";
        setFile_AUSTOJ_Path = pathFile + "/setFile_AUSTOJ.txt";

        importantNotification = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        importantNotificationChannel = new NotificationChannel("1", "OJ上线提醒通道", NotificationManager.IMPORTANCE_HIGH);
        ongoingNotification = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        ongoingNotificationChannel = new NotificationChannel("2", "常驻通知通道", NotificationManager.IMPORTANCE_DEFAULT);
        init(); //简化onCreate

        //searchOJUpdate.notification();

        //初始化Timer
        timer = new Timer(true);
        timer.schedule(timerTask, foregroudTimerDuration, foregroudTimerDuration);
        timerAft = new Timer(true);
        timerAft.schedule(timerTaskAft, foregroudTimerAftDuration, foregroudTimerAftDuration);

        logSave(getString(R.string.foregroundReadyInfo));
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) { //前台服务开始运行

        Notification notification= new Notification.Builder(this).setChannelId("2")
                .setTicker("")
                .setSmallIcon(R.mipmap.icon)
                .setContentTitle(getString(R.string.foreServiceNotificationTitle))
                //.setContentIntent(pendingIntent)
                .setContentText(getString(R.string.foreServiceNotificationText))
                .build();
        notification.flags|= Notification.FLAG_NO_CLEAR;

        startForeground(1, notification);// 开始前台服务（1-常驻池）

        return Service.START_STICKY;
    }

    @Override
    public void onDestroy() { //销毁时运行
        stopForeground(true);// 停止前台服务--参数：表示是否移除之前的通知
        super.onDestroy();
    }

    public void init() { //简化Oncreate
        if (Objects.equals(FileUtil.getFile(switchConfigFilePath), "1")) {
            isSwitchChecked = true;
        }
        else {
            isSwitchChecked = false;
            sumUpdateNum = -1;
        }

        //设置提示音
        //importantNotificationChannel.setSound(true);
        //开启指示灯
        importantNotificationChannel.enableLights(true);
        importantNotificationChannel.setLightColor(Color.RED);
        importantNotificationChannel.setShowBadge(true);
        //开启震动
        //importantNotificationChannel.enableVibration(1);
        //设置锁屏展示
        importantNotificationChannel.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
        //设置渠道描述
        importantNotificationChannel.setDescription(getString(R.string.foreServiceImportantNotifiDescription));
        importantNotification.createNotificationChannel(importantNotificationChannel);

        //设置提示音
        //ongoingNotificationChannel.setSound(true);
        //开启指示灯
        ongoingNotificationChannel.enableLights(false);
        //开启震动
        //ongoingNotificationChannel.enableVibration(1);
        //设置锁屏展示
        //ongoingNotificationChannel.setLockscreenVisibility(Notification.VISIBILITY_PRIVATE);
        //设置渠道描述
        ongoingNotificationChannel.setDescription(getString(R.string.foreServiceOngoingNotifiDescription));
        ongoingNotification.createNotificationChannel(ongoingNotificationChannel);
    }

    TimerTask timerTask = new TimerTask() { //Timer实现逻辑
        public void run() {
            //11
            Message message = new Message();
            message.what = 1;
            handler.sendMessage(message);
        }
    };

    TimerTask timerTaskAft = new TimerTask() { //Timer实现逻辑
        public void run() {
            //11
            Message message = new Message();
            message.what = 1;
            handlerAft.sendMessage(message);
        }
    };

    //网页获取与匹配
    String oralHtml;
    static List<String> result = new ArrayList<>();
    static List<String> resultTime = new ArrayList<>();
    static List<String> resultNumber = new ArrayList<>();
    static List<String> lastResult = new ArrayList<>();

    public void startTask() {
        new Thread(networkTask).start();
    }

    public void getList() {
        lastResult.clear();
        if (result.size() != 0) {
            lastResult.addAll(result);
        }

        String reg = "<a href=\"contest.php\\?cid=\\d\\d\\d\\d\">(.+)</a>";//定义正则表达式
        String regTime = "<span class=\"green\">.+?</span>";//定义正则表达式

        Pattern patten = Pattern.compile(reg);//编译正则表达式
        Matcher matcher = patten.matcher(oralHtml);// 指定要匹配的字符串

        Pattern pattenTime = Pattern.compile(regTime);//编译正则表达式
        Matcher matcherTime = pattenTime.matcher(oralHtml);// 指定要匹配的字符串

        List<String> matchStrs = new ArrayList<>();
        List<String> matchStrsTime = new ArrayList<>();

        while (matcher.find()) { //此处find（）每次被调用后，会偏移到下一个匹配
            matchStrs.add(matcher.group());//获取当前匹配的值
        }

        while (matcherTime.find()) { //此处find（）每次被调用后，会偏移到下一个匹配
            matchStrsTime.add(matcherTime.group());//获取当前匹配的值
        }

        resultNumber.clear();
        for (int i = 0; i < matchStrs.size(); i++) {
            resultNumber.add(matchStrs.get(i).split("\">")[0].split("cid=")[1] + "\n");
        }

        resultTime.clear();
        for (int i = 0; i < matchStrsTime.size(); i++) {
            resultTime.add(matchStrsTime.get(i).split("\">")[1].split("</")[0] + "\n");
        }

        result.clear();
        for (int i = 0; i < matchStrs.size(); i++) {
            result.add(matchStrs.get(i).split("\">")[1].split("</")[0] + "\n");
        }
        compareList();
    }

    public void compareList() {
        if (lastResult.size() != 0) {
            if (getString(R.string.foreServiceUpdateTest).equals("true")) {
                result.set(0, "111111111");
            }
            if (result.size() == lastResult.size()) {
                if (!result.get(0).equals(lastResult.get(0))) {
                    if (Objects.equals(FileUtil.getFile(filterSwitchFilePath), "1")) {
                        if (result.get(0).contains(Objects.requireNonNull(FileUtil.getFile(filterRuleFilePath)))) {
                            notification(result.get(0),false);
                        }
                    }
                    else {
                        notification(result.get(0),false);
                    }
                }
            }
            else {
                if (Objects.equals(FileUtil.getFile(filterSwitchFilePath), "1")) {
                    if (result.get(0).contains(Objects.requireNonNull(FileUtil.getFile(filterRuleFilePath)))) {
                        notification(result.get(0),false);
                    }
                }
                else {
                    notification(result.get(0),false);
                }
            }

            sumUpdateNum++;
        }
    }

    //最高等级通知 - 用于推送OJ更新通知
    public void notification(String newQues, boolean isOnGoing) {

        NotificationCompat.Builder builder;

        builder = new NotificationCompat.Builder(this,"1");
        //Ticker是状态栏显示的提示
        builder.setTicker(getString(R.string.foreServiceImportantNotificTitle));
        //第一行内容  通常作为通知栏标题
        builder.setContentTitle(getString(R.string.foreServiceImportantNotificText));
        //第二行内容 通常是通知正文
        builder.setContentText(newQues);
        //第三行内容 通常是内容摘要什么的 在低版本机器上不一定显示
        //builder.setSubText("这里显示setSubText！");
        //ContentInfo 在通知的右侧 时间的下面 用来展示一些其他信息
        //builder.setContentInfo("这里显示ContentInfo");
        //number设计用来显示同种通知的数量和ContentInfo的位置一样，如果设置了ContentInfo则number会被隐藏
        builder.setNumber(2);
        //true：点击通知栏，通知消失
        builder.setAutoCancel(true);
        //通知时间
        builder.setWhen(System.currentTimeMillis());
        //系统状态栏显示的小图标
        builder.setSmallIcon(R.mipmap.icon);
        //下拉显示的大图标
        builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.oj));
        /*
         * 这里的Intent可以携带参数传递到跳转的Activity，后面会专门解释
         */
        //Intent intent = new Intent(this, MainActivity.class);
        //PendingIntent pIntent = PendingIntent.getActivity(this, 1, intent, 0);
        //点击跳转的intent
        //builder.setContentIntent(pIntent);
        //通知默认的声音 震动 呼吸灯
        //builder.setDefaults(NotificationCompat.DEFAULT_ALL);
        builder.setOngoing(isOnGoing);
        builder.setPriority(NotificationCompat.PRIORITY_HIGH);
        //builder.setCustomBigContentView(bigView);
        Notification notification = builder.build();
        /*
         * 第一个参数为id，如果id相同则该通知会更新；
         */
        importantNotification.notify(2, notification);

        logSave(getString(R.string.foregroundImportantNotificInfo));
    }

    //常驻通知
    public void notifiTopic() {

        NotificationCompat.Builder builder;

        builder = new NotificationCompat.Builder(this,"2");

        //Ticker是状态栏显示的提示
        builder.setTicker("");
        //第一行内容  通常作为通知栏标题
        builder.setContentTitle(getString(R.string.foreServiceTopicNotificTitle));
        //第二行内容 通常是通知正文
        if (sumUpdateNum == -1) {
            builder.setContentText(getString(R.string.foreServiceTopicNotificOffText));
        }else {
            builder.setContentText(getString(R.string.foreServiceTopicNotificOnText_1) + sumUpdateNum + getString(R.string.foreServiceTopicNotificOnText_2));
        }
        //第三行内容 通常是内容摘要什么的 在低版本机器上不一定显示
        //builder.setSubText("这里显示setSubText！");
        //ContentInfo 在通知的右侧 时间的下面 用来展示一些其他信息
        //builder.setContentInfo("这里显示ContentInfo");
        //number设计用来显示同种通知的数量和ContentInfo的位置一样，如果设置了ContentInfo则number会被隐藏
        builder.setNumber(2);
        //true：点击通知栏，通知消失
        builder.setAutoCancel(true);
        //通知时间
        builder.setWhen(System.currentTimeMillis());
        //系统状态栏显示的小图标
        builder.setSmallIcon(R.mipmap.icon);
        //下拉显示的大图标
        builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.oj));
        /*
         * 这里的Intent可以携带参数传递到跳转的Activity，后面会专门解释
         */
        //Intent intent = new Intent(this, MainActivity.class);
        //PendingIntent pIntent = PendingIntent.getActivity(this, 1, intent, 0);
        //点击跳转的intent
        //builder.setContentIntent(pIntent);
        //通知默认的声音 震动 呼吸灯
        //builder.setDefaults(NotificationCompat.DEFAULT_ALL);
        builder.setOngoing(true);
        builder.setPriority(NotificationCompat.PRIORITY_DEFAULT);
        //builder.setCustomBigContentView(bigView);
        Notification notification = builder.build();
        /*
         * 第一个参数为id，如果id相同则该通知会更新；
         */
        ongoingNotification.notify(1, notification);
    }

    //网络访问逻辑
    Runnable networkTask = new Runnable() {

        @Override
        public void run() {

            try {
                oralHtml = Jsoup.connect(getString(R.string.foreServiceUrl)).get().html();

                Message msg = new Message();
                msg.what = 1;
                handler2.sendMessage(msg);
            } catch (Exception exception) {
                logSave(getString(R.string.foregroundGetOralHtmlError), exception.toString());
            }
        }
    };

    //LogWrite
    public void logSave(String log) {
        FileUtil.saveFile(FileUtil.getFile(logFilePath) + log + "\n",logFilePath);
    }

    public void logSave(String log, String error) {
        FileUtil.saveFile(FileUtil.getFile(logFilePath) + log + "[" + error + "]" + "\n",logFilePath);
    }

    Handler handlerAft = new Handler() { //Timer回调逻辑
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 1) {

                String a = FileUtil.getFile(switchConfigFilePath);
                if (Objects.equals(a, "1")) {
                    //sumUpdateNum++; //如果文件指示上一次程序开启了Switch，则
                    startTask(); //开始匹配
                    //notification("100s");
                }
                else {
                    sumUpdateNum = -1;
                }
                notifiTopic(); //刷新常驻通知
                //Log.e("=====", "结束计时");
            }
        }
    };

    Handler handler = new Handler() { //Timer回调逻辑
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 1) {

                if (Objects.equals(FileUtil.getFile(switchConfigFilePath), "1") != isSwitchChecked) {
                    isSwitchChecked = !isSwitchChecked;
                    if (isSwitchChecked) {
                        sumUpdateNum = 0;
                    }
                    else {
                        sumUpdateNum = -1;
                    }
                }
                notifiTopic(); //刷新常驻通知
            }
        }
    };

    //安卓要求，网络操作需要在其他线程执行，网络执行回调逻辑
    private final Handler handler2 = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                getList();
                //a.setText(b);
            }
        }
    };
}