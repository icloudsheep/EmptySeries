package com.dires.emptycarbon;

import androidx.fragment.app.FragmentActivity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.util.ArrayList;
import java.util.Objects;

public class BaseActivity extends FragmentActivity {

    private TextView toolBarMainTopTopic;
    private ImageView toolBarMainTopRefresh;
    private ImageView toolBarMainTopSearch;
    private ImageView toolBarMainTopAccount;

    public String newsRefreshUrl;
    public String policyUrl;
    public String protocolUrl;

    public String pathFilesDir;
    public String newsNewRefreshFilePath;
    public String newsNewRefreshFileName;
    public String newsRefreshFilePath;
    public String newsRefreshFileName;
    public String appUseNumberPath;

    public static String webActivityUrl = "";

    public boolean isNewsRefresh = false;

    public static boolean isLogsDisplayRefresh = false;
    public static boolean isSearchLogsDisplayRefresh = false;

    public long randomSeed = 1539159795L;
    public static ArrayList<String> newsRefreshFileText;
    public static ArrayList<String> newsRefreshFileDownloadText;

    public static int appUseNumber;

    public enum toolBarTopImage {
        refresh,
        search,
        account
    }

    public enum toolBarBottomImage {
        news,
        logs,
        mine
    }

    public enum logsItem {
        none,
        drive,
        publicTraffic,
        plane,
        bicycle,
        metro,
        fastTrain,
        train
    }

    public enum databaseItem {
        id,
        programme,
        number,
        carbon,
        item,
        time,
    }

    private void pathInit() {
        //官网网址更新
        //newsRefreshUrl = "https://www.icloudsheep.top/dires/emptycarbon" + "/info.dsf";
        //policyUrl = "https://blog.icloudsheep.top/policy/185.html";

        newsRefreshUrl = "http://106.14.166.67:40/EmptyCarbon" + "/info.dsf";
        policyUrl = "http://106.14.166.67:30/EmptyCarbon/privacy";
        protocolUrl =  "http://106.14.166.67:30/EmptyCarbon/protocol";

        pathFilesDir = getFilesDir().getAbsolutePath();
        newsRefreshFileName = "info.dsf";
        newsNewRefreshFileName = "infoNew.dsf";
        newsNewRefreshFilePath = pathFilesDir + "/infoNew.dsf";
        newsRefreshFilePath = pathFilesDir + "/info.dsf";

        appUseNumberPath = pathFilesDir + "/appUse.duf";

        IOSafety();
    }

    private void IOSafety() {
        try {
            File appUseFile = new File(appUseNumberPath);
            if (!appUseFile.exists()) {
                if (!appUseFile.createNewFile()) {
                    Log.e(Constants.TAG, "IOSafety: 文件创建失败");
                }
                FileUtil.saveFile("0", appUseNumberPath);
            }
        }
        catch (Exception e) {
            Log.e(Constants.TAG, "IOSafety: 文件初始化错误" + e);
        }
    }

    public String logsSignFormat(String input) {
        if (input != null) {
            if (input.equals("")) { return ""; }
            else { return "(" + input + ")"; }
        }
        return "";
    }

    public String logsItemString(String item) {
        if (item.equals(logsItem.none.toString())) { return "非指定方式"; }
        if (item.equals(logsItem.drive.toString())) { return "自驾"; }
        if (item.equals(logsItem.publicTraffic.toString())) { return "公交"; }
        if (item.equals(logsItem.plane.toString())) { return "飞机"; }
        if (item.equals(logsItem.bicycle.toString())) { return "骑行"; }
        if (item.equals(logsItem.metro.toString())) { return "地铁"; }
        if (item.equals(logsItem.fastTrain.toString())) { return "高铁"; }
        if (item.equals(logsItem.train.toString())) { return "火车"; }
        return "";
    }

    public int dp2px(Context context, float dpValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }

    public void quickToast(String text) {
        try {
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
        }
        catch (Exception e)
        {
            Log.e(Constants.TAG, "quickToast: error");
        }
    }

