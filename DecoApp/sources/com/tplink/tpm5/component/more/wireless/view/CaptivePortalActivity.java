package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import gk.p0;
import ij.a;
import sb.c;
import sb.d;

public class CaptivePortalActivity extends BaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    public static final String f71072v1 = "time_limit_data";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f71073x1 = "authentication_data";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f71074y1 = "redirect_url_data";
    private MenuItem Q = null;
    private p0 S;
    private a0 W;
    private CaptivePortalBean.LoginPageBean X = null;
    private Integer Y = null;
    private CaptivePortalBean.AuthenticationBean Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private CaptivePortalBean.RedirectUrlBean f71075b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private c f71076i1;

    private void A2(g<Intent> gVar) {
        Intent intent = new Intent(this, CaptivePortalDetailActivity.class);
        intent.putExtra(CaptivePortalDetailActivity.f71080i1, 1);
        intent.putExtra(f71073x1, this.Z);
        gVar.b(intent);
    }

    private void B2(g<Intent> gVar) {
        a aVar = new a();
        aVar.h(this.X);
        aVar.j(getString(R.string.captive_portal_simple_password).equals(this.S.f84312b.getContent().getText().toString()));
        Bundle bundle = new Bundle();
        bundle.putBinder("login_page_bean", aVar);
        Intent intent = new Intent(this, CaptivePortalLoginPageActivity.class);
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    private void C2(g<Intent> gVar) {
        Intent intent = new Intent(this, CaptivePortalDetailActivity.class);
        intent.putExtra(CaptivePortalDetailActivity.f71080i1, 3);
        intent.putExtra(f71074y1, this.f71075b1);
        gVar.b(intent);
    }

    private void D2(g<Intent> gVar) {
        Intent intent = new Intent(this, CaptivePortalDetailActivity.class);
        intent.putExtra(CaptivePortalDetailActivity.f71080i1, 2);
        intent.putExtra(f71072v1, this.Y);
        gVar.b(intent);
    }

    /* access modifiers changed from: private */
    public void E2(Integer num) {
        if (num == null) {
            b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        if (a0.f71678q.equals(num)) {
            b.t(this, Integer.valueOf(R.string.common_succeeded));
        } else {
            nk.b.D(getString(R.string.common_save_failed), this.S.getRoot());
        }
    }

    private void F2() {
        this.S.f84322l.getRoot().setVisibility(this.W.H() ? 0 : 8);
        this.S.f84321k.setActionCheckedChangeListener(new h0(this));
        this.S.f84320j.setOnClickListener(new i0(this, S2()));
        this.S.f84312b.setOnClickListener(new j0(this, P2()));
        this.S.f84319i.setOnClickListener(new k0(this, R2()));
        this.S.f84317g.setOnClickListener(new b0(this, Q2()));
        p.t().l0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.W.H()) {
            this.S.f84321k.getActionSwitch().toggle();
            onPageReadOnly(this.S.getRoot());
            return;
        }
        this.S.f84315e.setVisibility(z10 ? 0 : 8);
        V2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(g gVar, View view) {
        if (this.f71076i1 == null) {
            this.f71076i1 = new c();
        }
        if (!this.f71076i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.W.H()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                D2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(g gVar, View view) {
        if (this.f71076i1 == null) {
            this.f71076i1 = new c();
        }
        if (!this.f71076i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.W.H()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                A2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(g gVar, View view) {
        if (this.f71076i1 == null) {
            this.f71076i1 = new c();
        }
        if (!this.f71076i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.W.H()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                C2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(g gVar, View view) {
        if (this.f71076i1 == null) {
            this.f71076i1 = new c();
        }
        if (!this.f71076i1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.W.H()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                B2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            CaptivePortalBean.AuthenticationBean authenticationBean = (CaptivePortalBean.AuthenticationBean) b10.getSerializableExtra(f71073x1);
            this.Z = authenticationBean;
            this.S.f84312b.setContentText(y2(authenticationBean));
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            this.X = ((a) b10.getExtras().getBinder("login_page_bean")).c();
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            CaptivePortalBean.RedirectUrlBean redirectUrlBean = (CaptivePortalBean.RedirectUrlBean) b10.getSerializableExtra(f71074y1);
            this.f71075b1 = redirectUrlBean;
            this.S.f84319i.setContentText(getString((redirectUrlBean == null || !Boolean.TRUE.equals(redirectUrlBean.getEnable())) ? R.string.common_off : R.string.common_on));
            V2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            Integer num = (Integer) b10.getSerializableExtra(f71072v1);
            this.Y = num;
            this.S.f84320j.setContentText(z2(num));
            V2();
        }
    }

    private g<Intent> P2() {
        return registerForActivityResult(new b.n(), new g0(this));
    }

    private g<Intent> Q2() {
        return registerForActivityResult(new b.n(), new e0(this));
    }

    private g<Intent> R2() {
        return registerForActivityResult(new b.n(), new a0(this));
    }

    private g<Intent> S2() {
        return registerForActivityResult(new b.n(), new f0(this));
    }

    private void T2() {
        this.W.X(this.S.f84321k.I(), this.Y, this.Z, this.f71075b1, this.X);
    }

    /* access modifiers changed from: private */
    public void U2(CaptivePortalBean captivePortalBean) {
        if (captivePortalBean != null) {
            boolean isEnable = captivePortalBean.isEnable();
            this.S.f84321k.setActionChecked(isEnable);
            this.S.f84315e.setVisibility(isEnable ? 0 : 8);
            this.S.f84312b.setContentText(y2(captivePortalBean.getAuthentication()));
            this.S.f84319i.setContentText(getString(captivePortalBean.isRedirectUrlEnable() ? R.string.common_on : R.string.common_off));
            this.Y = captivePortalBean.getTimeLimit();
            this.Z = captivePortalBean.getAuthentication();
            this.f71075b1 = captivePortalBean.getRedirectUrl();
            this.S.f84320j.setContentText(z2(this.Y));
            this.X = captivePortalBean.getLoginPage();
            V2();
        }
    }

    private void V2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    private String y2(CaptivePortalBean.AuthenticationBean authenticationBean) {
        return getString((authenticationBean == null || authenticationBean.getEncryptionType() == null || "none".equals(authenticationBean.getEncryptionType())) ? R.string.wireless_encryption_none : R.string.captive_portal_simple_password);
    }

    private String z2(Integer num) {
        if (num == null || num.intValue() == -1) {
            return getString(R.string.client_duration_always);
        }
        if (num.intValue() / 3600 == 1) {
            return getString(R.string.thermostat_fan_time_hour, new Object[]{1});
        }
        return getString(R.string.thermostat_fan_time_hours, new Object[]{Integer.valueOf(num.intValue() / 3600)});
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.W.G(this.S.f84321k.I(), this.Y, this.Z, this.f71075b1, this.X);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (a0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a0.class);
        l2(R.string.captive_portal_title);
        this.W.v().j(this, new c0(this));
        this.W.C().j(this, new d0(this));
        if (this.W.v().f() == null) {
            this.W.u();
        }
        F2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem item = menu.getItem(0);
        this.Q = item;
        item.setEnabled(false);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        com.tplink.libtputility.platform.a.m(this);
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            T2();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p0 c10 = p0.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
