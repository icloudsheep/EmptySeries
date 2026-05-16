package com.dires.emptyoj;

import org.jsoup.*;
import org.jsoup.nodes.Document;

import android.Manifest;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.StrictMode;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public class CodeActivity extends BaseActivity {

    private TextView a;
    public List<String> CodeOJTasks = new ArrayList<>();
    public List<String> CodeOJTasksTime = new ArrayList<>();
    public List<String> CodeOJTasksNumber = new ArrayList<>();

    String b;
    String bTime;
    String bNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_code);

        initBar(true, "所有", false);
        a = findViewById(R.id.codeActivityTv);
        a.setMovementMethod(ScrollingMovementMethod.getInstance());

        new Thread(networkTask).start();
    }

    public void aaa() {
        String reg = "<a href=\"contest.php\\?cid=\\d\\d\\d\\d\">(.+)</a>";//定义正则表达式
        String regTime = "<span class=\"green\">.+?</span>";//定义正则表达式
        //<tr class="evenrow"><td>	1097</td><td>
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
                handler.sendMessage(msg);
            } catch (Exception e) {
                logSave(getString(R.string.codeActivityDownloadError), e.toString());
                a.setText("获取网页源代码失败\n详细信息请查阅Log(LogActivity)");
            }
        }
    };

    private final Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                aaa();
                a.setText(b + "\n\n" + bTime + "\n\n" + bNumber);
            }
        }
    };
}