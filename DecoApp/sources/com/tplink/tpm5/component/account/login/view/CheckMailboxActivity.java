package com.tplink.tpm5.component.account.login.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.design.media.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.SignUpAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.functionusage.RegisterUsageLabel;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.spannable.d;
import gk.wq;
import gk.x0;
import kotlin.d1;
import of.w;
import org.jetbrains.annotations.Nullable;

public class CheckMailboxActivity extends BaseActivity {

    /* renamed from: b2  reason: collision with root package name */
    public static final int f58553b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f58554i2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    private static sb.c f58555v2;
    private String Q = "";
    private int S = -1;
    private sb.c V1;
    /* access modifiers changed from: private */
    public int W;
    /* access modifiers changed from: private */
    public Runnable X;
    private boolean Y = false;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private String f58556b1;

    /* renamed from: i1  reason: collision with root package name */
    private w f58557i1;
    /* access modifiers changed from: private */

    /* renamed from: v1  reason: collision with root package name */
    public x0 f58558v1;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public int f58559x1 = 9;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public Runnable f58560y1;

    private class b implements Runnable {
        private b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String d() {
            return CheckMailboxActivity.this.getString(R.string.account_login_activated_and_login);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String e() {
            CheckMailboxActivity checkMailboxActivity = CheckMailboxActivity.this;
            return g.s(CheckMailboxActivity.this.getString(R.string.account_login_activated_and_login), checkMailboxActivity.getString(R.string.account_login_available_in_seconds, new Object[]{Integer.valueOf(checkMailboxActivity.f58559x1)}));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ String f() {
            CheckMailboxActivity checkMailboxActivity = CheckMailboxActivity.this;
            return g.s(CheckMailboxActivity.this.getString(R.string.account_login_activated_and_login), checkMailboxActivity.getString(R.string.account_login_available_in_second, new Object[]{Integer.valueOf(checkMailboxActivity.f58559x1)}));
        }

        public void run() {
            g7.b bVar;
            CheckMailboxActivity.R2(CheckMailboxActivity.this);
            if (CheckMailboxActivity.this.f58559x1 < 1) {
                g.g(CheckMailboxActivity.this.f58558v1.f86317c).r(new z0(this));
                CheckMailboxActivity.this.f58558v1.f86317c.setEnabled(true);
                CheckMailboxActivity.this.z1().removeCallbacks(CheckMailboxActivity.this.f58560y1);
                return;
            }
            if (CheckMailboxActivity.this.f58559x1 > 1) {
                g.g(CheckMailboxActivity.this.f58558v1.f86317c).r(new a1(this));
                bVar = CheckMailboxActivity.this.z1();
            } else {
                g.g(CheckMailboxActivity.this.f58558v1.f86317c).r(new b1(this));
                bVar = CheckMailboxActivity.this.z1();
            }
            bVar.postDelayed(CheckMailboxActivity.this.f58560y1, 1000);
        }
    }

    private class c implements Runnable {
        private c() {
        }

        public void run() {
            CheckMailboxActivity.K2(CheckMailboxActivity.this);
            if (CheckMailboxActivity.this.W < 1) {
                CheckMailboxActivity.this.f58558v1.f86323i.setText(CheckMailboxActivity.this.V2());
                CheckMailboxActivity.this.z1().removeCallbacks(CheckMailboxActivity.this.X);
                if (g.q(CheckMailboxActivity.this)) {
                    CheckMailboxActivity.this.f58558v1.f86323i.setEnabled(true);
                    return;
                }
                return;
            }
            String format = String.format(CheckMailboxActivity.this.getString(R.string.send_timer_tip), new Object[]{Integer.valueOf(CheckMailboxActivity.this.W)});
            CheckMailboxActivity.this.f58558v1.f86323i.setText(String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{CheckMailboxActivity.this.getString(R.string.account_mailbox_not_reveive_email_notice), format}));
            CheckMailboxActivity.this.z1().postDelayed(CheckMailboxActivity.this.X, 1000);
            if (g.q(CheckMailboxActivity.this)) {
                CheckMailboxActivity.this.f58558v1.f86323i.setEnabled(false);
            }
        }
    }

    static /* synthetic */ int K2(CheckMailboxActivity checkMailboxActivity) {
        int i10 = checkMailboxActivity.W;
        checkMailboxActivity.W = i10 - 1;
        return i10;
    }

    static /* synthetic */ int R2(CheckMailboxActivity checkMailboxActivity) {
        int i10 = checkMailboxActivity.f58559x1;
        checkMailboxActivity.f58559x1 = i10 - 1;
        return i10;
    }

    private void T2() {
        if (z.B(this)) {
            this.f58558v1.f86317c.setInProgress(false);
            X2();
            return;
        }
        this.f58557i1.j();
    }

    private void U2() {
        String stringExtra = getIntent().getStringExtra(m3.f58657b);
        this.Q = stringExtra;
        if (stringExtra == null) {
            this.Q = "";
        }
        this.Z = getIntent().getBooleanExtra(m3.f58660e, false);
        this.S = getIntent().getIntExtra(m3.f58658c, 1);
        this.f58556b1 = getIntent().getStringExtra(m3.f58661f);
    }

