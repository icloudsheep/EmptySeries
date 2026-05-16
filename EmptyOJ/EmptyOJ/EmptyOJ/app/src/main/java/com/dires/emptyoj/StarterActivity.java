package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import org.jsoup.Connection;

public class StarterActivity extends BaseActivity {

    TextView starterActivitylink;
    Switch starterActivitySwitch;
    ImageView starterActivityNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_starter);

        starterActivitylink = findViewById(R.id.starterActivityPolicy);
        starterActivitySwitch = findViewById(R.id.starterActivitySwitch);
        starterActivityNext = findViewById(R.id.starterActivityNext);

        starterActivitylink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToPolicy();
            }
        });

        starterActivityNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (starterActivitySwitch.isChecked()) {
                    goToMain();
                }
                else {
                    Toast.makeText(StarterActivity.this, "请仔细阅读并同意上述文件", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void goToMain() {
        Intent ToMain = new Intent(this, MainActivity.class);
        startActivity(ToMain);
        finish();
    }

    public void goToPolicy() {
        Intent ToPolicy = new Intent(this, PolicyActivity.class);
        startActivity(ToPolicy);
    }
}