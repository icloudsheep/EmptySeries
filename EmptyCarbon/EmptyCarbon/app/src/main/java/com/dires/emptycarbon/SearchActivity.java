package com.dires.emptycarbon;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

public class SearchActivity extends BaseActivity {

    private EditText searchEditEdit;
    private ImageView searchEditEnter;
    private RecyclerView searchLogsDisplayView;

    private ArrayList<HashMap<Object, Object>> allDataArray;

    private DatabaseOperater searchDatabaseOperater;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        objectInit();
        searchClickSetter();

        Timer waitRefreshFromOutside = new Timer();
        waitRefreshFromOutside.schedule(new TimerTask() {
            public void run() {
                if (isSearchLogsDisplayRefresh) {
                    isSearchLogsDisplayRefresh = false;
                    Message msg = new Message();
                    msg.what = 1;
                    handlerSearchInit.sendMessage(msg);
                }
            }
        }, 100, 50);

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                searchLogsRefresh();
            }
        }, 0);

    }

    private void searchClickSetter() {
        searchEditEnter.setOnClickListener(view -> {
            viewClickScaleAnimationSetter(searchEditEnter);
            searchLogsRefresh();
        });
    }

    private void searchLogsRefresh() {
        allDataArray.clear();
        allDataArray.addAll(searchDatabaseOperater.getAllData());
        ArrayList<beanItem> beanItemResult = new ArrayList<>(getRightObjects(allDataArray));
        if (beanItemResult.size() == 0) {
            beanItem tempBean = new beanItem();
            tempBean.programme = "-";
            tempBean.number = "-";
            tempBean.carbon = "-";
            tempBean.item = "-";
            tempBean.time = "-";
            beanItemResult.add(tempBean);
        }
        logsRecyclerViewAdapter logsRecyclerViewAdapter = new logsRecyclerViewAdapter(beanItemResult);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        searchLogsDisplayView.setLayoutManager(linearLayoutManager);
        searchLogsDisplayView.setAdapter(logsRecyclerViewAdapter);
    }

    private ArrayList<beanItem> getRightObjects(ArrayList<HashMap<Object, Object>> input) {
        ArrayList<beanItem> output = new ArrayList<>();
        for (HashMap<Object, Object> singleInput : input) {
            String key = searchEditEdit.getText().toString();
            String programme, programme_sign, number, number_sign, carbon, carbon_sign, item, item_chinese, time;
            programme = Objects.requireNonNull(singleInput.get("programme")).toString();
            programme_sign = Objects.requireNonNull(singleInput.get("programme_sign")).toString();
            number = Objects.requireNonNull(singleInput.get("number")).toString();
            number_sign = Objects.requireNonNull(singleInput.get("number_sign")).toString();
            carbon = Objects.requireNonNull(singleInput.get("carbon")).toString();
            carbon_sign = Objects.requireNonNull(singleInput.get("carbon_sign")).toString();
            item = Objects.requireNonNull(singleInput.get("item")).toString();
            item_chinese = Objects.requireNonNull(singleInput.get("item_chinese")).toString();
            time = Objects.requireNonNull(singleInput.get("time")).toString();

            if (programme.contains(key) || programme_sign.contains(key) || number.contains(key) ||
                    number_sign.contains(key) || carbon.contains(key) || carbon_sign.contains(key) ||
                    item.contains(key) || item_chinese.contains(key) || time.contains(key)) {
                beanItem tempBean = new beanItem();
                tempBean.programme = programme + " " + logsSignFormat(programme_sign);
                tempBean.number = number + " " + logsSignFormat(number_sign);
                tempBean.carbon = carbon + " " + logsSignFormat(carbon_sign);
                tempBean.item = item_chinese;
                tempBean.time = time;
                output.add(tempBean);
            }
        }
        return output;
    }

    private void objectInit() {
        searchDatabaseOperater = new DatabaseOperater(this);
        allDataArray = new ArrayList<>();
        searchEditEdit = findViewById(R.id.search_edit_edit);
        searchEditEnter = findViewById(R.id.search_edit_enter);
        searchLogsDisplayView = findViewById(R.id.search_logs_display_view);
    }

    private final Handler handlerSearchInit = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            if (msg.what == 1) {
                objectInit();
                searchLogsRefresh();
            }
        }
    };
}