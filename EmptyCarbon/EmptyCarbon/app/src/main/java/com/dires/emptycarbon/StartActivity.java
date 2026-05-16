package com.dires.emptycarbon;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class StartActivity extends BaseActivity {

    private ImageView startActivityImage;
    private ImageView startActivityImageBack;
    private TextView startActivityAppName;
    private TextView startActivityAppEnglishName;

    private boolean isCompleteAllWork = false;
    private boolean isCompleteBasicDelay = false;
    private boolean isNetWorkTaskRun = false;
    private boolean isNetWorkDownloadTaskRun = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        newsRefreshFileText = new ArrayList<>();
        newsRefreshFileDownloadText = new ArrayList<>();

        objectInit();

        appUseNumberInit();

        Random random = new Random();
        int goToMainBasicDelay = random.nextInt(500) + 1000;

        new Thread(networkTask).start();
        new Thread(networkDownloadTask).start();

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run(){
                isCompleteBasicDelay = true;
            }
        }, goToMainBasicDelay);

        Timer cycleTimer = new Timer();
        cycleTimer.schedule(cycleTask, 0, 100);

        viewEmphasizeRolateAnimationSetter(startActivityImageBack);
        viewEmphasizeScaleLongAnimationSetter(startActivityImage);
        viewEmphasizeAppearAnimationSetter(startActivityAppName);
        viewEmphasizeAppearAnimationSetter(startActivityAppEnglishName);

        isNetWorkTaskRun = true;
    }

    private void appUseNumberInit() {
        appUseNumber = Integer.parseInt(Objects.requireNonNull(FileUtil.getFile(appUseNumberPath)));
    }

    TimerTask cycleTask = new TimerTask() {
        @Override
        public void run() {
            if (isCompleteAllWork && isCompleteBasicDelay) {
                goToOtherActivity();
                cycleTask.cancel();
            }
        }
    };

    private void goToOtherActivity() {
        if (appUseNumber == 0) {
            goToStarter();
        }
        else {
            goToMain();
        }
    }

    private void goToStarter() {
        Intent goToStarter = new Intent();
        goToStarter.setClass(this, StarterActivity.class);
        startActivity(goToStarter);
        this.finish();
    }

    private void goToMain() {
        Intent goToMain = new Intent();
        goToMain.setClass(this, MainActivity.class);
        startActivity(goToMain);
        this.finish();
    }

    private void downloadInit() {
        try {
            if (Objects.equals(FileUtil.getFile(newsRefreshFilePath), FileUtil.getFile(newsNewRefreshFilePath))) {
                File moveTemp = new File(newsNewRefreshFilePath);
                File moveEndTemp = new File(newsRefreshFilePath);
                if (!moveTemp.renameTo(moveEndTemp)) {
                    Log.e(Constants.TAG, "downloadInit: 文件重命名失败");
                }
                File temp = new File(pathFilesDir + "/5.dsp");
                if (temp.exists()) {
                    newsRefreshFileText.clear();
                    String unSecretText;
                    unSecretText = new DiresEmptySecretUnLock(FileUtil.getFile(newsRefreshFilePath), randomSeed).randomUnReplaceMethod();
                    newsRefreshFileText.addAll(Arrays.asList(unSecretText.split("\n")));
                    isCompleteAllWork = true;
                }
                else {
                    newsRefreshFileText.clear();
                    String unSecretText;
                    unSecretText = new DiresEmptySecretUnLock(FileUtil.getFile(newsRefreshFilePath), randomSeed).randomUnReplaceMethod();
                    newsRefreshFileText.addAll(Arrays.asList(unSecretText.split("\n")));
                    newsRefreshFileDownloadText.clear();
                    newsRefreshFileDownloadText.add(newsRefreshFileText.get(0));
                    newsRefreshFileDownloadText.add(newsRefreshFileText.get(1));
                    newsRefreshFileDownloadText.add(newsRefreshFileText.get(2));
                    newsRefreshFileDownloadText.add(newsRefreshFileText.get(6));
                    newsRefreshFileDownloadText.add(newsRefreshFileText.get(10));

                    isNetWorkDownloadTaskRun = true;
                }
            }
            else {
                File moveTemp = new File(newsNewRefreshFilePath);
                File moveEndTemp = new File(newsRefreshFilePath);
                if (!moveTemp.renameTo(moveEndTemp)) {
                    Log.e(Constants.TAG, "downloadInit: 文件重命名失败");
                }
                newsRefreshFileText.clear();
                String unSecretText;
                unSecretText = new DiresEmptySecretUnLock(FileUtil.getFile(newsRefreshFilePath), randomSeed).randomUnReplaceMethod();
                newsRefreshFileText.addAll(Arrays.asList(unSecretText.split("\n")));
                newsRefreshFileDownloadText.clear();
                newsRefreshFileDownloadText.add(newsRefreshFileText.get(0));
                newsRefreshFileDownloadText.add(newsRefreshFileText.get(1));
                newsRefreshFileDownloadText.add(newsRefreshFileText.get(2));
                newsRefreshFileDownloadText.add(newsRefreshFileText.get(6));
                newsRefreshFileDownloadText.add(newsRefreshFileText.get(10));

                isNetWorkDownloadTaskRun = true;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            quickToast("内容刷新遇到问题，请检查网络后重启软件^-^");
            Log.e(Constants.TAG, "run: 内容刷新遇到问题，请稍等后重试^-^" + e);
            isCompleteAllWork = true;
        }

    }

    private void objectInit() {
        startActivityImage = findViewById(R.id.start_activity_image);
        startActivityImageBack = findViewById(R.id.start_activity_image_back);
        startActivityAppName = findViewById(R.id.start_activity_app_name);
        startActivityAppEnglishName = findViewById(R.id.start_activity_app_english_name);
    }

    public void downLoadFromUrl(String urlStr, String fileName, String savePath) {
        try {
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            // 设置超时间为3秒
            conn.setConnectTimeout(3 * 1000);
            // 防止屏蔽程序抓取而返回403错误
            conn.setRequestProperty("User-Agent", "Mozilla/4.0 (compatible; MSIE 5.0; Windows NT; DigExt)");

            // 得到输入流
            InputStream inputStream = conn.getInputStream();
            // 获取自己数组
            byte[] getData = readInputStream(inputStream);

            // 文件保存位置
            File saveDir = new File(savePath);
            if (!saveDir.exists()) {
                if (saveDir.mkdir()) {
                    Log.e(Constants.TAG, "downLoadFromUrl: 文件创建失败");
                }
            }
            File file = new File(saveDir + File.separator + fileName);
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(getData);
            fos.close();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            quickToast("在线内容下载遇到问题，请检查网络后重启软件^-^");
            Log.e(Constants.TAG, "downLoadFromUrl: 在线内容下载遇到问题，请稍等后重试^-^" + e);
        }

    }

    public byte[] readInputStream(InputStream inputStream) {
        try {
            byte[] buffer = new byte[1024];
            int len;
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            while ((len = inputStream.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            bos.close();
            return bos.toByteArray();
        }
        catch (Exception e) {
            quickToast("内容解析遇到问题，请检查网络后重启软件^-^");
            Log.e(Constants.TAG, "readInputStream: 内容解析遇到问题，请稍等后重试^-^" + e);
            return null;
        }
    }

    Runnable networkDownloadTask = () -> {
        try {
            while (true)
            {
                if (!isNetWorkDownloadTaskRun) {
                    Thread.sleep(50);
                }
                else {
                    isNetWorkDownloadTaskRun = false;
                    int indexFlag = 1;
                    for (String fileToDownload : newsRefreshFileDownloadText) {
                        downLoadFromUrl(fileToDownload, indexFlag + ".dsp", pathFilesDir);
                        ++indexFlag;
                    }

                    isCompleteAllWork = true;
                }
            }
        } catch (Exception e) {
            isCompleteAllWork = true;
            e.printStackTrace();
            quickToast("内容刷新遇到问题，请检查网络后重启软件^-^");
            Log.e(Constants.TAG, "run: 内容刷新遇到问题，请稍等后重试^-^" + e);
        }
    };

    Runnable networkTask = new Runnable() {
        @Override
        public void run() {
            try {
                while (true)
                {
                    if (!isNetWorkTaskRun) {
                        Thread.sleep(50);
                    }
                    else {
                        isNetWorkTaskRun = false;
                        downLoadFromUrl(newsRefreshUrl, newsNewRefreshFileName, pathFilesDir);

                        Message msg = new Message();
                        msg.what = 1;
                        handlerNet.sendMessage(msg);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
                quickToast("内容刷新遇到问题，请检查网络后重启软件^-^");
                Log.e(Constants.TAG, "run: 内容刷新遇到问题，请稍等后重试^-^" + e);
            }
        }
    };

    private final Handler handlerNet = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                downloadInit();
            }
        }
    };
}