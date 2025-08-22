package com.tplink.tpm5.component.more.vlan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.v6;
import java.util.ArrayList;
import java.util.List;
import oi.g;

public class VlanCommonSelectActivity extends BaseActivity {
    private v6 Q;
    private g S;
    private int W;
    private boolean X;
    private List<Integer> Y = new ArrayList();

    private void n2() {
        Intent intent = getIntent();
        intent.putExtra(VlanWithIPTVSettingFragment.S, this.S.f());
        setResult(-1, intent);
        finish();
    }

    private void o2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.X = extras.getBoolean(VlanWithIPTVSettingFragment.Q);
            this.W = extras.getInt(VlanWithIPTVSettingFragment.S);
            this.Y.clear();
            ArrayList<Integer> integerArrayList = extras.getIntegerArrayList(VlanWithIPTVSettingFragment.P);
            if (integerArrayList != null) {
                this.Y.addAll(integerArrayList);
            }
        }
    }

    private void p2() {
        l2(this.X ? R.string.advanced_xdsl_mode : R.string.quicksetup_ip_setting_connection_type);
        g gVar = new g(this.Y, Integer.valueOf(this.W));
        this.S = gVar;
        this.Q.f85862b.setAdapter(gVar);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        n2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        n2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        v6 c10 = v6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        o2();
        p2();
    }
}
