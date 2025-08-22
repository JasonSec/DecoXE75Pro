package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import gk.k3;

public class InternetConnectionSettingActivity extends BaseMvvmActivity<k3> {
    public static final String Q = "wan_isp_mode";
    private long M = 1;
    private v P;

    private void h2() {
        Intent intent = getIntent();
        if (intent != null) {
            this.M = intent.getLongExtra(InternetConnectionActivity.X, 1);
        }
    }

    private void i2() {
        if (this.P.p()) {
            j2();
        } else {
            k2();
        }
    }

    private void j2() {
        ((k3) this.J).f83102c.f22378b.setTitle((int) R.string.cpe_profile_pdp_type_dual);
        f0 u10 = B0().u();
        Bundle bundle = new Bundle();
        bundle.putLong(InternetConnectionActivity.X, this.M);
        Class<WanIspSettingFragment> cls = WanIspSettingFragment.class;
        String simpleName = cls.getSimpleName();
        Fragment s02 = B0().s0(simpleName);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.internet_connection_container, cls, bundle, simpleName);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    private void k2() {
        ((k3) this.J).f83102c.f22378b.setTitle((int) R.string.internet_connection_settings);
        Bundle bundle = new Bundle();
        bundle.putLong(InternetConnectionActivity.X, this.M);
        Class<InternetConnectionSettingFragment> cls = InternetConnectionSettingFragment.class;
        String name = cls.getName();
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(name);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.internet_connection_container, cls, bundle, name);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.P = (v) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(v.class);
        h2();
        i2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public k3 t1(@Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        return k3.c(getLayoutInflater());
    }
}
