package com.dires.emptysecret;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Objects;

public class UnLockActivity extends BaseActivity {

    private EditText UnLockActivityInputEdit;
    private TextView UnLockActivityOutputText;
    private ImageView UnLockActivityStartImage;
    private ImageView UnLockActivityCopyImage;
    private EditText UnLockActivitySeedInputEdit;
    private long randomSeed;
    private String originInput;
    private String oldEditInput;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_lock);

        toolTopicBarInit(true, true, getString(R.string.UnLockActivityTopicText));

        objectInit();

        UnLockActivityClickSetter();

        UnLockActivityTextChangeSetter();

        UnLockActivityOutputText.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    private void UnLockActivityTextChangeSetter() {
        UnLockActivityInputEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (!Objects.equals(editable.toString(), oldEditInput)) {
                    int selectionPositionStart = UnLockActivityInputEdit.getSelectionStart();
                    int selectionPositionEnd = UnLockActivityInputEdit.getSelectionEnd();
                    String textTemp = editable.toString().replaceAll(" ", "");
                    String[] textTempDevide = textTemp.split("\n");
                    if (textTempDevide.length == 1) {
                        textTempDevide[0] = textTempDevide[0].replaceAll("密文：(.+)", "$1");
                        textTemp = textTempDevide[0];
                    }
                    else {
                        textTempDevide[0] = textTempDevide[0].replaceAll("密钥：(.+)", "$1");
                        textTempDevide[1] = textTempDevide[1].replaceAll("密文：(.+)", "$1");
                        UnLockActivitySeedInputEdit.setText(textTempDevide[0]);
                        textTemp = textTempDevide[1];
                        quickToast("已自动填充^-^\n用的愉快哈^-^");
                    }
                    oldEditInput = textTemp;
                    UnLockActivityInputEdit.setText(textTemp);
                    UnLockActivityInputEdit.setSelection(Math.min(selectionPositionStart, textTemp.length()));
                }
            }
        });
    }

    private void UnLockActivityClickSetter() {
        UnLockActivityStartImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                UnLockActivityStartImageClickMethod();
            }
        });
        UnLockActivityCopyImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                UnLockActivityCopyImageClickMethod();
            }
        });
    }

    private void UnLockActivityCopyImageClickMethod() {
        resourceInit();
        imageButtonClickAnimationSetter(UnLockActivityCopyImage);
        ClipboardManager UnLockActivityClipboard = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData copyText = ClipData.newPlainText("^-^Secret^-^", UnLockActivityOutputText.getText());
        UnLockActivityClipboard.setPrimaryClip(copyText);
        quickToast("已将内容粘贴至剪贴板");
    }

    private void UnLockActivityStartImageClickMethod() {
        imageButtonClickAnimationSetter(UnLockActivityStartImage);
        randomUnLockStartMethod();
    }

    private void randomUnLockStartMethod() {
        resourceInit();
        try {
            DiresEmptySecretUnLock diresEmptySecretUnLock = new DiresEmptySecretUnLock(originInput, randomSeed);
            String outputTemp = diresEmptySecretUnLock.randomUnReplaceMethod();
            UnLockActivityOutputText.setText("密钥：" + randomSeed + "\n原文：" + outputTemp);
        }
        catch (DiresEmptySecretException e) {
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.NOT_THIS_RANDOM_SEED.toString())) {
                UnLockActivityOutputText.setText("密钥存在问题，结果为Null\n或该密文使用固定字典进行加密");
                quickToast(UnLockActivityOutputText.getText().toString());
            }
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.RANDOM_UN_REPLACE_ERROR.toString())) {
                UnLockActivityOutputText.setText("密文存在问题，无法正常解密\n请确保密文中只有数字及//字符");
                quickToast(UnLockActivityOutputText.getText().toString());
            }
        }
    }

    private void resourceInit() {
        if (!Objects.equals(UnLockActivitySeedInputEdit.getText().toString(), "")) {
            randomSeed = Long.parseLong(UnLockActivitySeedInputEdit.getText().toString());
        }
        else { randomSeed = 0L; }
        originInput = UnLockActivityInputEdit.getText().toString();
    }

    private void objectInit() {
        UnLockActivityInputEdit = findViewById(R.id.UnLockActivityInputEdit);
        UnLockActivityOutputText = findViewById(R.id.UnLockActivityOutputText);
        UnLockActivityStartImage = findViewById(R.id.UnLockActivityStartImage);
        UnLockActivityCopyImage = findViewById(R.id.UnLockActivityCopyImage);
        UnLockActivitySeedInputEdit = findViewById(R.id.UnLockActivitySeedInputEdit);
    }
}