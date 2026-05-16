package com.dires.emptycarbon;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import org.jsoup.Connection;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends BaseActivity {

    //见闻 news fragment
    private ImageView newsImageImage1;
    private ImageView newsImageImage2;
    private ImageView newsTextImageImage1;
    private ImageView newsTextImageImage2;
    private ImageView newsTextImageImage3;
    private ImageView newsTextImageExtraImage1;
    private ImageView newsTextImageExtraImage2;
    private ImageView newsTextImageExtraImage3;
    private TextView newsTextImageTopic1;
    private TextView newsTextImageTopic2;
    private TextView newsTextImageTopic3;
    private TextView newsTextImageText1;
    private TextView newsTextImageText2;
    private TextView newsTextImageText3;

    //记录 logs fragment
    private EditText logsInputEditorProgrammeEdit;
    private EditText logsInputEditorNumberEdit;
    private EditText logsInputEditorCarbonEdit;
    private TextView logsInputEditorProgrammeSign;
    private TextView logsInputEditorNumberInfo;
    private TextView logsInputEditorNumberSign;
    private TextView logsInputEditorCarbonSign;
    private ImageView logsClear;
    private ImageView logsEnter;
    private ImageView logsDrive;
    private ImageView logsPublicTraffic;
    private ImageView logsPlane;
    private ImageView logsBicycle;
    private ImageView logsMetro;
    private ImageView logsFastTrain;
    private ImageView logsTrain;
    private androidx.recyclerview.widget.RecyclerView logsLogsDisplayView;

    //我的 mine fragment
    private ImageView minePraise1;
    private ImageView minePraise2;
    private ImageView minePraise3;
    private TextView mineCleanTourValue;
    private TextView mineTourDistanceValue;
    private TextView mineCarbonAllValue;

    private ImageView toolBarMainBottomNews;
    private ImageView toolBarMainBottomLogs;
    private ImageView toolBarMainBottomMine;
    private TextView toolBarMainBottomNewsBack;
    private TextView toolBarMainBottomLogsBack;
    private TextView toolBarMainBottomMineBack;
    private ArrayList<Fragment> mainActivityFragments;

    private int fragmentIndex = 0;
    private boolean isShowRefreshComplete = true;
    private double carbonMagnification = -1;

    private logsItem currentLogsItem = logsItem.none;

    private DatabaseOperater databaseOperater;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseOperater = new DatabaseOperater(this);

        mainActivityFragments = new ArrayList<>();
        mainActivityFragments.add(new NewsFragment());
        mainActivityFragments.add(new LogsFragment());
        mainActivityFragments.add(new MineFragment());

        objectInit();
        objectInitForNews();
        objectInitForLogs();
        objectInitForMine();

        toolBarTopInit(getString(R.string.main_activity_news_topic), true);
        toolBarBottomInit(toolBarBottomImage.news);

        imagesClickSetter();
        mainActivityImagesClickSetterForNews();

        mainActivityOnCreateNewsRefresh();

        Timer waitNewsAndLogsRefreshFromOutsideTimer = new Timer();
        waitNewsAndLogsRefreshFromOutsideTimer.schedule(waitNewsAndLogsRefreshFromOutside, 100, 50);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            if (appUseNumber == 0) {
                showPrivacyAlertDialog(this);
            }
        }
    }

    private void mainActivityOnCreateNewsRefresh() {
        isShowRefreshComplete = false;
        Message msg = new Message();
        msg.what = 1;
        handlerDownloadNet.sendMessage(msg);
    }

    TimerTask waitNewsAndLogsRefreshFromOutside = new TimerTask() {
        @Override
        public void run() {
            if (isNewsRefresh) {
                isNewsRefresh = false;
                Message msg = new Message();
                msg.what = 1;
                handlerDownloadNet.sendMessage(msg);
            }
            if (isLogsDisplayRefresh) {
                isLogsDisplayRefresh = false;
                Message msg = new Message();
                msg.what = 1;
                handlerLogsInit.sendMessage(msg);
            }
        }
    };

    private void appUseNumberPluser() {
        ++appUseNumber;
        FileUtil.saveFile(String.valueOf(appUseNumber), appUseNumberPath);
    }

    private void newsTextAndImageRefresh() {
        try {
            objectInitForNews();
            newsImageImage1.setImageURI(Uri.fromFile(new File(pathFilesDir + File.separator + "1.dsp")));
            newsImageImage2.setImageURI(Uri.fromFile(new File(pathFilesDir + File.separator + "2.dsp")));
            newsTextImageImage1.setImageURI(Uri.fromFile(new File(pathFilesDir + File.separator + "3.dsp")));
            newsTextImageImage2.setImageURI(Uri.fromFile(new File(pathFilesDir + File.separator + "4.dsp")));
            newsTextImageImage3.setImageURI(Uri.fromFile(new File(pathFilesDir + File.separator + "5.dsp")));

            newsTextImageTopic1.setText(newsRefreshFileText.get(4));
            newsTextImageTopic2.setText(newsRefreshFileText.get(8));
            newsTextImageTopic3.setText(newsRefreshFileText.get(12));

            newsTextImageText1.setText(newsRefreshFileText.get(5));
            newsTextImageText2.setText(newsRefreshFileText.get(9));
            newsTextImageText3.setText(newsRefreshFileText.get(13));

            if (newsRefreshFileText.get(3).contains("recommand")) {
                newsTextImageExtraImage1.setImageResource(R.mipmap.recommand);
            }
            else if (newsRefreshFileText.get(3).contains("heart")){
                newsTextImageExtraImage1.setImageResource(R.mipmap.heart);
            }
            else if (newsRefreshFileText.get(3).contains("forest")){
                newsTextImageExtraImage1.setImageResource(R.mipmap.forest);
            }
            else {
                newsTextImageExtraImage1.setImageResource(R.mipmap.document);
            }

            if (newsRefreshFileText.get(7).contains("recommand")) {
                newsTextImageExtraImage2.setImageResource(R.mipmap.recommand);
            }
            else if (newsRefreshFileText.get(7).contains("heart")){
                newsTextImageExtraImage2.setImageResource(R.mipmap.heart);
            }
            else if (newsRefreshFileText.get(7).contains("forest")){
                newsTextImageExtraImage2.setImageResource(R.mipmap.forest);
            }
            else {
                newsTextImageExtraImage2.setImageResource(R.mipmap.document);
            }

            if (newsRefreshFileText.get(11).contains("recommand")) {
                newsTextImageExtraImage3.setImageResource(R.mipmap.recommand);
            }
            else if (newsRefreshFileText.get(11).contains("heart")){
                newsTextImageExtraImage3.setImageResource(R.mipmap.heart);
            }
            else if (newsRefreshFileText.get(11).contains("forest")){
                newsTextImageExtraImage3.setImageResource(R.mipmap.forest);
            }
            else {
                newsTextImageExtraImage3.setImageResource(R.mipmap.document);
            }

            newsTextImageText1.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageText1);
                newsTextImageClickMethod1();
            });

            newsTextImageText2.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageText2);
                newsTextImageClickMethod2();
            });

            newsTextImageText3.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageText3);
                newsTextImageClickMethod3();
            });

            newsTextImageImage1.setOnClickListener(view -> {
                viewClickScaleLessAnimationSetter(newsTextImageImage1);
                newsTextImageClickMethod1();
            });

            newsTextImageImage2.setOnClickListener(view -> {
                viewClickScaleLessAnimationSetter(newsTextImageImage2);
                newsTextImageClickMethod2();
            });

            newsTextImageImage3.setOnClickListener(view -> {
                viewClickScaleLessAnimationSetter(newsTextImageImage3);
                newsTextImageClickMethod3();
            });

            newsTextImageTopic1.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageTopic1);
                newsTextImageClickMethod1();
            });

            newsTextImageTopic2.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageTopic2);
                newsTextImageClickMethod2();
            });

            newsTextImageTopic3.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(newsTextImageTopic3);
                newsTextImageClickMethod3();
            });

            if (isShowRefreshComplete) {
                quickToast("内容刷新完成^-^");
            }
            else {
                isShowRefreshComplete = true;
            }

        }
        catch (Exception e) {
            quickToast("内容刷新遇到问题，请检查网络后重启软件^-^");
            Log.e(Constants.TAG, "newsTextAndImageRefresh: 内容刷新遇到问题，请稍等后重试^-^" + e);
        }

    }

    private void newsTextImageClickMethod1() {
        quickWeb(newsRefreshFileText.get(14));
    }

    private void newsTextImageClickMethod2() {
        quickWeb(newsRefreshFileText.get(15));
    }

    private void newsTextImageClickMethod3() {
        quickWeb(newsRefreshFileText.get(16));
    }

    private boolean isSwitchFragment(int after) {
        if (fragmentIndex == after) {
            return false;
        }
        else {
            fragmentIndex = after;
            return true;
        }
    }

    private void mainActivityImagesClickSetterForNews() {
        try {
            toolBarMainBottomNews.setOnClickListener(view -> {
                if (isSwitchFragment(0)) { toolBarBottomImagesClickMethod(toolBarBottomImage.news); }
            });

            toolBarMainBottomLogs.setOnClickListener(view -> {
                if (isSwitchFragment(1)) { toolBarBottomImagesClickMethod(toolBarBottomImage.logs); }
            });

            toolBarMainBottomMine.setOnClickListener(view -> {
                if (isSwitchFragment(2)) { toolBarBottomImagesClickMethod(toolBarBottomImage.mine); }
            });
        }
        catch(Exception e) {
            Log.e(Constants.TAG, "mainActivityImagesClickSetterForNews: BOMB");
        }

    }

    private void mainActivityImagesClickSetterForMine() {
        try {
            minePraise1.setOnClickListener(view -> {
                viewClickDisAlphaAnimationSetter(minePraise1);
                quickToast("(^-^)");
            });

            minePraise2.setOnClickListener(view -> {
                viewClickDisAlphaAnimationSetter(minePraise2);
                quickToast("(^-^)");
            });

            minePraise3.setOnClickListener(view -> {
                viewClickDisAlphaAnimationSetter(minePraise3);
                quickToast("(^-^)");
            });
        }
        catch (Exception e) {
            Log.e(Constants.TAG, "mainActivityImagesClickSetterForMine: BOMB");
        }

    }

    private void mainActivityMethodSetterForLogs() {
        try {
            logsInputEditorNumberEdit.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) { }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) { }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (editable.toString().startsWith(".")) {
                        logsInputEditorNumberEdit.setText(String.format("0%s", editable));
                        logsInputEditorNumberEdit.setSelection(editable.length() + 1);
                        return;
                    }
                    if (carbonMagnification != -1) {
                        if (editable.toString().equals("")) {
                            logsInputEditorCarbonEdit.setText("");
                        }
                        else {
                            double temp = Double.parseDouble(editable.toString()) * carbonMagnification;
                            String tetemp = new DecimalFormat("0.000").format(temp);
                            logsInputEditorCarbonEdit.setText(tetemp);
                        }
                    }
                }
            });

            logsInputEditorCarbonEdit.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (editable.toString().startsWith(".")) {
                        logsInputEditorCarbonEdit.setText(String.format("0%s", editable));
                        logsInputEditorCarbonEdit.setSelection(editable.length() + 1);
                    }
                }
            });
        }
        catch (Exception e) {
            //quickToast("内容初始化遇到问题，请勿快速切换哟^-^");
            Log.e(Constants.TAG, "mainActivityMethodSetterForLogs: 内容初始化遇到问题，请勿快速切换哟^-^" + e);
        }

    }

    private void mainActivityImagesClickSetterForLogs() {
        try {
            logsClear.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsClear);
                if (logsInputEditorProgrammeEdit.getText().toString().equals("")
                        && logsInputEditorNumberEdit.getText().toString().equals("")
                        && logsInputEditorCarbonEdit.getText().toString().equals("")) {
                    quickToast("内容已空，无需清空^-^");
                }
                else {
                    quickToast("已清空^-^");
                    logsEditClear();
                }
            });

            logsEnter.setOnClickListener(view -> {
                viewClickScaleLessAnimationSetter(logsEnter);

                if (logsInputEditorProgrammeEdit.getText().toString().equals("")
                        || logsInputEditorNumberEdit.getText().toString().equals("")
                        || logsInputEditorCarbonEdit.getText().toString().equals("")) {
                    quickToast("有内容为空，检查一下吧^-^");
                }
                else {
                    savaToDatabase();
                    logsDisplayInit();
                    quickToast("记录已添加^-^");
                    logsEditClear();
                }
            });

            logsDrive.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsDrive);
                if (currentLogsItem.equals(logsItem.drive)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.drive);
                    carbonCalculateMethodInit(Constants.LOGSDRIVE, Constants.LOGSDRIVE1, Constants.LOGSDRIVE2, Constants.LOGSDRIVE3);
                }
            });

            logsPublicTraffic.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsPublicTraffic);
                if (currentLogsItem.equals(logsItem.publicTraffic)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.publicTraffic);
                    carbonCalculateMethodInit(Constants.LOGSPUBLICTRAFFIC, Constants.LOGSPUBLICTRAFFIC1, Constants.LOGSPUBLICTRAFFIC2, Constants.LOGSPUBLICTRAFFIC3);
                }
            });

            logsPlane.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsPlane);
                if (currentLogsItem.equals(logsItem.plane)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.plane);
                    carbonCalculateMethodInit(Constants.LOGSPLANE, Constants.LOGSPLANE1, Constants.LOGSPLANE2 , Constants.LOGSPLANE3);
                }
            });

            logsBicycle.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsBicycle);
                if (currentLogsItem.equals(logsItem.bicycle)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.bicycle);
                    carbonCalculateMethodInit(Constants.LOGSBICYCLE, Constants.LOGSBICYCLE1, Constants.LOGSBICYCLE2 , Constants.LOGSBICYCLE3);
                }
            });

            logsMetro.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsMetro);
                if (currentLogsItem.equals(logsItem.metro)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.metro);
                    carbonCalculateMethodInit(Constants.LOGSMETRO, Constants.LOGSMETRO1, Constants.LOGSMETRO2 , Constants.LOGSMETRO3);
                }
            });

            logsFastTrain.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsFastTrain);
                if (currentLogsItem.equals(logsItem.fastTrain)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.fastTrain);
                    carbonCalculateMethodInit(Constants.LOGSFASTTRAIN, Constants.LOGSFASTTRAIN1, Constants.LOGSFASTTRAIN2 , Constants.LOGSFASTTRAIN3);
                }
            });

            logsTrain.setOnClickListener(view -> {
                viewClickScaleAnimationSetter(logsTrain);
                if (currentLogsItem.equals(logsItem.train)) {
                    logsItemHighLightInit();
                    carbonCalculateMethodInit();
                }
                else {
                    logsItemHighLightInit(logsItem.train);
                    carbonCalculateMethodInit(Constants.LOGSTRAIN, Constants.LOGSTRAIN1, Constants.LOGSTRAIN2 , Constants.LOGSTRAIN3);
                }
            });
        }
        catch (Exception e) {
            //quickToast("内容初始化遇到问题，请勿快速切换哟^-^");
            Log.e(Constants.TAG, "mainActivityImagesClickSetterForLogs: 内容初始化遇到问题，请勿快速切换哟^-^" + e);
        }
    }

    public void savaToDatabase() {
        int id = 0;
        String programme = logsInputEditorProgrammeEdit.getText().toString();
        String programme_sign = logsInputEditorProgrammeSign.getText().toString();
        String number = logsInputEditorNumberEdit.getText().toString();
        String number_sign = logsInputEditorNumberSign.getText().toString();
        String carbon = logsInputEditorCarbonEdit.getText().toString();
        String carbon_sign = logsInputEditorCarbonSign.getText().toString();
        String item = currentLogsItem.toString();
        String item_chinese = logsItemString(item);
        databaseOperater.insert(id, programme, programme_sign, number, number_sign, carbon, carbon_sign, item, item_chinese);
    }

    private void carbonCalculateMethodInit() {
        carbonMagnification = -1;
        logsInputEditorProgrammeSign.setText("");
        logsInputEditorNumberInfo.setText("数目");
        logsInputEditorNumberSign.setText("");
    }

    private void carbonCalculateMethodInit(String progranmmeSign, String numberInfo, String numberSign, double magnification) {
        carbonMagnification = magnification;
        logsInputEditorProgrammeSign.setText(progranmmeSign);
        logsInputEditorNumberInfo.setText(numberInfo);
        logsInputEditorNumberSign.setText(numberSign);
    }

    private void logsItemHighLightInit(logsItem item) {
        logsItemHighLightInit();
        if (item.equals(logsItem.drive)) {
            logsDrive.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.publicTraffic)) {
            logsPublicTraffic.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.plane)) {
            logsPlane.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.bicycle)) {
            logsBicycle.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.metro)) {
            logsMetro.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.fastTrain)) {
            logsFastTrain.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        if (item.equals(logsItem.train)) {
            logsTrain.setBackgroundResource(R.drawable.logs_button_highlight);
        }
        currentLogsItem = item;
        logsItemHighLightAfterInit();
    }

    private void objectRecoveryForLogs() {
        if (currentLogsItem.equals(logsItem.drive)) {
            logsDrive.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSDRIVE, Constants.LOGSDRIVE1, Constants.LOGSDRIVE2, Constants.LOGSDRIVE3);
        }
        if (currentLogsItem.equals(logsItem.publicTraffic)) {
            logsPublicTraffic.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSPUBLICTRAFFIC, Constants.LOGSPUBLICTRAFFIC1, Constants.LOGSPUBLICTRAFFIC2, Constants.LOGSPUBLICTRAFFIC3);
        }
        if (currentLogsItem.equals(logsItem.plane)) {
            logsPlane.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSPLANE, Constants.LOGSPLANE1, Constants.LOGSPLANE2 , Constants.LOGSPLANE3);
        }
        if (currentLogsItem.equals(logsItem.bicycle)) {
            logsBicycle.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSBICYCLE, Constants.LOGSBICYCLE1, Constants.LOGSBICYCLE2 , Constants.LOGSBICYCLE3);
        }
        if (currentLogsItem.equals(logsItem.metro)) {
            logsMetro.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSMETRO, Constants.LOGSMETRO1, Constants.LOGSMETRO2 , Constants.LOGSMETRO3);
        }
        if (currentLogsItem.equals(logsItem.fastTrain)) {
            logsFastTrain.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSFASTTRAIN, Constants.LOGSFASTTRAIN1, Constants.LOGSFASTTRAIN2 , Constants.LOGSFASTTRAIN3);
        }
        if (currentLogsItem.equals(logsItem.train)) {
            logsTrain.setBackgroundResource(R.drawable.logs_button_highlight);
            carbonCalculateMethodInit(Constants.LOGSTRAIN, Constants.LOGSTRAIN1, Constants.LOGSTRAIN2 , Constants.LOGSTRAIN3);
        }
        logsItemHighLightAfterInit();
    }

    private void logsItemHighLightInit() {
        logsDrive.setBackgroundResource(R.drawable.button_blur);
        logsPublicTraffic.setBackgroundResource(R.drawable.button_blur);
        logsPlane.setBackgroundResource(R.drawable.button_blur);
        logsBicycle.setBackgroundResource(R.drawable.button_blur);
        logsMetro.setBackgroundResource(R.drawable.button_blur);
        logsFastTrain.setBackgroundResource(R.drawable.button_blur);
        logsTrain.setBackgroundResource(R.drawable.button_blur);
        currentLogsItem = logsItem.none;
        logsItemHighLightAfterInit();
    }

    private void logsItemHighLightAfterInit() {
        try {
            logsDrive.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsPublicTraffic.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsPlane.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsBicycle.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsMetro.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsFastTrain.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
            logsTrain.setPadding(dp2px(this, 16),dp2px(this, 16),dp2px(this, 16),dp2px(this, 16));
        }
        catch (Exception e) {
            //quickToast("内容初始化遇到问题，请勿快速切换哟^-^");
            Log.e(Constants.TAG, "logsItemHighLightAfterInit: 内容初始化遇到问题，请勿快速切换哟^-^" + e);
        }
    }

    public void logsDisplayInit() {
        try {
            ArrayList<HashMap<Object, Object>> allDataArray = new ArrayList<>(databaseOperater.getAllData());
            ArrayList<beanItem> allDatas = new ArrayList<>();
            if (allDataArray.size() != 0) {
                for (HashMap<Object, Object> temp : allDataArray) {
                    beanItem tempBean = new beanItem();
                    tempBean.programme = Objects.requireNonNull(temp.get("programme")) + " " +
                            logsSignFormat(Objects.requireNonNull(temp.get("programme_sign")).toString());
                    tempBean.number = Objects.requireNonNull(temp.get("number")) + " " +
                            logsSignFormat(Objects.requireNonNull(temp.get("number_sign")).toString());
                    tempBean.carbon = Objects.requireNonNull(temp.get("carbon")) + " " +
                            logsSignFormat(Objects.requireNonNull(temp.get("carbon_sign")).toString());
                    tempBean.item = Objects.requireNonNull(temp.get("item_chinese")).toString();
                    tempBean.time = Objects.requireNonNull(temp.get("time")).toString();
                    allDatas.add(tempBean);
                }
            }
            else {
                beanItem tempBean = new beanItem();
                tempBean.programme = "-";
                tempBean.number = "-";
                tempBean.carbon = "-";
                tempBean.item = "-";
                tempBean.time = "-";
                allDatas.add(tempBean);
            }
            logsRecyclerViewAdapter logsRecyclerViewAdapter = new logsRecyclerViewAdapter(allDatas);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            //linearLayoutManager.setReverseLayout(true);
            linearLayoutManager.setStackFromEnd(true);
            logsLogsDisplayView.setLayoutManager(linearLayoutManager);
            logsLogsDisplayView.setAdapter(logsRecyclerViewAdapter);
        }
        catch(Exception e) {
            //quickToast("");
            Log.e(Constants.TAG, "logsDisplayInit: MainActivity logsDisplayInit 出错" + e);
        }

    }

    private void logsEditClear() {
        logsInputEditorProgrammeEdit.setText("");
        logsInputEditorNumberEdit.setText("");
        logsInputEditorCarbonEdit.setText("");
    }

    private void mineDisplayInit() {
        ArrayList<HashMap<Object, Object>> allDataArray = new ArrayList<>(databaseOperater.getAllData());
        int allSize = allDataArray.size();
        int clearTourValue = 0;
        double distanceAllValue = 0;
        double carbonAllValue = 0;

        for (HashMap<Object, Object> dataArray : allDataArray) {
            double singleCarbonValue = Double.parseDouble(Objects.requireNonNull(dataArray.get("carbon")).toString());

            if (singleCarbonValue == 0) {
                clearTourValue++;
            }

            if (!Objects.requireNonNull(dataArray.get("item")).toString().equals("none")) {
                if (Objects.requireNonNull(dataArray.get("number_sign")).toString().equals("km")) {
                    distanceAllValue += Double.parseDouble(Objects.requireNonNull(dataArray.get("number")).toString());
                }

                if (Objects.requireNonNull(dataArray.get("number_sign")).toString().equals("10km")) {
                    distanceAllValue += 10 * Double.parseDouble(Objects.requireNonNull(dataArray.get("number")).toString());
                }

                if (Objects.requireNonNull(dataArray.get("number_sign")).toString().equals("100km")) {
                    distanceAllValue += 100 * Double.parseDouble(Objects.requireNonNull(dataArray.get("number")).toString());
                }
            }

            carbonAllValue += Double.parseDouble(Objects.requireNonNull(dataArray.get("carbon")).toString());
        }

        double cleanTourValueRate = 100.0 * clearTourValue / allSize;
        String cleanTourValueRateResult = new DecimalFormat("0.000").format(cleanTourValueRate) + "%";

        if (allSize == 0) {
            cleanTourValueRateResult = "数据库无记录^-^";
        }

        String distanceAllResult = new DecimalFormat("0.000").format(distanceAllValue);
        String carbonAllRateResult = new DecimalFormat("0.000").format(carbonAllValue);

        mineCleanTourValue.setText(String.format("%s", cleanTourValueRateResult));
        mineTourDistanceValue.setText(String.format("%skm", distanceAllResult));
        mineCarbonAllValue.setText(String.format("%skg", carbonAllRateResult));

    }

    public void toolBarBottomInit(toolBarBottomImage image) {
        if (image.equals(toolBarBottomImage.news)) {
            toolBarBottomImagesAlphaSetter(toolBarMainBottomNewsBack);
        }
        if (image.equals(toolBarBottomImage.logs)) {
            toolBarBottomImagesAlphaSetter(toolBarMainBottomLogsBack);
        }
        if (image.equals(toolBarBottomImage.mine)) {
            toolBarBottomImagesAlphaSetter(toolBarMainBottomMineBack);
        }
    }

    private void toolBarBottomImagesClickMethod(toolBarBottomImage image) {
        toolBarBottomInit(image);
        if (image.equals(toolBarBottomImage.news)) {
            newsClickMethod();
            viewClickAlphaAnimationSetter(toolBarMainBottomNewsBack);
            viewClickScaleAnimationSetter(toolBarMainBottomNews);
        }
        if (image.equals(toolBarBottomImage.logs)) {
            logsClickMethod();
            viewClickAlphaAnimationSetter(toolBarMainBottomLogsBack);
            viewClickScaleAnimationSetter(toolBarMainBottomLogs);
        }
        if (image.equals(toolBarBottomImage.mine)) {
            mineClickMethod();
            viewClickAlphaAnimationSetter(toolBarMainBottomMineBack);
            viewClickScaleAnimationSetter(toolBarMainBottomMine);
        }
    }

    private void newsClickMethod() {
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.fragment_in, R.anim.fragment_out)
                .replace(R.id.main_activity_fragment_view, mainActivityFragments.get(0)).commit();
        toolBarTopInit(getString(R.string.main_activity_news_topic), true);

        isShowRefreshComplete = false;
        Message msg = new Message();
        msg.what = 1;
        handlerDownloadNet.sendMessage(msg);
    }

    private void logsClickMethod() {
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.fragment_in, R.anim.fragment_out)
                .replace(R.id.main_activity_fragment_view, mainActivityFragments.get(1)).commit();
        toolBarTopInit(getString(R.string.main_activity_logs_topic), false);

        Message msg = new Message();
        msg.what = 1;
        handlerLogsInit.sendMessage(msg);
    }

    private void mineClickMethod() {
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.fragment_in, R.anim.fragment_out)
                .replace(R.id.main_activity_fragment_view, mainActivityFragments.get(2)).commit();
        toolBarTopInit(getString(R.string.main_activity_mine_topic), false);

        Message msg = new Message();
        msg.what = 1;
        handlerMineInit.sendMessage(msg);
    }

    private void toolBarBottomImagesAlphaSetter(TextView object) {
        toolBarMainBottomNewsBack.setVisibility(View.INVISIBLE);
        toolBarMainBottomLogsBack.setVisibility(View.INVISIBLE);
        toolBarMainBottomMineBack.setVisibility(View.INVISIBLE);
        object.setVisibility(View.VISIBLE);
    }

    private void objectInit() {
        toolBarMainBottomNews = findViewById(R.id.toolbar_main_bottom_news);
        toolBarMainBottomLogs = findViewById(R.id.toolbar_main_bottom_logs);
        toolBarMainBottomMine = findViewById(R.id.toolbar_main_bottom_mine);
        toolBarMainBottomNewsBack = findViewById(R.id.toolbar_main_bottom_news_back);
        toolBarMainBottomLogsBack = findViewById(R.id.toolbar_main_bottom_logs_back);
        toolBarMainBottomMineBack = findViewById(R.id.toolbar_main_bottom_mine_back);
    }

    private void objectInitForNews() {
        newsImageImage1 = findViewById(R.id.news_image_1_image);
        newsImageImage2 = findViewById(R.id.news_image_2_image);
        newsTextImageImage1 = findViewById(R.id.news_text_and_image_1_image);
        newsTextImageImage2 = findViewById(R.id.news_text_and_image_2_image);
        newsTextImageImage3 = findViewById(R.id.news_text_and_image_3_image);
        newsTextImageExtraImage1 = findViewById(R.id.news_text_and_image_1_extra_image);
        newsTextImageExtraImage2 = findViewById(R.id.news_text_and_image_2_extra_image);
        newsTextImageExtraImage3 = findViewById(R.id.news_text_and_image_3_extra_image);
        newsTextImageTopic1 = findViewById(R.id.news_text_and_image_1_topic);
        newsTextImageTopic2 = findViewById(R.id.news_text_and_image_2_topic);
        newsTextImageTopic3 = findViewById(R.id.news_text_and_image_3_topic);
        newsTextImageText1 = findViewById(R.id.news_text_and_image_1_text);
        newsTextImageText2 = findViewById(R.id.news_text_and_image_2_text);
        newsTextImageText3 = findViewById(R.id.news_text_and_image_3_text);
    }

    private void objectInitForLogs() {
        logsInputEditorProgrammeEdit = findViewById(R.id.logs_input_editor_programme_edit);
        logsInputEditorNumberEdit = findViewById(R.id.logs_input_editor_number_edit);
        logsInputEditorCarbonEdit = findViewById(R.id.logs_input_editor_carbon_edit);
        logsInputEditorProgrammeSign = findViewById(R.id.logs_input_editor_programme_sign);
        logsInputEditorNumberInfo = findViewById(R.id.logs_input_editor_number_info);
        logsInputEditorNumberSign = findViewById(R.id.logs_input_editor_number_sign);
        logsInputEditorCarbonSign = findViewById(R.id.logs_input_editor_carbon_sign);

        logsClear = findViewById(R.id.logs_clear);
        logsEnter = findViewById(R.id.logs_enter);
        logsDrive = findViewById(R.id.logs_drive);
        logsPublicTraffic = findViewById(R.id.logs_public_traffic);
        logsPlane = findViewById(R.id.logs_plane);
        logsBicycle = findViewById(R.id.logs_bicycle);
        logsMetro = findViewById(R.id.logs_metro);
        logsFastTrain = findViewById(R.id.logs_fast_train);
        logsTrain = findViewById(R.id.logs_train);

        logsLogsDisplayView = findViewById(R.id.logs_logs_display_view);
    }

    private void objectInitForMine() {
        minePraise1 = findViewById(R.id.mine_display_1_praise);
        minePraise2 = findViewById(R.id.mine_display_2_praise);
        minePraise3 = findViewById(R.id.mine_display_3_praise);
        mineCleanTourValue = findViewById(R.id.mine_clean_tour_value);
        mineTourDistanceValue = findViewById(R.id.mine_tour_distance_value);
        mineCarbonAllValue = findViewById(R.id.mine_carbon_all_value);
    }

    private final Handler handlerDownloadNet = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                newsTextAndImageRefresh();
            }
        }
    };

    private final Handler handlerLogsInit = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                objectInitForLogs();
                objectRecoveryForLogs();
                mainActivityImagesClickSetterForLogs();
                mainActivityMethodSetterForLogs();
                logsDisplayInit();
            }
        }
    };

    private final Handler handlerMineInit = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                objectInitForMine();
                mainActivityImagesClickSetterForMine();
                mineDisplayInit();
            }
        }
    };

    public void showPrivacyAlertDialog(final Context context) {

        AlertDialog.Builder builder = new AlertDialog
                .Builder(context);
        View contentView = View.inflate(context, R.layout.dialog_privacy, null);

        builder.setView(contentView);
        builder.setCancelable(false);
        AlertDialog dialogTime = builder.create();
        dialogTime.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialogTime.show();

        androidx.appcompat.widget.SwitchCompat dialogSwitch = contentView.findViewById(R.id.dialog_switch);
        ImageView dialogEnterButton = contentView.findViewById(R.id.dialog_enter_button);
        TextView dialogPrivacy = contentView.findViewById(R.id.dialog_privacy);

        dialogEnterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (dialogSwitch.isChecked()) {
                    dialogTime.hide();
                    appUseNumberPluser();
                } else {
                    quickToast("为了保护您的隐私，请仔细阅读并同意隐私协议^-^");
                }
            }
        });

        dialogPrivacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quickWeb(policyUrl);
            }
        });
    }
}

class FileUtil {
    public static void saveFile(String str, String fileName) {
        try {
            File file = new File(fileName);
            if (file.exists()) {
                if (!file.delete()) {
                    Log.e("error","文件删除错误");
                }
            }
            if (!file.createNewFile()) {
                Log.e("error","文件创建错误");
            }
            FileOutputStream outStream = new FileOutputStream(file);
            outStream.write(str.getBytes());
            outStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deletefile(String fileName) {
        try {
            File file = new File(fileName);
            if (!file.delete()) {
                Log.e("error","文件删除错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getFile(String fileName) {
        try {
            File file = new File(fileName);
            FileInputStream fis = new FileInputStream(file);
            byte[] b = new byte[1024];
            int len;
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            while ((len = fis.read(b)) != -1) {
                baos.write(b, 0, len);
            }
            baos.close();
            fis.close();
            return baos.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}