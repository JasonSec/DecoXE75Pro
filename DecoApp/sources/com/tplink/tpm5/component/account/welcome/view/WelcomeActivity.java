package com.tplink.tpm5.component.account.welcome.view;

import android.app.NotificationManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.w0;
import com.tplink.apps.design.media.z;
import com.tplink.apps.design.view.CommonWebActivity;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.b;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.iac.g;
import com.tplink.tpm5.component.account.login.view.CreateIdActivity;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.login.view.RegionCodeConfirmFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.AppLaunchTrace;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.o7;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;
import sb.c;
import sf.h;

public class WelcomeActivity extends BaseActivity {
    private static final String V1 = "pag/welcome/welcome_common_landscape.pag";

    /* renamed from: y1  reason: collision with root package name */
    private static final String f59048y1 = "pag/welcome/welcome_common.pag";
    private boolean Q;
    private boolean S;
    private boolean W;
    private Integer X;
    private boolean Y;
    private String Z = f59048y1;

    /* renamed from: b1  reason: collision with root package name */
    private View f59049b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private h f59050i1;

    /* renamed from: v1  reason: collision with root package name */
    private o7 f59051v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f59052x1;

    private SpannableString K2() {
        return d.H().w(this, R.string.login_agree_app_tip, getString(R.string.about_item_title_terms), getString(R.string.about_item_title_privacy), true, R.color.tpds_color_primary_highcontrast, R.color.tpds_color_primary_highcontrast, new n(this), new o(this));
    }

    private SpannableString L2() {
        return d.H().p(this, R.string.login_agree_user_experience_tip, getString(R.string.user_experience_title), true, R.color.tpds_color_primary_highcontrast, R.color.tpds_color_primary_highcontrast, new a(this));
    }

    private void M2(String str, String str2) {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", str);
        intent.putExtra("url", str2);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    /* renamed from: N2 */
    public void l3(boolean z10) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(67108864);
        Bundle extras = (getIntent() == null || getIntent().getExtras() == null) ? null : getIntent().getExtras();
        if (z10 && extras == null) {
            extras = new Bundle();
        }
        if (z10) {
            extras.putBoolean("is_go_to_network_list", true);
        }
        if (extras != null) {
            intent.putExtras(extras);
        }
        if (!(getIntent() == null || getIntent().getData() == null)) {
            intent.setData(getIntent().getData());
        }
        startActivity(intent);
        finish();
    }

    private void O2() {
        Intent intent = new Intent(this, CommonWebActivity.class);
        intent.putExtra("toolbar_title", getString(R.string.user_experience_title));
        intent.putExtra("url", b.X);
        startActivity(intent);
    }

