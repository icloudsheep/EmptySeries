package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

public class LogActivity extends BaseActivity {

    TextView logActivityLogText;
    ImageView logActivityRefreshImage;
    Timer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log);

        initBar(true, getString(R.string.logActivityBarTitle), false);

        logActivityRefreshImage = findViewById(R.id.logActivityReFreshImage);
        logActivityRefreshImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reFresh();
                Toast.makeText(LogActivity.this, "已刷新(^-^)", Toast.LENGTH_SHORT).show();
            }
        });
        logActivityLogText = findViewById(R.id.logActivityLogText);
        logActivityLogText.setMovementMethod(ScrollingMovementMethod.getInstance());

        reFresh();
    }

    public void reFresh() {
        logActivityLogText.setText(FileUtil.getFile(logFilePath));
    }
}