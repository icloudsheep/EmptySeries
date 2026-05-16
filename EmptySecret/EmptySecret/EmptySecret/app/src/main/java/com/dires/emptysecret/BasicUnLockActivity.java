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

public class BasicUnLockActivity extends BaseActivity {

    private EditText basicUnLockActivityInputEdit;
    private TextView basicUnLockActivityOutputText;
    private ImageView basicUnLockActivityStartImage;
    private ImageView basicUnLockActivityCopyImage;
    private String originInput;
    private String oldEditInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_un_lock);

        toolTopicBarInit(true, true, getString(R.string.basicUnLockActivityTopicText));

        objectInit();

        basicUnLockActivityClickSetter();

        basicUnLockActivityTextChangeSetter();

        basicUnLockActivityOutputText.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    private void basicUnLockActivityTextChangeSetter() {
        basicUnLockActivityInputEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (!Objects.equals(editable.toString(), oldEditInput)) {
                    int selectionPositionStart = basicUnLockActivityInputEdit.getSelectionStart();
                    int selectionPositionEnd = basicUnLockActivityInputEdit.getSelectionEnd();
                    String textTemp = editable.toString().replaceAll(" ", "");
                    String[] textTempDevide = textTemp.split("\n");
                    if (textTempDevide.length == 1) {
                        textTempDevide[0] = textTempDevide[0].replaceAll("密文：(.+)", "$1");
                        textTemp = textTempDevide[0];
                    }
                    else {
                        textTempDevide[0] = textTempDevide[0].replaceAll("密钥：(.+)", "$1");
                        textTempDevide[1] = textTempDevide[1].replaceAll("密文：(.+)", "$1");
                        //basicUnLockActivityInputEdit.setText(textTempDevide[0]);
                        textTemp = textTempDevide[1];
                        //quickToast("已自动填充^-^\n用的愉快哈^-^");
                    }
                    oldEditInput = textTemp;
                    basicUnLockActivityInputEdit.setText(textTemp);
                    basicUnLockActivityInputEdit.setSelection(Math.min(selectionPositionStart, textTemp.length()));
                }
            }
        });
    }

    private void basicUnLockActivityClickSetter() {
        basicUnLockActivityStartImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                basicUnLockActivityStartImageClickMethod();
            }
        });
        basicUnLockActivityCopyImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                basicUnLockActivityCopyImageClickMethod();
            }
        });
    }

    private void basicUnLockActivityCopyImageClickMethod() {
        resourceInit();
        imageButtonClickAnimationSetter(basicUnLockActivityCopyImage);
        ClipboardManager basicUnLockActivityClipboard = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData copyText = ClipData.newPlainText("^-^Secret^-^", basicUnLockActivityOutputText.getText());
        basicUnLockActivityClipboard.setPrimaryClip(copyText);
        quickToast("已将内容粘贴至剪贴板");
    }

    private void basicUnLockActivityStartImageClickMethod() {
        imageButtonClickAnimationSetter(basicUnLockActivityStartImage);
        randombasicUnLockStartMethod();
    }

    private void randombasicUnLockStartMethod() {
        try {
            resourceInit();
            DiresEmptySecretUnLock diresEmptySecretbasicUnLock = new DiresEmptySecretUnLock(originInput);
            basicUnLockActivityOutputText.setText
                    ("原文：" + diresEmptySecretbasicUnLock.basicUnReplaceMethod());
        }
        catch (DiresEmptySecretException e) {
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.NOT_BASIC_UN_REPLACE.toString())) {
                basicUnLockActivityOutputText.setText("存在问题，结果为Null\n或该密文使用自由字典进行加密");
                quickToast(basicUnLockActivityOutputText.getText().toString());
            }
            if (Objects.equals(e.getMessage(), DiresEmptySecretException.Exceptions.BASIC_UN_REPLACE_ERROR.toString())) {
                basicUnLockActivityOutputText.setText("密文存在问题，无法正常解密\n请确保密文中只有数字及//字符");
                quickToast(basicUnLockActivityOutputText.getText().toString());
            }
        }

    }

    private void resourceInit() {
        originInput = basicUnLockActivityInputEdit.getText().toString();
    }

    private void objectInit() {
        basicUnLockActivityInputEdit = findViewById(R.id.basicUnLockActivityInputEdit);
        basicUnLockActivityOutputText = findViewById(R.id.basicUnLockActivityOutputText);
        basicUnLockActivityStartImage = findViewById(R.id.basicUnLockActivityStartImage);
        basicUnLockActivityCopyImage = findViewById(R.id.basicUnLockActivityCopyImage);
    }
}