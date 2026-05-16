package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.Switch;
import android.widget.TextView;

import java.util.Objects;

public class FilterActivity extends BaseActivity {

    Switch filterActivitySwitch;
    Switch filterActivitySwitchForTasks;
    EditText filterActivityEdit;
    TextView filterActivityOutText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter);

        filterActivityOutText = findViewById(R.id.filterActivityOutText);
        filterActivityEdit = findViewById(R.id.filterActivityEdit);
        filterActivityEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) { }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) { }

            @Override
            public void afterTextChanged(Editable editable) {
                EditTextChanged();
            }
        });

        filterActivitySwitchForTasks = findViewById(R.id.filterActivitySwitchForTasks);
        filterActivitySwitchForTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SwitchForTasksClick();
            }
        });
        filterActivitySwitch = findViewById(R.id.filterActivitySwitchForNotific);
        filterActivitySwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SwitchClick();
            }
        });

        initBar(true, getString(R.string.filterActivityBarTitle), false);
        initTopic(R.mipmap.filter2, getString(R.string.filterActivitySwitchTopic));
        initTopic_2(R.mipmap.key, getString(R.string.filterActivitySwitchTopic_2));

        init();
    }

    public void init() {
        filterActivitySwitch.setChecked(Objects.equals(FileUtil.getFile(filterSwitchFilePath), "1"));
        filterActivitySwitchForTasks.setChecked(Objects.equals(FileUtil.getFile(filterSwitchForTasksFilePath), "1"));
        filterActivityEdit.setText(FileUtil.getFile(filterRuleFilePath));

        filterExample();
    }

    public void filterExample() {
        String stringTemp = "";
        String a = filterActivityEdit.getText().toString();
        for (int i = 0; i < OJTasks.size(); i++) {

            if (OJTasks.get(i).contains(filterActivityEdit.getText().toString()) || Objects.equals(filterActivityEdit.getText().toString(), ""))
                stringTemp += OJTasks.get(i);
        }
        filterActivityOutText.setText(stringTemp);
    }

    public void EditTextChanged() {
        FileUtil.saveFile(filterActivityEdit.getText().toString(), filterRuleFilePath);
        filterExample();
    }

    public void SwitchClick() {
        if (!filterActivitySwitch.isChecked()) {
            filterActivitySwitch.setChecked(false);
            FileUtil.saveFile("0", filterSwitchFilePath);
        }
        else {
            filterActivitySwitch.setChecked(true);
            FileUtil.saveFile("1", filterSwitchFilePath);
        }
    }

    public void SwitchForTasksClick() {
        if (!filterActivitySwitchForTasks.isChecked()) {
            filterActivitySwitchForTasks.setChecked(false);
            FileUtil.saveFile("0", filterSwitchForTasksFilePath);
        }
        else {
            filterActivitySwitchForTasks.setChecked(true);
            FileUtil.saveFile("1", filterSwitchForTasksFilePath);
        }
    }

}