package com.tplink.tpm5.component.more.sms.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.viewmodel.m1;
import gk.e6;

public class SmsActivity extends BaseActivity<e6> {
    private m1 Q;

    private void o2(boolean z10) {
        View childAt = ((e6) this.J).f81557c.f22380b.getChildAt(0);
        AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) childAt.getLayoutParams();
        if (z10) {
            layoutParams.h(3);
        } else {
            layoutParams.h(0);
        }
        childAt.setLayoutParams(layoutParams);
    }

    private void q2() {
        if (this.Q.c()) {
            l2(R.string.common_message);
            o2(false);
            t2();
            return;
        }
        l2(R.string.m6_setting_sms_title);
        o2(true);
        s2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (m1) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(p2());
        q2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n2 */
    public e6 t1(@Nullable Bundle bundle) {
        return e6.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public Class<? extends m1> p2() {
        return m1.class;
    }

    /* access modifiers changed from: protected */
    public void r2(String str, Fragment fragment) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.g(R.id.sms_fcv, fragment, str);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void s2() {
        r2(SmsOverviewFragment.class.getName(), new SmsOverviewFragment());
    }

    /* access modifiers changed from: protected */
    public void t2() {
        r2(SmsV2ListFragment.class.getName(), new SmsV2ListFragment());
    }
}
