package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Objects;

public class BasicLockActivity extends BaseActivity {

    private EditText basicLockActivityInputEdit;
    private TextView basicLockActivityOutputText;
    private ImageView basicLockActivityStartImage;
    private ImageView basicLockActivityCopyImage;
    private String originInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_lock);

        toolTopicBarInit(true, true, getString(R.string.basicLockActivityTopicText));

        objectInit();

        basicLockActivityClickSetter();

        basicLockActivityOutputText.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    private void basicLockActivityClickSetter() {
        basicLockActivityStartImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                basicLockActivityStartImageClickMethod();
            }
        });
        basicLockActivityCopyImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                basicLockActivityCopyImageClickMethod();
            }
        });
    }

    private void basicLockActivityCopyImageClickMethod() {
        resourceInit();
        imageButtonClickAnimationSetter(basicLockActivityCopyImage);
        ClipboardManager basicLockActivityClipboard = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData copyText = ClipData.newPlainText("^-^Secret^-^", basicLockActivityOutputText.getText());
        basicLockActivityClipboard.setPrimaryClip(copyText);
        quickToast("已将内容粘贴至剪贴板");
    }

    private void basicLockActivityStartImageClickMethod() {
        imageButtonClickAnimationSetter(basicLockActivityStartImage);
        randombasicLockStartMethod();
    }

    private void randombasicLockStartMethod() {
        try {
            resourceInit();
            DiresEmptySecretLock diresEmptySecretbasicLock = new DiresEmptySecretLock(originInput);
            basicLockActivityOutputText.setText
                    ("密文：" + diresEmptySecretbasicLock.basicReplaceMethod());
        }
        catch (DiresEmptySecretException e) {
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.BASIC_REPLACE_ERROR.toString())) {
                basicLockActivityOutputText.setText("加密时出现问题\n请确定原文中是否存在非Unicode字符");
                quickToast(basicLockActivityOutputText.getText().toString());
            }
        }
    }

    private void resourceInit() {
        originInput = basicLockActivityInputEdit.getText().toString();
    }

    private void objectInit() {
        basicLockActivityInputEdit = findViewById(R.id.basicLockActivityInputEdit);
        basicLockActivityOutputText = findViewById(R.id.basicLockActivityOutputText);
        basicLockActivityStartImage = findViewById(R.id.basicLockActivityStartImage);
        basicLockActivityCopyImage = findViewById(R.id.basicLockActivityCopyImage);
    }
}