package com.tplink.apps.feature.parentalcontrols.athome.view.base;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import t1.c;

public abstract class AtHomeBaseActivity<T extends c, R extends u> extends BaseMvvmActivity<T> {
    public static final String S = "owner_id";
    protected R M;
    protected String P;
    protected a Q;

    public static n<String, Bundle> g2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        bundle.putString("label", str2);
        bundle.putString("module", "parentalControl");
        bundle.putInt("extra_idx", 4);
        return n.a("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    public static n<String, Bundle> h2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, str);
        bundle.putString("label", str2);
        bundle.putString("module", "parentalControl");
        bundle.putInt("extra_idx", 4);
        bundle.putBoolean("bind_without_billing", true);
        return n.a("tplink://modular.platform/feature/account/subscription/billing", bundle);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        m2();
        i2();
        l2();
        n2();
    }

    /* access modifiers changed from: protected */
    public void i2() {
        Bundle extras;
        Intent intent = getIntent();
        if (!(intent == null || (extras = intent.getExtras()) == null)) {
            String string = extras.getString(S);
            this.P = string;
            this.Q = this.M.c0(string);
        }
        if (this.P == null || this.Q == null) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public abstract Class<? extends R> j2();

    /* access modifiers changed from: protected */
    public void k2(String str) {
        n<String, Bundle> g22 = g2(this.M.T(), str);
        R1((String) g22.f9452a, (Bundle) g22.f9453b);
    }

    /* access modifiers changed from: protected */
    public abstract void l2();

    /* access modifiers changed from: protected */
    public void m2() {
        this.M = (u) new w0(this).a(j2());
    }

    /* access modifiers changed from: protected */
    public abstract void n2();
}
