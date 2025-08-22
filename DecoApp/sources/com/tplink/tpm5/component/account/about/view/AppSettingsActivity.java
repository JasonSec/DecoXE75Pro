package com.tplink.tpm5.component.account.about.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.about.viewmodel.a;
import com.tplink.tpm5.component.account.appearance.view.AppearanceSettingsActivity;
import com.tplink.tpm5.component.account.notify.view.NotificationSettingActivity;
import com.tplink.tpm5.component.core.b;
import gk.w;
import sb.c;
import sb.d;

public class AppSettingsActivity extends BaseMvvmActivity<w> {
    private a M;
    private c P;

    private void l2() {
        int i10;
        TPSingleLineItemView tPSingleLineItemView;
        setTitle(R.string.sidebar_app_settings);
        ((w) this.J).f86070g.setOnClickListener(new l(this));
        ((w) this.J).f86068e.setOnClickListener(new m(this));
        if (this.M.b()) {
            tPSingleLineItemView = ((w) this.J).f86068e;
            i10 = 8;
        } else {
            tPSingleLineItemView = ((w) this.J).f86068e;
            i10 = 0;
        }
        tPSingleLineItemView.setVisibility(i10);
        ((w) this.J).f86067d.setOnClickListener(new n(this));
        ((w) this.J).f86066c.setOnClickListener(new o(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/account/about/view/AppSettingsActivity", "lambda$initView$0", new Object[]{view}))) {
            K1(NotificationSettingActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/account/about/view/AppSettingsActivity", "lambda$initView$1", new Object[]{view}))) {
            K1(AppearanceSettingsActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/account/about/view/AppSettingsActivity", "lambda$initView$2", new Object[]{view}))) {
            Q1("tplink://modular.platform/feature/account/accessibility");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(View view) {
        if (this.P == null) {
            this.P = new c();
        }
        if (!this.P.b(d.b("com/tplink/tpm5/component/account/about/view/AppSettingsActivity", "lambda$initView$3", new Object[]{view}))) {
            K1(AboutActivity.class);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (a) new w0((a1) this, (w0.b) new b((FragmentActivity) this)).a(a.class);
        l2();
        g.g(((w) this.J).f86069f.f22382d).t();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: k2 */
    public w t1(@Nullable Bundle bundle) {
        return w.c(getLayoutInflater());
    }
}
