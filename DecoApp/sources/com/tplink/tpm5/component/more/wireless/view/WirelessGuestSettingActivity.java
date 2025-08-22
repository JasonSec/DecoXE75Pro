package com.tplink.tpm5.component.more.wireless.view;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import gk.z7;
import org.jetbrains.annotations.Nullable;

public class WirelessGuestSettingActivity extends BaseActivity {
    private void n2() {
        l2(R.string.wireless_guest_network);
        o2(WirelessGuestSettingFragment.class.getName());
    }

    private void o2(String str) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        Bundle extras = getIntent().getExtras();
        extras.putBoolean("isShowMenu", true);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.wireless_setting_content, WirelessGuestSettingFragment.class, extras, str);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59636z;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        setContentView((View) z7.c(getLayoutInflater()).getRoot());
        n2();
    }
}
