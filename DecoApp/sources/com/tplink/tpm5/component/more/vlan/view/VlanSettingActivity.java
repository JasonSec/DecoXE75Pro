package com.tplink.tpm5.component.more.vlan.view;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.vlan.viewmodel.i;
import gk.w6;

public class VlanSettingActivity extends BaseActivity {
    public static final String S = "vlanCurrentMode";
    public static final String W = "vlanModeList";
    public static final String X = "vlanIspProfile";
    private static final String Y = VlanSettingFragment.class.getName();
    private static final String Z = VlanWithIPTVSettingFragment.class.getName();
    private i Q;

    private void n2() {
        Fragment fragment;
        String str;
        if (this.Q.c0()) {
            str = Z;
            fragment = new VlanWithIPTVSettingFragment();
        } else {
            str = Y;
            fragment = new VlanSettingFragment();
        }
        o2(str, fragment);
    }

    private void o2(String str, Fragment fragment) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.g(R.id.vlan_setting_fcv, fragment, str);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        setContentView((View) w6.c(getLayoutInflater()).getRoot());
        this.Q = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((FragmentActivity) this)).a(i.class);
        n2();
    }
}
