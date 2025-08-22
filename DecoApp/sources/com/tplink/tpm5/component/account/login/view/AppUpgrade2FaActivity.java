package com.tplink.tpm5.component.account.login.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import gk.x;
import sb.c;
import sb.d;

public class AppUpgrade2FaActivity extends BaseMvvmActivity<x> {
    private c M;

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        if (this.M == null) {
            this.M = new c();
        }
        if (!this.M.b(d.b("com/tplink/tpm5/component/account/login/view/AppUpgrade2FaActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ((x) this.J).f86312c.setOnClickListener(new f0(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: h2 */
    public x t1(@Nullable Bundle bundle) {
        return x.c(getLayoutInflater());
    }
}
