package com.tplink.tpm5.component.account.security.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.util.accessibility.g;
import gk.r4;
import sb.c;
import sb.d;
import yf.b;

public class NotificationCodeActivity extends BaseMvvmActivity<r4> {
    public static final String P = "EXTRA_CODE";
    private c M;

    private void j2() {
        finish();
        b.m().g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.M == null) {
            this.M = new c();
        }
        if (!this.M.b(d.b("com/tplink/tpm5/component/account/security/view/NotificationCodeActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.M == null) {
            this.M = new c();
        }
        if (!this.M.b(d.b("com/tplink/tpm5/component/account/security/view/NotificationCodeActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            j2();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        ((r4) this.J).f84931i.f22378b.setNavigationOnClickListener(new h1(this));
        ((r4) this.J).f84925c.setText(getIntent().getStringExtra(P));
        ((r4) this.J).f84924b.setOnClickListener(new i1(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: i2 */
    public r4 t1(@Nullable Bundle bundle) {
        return r4.c(getLayoutInflater());
    }

    public void onBackPressed() {
        super.onBackPressed();
        b.m().g();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.hasExtra(P)) {
            ((r4) this.J).f84925c.setText(intent.getStringExtra(P));
        }
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        T t10 = this.J;
        g.x(((r4) t10).f84931i.f22378b, ((r4) t10).f84930h);
    }
}
