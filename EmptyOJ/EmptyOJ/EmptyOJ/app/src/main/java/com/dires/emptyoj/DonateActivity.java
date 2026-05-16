package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class DonateActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donate);

        initBar(true, getString(R.string.donateActivityBarTitle), false);
        FileUtil.saveFile("1", useNumberFilePath);
    }
}