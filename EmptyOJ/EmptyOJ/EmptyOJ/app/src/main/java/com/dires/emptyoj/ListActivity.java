package com.dires.emptyoj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.widget.Button;

public class ListActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        initBar(true, "更多", false);

        initListButtonLayout(R.id.listButtonLayout_1_Iv, R.id.listButtonLayoutButton_1_Iv, R.id.listButtonLayout_1_Tv,
                R.mipmap.code, getString(R.string.ListActivityGotoCodeText), goToWhichActivity.Code);
        initListButtonLayout(R.id.listButtonLayout_2_Iv, R.id.listButtonLayoutButton_2_Iv, R.id.listButtonLayout_2_Tv,
                R.mipmap.net, getString(R.string.ListActivityGotoWebText), goToWhichActivity.Web);
        initListButtonLayout(R.id.listButtonLayout_3_Iv, R.id.listButtonLayoutButton_3_Iv, R.id.listButtonLayout_3_Tv,
                R.mipmap.about, getString(R.string.ListActivityGotoAboutText), goToWhichActivity.About);
        initListButtonLayout(R.id.listButtonLayout_4_Iv, R.id.listButtonLayoutButton_4_Iv, R.id.listButtonLayout_4_Tv,
                R.mipmap.log, getString(R.string.ListActivityGotoLogText), goToWhichActivity.Log);
        initListButtonLayout(R.id.listButtonLayout_5_Iv, R.id.listButtonLayoutButton_5_Iv, R.id.listButtonLayout_5_Tv,
                R.mipmap.filter, getString(R.string.ListActivityGotoFilterText), goToWhichActivity.Filter);
        initListButtonLayout(R.id.listButtonLayout_6_Iv, R.id.listButtonLayoutButton_6_Iv, R.id.listButtonLayout_6_Tv,
                R.mipmap.set, getString(R.string.ListActivityGotoSetText), goToWhichActivity.Set);
        initListButtonLayout(R.id.listButtonLayout_7_Iv, R.id.listButtonLayoutButton_7_Iv, R.id.listButtonLayout_7_Tv,
                R.mipmap.policy_icon, getString(R.string.ListActivityGotoPolicyText), goToWhichActivity.Policy);
        initListButtonLayout(R.id.listButtonLayout_8_Iv, R.id.listButtonLayoutButton_8_Iv, R.id.listButtonLayout_8_Tv,
                R.mipmap.donate, getString(R.string.ListActivityGotoDonateText), goToWhichActivity.Donate);
        initListButtonLayout(R.id.listButtonLayout_9_Iv, R.id.listButtonLayoutButton_9_Iv, R.id.listButtonLayout_9_Tv,
                R.mipmap.data, getString(R.string.ListActivityGotoDataText), goToWhichActivity.Data);

        //initListButtonLayout_1(R.mipmap.code,getString(R.string.ListActivityGotoCodeText));
        //initListButtonLayout_2(R.mipmap.net, getString(R.string.ListActivityGotoWebText));
        //initListButtonLayout_3(R.mipmap.about, getString(R.string.ListActivityGotoAboutText));
        //initListButtonLayout_4(R.mipmap.log, getString(R.string.ListActivityGotoLogText));
        //initListButtonLayout_5(R.mipmap.filter, getString(R.string.ListActivityGotoFilterText));
        //initListButtonLayout_6(R.mipmap.set, getString(R.string.ListActivityGotoSetText));
    }
}