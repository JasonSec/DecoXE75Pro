package com.tplink.tpm5.component.antivirus.tm.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingDatabaseUpdateBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.viewmodel.q;
import com.tplink.tpm5.component.core.i;
import gk.y5;
import java.sql.Timestamp;
import pe.h;
import sb.c;
import sb.d;
import z3.f;

public class SecurityInfoSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public y5 Q;
    private q S = null;
    private Runnable W = null;
    private Runnable X = null;
    /* access modifiers changed from: private */
    public int Y = 0;
    private boolean Z = true;

    /* renamed from: b1  reason: collision with root package name */
    private c f59978b1;

    class a implements Runnable {
        a() {
        }

        public void run() {
            TextView textView;
            int i10;
            if (SecurityInfoSettingActivity.this.Y == 0) {
                SecurityInfoSettingActivity.z2(SecurityInfoSettingActivity.this);
                textView = SecurityInfoSettingActivity.this.Q.f86597k;
                i10 = R.string.security_database_updating_none;
            } else if (SecurityInfoSettingActivity.this.Y == 1) {
                SecurityInfoSettingActivity.z2(SecurityInfoSettingActivity.this);
                textView = SecurityInfoSettingActivity.this.Q.f86597k;
                i10 = R.string.security_database_updating_one;
            } else if (SecurityInfoSettingActivity.this.Y == 2) {
                SecurityInfoSettingActivity.z2(SecurityInfoSettingActivity.this);
                textView = SecurityInfoSettingActivity.this.Q.f86597k;
                i10 = R.string.security_database_updating_two;
            } else {
                if (SecurityInfoSettingActivity.this.Y == 3) {
                    int unused = SecurityInfoSettingActivity.this.Y = 0;
                    textView = SecurityInfoSettingActivity.this.Q.f86597k;
                    i10 = R.string.security_database_updating;
                }
                SecurityInfoSettingActivity.this.M.postDelayed(this, 500);
            }
            textView.setText(i10);
            SecurityInfoSettingActivity.this.M.postDelayed(this, 500);
        }
    }

    private void C2() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", "Trend Micro");
        intent.putExtra("url", "https://global.sitesafety.trendmicro.com/?app=deco");
        startActivity(intent);
    }

    private void D2() {
        l2(R.string.network_security_protection_title);
        this.Q.f86598l.P(new y(this));
        this.W = new a();
        this.X = new z(this);
        this.Q.f86591e.getActionSwitch().setOnUserCheckedChangeListener(new a0(this));
        this.Q.f86589c.getActionSwitch().setOnUserCheckedChangeListener(new b0(this));
        this.Q.f86588b.getActionSwitch().setOnUserCheckedChangeListener(new c0(this));
        this.Q.f86595i.setOnClickListener(new d0(this));
        this.Q.f86591e.getEndIcon().setImageResource(R.drawable.mp_svg_arrow_end);
        this.Q.f86599m.setOnClickListener(new e0(this));
        this.Q.f86591e.getContent().setMaxLines(Integer.MAX_VALUE);
        this.Q.f86588b.getContent().setMaxLines(Integer.MAX_VALUE);
        this.Q.f86589c.getContent().setMaxLines(Integer.MAX_VALUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E2() {
        return getString(R.string.antivirus_tm_support_by);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(f fVar) {
        this.S.g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2() {
        this.S.g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(CompoundButton compoundButton, boolean z10, boolean z11) {
        sk.c.k().v("CategoryButtonClicks", "ActionSecurity", a.c.Z2);
        if (z11) {
            this.S.r(this.Q.f86591e.getActionSwitch().isChecked(), this.Q.f86589c.getActionSwitch().isChecked(), this.Q.f86588b.getActionSwitch().isChecked());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(CompoundButton compoundButton, boolean z10, boolean z11) {
        sk.c.k().v("CategoryButtonClicks", "ActionSecurity", a.c.f59332a3);
        if (z11) {
            this.S.r(this.Q.f86591e.getActionSwitch().isChecked(), this.Q.f86589c.getActionSwitch().isChecked(), this.Q.f86588b.getActionSwitch().isChecked());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        sk.c.k().v("CategoryButtonClicks", "ActionSecurity", a.c.f59339b3);
        if (z11) {
            this.S.r(this.Q.f86591e.getActionSwitch().isChecked(), this.Q.f86589c.getActionSwitch().isChecked(), this.Q.f86588b.getActionSwitch().isChecked());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f59978b1 == null) {
            this.f59978b1 = new c();
        }
        if (!this.f59978b1.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityInfoSettingActivity", "lambda$initView$7", new Object[]{view}))) {
            sk.c.k().u(a.b.f59279f1, a.C0470a.K5);
            O2();
            this.S.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.f59978b1 == null) {
            this.f59978b1 = new c();
        }
        if (!this.f59978b1.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityInfoSettingActivity", "lambda$initView$8", new Object[]{view}))) {
            C2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Boolean bool) {
        if (bool != null) {
            this.Q.f86598l.w();
            if (!bool.booleanValue()) {
                S2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.f59978b1 == null) {
            this.f59978b1 = new c();
        }
        if (!this.f59978b1.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityInfoSettingActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            K1(SecurityWhitelistActivity.class);
        }
    }

    private void O2() {
        this.Q.f86595i.setVisibility(4);
        this.Q.f86596j.setVisibility(0);
        if (this.Z) {
            this.M.post(this.W);
            this.Z = false;
        }
    }

    private void P2() {
        this.S.h().j(this, new u(this));
        this.S.i().j(this, new w(this));
    }

    private void R2(boolean z10, boolean z11, boolean z12) {
        if (this.S.m()) {
            this.Q.f86591e.getActionSwitch().setVisibility(8);
            this.Q.f86591e.getEndIcon().setVisibility(0);
        } else {
            this.Q.f86591e.getActionSwitch().setVisibility(0);
            this.Q.f86591e.getEndIcon().setVisibility(8);
        }
        this.Q.f86591e.getActionSwitch().setChecked(z10);
        this.Q.f86589c.getActionSwitch().setChecked(z11);
        this.Q.f86588b.getActionSwitch().setChecked(z12);
    }

    private void S2() {
        Runnable runnable = this.X;
        if (runnable != null) {
            this.M.removeCallbacks(runnable);
        }
        this.M.postDelayed(this.X, h.V);
    }

    static /* synthetic */ int z2(SecurityInfoSettingActivity securityInfoSettingActivity) {
        int i10 = securityInfoSettingActivity.Y;
        securityInfoSettingActivity.Y = i10 + 1;
        return i10;
    }

    public void Q2(SettingInfoResult settingInfoResult) {
        int i10;
        TPUnderlineButton tPUnderlineButton;
        if (settingInfoResult != null) {
            SettingModulesStatusBean modulesStatus = settingInfoResult.getModulesStatus();
            R2(modulesStatus.isMaliciousSitesBlocking(), modulesStatus.isIntrusionPreventionSystem(), modulesStatus.isInfectedDevicePreventionBlocking());
            if (!this.S.l()) {
                SettingDatabaseUpdateBean dbUpdate = settingInfoResult.getDbUpdate();
                if (!dbUpdate.isUpdating()) {
                    this.M.removeCallbacks(this.W);
                    this.M.removeCallbacks(this.X);
                    this.Q.f86596j.setVisibility(8);
                    if (this.S.k()) {
                        tPUnderlineButton = this.Q.f86595i;
                        i10 = 0;
                    } else {
                        tPUnderlineButton = this.Q.f86595i;
                        i10 = 4;
                    }
                    tPUnderlineButton.setVisibility(i10);
                    Timestamp timestamp = new Timestamp(dbUpdate.getCheckedTime() * 1000);
                    this.Q.f86597k.setText(getString(R.string.security_database_updated) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jk.a.T(timestamp) + AppInfo.f17638o + jk.a.Z(timestamp) + b.f17338h);
                    this.Z = true;
                    return;
                }
                O2();
                S2();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        TPTwoLineItemView tPTwoLineItemView;
        x xVar;
        this.S = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        P2();
        this.S.g();
        if (this.S.m()) {
            this.S.j();
            tPTwoLineItemView = this.Q.f86591e;
            xVar = new x(this);
        } else {
            tPTwoLineItemView = this.Q.f86591e;
            xVar = null;
        }
        tPTwoLineItemView.setOnClickListener(xVar);
        this.Q.f86593g.setVisibility(this.S.l() ? 8 : 0);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        y5 c10 = y5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        D2();
        g.g(this.Q.f86599m).r(new v(this));
    }
}
