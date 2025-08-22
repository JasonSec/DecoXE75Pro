package com.tplink.tpm5.component.appwidget.parentcontrol.config;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.appwidget.i;
import com.tplink.tpm5.component.appwidget.parentcontrol.normal.ParentControlProvider;
import com.tplink.tpm5.component.appwidget.parentcontrol.small.ParentControlSmallProvider;
import gk.a5;
import java.util.List;
import nk.b;
import sb.c;
import sb.d;
import td.a;
import z3.f;

public class ParentControlProfileSelectActivity extends BaseActivity {
    private a5 Q;
    private u S;
    private w W;
    private a X;
    private int Y = 0;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private c f60186b1;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(f fVar) {
        this.S.R();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.f60186b1 == null) {
            this.f60186b1 = new c();
        }
        if (!this.f60186b1.b(d.b("com/tplink/tpm5/component/appwidget/parentcontrol/config/ParentControlProfileSelectActivity", "lambda$initView$3", new Object[]{view}))) {
            u2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f60186b1 == null) {
            this.f60186b1 = new c();
        }
        if (!this.f60186b1.b(d.b("com/tplink/tpm5/component/appwidget/parentcontrol/config/ParentControlProfileSelectActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.Z) {
                this.Q.f80434f.setVisibility(8);
                this.Q.f80435g.setVisibility(0);
                this.Q.f80430b.setVisibility(0);
                this.S.w();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(i.H, true);
            i.r(this, bundle);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(List list) {
        this.Q.f80435g.w();
        if (list == null || list.isEmpty()) {
            this.Q.f80434f.setVisibility(0);
            this.Q.f80435g.setVisibility(8);
            this.Q.f80430b.setVisibility(8);
            this.Z = false;
            return;
        }
        this.Q.f80434f.setVisibility(8);
        this.Q.f80435g.setVisibility(0);
        this.Q.f80430b.setVisibility(0);
        this.W.i(list);
    }

    private void E2() {
        this.S.t().j(this, new b(this));
        this.S.v().j(this, new c(this));
    }

    private void F2() {
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.Y);
        setResult(0, intent);
    }

    private void u2() {
        a aVar = this.X;
        if (aVar == null) {
            b.D(getString(R.string.widget_parent_control_bind_profile), this.Q.getRoot());
            return;
        }
        this.S.S(this.Y, aVar.b());
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.Y);
        setResult(-1, intent);
        this.S.T(this.Y, true);
        i.e(this, new ComponentName(this, ParentControlProvider.class));
        i.e(this, new ComponentName(this, ParentControlSmallProvider.class));
        finish();
    }

    /* access modifiers changed from: private */
    public void v2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null);
        } else if (bool.booleanValue()) {
            this.M.postDelayed(new d(this), 300);
            this.Q.f80433e.setBlankLabel((int) R.string.widget_parent_control_create_profile);
            this.Q.f80432d.setText(R.string.parental_control_create_profile);
        } else {
            com.tplink.design.dialog.b.d();
            this.Q.f80433e.setBlankLabel((int) R.string.dashboard_network_reacquire_network_failed);
            this.Q.f80432d.setText(R.string.common_tap_to_retry);
            this.Z = true;
            this.Q.f80434f.setVisibility(0);
            this.Q.f80435g.setVisibility(8);
            this.Q.f80430b.setVisibility(8);
        }
    }

    private void w2() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i10 = extras.getInt("appWidgetId", 0);
            this.Y = i10;
            a.d("pc_widget_id:", Integer.valueOf(i10));
            if (this.Y != 0) {
                return;
            }
        }
        b.D(getString(R.string.device_isp_status_bind_failed_title), this.Q.getRoot());
        finish();
    }

    private void x2() {
        if (this.S.z()) {
            l2(R.string.widget_parent_control_bind_title);
            i2(R.drawable.mp_svg_nav_cross);
            k2(R.string.talkback_close);
            w wVar = new w();
            this.W = wVar;
            this.Q.f80436h.setAdapter(wVar);
            this.W.j(new e(this));
            this.Q.f80435g.P(new f(this));
            this.Q.f80430b.setOnClickListener(new g(this));
            this.Q.f80432d.setOnClickListener(new h(this));
            return;
        }
        Intent intent = new Intent(this, WelcomeActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2() {
        com.tplink.design.dialog.b.d();
        this.Q.f80435g.n0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f60186b1 == null) {
            this.f60186b1 = new c();
        }
        if (!this.f60186b1.b(d.b("com/tplink/tpm5/component/appwidget/parentcontrol/config/ParentControlProfileSelectActivity", "lambda$initView$1", new Object[]{view}))) {
            this.X = (a) view.getTag();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (u) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(u.class);
        x2();
        E2();
        this.S.w();
    }

    public void onBackPressed() {
        if (this.S != null) {
            F2();
            this.S.T(this.Y, false);
        }
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        this.Q = a5.c(getLayoutInflater());
        w2();
        F2();
        setContentView((View) this.Q.getRoot());
    }
}
