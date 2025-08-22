package com.tplink.tpm5.component.more.wireless.view;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.bean.WirelessBandCardBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import gk.b8;
import org.jetbrains.annotations.Nullable;

public class WirelessSettingActivity extends BaseActivity {
    private int Q = 1;
    private a3 S;

    private void o2() {
        q2();
        t2(WirelessSettingFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(WirelessInfoBean wirelessInfoBean) {
        q2();
    }

    private void q2() {
        int i10 = this.Q;
        if (i10 == 1) {
            r2();
        } else if (i10 == 3) {
            l2(R.string.wireless_band_6_network);
        }
    }

    private void r2() {
        WirelessInfoBean f10 = this.S.D().f();
        if (f10 == null) {
            l2(R.string.wireless_band_2_4_band_5_title);
            return;
        }
        boolean isWirelessHostBand2G4Enable = f10.isWirelessHostBand2G4Enable();
        boolean isWirelessHostBand5GEnable = f10.isWirelessHostBand5GEnable();
        if ((!isWirelessHostBand2G4Enable || !isWirelessHostBand5GEnable) && (isWirelessHostBand2G4Enable || isWirelessHostBand5GEnable)) {
            l2(isWirelessHostBand2G4Enable ? R.string.wireless_band_2_4_network : R.string.wireless_band_5_network);
        } else {
            l2(R.string.wireless_band_2_4_band_5_title);
        }
    }

    private void s2(WirelessBandCardBean wirelessBandCardBean) {
        f0 u10 = B0().u();
        Class<WirelessAgentSettingFragment> cls = WirelessAgentSettingFragment.class;
        String simpleName = cls.getSimpleName();
        Fragment s02 = B0().s0(simpleName);
        if (s02 == null || !s02.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bandBean", wirelessBandCardBean);
            u10.i(R.id.wireless_setting_content, cls, bundle, simpleName);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    private void t2(String str) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.wireless_setting_content, WirelessSettingFragment.class, getIntent().getExtras(), str);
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
        a3 a3Var = (a3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a3.class);
        this.S = a3Var;
        if (a3Var.L()) {
            WirelessBandCardBean wirelessBandCardBean = (WirelessBandCardBean) getIntent().getSerializableExtra("bandBean");
            m2(wirelessBandCardBean.getTitle());
            s2(wirelessBandCardBean);
            return;
        }
        o2();
        this.S.D().j(this, new xb(this));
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
        b8 c10 = b8.c(getLayoutInflater());
        this.Q = getIntent().getIntExtra("mode", 1);
        setContentView((View) c10.getRoot());
    }
}
