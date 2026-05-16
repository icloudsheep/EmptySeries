package com.dires.emptycarbon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class StarterActivity extends BaseActivity {

    private TextView starterActivityPolicy;
    private TextView starterActivityProtocol;
    private androidx.appcompat.widget.SwitchCompat starterActivitySwitch;
    private ImageView starterActivityNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_starter);

        objectInit();

        viewClickMethodSetter();
    }

    private void viewClickMethodSetter() {
        starterActivityNext.setOnClickListener(view -> {
            viewClickScaleAnimationSetter(starterActivityNext);
            if (starterActivitySwitch.isChecked()) {
                goToMain();
            }
            else {
                quickToast("请仔细阅读并同意上述文件^-^");
            }
        });

        starterActivityPolicy.setOnClickListener(view -> {
            viewClickScaleLessAnimationSetter(starterActivityPolicy);
            quickWeb(policyUrl);
        });

        starterActivityProtocol.setOnClickListener(view -> {
            viewClickScaleLessAnimationSetter(starterActivityProtocol);
            quickWeb(protocolUrl);
        });
    }

    private void objectInit() {
        starterActivityNext = findViewById(R.id.starter_activity_next);
        starterActivityPolicy = findViewById(R.id.starter_activity_policy);
        starterActivityProtocol = findViewById(R.id.starter_activity_protocol);
        starterActivitySwitch = findViewById(R.id.starter_activity_switch);
    }

    private void goToMain() {
        Intent goToMain = new Intent(this, MainActivity.class);
        startActivity(goToMain);
        finish();
    }
}