    private void P2() {
        boolean z10 = true;
        if (getIntent() != null) {
            z10 = getIntent().getBooleanExtra("auto_goto_login", true);
        }
        if (this.f59050i1.s() && z10) {
            Intent intent = new Intent(this, LoginActivity.class);
            if (!(getIntent() == null || getIntent().getExtras() == null)) {
                intent.putExtras(getIntent().getExtras());
            }
            if (!(getIntent() == null || getIntent().getData() == null)) {
                intent.setData(getIntent().getData());
            }
            startActivity(intent);
        }
        v3();
        this.f59051v1.f84115n.setVisibility(8);
        this.f59051v1.f84114m.setVisibility(0);
        this.f59051v1.f84109h.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void Q2(Integer num) {
        this.X = num;
        this.W = true;
        if (num != null) {
            int intValue = num.intValue();
            if (intValue != 0) {
                if (intValue == 1) {
                    P2();
                } else if (intValue == 2) {
                    q3(true);
                }
            } else if (this.S) {
                q3(false);
            }
        }
    }

    private void R2() {
        if (!z.B(this)) {
            this.f59050i1.j();
        }
    }

    private void S2() {
        e eVar;
        TextView textView;
        this.f59051v1.f84116o.setVisibility(0);
        this.f59051v1.f84120s.setVisibility(0);
        if (this.f59050i1.y()) {
            this.f59051v1.f84117p.setVisibility(0);
            this.f59051v1.f84118q.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f59051v1.f84116o.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.f59051v1.f84118q.getLayoutParams();
            layoutParams.width = a.b(this, 110.0f);
            layoutParams.height = a.b(this, 40.0f);
            layoutParams2.width = a.b(this, 110.0f);
            layoutParams2.height = a.b(this, 40.0f);
            this.f59051v1.f84116o.setLayoutParams(layoutParams);
            this.f59051v1.f84118q.setLayoutParams(layoutParams2);
        } else {
            this.f59051v1.f84117p.setVisibility(8);
            this.f59051v1.f84118q.setVisibility(8);
            ViewGroup.LayoutParams layoutParams3 = this.f59051v1.f84116o.getLayoutParams();
            layoutParams3.width = a.b(this, 150.0f);
            layoutParams3.height = a.b(this, 56.0f);
            this.f59051v1.f84116o.setLayoutParams(layoutParams3);
        }
        s3();
        if (this.Q) {
            g.C(this, new t(this));
        } else {
            v3();
            this.f59051v1.f84115n.setVisibility(0);
            this.f59051v1.f84114m.setVisibility(8);
            this.f59051v1.f84109h.setVisibility(0);
        }
        this.f59051v1.f84103b.setOnClickListener(new c(this));
        this.f59051v1.f84105d.setText(K2());
        this.f59051v1.f84105d.setMovementMethod(d.H().I());
        this.f59051v1.f84122u.setText(L2());
        this.f59051v1.f84122u.setMovementMethod(d.H().I());
        if (com.tplink.design.util.accessibility.g.q(this)) {
            eVar = null;
            this.f59051v1.f84105d.setOnClickListener((View.OnClickListener) null);
            textView = this.f59051v1.f84122u;
        } else {
            this.f59051v1.f84105d.setOnClickListener(new d(this));
            textView = this.f59051v1.f84122u;
            eVar = new e(this);
        }
        textView.setOnClickListener(eVar);
        this.f59051v1.f84104c.setOnCheckedChangeListener(new f(this));
        o7 o7Var = this.f59051v1;
        o7Var.f84111j.setEnabled(o7Var.f84104c.isChecked());
        this.f59051v1.f84111j.setOnClickListener(new g(this));
        this.f59051v1.f84113l.setOnClickListener(new h(this));
        this.f59051v1.f84112k.setOnClickListener(new i(this));
        this.f59051v1.f84110i.setOnClickListener(new j(this));
        if (this.Y) {
            v3();
            this.f59051v1.f84115n.setVisibility(8);
            this.f59051v1.f84114m.setVisibility(0);
            this.f59051v1.f84109h.setVisibility(0);
            R2();
        }
        Q2(this.f59050i1.n().f());
        com.tplink.design.util.accessibility.g.g(this.f59051v1.f84104c).i(new k(this)).r(new u(this));
        com.tplink.design.util.accessibility.g.g(this.f59051v1.f84121t).i(new v(this)).r(new w(this));
        com.tplink.design.util.accessibility.g.g(this.f59051v1.f84111j).h(new b(this));
    }

    private void T2() {
        h hVar = this.f59050i1;
        if (hVar != null) {
            hVar.x(this);
        }
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        M2(getString(R.string.about_item_title_terms), b.V);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        M2(getString(R.string.about_item_title_privacy), b.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        O2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2() {
        Integer num;
        this.S = true;
        if (!this.W || (num = this.X) == null) {
            g.j();
        } else {
            Q2(num);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$1", new Object[]{view}))) {
            Q1("tplink://modular.platform/feature/account/accessibility");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Z2() {
        return com.tplink.design.util.accessibility.g.s(getString(R.string.account_login_accept_privacy_policy), getString(R.string.common_required));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean a3() {
        return Boolean.valueOf(this.f59051v1.f84121t.isChecked());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b3() {
        return getString(R.string.welcome_ueip_label);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3() {
        return this.f59051v1.f84111j.isEnabled() ? "" : getString(R.string.welcome_continue_disable_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$2", new Object[]{view}))) {
            this.f59051v1.f84104c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$3", new Object[]{view}))) {
            this.f59051v1.f84121t.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(CompoundButton compoundButton, boolean z10) {
        this.f59051v1.f84111j.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$5", new Object[]{view}))) {
            this.f59050i1.l(true, this.f59051v1.f84121t.isChecked());
            sk.c.k().j(this.f59051v1.f84121t.isChecked());
            v3();
            this.f59051v1.f84114m.setVisibility(0);
            this.f59051v1.f84115n.setVisibility(8);
            this.f59051v1.f84109h.setVisibility(0);
            R2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$6", new Object[]{view}))) {
            this.f59050i1.l(false, false);
            sk.c.k().j(false);
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$7", new Object[]{view}))) {
            startActivity(new Intent(this, CreateIdActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        if (this.f59052x1 == null) {
            this.f59052x1 = new c();
        }
        if (!this.f59052x1.b(sb.d.b("com/tplink/tpm5/component/account/welcome/view/WelcomeActivity", "lambda$initStartupView$8", new Object[]{view}))) {
            startActivity(new Intent(this, LoginActivity.class));
            p.t().o0(B1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean k3() {
        return Boolean.valueOf(this.f59051v1.f84104c.isChecked());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(Boolean bool) {
        if (bool == null || !bool.booleanValue() || !this.f59050i1.v()) {
            this.Y = false;
            P2();
            return;
        }
        this.f59050i1.E();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(Boolean bool) {
        if (!this.f59050i1.w()) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3() {
        this.f59050i1.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            new z.a(this).c(new m(this)).a();
        }
    }

    private void q3(boolean z10) {
        if (this.f59050i1.u()) {
            l3(z10);
        } else {
            u3(z10);
        }
    }

    private void r3() {
        if (this.f59051v1.getRoot().indexOfChild(this.f59049b1) == -1) {
            this.f59049b1 = new View(this);
            if (Build.VERSION.SDK_INT != 29 || !ExtensionsKt.N(this)) {
                this.f59049b1.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ContextCompat.getColor(this, R.color.transparent), ContextCompat.getColor(this, R.color.welcome_bg_color)}));
            } else {
                this.f59049b1.setBackgroundResource(R.color.tpds_color_background);
            }
            ConstraintLayout.b bVar = new ConstraintLayout.b(-1, getResources().getDimensionPixelSize(R.dimen.tpds_all_dp_10));
            bVar.f7597i = this.f59051v1.f84119r.getId();
            this.f59051v1.getRoot().addView(this.f59049b1, bVar);
        }
    }

    private void s3() {
        if (!ExtensionsKt.N(this)) {
            this.f59051v1.f84108g.setVisibility(8);
            this.f59051v1.f84119r.setVisibility(0);
            r3();
            this.f59051v1.f84119r.setScaleMode(3);
            this.f59051v1.f84119r.setComposition(PAGFile.Load(getResources().getAssets(), this.Z));
            this.f59051v1.f84119r.setRepeatCount(0);
            this.f59051v1.f84119r.play();
        }
    }

    private void t3() {
        int i10;
        View view;
        if (Build.VERSION.SDK_INT != 29 || !ExtensionsKt.N(this)) {
            this.f59051v1.getRoot().setBackgroundResource(R.drawable.layer_welcome_bg);
            this.f59051v1.f84108g.setBackgroundResource(R.drawable.bitmap_ill_welcome_home_bg);
            view = this.f59051v1.f84109h;
            i10 = R.drawable.shape_welcome_bottom_bg;
        } else {
            ConstraintLayout b10 = this.f59051v1.getRoot();
            i10 = R.color.tpds_color_background;
            b10.setBackgroundResource(R.color.tpds_color_background);
            this.f59051v1.f84108g.setBackgroundResource(R.color.tpds_color_background);
            view = this.f59051v1.f84109h;
        }
        view.setBackgroundResource(i10);
    }

    private void u3(boolean z10) {
        RegionCodeConfirmFragment regionCodeConfirmFragment = new RegionCodeConfirmFragment();
        regionCodeConfirmFragment.show(B0(), RegionCodeConfirmFragment.class.getName());
        regionCodeConfirmFragment.C3(new s(this, z10));
    }

    private void v3() {
        this.f59051v1.f84119r.setVisibility(8);
        this.f59051v1.f84108g.setVisibility(0);
        this.f59051v1.getRoot().removeView(this.f59049b1);
    }

    private void w3() {
        this.f59050i1.p().j(this, new l(this));
        this.f59050i1.n().j(this, new p(this));
        this.f59050i1.m().j(this, new q(this));
        this.f59050i1.o().j(this, new r(this));
    }

    private void x3() {
        p.t().o(AppLaunchTrace.EVENT_LAUNCH);
    }

    private void y3() {
        if (this.f59050i1.y()) {
            this.f59051v1.f84117p.setVisibility(0);
            this.f59051v1.f84118q.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f59051v1.f84116o.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.f59051v1.f84118q.getLayoutParams();
            layoutParams.width = a.b(this, 110.0f);
            layoutParams.height = a.b(this, 40.0f);
            layoutParams2.width = a.b(this, 110.0f);
            layoutParams2.height = a.b(this, 40.0f);
            this.f59051v1.f84116o.setLayoutParams(layoutParams);
            this.f59051v1.f84118q.setLayoutParams(layoutParams2);
            return;
        }
        this.f59051v1.f84117p.setVisibility(8);
        this.f59051v1.f84118q.setVisibility(8);
        ViewGroup.LayoutParams layoutParams3 = this.f59051v1.f84116o.getLayoutParams();
        layoutParams3.width = a.b(this, 150.0f);
        layoutParams3.height = a.b(this, 56.0f);
        this.f59051v1.f84116o.setLayoutParams(layoutParams3);
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return a.d.f59492b;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f59050i1 = (h) new w0(this).a(h.class);
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
        this.f59050i1.t();
        this.Q = this.f59050i1.v();
        T2();
        w3();
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        String str;
        super.onConfigurationChanged(configuration);
        int i10 = configuration.orientation;
        if (i10 == 1) {
            str = f59048y1;
        } else {
            if (i10 == 2) {
                str = V1;
            }
            T2();
        }
        this.Z = str;
        T2();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        t3();
        if (this.Q && this.f59050i1.p().f() == null) {
            this.f59050i1.G();
        } else if (Boolean.FALSE.equals(this.f59050i1.p().f())) {
            v3();
            this.f59051v1.f84115n.setVisibility(8);
            this.f59051v1.f84114m.setVisibility(0);
            this.f59051v1.f84109h.setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.f59051v1.f84119r.stop();
        this.f59051v1.f84119r.freeCache();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        String str;
        x3();
        o7 c10 = o7.c(getLayoutInflater());
        this.f59051v1 = c10;
        setContentView((View) c10.getRoot());
        int i10 = getResources().getConfiguration().orientation;
        if (i10 == 1) {
            str = f59048y1;
        } else {
            if (i10 == 2) {
                str = V1;
            }
            ExtensionsKt.f0(this);
        }
        this.Z = str;
        ExtensionsKt.f0(this);
    }
}