    public void quickWeb(String url) {
        webActivityUrl = url;
        goToWeb();
    }

    public void imagesClickSetter() {
        toolBarMainTopRefresh.setOnClickListener(view -> toolBarTopImagesClickMethod(toolBarTopImage.refresh));

        toolBarMainTopSearch.setOnClickListener(view -> toolBarTopImagesClickMethod(toolBarTopImage.search));

        toolBarMainTopAccount.setOnClickListener(view -> toolBarTopImagesClickMethod(toolBarTopImage.account));
    }

    public void toolBarTopInit(String topic, boolean isShowRefresh) {
        objectInit();
        toolBarMainTopTopic.setText(topic);
        toolBarMainTopRefresh.setVisibility(isShowRefresh ? View.VISIBLE : View.INVISIBLE);
    }

    public void viewClickAlphaAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_appear);
        viewAppearAnimation.setDuration(getResources().getInteger(R.integer.control_appear_duration));
        object.startAnimation(viewAppearAnimation);
    }

    public void viewClickDisAlphaAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_disappear);
        object.startAnimation(viewAppearAnimation);
    }

    public void viewClickScaleAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_scale);
        viewAppearAnimation.setDuration(getResources().getInteger(R.integer.control_scale_duration));
        object.startAnimation(viewAppearAnimation);
    }

    public void viewClickScaleLessAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_scale_less);
        viewAppearAnimation.setDuration(getResources().getInteger(R.integer.control_scale_duration));
        object.startAnimation(viewAppearAnimation);
    }

    public void viewEmphasizeRolateAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_rotate);
        viewAppearAnimation.setInterpolator(new LinearInterpolator());
        viewAppearAnimation.setDuration(getResources().getInteger(R.integer.control_rotate_rotate_duration));
        object.startAnimation(viewAppearAnimation);
    }

    public void viewEmphasizeAppearAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_appear);
        object.startAnimation(viewAppearAnimation);
    }

    public void viewEmphasizeScaleLongAnimationSetter(View object) {
        Animation viewAppearAnimation =
                AnimationUtils.loadAnimation(this, R.anim.control_scale_long);
        object.startAnimation(viewAppearAnimation);
    }

    private void objectInit() {
        toolBarMainTopTopic = findViewById(R.id.toolbar_main_top_topic);

        toolBarMainTopRefresh = findViewById(R.id.toolbar_main_top_refresh);
        toolBarMainTopSearch = findViewById(R.id.toolbar_main_top_search);
        toolBarMainTopAccount = findViewById(R.id.toolbar_main_top_account);
    }

    private void toolBarTopImagesClickMethod(toolBarTopImage image) {
        if (image.equals(toolBarTopImage.refresh)) {
            viewClickAlphaAnimationSetter(toolBarMainTopRefresh);
            refreshClickMethod();
        }
        if (image.equals(toolBarTopImage.search)) {
            viewClickAlphaAnimationSetter(toolBarMainTopSearch);
            searchClickMethod();
        }
        if (image.equals(toolBarTopImage.account)) {
            viewClickAlphaAnimationSetter(toolBarMainTopAccount);
            accountClickMethod();
        }
    }

    private void accountClickMethod() { goToAccount(); }

    private void searchClickMethod() { goToSearch(); }

    private void refreshClickMethod() { isNewsRefresh = true; }

    private void goToAccount() {
        Intent goToAccount = new Intent();
        goToAccount.setClass(this, AccountActivity.class);
        startActivity(goToAccount);
    }

    private void goToSearch() {
        Intent goToSearch = new Intent();
        goToSearch.setClass(this, SearchActivity.class);
        startActivity(goToSearch);
    }

    private void goToWeb() {
        Intent goToWeb = new Intent();
        goToWeb.setClass(this, WebActivity.class);
        startActivity(goToWeb);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED); // 禁用横屏

        pathInit();
    }
}