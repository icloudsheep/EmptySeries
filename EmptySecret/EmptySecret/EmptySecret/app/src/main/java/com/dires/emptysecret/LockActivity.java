package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Objects;

public class LockActivity extends BaseActivity {

    private EditText lockActivityInputEdit;
    private TextView lockActivityOutputText;
    private ImageView lockActivityStartImage;
    private ImageView lockActivityCopyImage;
    private EditText lockActivitySeedInputEdit;
    private long randomSeed;
    private String originInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lock);

        toolTopicBarInit(true, true, getString(R.string.lockActivityTopicText));

        objectInit();

        lockActivityClickSetter();

        lockActivityOutputText.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    private void lockActivityClickSetter() {
        lockActivityStartImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lockActivityStartImageClickMethod();
            }
        });
        lockActivityCopyImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lockActivityCopyImageClickMethod();
            }
        });
    }

    private void lockActivityCopyImageClickMethod() {
        resourceInit();
        imageButtonClickAnimationSetter(lockActivityCopyImage);
        ClipboardManager lockActivityClipboard = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData copyText = ClipData.newPlainText("^-^Secret^-^", lockActivityOutputText.getText());
        lockActivityClipboard.setPrimaryClip(copyText);
        quickToast("已将内容粘贴至剪贴板");
    }

    private void lockActivityStartImageClickMethod() {
        imageButtonClickAnimationSetter(lockActivityStartImage);
        randomLockStartMethod();
    }

    private void randomLockStartMethod() {
        try {
            resourceInit();
            DiresEmptySecretLock diresEmptySecretLock = new DiresEmptySecretLock(originInput, randomSeed);
            lockActivityOutputText.setText
                    ("密钥：" + randomSeed + "\n密文：" + diresEmptySecretLock.randomReplaceMethod());
        }
        catch (DiresEmptySecretException e) {
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.RANDOM_REPLACE_ERROR.toString())) {
                lockActivityOutputText.setText("加密时出现问题\n请确定原文中是否存在非Unicode字符");
                quickToast(lockActivityOutputText.getText().toString());
            }
        }
    }

    private void resourceInit() {
        if (!Objects.equals(lockActivitySeedInputEdit.getText().toString(), "")) {
            randomSeed = Long.parseLong(lockActivitySeedInputEdit.getText().toString());
        }
        else { randomSeed = 0L; }
        originInput = lockActivityInputEdit.getText().toString();
    }

    private void objectInit() {
        lockActivityInputEdit = findViewById(R.id.lockActivityInputEdit);
        lockActivityOutputText = findViewById(R.id.lockActivityOutputText);
        lockActivityStartImage = findViewById(R.id.lockActivityStartImage);
        lockActivityCopyImage = findViewById(R.id.lockActivityCopyImage);
        lockActivitySeedInputEdit = findViewById(R.id.lockActivitySeedInputEdit);
    }


}