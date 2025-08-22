package com.tplink.tpm5.component.more.vlan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import gk.v6;
import java.util.ArrayList;
import java.util.List;
import oi.i;
import sb.c;
import sb.d;

public class VlanModeSelectActivity extends BaseActivity {
    private v6 Q;
    private final List<String> S = new ArrayList();
    private String W = "";
    private boolean X;
    private c Y;

    private void o2() {
        Intent intent = getIntent();
        intent.putExtra(VlanSettingActivity.S, this.W);
        setResult(-1, intent);
        finish();
    }

    private void p2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = extras.getString(VlanSettingActivity.S, "");
            this.X = extras.getBoolean(VlanSettingActivity.X);
            ArrayList<String> stringArrayList = extras.getStringArrayList(VlanSettingActivity.W);
            if (stringArrayList != null) {
                this.S.clear();
                this.S.addAll(stringArrayList);
            }
        }
    }

    private void q2() {
        l2(this.X ? R.string.iptv_vlan_isp_profile_select : R.string.quicksetup_vlan_setting_vlan_mode);
        i iVar = new i();
        iVar.setHasStableIds(true);
        this.Q.f85862b.setAdapter(iVar);
        this.Q.f85862b.setItemAnimator((RecyclerView.ItemAnimator) null);
        iVar.i(new g(this, iVar));
        iVar.j(this.S, this.W);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(i iVar, View view) {
        String str;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/vlan/view/VlanModeSelectActivity", "lambda$initView$0", new Object[]{view})) && (str = (String) view.getTag()) != null) {
            this.W = str;
            iVar.j(this.S, str);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        o2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        o2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        v6 c10 = v6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        p2();
        q2();
    }
}
