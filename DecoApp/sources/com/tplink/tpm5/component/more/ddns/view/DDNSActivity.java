package com.tplink.tpm5.component.more.ddns.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ddns.viewmodel.v;
import gk.c2;
import org.jetbrains.annotations.Nullable;

public class DDNSActivity extends BaseActivity {
    private static final String S = DDNSFragment.class.getName();
    private static final String W = DDNSV3Fragment.class.getName();
    private Fragment Q = null;

    private void n2(String str, Fragment fragment) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.g(R.id.ddns_fcv, fragment, str);
            this.Q = fragment;
        } else {
            u10.T(s02);
            this.Q = s02;
        }
        u10.r();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        Fragment fragment = this.Q;
        return fragment instanceof DDNSV3Fragment ? ((DDNSV3Fragment) fragment).Q0() : super.O1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        String str;
        Fragment fragment;
        if (((v) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(v.class)).A()) {
            l2(R.string.ddns_title);
            str = W;
            fragment = new DDNSV3Fragment();
        } else {
            l2(R.string.tplink_ddns_title);
            str = S;
            fragment = new DDNSFragment();
        }
        n2(str, fragment);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        setContentView((View) c2.c(getLayoutInflater()).getRoot());
    }
}
