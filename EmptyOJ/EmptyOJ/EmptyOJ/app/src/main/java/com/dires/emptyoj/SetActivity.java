package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

public class SetActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set);

        initBar(true, getString(R.string.setActivityBarTitle), false);
        initSetButtonLayout(R.id.setButtonSchoolFlagImage_1,R.id.setButtonSureImage_1, R.id.setButtonText_1,
                R.mipmap.back_aust, "安徽理工大学_AUSTOJ");
    }
}