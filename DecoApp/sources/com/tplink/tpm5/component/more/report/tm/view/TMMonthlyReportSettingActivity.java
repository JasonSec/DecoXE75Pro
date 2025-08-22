package com.tplink.tpm5.component.more.report.tm.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import ci.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import gk.c4;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

public class TMMonthlyReportSettingActivity extends BaseActivity {
    private f Q;
    private c4 S;
    private boolean W = false;
    private c X;

    private void A2() {
        new b(this).m(R.string.monthly_report_mgr_clear_message).B(R.string.common_clear_all, new o(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void B2() {
        this.Q.h().j(this, new k(this));
        this.Q.i().j(this, new l(this));
    }

    private void s2(boolean z10) {
        this.Q.q(z10);
    }

    private void t2() {
        f1((Toolbar) findViewById(R.id.toolbar));
        l2(R.string.m6_advanced_notify_monthly_report_title);
        this.S.f80923c.getActionSwitch().setOnUserCheckedChangeListener(new m(this));
        this.S.f80924d.setOnClickListener(new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.W = true;
            this.S.f80923c.getActionSwitch().setStateLoading(true);
            s2(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/report/tm/view/TMMonthlyReportSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            A2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.S.f80923c.getActionSwitch().setStateLoading(false);
            this.S.f80923c.getActionSwitch().setChecked(((MonthlyReportMgrBean) kVar.c()).isEnable());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (Boolean.FALSE.equals(bool)) {
            nk.b.D(getString(R.string.common_failed), this.S.getRoot());
            return;
        }
        com.tplink.design.dialog.b.t(this, Integer.valueOf(R.string.common_succeeded));
        this.W = true;
    }

    private void z2() {
        this.Q.o();
        com.tplink.design.dialog.b.l(this);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        B2();
        this.Q.g();
    }

    public void finish() {
        setResult(this.W ? 0 : -1);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        c4 c10 = c4.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        t2();
    }
}