    /* access modifiers changed from: private */
    public SpannableString V2() {
        return d.H().p(this, R.string.email_reset_resend_tip, getString(R.string.signup_check_mailbox_resend), true, nk.b.r(this), nk.b.u(this), new g0(this));
    }

    private String W2() {
        String str = this.Q;
        return (str == null || str.isEmpty()) ? "" : xd.a.r(this.Q.toLowerCase());
    }

    /* access modifiers changed from: private */
    public void X2() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.putExtra(m3.f58657b, this.Q);
        startActivity(intent);
        p.t().o0(B1());
        finish();
    }

    private void Y2() {
        i2(R.drawable.mp_svg_nav_cross);
        k2(R.string.talkback_close);
        this.f58558v1.f86320f.setText(this.Q.trim());
        this.X = new c();
        s3();
        this.f58558v1.f86323i.setMovementMethod(d.H().I());
        int i10 = this.S;
        if (1 == i10) {
            this.f58558v1.f86316b.setText(R.string.account_activate_title);
            this.f58558v1.f86321g.setText(R.string.account_activate_mailbox_notice_1_hour);
            this.f58558v1.f86317c.setDefaultText((int) R.string.account_mailbox_activate_action);
            this.f58558v1.f86317c.setEnabled(false);
            this.f58558v1.f86318d.setVisibility(0);
            this.f58560y1 = new b();
            z1().postDelayed(this.f58560y1, 1000);
        } else if (2 == i10) {
            this.f58558v1.f86316b.setText(R.string.signup_check_mailbox);
            this.f58558v1.f86321g.setText(R.string.account_reset_mailbox_notice);
            this.f58558v1.f86317c.setDefaultText((int) R.string.email_reset_finished);
            this.f58558v1.f86317c.setEnabled(true);
            this.f58558v1.f86318d.setVisibility(8);
        }
        this.f58558v1.f86317c.setOnClickListener(new t0(this));
        this.f58558v1.f86318d.setOnClickListener(new u0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        r3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/CheckMailboxActivity", "lambda$initView$3", new Object[]{view}))) {
            int i10 = this.S;
            if (1 == i10) {
                sk.c.k().v(a.b.f59262a, a.C0470a.f59164m, rd.b.a().z(new RegisterUsageLabel(W2())));
                this.f58557i1.i(this.Q);
                sk.c.k().v(a.b.f59325y0, a.C0470a.P3, new SignUpAnalysisBean(Boolean.valueOf(this.Z), this.f58556b1).toString());
            } else if (2 == i10) {
                sk.c.k().v("CategoryButtonClicks", a.C0470a.f59086b0, a.c.f59387j2);
                Intent intent = new Intent();
                intent.putExtra(m3.f58656a, this.Q.trim());
                setResult(-1, intent);
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/CheckMailboxActivity", "lambda$initView$4", new Object[]{view}))) {
            w3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c3(wq wqVar) {
        return g.s(getString(R.string.account_login_num_of_total, new Object[]{1, 4}), wqVar.f86273f.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String d3(wq wqVar) {
        return g.s(getString(R.string.account_login_num_of_total, new Object[]{2, 4}), wqVar.f86277j.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e3(wq wqVar) {
        return g.s(getString(R.string.account_login_num_of_total, new Object[]{3, 4}), wqVar.f86275h.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f3(wq wqVar) {
        return g.s(getString(R.string.account_login_num_of_total, new Object[]{4, 4}), wqVar.f86271d.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(TPModalBottomSheet tPModalBottomSheet, View view) {
        wq a10 = wq.a(view);
        a10.f86269b.setOnClickListener(new k0(tPModalBottomSheet));
        a10.f86270c.setOnClickListener(new l0(this));
        g.g(a10.f86273f).r(new m0(this, a10));
        g.g(a10.f86277j).r(new n0(this, a10));
        g.g(a10.f86275h).r(new o0(this, a10));
        g.g(a10.f86271d).r(new p0(this, a10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void h3(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f58555v2 == null) {
            f58555v2 = new sb.c();
        }
        if (!f58555v2.b(sb.d.b("com/tplink/tpm5/component/account/login/view/CheckMailboxActivity", "lambda$showProblemDlg$8", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/CheckMailboxActivity", "lambda$showProblemDlg$9", new Object[]{view}))) {
            Intent intent = new Intent(this, CommonWebActivity.class);
            intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1127/?app=deco");
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        FeedBackWebActivity.g4(this);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k3() {
        return g.s(this.f58558v1.f86324j.getText().toString(), this.f58558v1.f86320f.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        if (this.V1 == null) {
            this.V1 = new sb.c();
        }
        if (!this.V1.b(sb.d.b("com/tplink/tpm5/component/account/login/view/CheckMailboxActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            r3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 m3(View view, f0 f0Var) {
        f0Var.Z0(Button.class.getName());
        f0Var.O1(q3());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            nk.b.D(getString(R.string.signup_check_mailbox_activate_send_fail), this.f58558v1.getRoot());
        } else if (bool == null) {
            t3();
        } else {
            return;
        }
        this.f58558v1.f86323i.setText(V2());
        z1().removeCallbacks(this.X);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3() {
        this.f58557i1.x();
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(Boolean bool) {
        this.f58558v1.f86317c.setInProgress(false);
        if (Boolean.TRUE.equals(bool)) {
            new z.a(this).b(new v0(this)).c(new w0(this)).a();
        } else {
            X2();
        }
    }

    @NonNull
    private String q3() {
        String str;
        String charSequence = this.f58558v1.f86323i.getText().toString();
        if (charSequence.contains("(") || charSequence.contains(")")) {
            int i10 = this.W;
            Object[] objArr = new Object[1];
            if (i10 == 1) {
                objArr[0] = Integer.valueOf(i10);
                str = getString(R.string.account_login_available_in_second, objArr);
            } else {
                objArr[0] = Integer.valueOf(i10);
                str = getString(R.string.account_login_available_in_seconds, objArr);
            }
            return g.s(getString(R.string.account_mailbox_not_reveive_email_notice), getString(R.string.account_resend_email), str);
        }
        return g.s(getString(R.string.account_mailbox_not_reveive_email_notice), getString(R.string.account_resend_email));
    }

    private void r3() {
        s3();
        int i10 = this.S;
        if (1 == i10) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.Z, a.c.f59351d2);
            this.f58557i1.v(this.Q);
        } else if (2 == i10) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59086b0, a.c.f59381i2);
            sk.c.k().u(a.b.f59265b, a.C0470a.f59213t);
            this.f58557i1.w(this.Q);
        }
    }

    private void s3() {
        this.W = 59;
        String format = String.format(getString(R.string.send_timer_tip), new Object[]{Integer.valueOf(this.W)});
        this.f58558v1.f86323i.setText(String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{getString(R.string.account_mailbox_not_reveive_email_notice), format}));
        z1().postDelayed(this.X, 1000);
    }

    private void t3() {
        if (!this.Y) {
            com.tplink.design.dialog.b.u(this, Integer.valueOf(R.string.account_activated_notice), (CharSequence) null);
        }
    }

    private void u3() {
        new x2.b(this).m(R.string.account_mailbox_inactivate_notice).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void v3(Integer num) {
        boolean z10 = true;
        if (num == null) {
            this.Y = true;
            this.f58558v1.f86317c.setInProgress(true);
            return;
        }
        TPIndeterminateProgressButton tPIndeterminateProgressButton = this.f58558v1.f86317c;
        if (num.intValue() != -20623) {
            z10 = false;
        }
        tPIndeterminateProgressButton.setInProgress(z10);
        int intValue = num.intValue();
        if (intValue == -21002) {
            x3();
        } else if (intValue == -20623) {
            T2();
        } else if (intValue != -20602) {
            nk.b.D(getString(intValue != -20600 ? R.string.login_failed_to_login : R.string.cloud_account_not_exist_message), this.f58558v1.getRoot());
        } else {
            u3();
        }
        this.Y = false;
    }

    private void w3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_help).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).G(R.string.trouble_shooting_having_problems).f(R.layout.sheet_not_receive_email_problem).g(new i0(this)).L(B0(), "problem_dialog");
    }

    private void x3() {
        androidx.appcompat.app.c a10 = new x2.b(this).n(d.H().p(this, R.string.login_cloud_v2_email_resend_reach_limit, getString(R.string.common_technical_support), true, nk.b.r(this), nk.b.u(this), new j0(this))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(d.H().I());
        }
    }

    private void y3() {
        this.f58557i1.l().j(this, new q0(this));
        this.f58557i1.k().j(this, new r0(this));
        this.f58557i1.n().j(this, new s0(this));
    }

    /* access modifiers changed from: protected */
    public String B1() {
        int i10 = this.S;
        return 1 == i10 ? a.d.f59498c : 2 == i10 ? a.d.f59516f : super.B1();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f58557i1 = (w) new w0(this).a(w.class);
        y3();
        g.g(this.f58558v1.f86316b).t();
        g.g(this.f58558v1.f86319e).r(new x0(this));
        if (g.q(this)) {
            this.f58558v1.f86323i.setOnClickListener(new y0(this));
        }
        g.g(this.f58558v1.f86323i).o(new h0(this));
    }

    public void onBackPressed() {
        sk.c k10;
        String str;
        String str2;
        int i10 = this.S;
        if (i10 == 1) {
            k10 = sk.c.k();
            str = a.C0470a.Z;
            str2 = a.c.f59357e2;
        } else {
            if (i10 == 2) {
                k10 = sk.c.k();
                str = a.C0470a.f59086b0;
                str2 = a.c.f59393k2;
            }
            finish();
        }
        k10.v("CategoryButtonClicks", str, str2);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        if (this.X != null) {
            z1().removeCallbacks(this.X);
            this.X = null;
        }
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        x0 c10 = x0.c(getLayoutInflater());
        this.f58558v1 = c10;
        setContentView((View) c10.getRoot());
        U2();
        Y2();
    }
}
