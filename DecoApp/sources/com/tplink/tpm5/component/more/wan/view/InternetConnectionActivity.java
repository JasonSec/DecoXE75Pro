package com.tplink.tpm5.component.more.wan.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanConnectionFragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.viewmodel.v;
import dagger.hilt.android.AndroidEntryPoint;
import gk.k3;

@AndroidEntryPoint
public class InternetConnectionActivity extends i<k3> {
    public static final String X = "connection_type";
    private v S;
    private long W = 1;

    private void l2() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(X)) {
            this.W = intent.getLongExtra(X, 1);
        }
    }

    private void m2() {
        Class cls;
        Bundle bundle = null;
        if (this.S.u()) {
            ((k3) this.J).f83102c.f22378b.setTitle((int) R.string.quicksetup_ip_setting);
            cls = InternetMultiWanConnectionFragment.class;
        } else if (this.S.l()) {
            ((k3) this.J).f83102c.f22378b.setTitle((int) R.string.common_internet);
            cls = CellularWanHomeFragment.class;
        } else {
            ((k3) this.J).f83102c.f22378b.setTitle((int) R.string.quicksetup_ip_setting);
            bundle = new Bundle();
            bundle.putSerializable(X, Long.valueOf(this.W));
            cls = InternetConnectionFragment.class;
        }
        String simpleName = cls.getSimpleName();
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(simpleName);
        if (s02 == null || !s02.isAdded()) {
            u10.i(R.id.internet_connection_container, cls, bundle, simpleName);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (v) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(v.class);
        l2();
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public k3 t1(@Nullable Bundle bundle) {
        return k3.c(getLayoutInflater());
    }
}
