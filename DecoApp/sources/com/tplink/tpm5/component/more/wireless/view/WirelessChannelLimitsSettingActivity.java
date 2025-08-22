package com.tplink.tpm5.component.more.wireless.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessChannelLimitsBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.g0;
import gk.u7;

public class WirelessChannelLimitsSettingActivity extends BaseActivity {
    private static final long Z = 90;
    /* access modifiers changed from: private */
    public u7 Q;
    private g0 S;
    /* access modifiers changed from: private */
    public Runnable W;
    /* access modifiers changed from: private */
    public c X;
    /* access modifiers changed from: private */
    public long Y;

    private class b implements Runnable {
        private b() {
        }

        public void run() {
            WirelessChannelLimitsSettingActivity.u2(WirelessChannelLimitsSettingActivity.this);
            if (WirelessChannelLimitsSettingActivity.this.X == null) {
                return;
            }
            if (WirelessChannelLimitsSettingActivity.this.Y <= 0) {
                WirelessChannelLimitsSettingActivity.this.X.dismiss();
                WirelessChannelLimitsSettingActivity.this.Q.f85646c.setActionChecked(true ^ WirelessChannelLimitsSettingActivity.this.Q.f85646c.I());
                WirelessChannelLimitsSettingActivity.this.Q.f85646c.getActionSwitch().setStateLoading(false);
                WirelessChannelLimitsSettingActivity.this.M.removeCallbacks(WirelessChannelLimitsSettingActivity.this.W);
                return;
            }
            c v22 = WirelessChannelLimitsSettingActivity.this.X;
            WirelessChannelLimitsSettingActivity wirelessChannelLimitsSettingActivity = WirelessChannelLimitsSettingActivity.this;
            v22.setTitle(wirelessChannelLimitsSettingActivity.getString(R.string.wireless_settings_wait_title, new Object[]{Long.valueOf(wirelessChannelLimitsSettingActivity.Y)}));
            WirelessChannelLimitsSettingActivity.this.M.postDelayed(WirelessChannelLimitsSettingActivity.this.W, 1000);
        }
    }

    private void A2(boolean z10) {
        long currentTimeMillis = Z - ((System.currentTimeMillis() - this.S.g()) / 1000);
        this.Y = currentTimeMillis;
        if (currentTimeMillis > 0) {
            K2(z10);
        } else if (z10) {
            J2();
        } else {
            this.S.p(new WirelessChannelLimitsBean(false));
            this.Q.f85646c.getActionSwitch().setStateLoading(true);
            this.Q.f85646c.getActionSwitch().setClickable(false);
        }
    }

    private void B2() {
        l2(R.string.wireless_settings_channel_limits);
        this.W = new b();
        this.Q.f85646c.setActionCheckedChangeListener(new q6(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            A2(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(k kVar) {
        this.Q.f85646c.setActionChecked((kVar == null || kVar.c() == null || !((WirelessChannelLimitsBean) kVar.c()).isEnable()) ? false : true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                this.S.o();
            } else {
                nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
            }
            this.Q.f85646c.getActionSwitch().setStateLoading(false);
            this.Q.f85646c.getActionSwitch().setClickable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(DialogInterface dialogInterface, int i10) {
        this.S.p(new WirelessChannelLimitsBean(true));
        this.Q.f85646c.getActionSwitch().setStateLoading(true);
        this.Q.f85646c.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        this.Q.f85646c.setActionChecked(false);
        this.Q.f85646c.getActionSwitch().setStateLoading(false);
        this.Q.f85646c.getActionSwitch().setClickable(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(boolean z10, DialogInterface dialogInterface, int i10) {
        this.Q.f85646c.setActionChecked(!z10);
        this.Q.f85646c.getActionSwitch().setStateLoading(false);
        this.Q.f85646c.getActionSwitch().setClickable(false);
        this.M.removeCallbacks(this.W);
    }

    private void I2() {
        this.S.j().j(this, new r6(this));
        this.S.i().j(this, new s6(this));
    }

    private void J2() {
        new x2.b(this).K(getString(R.string.wireless_settings_enable_channel_limits)).m(R.string.wireless_settings_enable_channel_limits_hint).B(R.string.common_confirm, new o6(this)).r(R.string.common_cancel, new p6(this)).d(false).O();
    }

    private void K2(boolean z10) {
        if (this.X == null) {
            this.X = new x2.b(this).K(getString(R.string.wireless_settings_wait_title, new Object[]{Long.valueOf(this.Y)})).m(R.string.wireless_settings_wait_hints).r(R.string.common_ok, new n6(this, z10)).d(false).a();
        }
        this.X.setTitle(getString(R.string.wireless_settings_wait_title, new Object[]{Long.valueOf(this.Y)}));
        this.X.show();
        this.M.postDelayed(this.W, 1000);
    }

    static /* synthetic */ long u2(WirelessChannelLimitsSettingActivity wirelessChannelLimitsSettingActivity) {
        long j10 = wirelessChannelLimitsSettingActivity.Y;
        wirelessChannelLimitsSettingActivity.Y = j10 - 1;
        return j10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (g0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g0.class);
        B2();
        I2();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        Runnable runnable = this.W;
        if (runnable != null) {
            this.M.removeCallbacks(runnable);
            this.W = null;
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        u7 c10 = u7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
