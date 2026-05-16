package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

public class DataActivity extends BaseActivity {

    TextView logFileText, useNumberText, mainSwitchConfigText, filerRuleText, filerSwitchText, filerSwitchForTaskslogFileText, setFile_AUSTOJ_Text;
    ImageView reFreshImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data);

        initBar(true, getString(R.string.dataActivityBarTitle), false, false);

        logFileText = findViewById(R.id.dataActivityLogFileText);
        useNumberText = findViewById(R.id.dataActivityUseNumberText);
        mainSwitchConfigText = findViewById(R.id.dataActivityMainSwitchConfigText);
        filerRuleText = findViewById(R.id.dataActivityFilerRuleText);
        filerSwitchText = findViewById(R.id.dataActivityFilerSwitchText);
        filerSwitchForTaskslogFileText = findViewById(R.id.dataActivityFilerSwitchForTasksText);
        setFile_AUSTOJ_Text = findViewById(R.id.dataActivitySetFile_AUSTOJ_Text);
        reFreshImage = findViewById(R.id.dataActivityReFreshImage);

        reFreshImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RefreshText();
                Toast.makeText(DataActivity.this, "已刷新(^-^)", Toast.LENGTH_SHORT).show();
            }
        });

        RefreshText();
    }

    public void RefreshText() {
        logFileText.setText(FileUtil.getFile(logFilePath));
        useNumberText.setText(FileUtil.getFile(useNumberFilePath));
        mainSwitchConfigText.setText(FileUtil.getFile(switchConfigFilePath));
        filerRuleText.setText(FileUtil.getFile(filterRuleFilePath));
        filerSwitchText.setText(FileUtil.getFile(filterSwitchFilePath));
        filerSwitchForTaskslogFileText.setText(FileUtil.getFile(filterSwitchForTasksFilePath));
        setFile_AUSTOJ_Text.setText(FileUtil.getFile(setFile_AUSTOJ_Path));
    }
}