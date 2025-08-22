package com.tplink.tpm5.component.account.iac.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.toast.TPToast;
import com.tplink.libtpinappmessaging.core.h;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.iac.g;
import gk.f3;
import kotlin.d1;

public class IacContainerActivity extends BaseMvvmActivity<f3> {
    public static final String S = "page_id";
    public static final String W = "device_model";
    public static final String X = "is_purchased";
    private String M;
    private String P;
    private boolean Q;

    private void j2() {
        setResult(-1, new Intent());
        finish();
    }

    /* access modifiers changed from: private */
    public void k2(boolean z10) {
        r2(z10);
        j2();
    }

    private void l2() {
        Intent intent = getIntent();
        if (intent != null) {
            this.M = intent.getStringExtra(S);
            this.P = intent.getStringExtra(W);
            this.Q = intent.getBooleanExtra(X, false);
        }
    }

    private void m2() {
        if (TextUtils.isEmpty(this.M) || !p2(this.M)) {
            j2();
            return;
        }
        n2();
        o2();
    }

    private void n2() {
        g.A(this.Q, this.P, new b(this));
    }

    private void o2() {
        g.G(this.M);
    }

    private boolean p2(String str) {
        return h.b0().y(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 q2(TPToast.a aVar) {
        aVar.m(getString(R.string.common_succeeded));
        return null;
    }

    private void r2(boolean z10) {
        if (z10) {
            TPToast.r(this, new a(this));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        l2();
        m2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: i2 */
    public f3 t1(@Nullable Bundle bundle) {
        return f3.c(getLayoutInflater());
    }
}
