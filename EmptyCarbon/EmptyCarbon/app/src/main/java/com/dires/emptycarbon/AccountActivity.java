package com.dires.emptycarbon;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class AccountActivity extends BaseActivity {

    private TextView AccountPrivacy;
    private TextView AccountProtocol;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        viewInit();
    }

    private void viewInit() {
        AccountPrivacy = findViewById(R.id.account_privacy);
        AccountProtocol = findViewById(R.id.account_protocol);

        AccountPrivacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewClickScaleAnimationSetter(AccountPrivacy);
                quickWeb(policyUrl);
            }
        });

        AccountProtocol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewClickScaleAnimationSetter(AccountProtocol);
                quickWeb(protocolUrl);
            }
        });
    }
}