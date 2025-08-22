package com.tplink.tpm5.component.more.backhaul.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;
import fg.h;
import gk.d2;
import x2.b;

public class DedicatedBackhaulActivity extends BaseActivity<d2> {
    private static final int X = 0;
    private static final int Y = 1;
    private d2 Q;
    private h S;
    private int W = 0;

    @NonNull
    private String s2() {
        int i10;
        if (this.S.g() && this.S.h()) {
            return getString(R.string.advanced_dedicated_backhaul_band_mlo_6g);
        }
        if (this.S.g()) {
            i10 = R.string.wireless_band_6_network;
        } else if (!this.S.h()) {
            return getString(R.string.advanced_dedicated_backhaul_band_mlo_6g);
        } else {
            i10 = R.string.onboarding_mlo_network_title;
        }
        return getString(i10);
    }

    private void t2() {
        l2(R.string.advanced_dedicated_backhaul_title);
        this.Q.f81188g.setActionCheckedChangeListener(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            DedicatedBackhaulBean dedicatedBackhaulBean = new DedicatedBackhaulBean();
            int i10 = this.W;
            if (i10 == 1) {
                dedicatedBackhaulBean.setEnable6g(Boolean.valueOf(z10));
                if (z10) {
                    x2(dedicatedBackhaulBean);
                    return;
                }
            } else if (i10 == 0) {
                dedicatedBackhaulBean.setEnable5g2(Boolean.valueOf(z10));
            } else {
                return;
            }
            this.S.j(dedicatedBackhaulBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(DedicatedBackhaulBean dedicatedBackhaulBean, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.S.j(dedicatedBackhaulBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        this.Q.f81188g.setActionChecked(false);
        dialogInterface.dismiss();
    }

    private void x2(DedicatedBackhaulBean dedicatedBackhaulBean) {
        new b(this).J(R.string.advanced_dedicated_backhaul_turn_on_title).n(getString(R.string.advanced_dedicated_backhaul_turn_on_mlo_6g_tip, new Object[]{s2()})).B(R.string.iot_lights_device_not_compatible_continue_text, new k(this, dedicatedBackhaulBean)).r(R.string.common_cancel, new l(this)).O();
    }

    private void y2() {
        this.S.e().j(this, new j(this));
    }

    /* access modifiers changed from: private */
    public void z2(DedicatedBackhaulBean dedicatedBackhaulBean) {
        TPTwoLineItemView tPTwoLineItemView;
        int i10;
        if (dedicatedBackhaulBean != null) {
            this.Q.f81188g.getActionLoading().setVisibility(8);
            this.Q.f81188g.getActionSwitch().setVisibility(0);
            if (dedicatedBackhaulBean.getEnable6g() != null) {
                this.W = 1;
                this.Q.f81185d.setVisibility(0);
                this.Q.f81189h.setVisibility(8);
                this.Q.f81188g.setActionChecked(dedicatedBackhaulBean.getEnable6g().booleanValue());
                tPTwoLineItemView = this.Q.f81188g;
                i10 = R.string.wireless_band_6;
            } else if (dedicatedBackhaulBean.getEnable5g2() != null) {
                this.W = 0;
                this.Q.f81185d.setVisibility(8);
                this.Q.f81189h.setVisibility(0);
                this.Q.f81188g.setActionChecked(dedicatedBackhaulBean.getEnable5g2().booleanValue());
                this.Q.f81190i.setImageResource(R.mipmap.ill_dedicated_backhaul_5g_2);
                this.Q.f81183b.setText(R.string.advanced_dedicated_backhaul_enable_5g_illusion);
                tPTwoLineItemView = this.Q.f81188g;
                i10 = R.string.wireless_band_5_2;
            } else {
                return;
            }
            tPTwoLineItemView.setContentText(i10);
            return;
        }
        this.Q.f81188g.getActionLoading().setVisibility(0);
        this.Q.f81188g.getActionSwitch().setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        t2();
        y2();
        this.S.f();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: r2 */
    public d2 t1(@Nullable Bundle bundle) {
        d2 c10 = d2.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
