package com.tplink.tpm5.component.more.mounting.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import gk.k4;
import rh.a;

public class MountingGuideActivity extends BaseActivity<k4> {
    private static final String S = "mounting_guide";
    private static final String W = "mounting_guide_detail";
    private a Q;

    private void q2() {
        EnumMountingTag enumMountingTag;
        l2(R.string.setting_poe_mounting);
        if (this.Q.f() && this.Q.g()) {
            enumMountingTag = null;
        } else if (this.Q.f()) {
            enumMountingTag = EnumMountingTag.TAG_OUTDOOR_MOUNTING;
        } else if (this.Q.g()) {
            enumMountingTag = EnumMountingTag.TAG_POE_MOUNTING;
        } else {
            return;
        }
        s2(enumMountingTag);
    }

    /* access modifiers changed from: private */
    public void r2(EnumMountingDetailTag enumMountingDetailTag) {
        if (B0().s0(W) == null) {
            B0().u().D(R.id.fragment_container, MountingDetailFragment.s1(enumMountingDetailTag), W).o(W).r();
        }
    }

    /* access modifiers changed from: private */
    public void s2(EnumMountingTag enumMountingTag) {
        if (B0().s0(S) == null) {
            B0().u().D(R.id.fragment_container, enumMountingTag == null ? new MultiMountDeviceFragment() : PoEMountingFragment.t1(enumMountingTag), S).o(S).r();
        }
    }

    private void t2() {
        this.Q.e().j(this, new a(this));
        this.Q.d().j(this, new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (a) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a.class);
        q2();
        t2();
    }

    public void onBackPressed() {
        if (B0().B0() == 1) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: p2 */
    public k4 t1(@Nullable Bundle bundle) {
        return k4.c(getLayoutInflater());
    }
}
