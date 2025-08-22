package com.tplink.apps.feature.subscription.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.subscription.c;
import com.tplink.apps.feature.subscription.viewmodel.BillingViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.iab.h;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.Nullable;
import pb.b;
import r9.a;

@AndroidEntryPoint
public class BillingActivity extends j0<a> {
    private BillingViewModel S;
    private Fragment W;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(DialogInterface dialogInterface) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        x2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(DialogInterface dialogInterface) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(Boolean bool) {
        T c10 = a.c(getLayoutInflater());
        this.J = c10;
        setContentView((View) c10.getRoot());
        if (!bool.booleanValue()) {
            ((a) this.J).getRoot().setBackgroundResource(b.e.tpds_transparent);
            TPSnackBar.u(getString(c.g.cloud_user_fail_bind_owner), ((a) this.J).getRoot());
            z1().postDelayed(new h(this), 2000);
        } else if (getIntent() == null || !getIntent().getBooleanExtra("bind_without_billing", false)) {
            L2();
        } else {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(String str, Fragment fragment, Boolean bool) {
        if (bool == null) {
            s2();
        } else if (bool.booleanValue()) {
            K2(BillingResultFragment.Y1(false, y2(str)));
        } else {
            K2(fragment);
        }
    }

    private void G2() {
        new x2.b(this).m(u2()).B(c.k.common_bind, new b(this)).r(c.k.common_cancel, new c(this)).d(false).O();
    }

    private void H2() {
        new x2.b(this).J(c.g.home_care_manager_subscribe_title).n(G1(c.g.home_care_manager_subscribe_content_new)).B(c.k.common_got_it_normal, (DialogInterface.OnClickListener) null).y(new d(this)).O();
    }

    private void I2() {
        androidx.appcompat.app.c a10 = new x2.b(this).J(c.g.home_care_manager_subscribe_title).n(com.tplink.apps.extensions.spannable.a.H().r(this, c.g.home_care_subscribe_content_rise, getString(c.g.home_care_subscribe_rise_support_team), true, C1(16842907), C1(b.c.textColorLinkVariant), new f(this))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).y(new g(this)).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
        }
    }

    private void J2() {
        this.S.S().j(this, new e(this));
    }

    private void K2(Fragment fragment) {
        if (fragment != null) {
            Fragment fragment2 = this.W;
            if (fragment2 == null || !fragment2.getClass().equals(fragment.getClass())) {
                td.a.e("hahahahaha", "switchFragment: " + fragment.getClass().getSimpleName());
                f0 u10 = B0().u();
                Fragment fragment3 = this.W;
                if (fragment3 != null) {
                    u10.y(fragment3);
                }
                String canonicalName = fragment.getClass().getCanonicalName();
                if (fragment.isAdded()) {
                    u10.T(fragment);
                } else {
                    u10.g(c.d.billing_fragment_container_fl, fragment, canonicalName);
                }
                this.W = fragment;
                u10.q();
            }
        }
    }

    private void L2() {
        String str;
        int i10;
        String str2;
        String str3;
        String str4;
        if (getIntent() != null) {
            str4 = getIntent().getStringExtra(IacContainerActivity.S);
            String stringExtra = getIntent().getStringExtra("label");
            String stringExtra2 = getIntent().getStringExtra("module");
            int intExtra = getIntent().getIntExtra("extra_idx", 0);
            str = getIntent().getStringExtra("appEntry");
            String str5 = stringExtra2;
            i10 = intExtra;
            str3 = stringExtra;
            str2 = str5;
        } else {
            str4 = null;
            str2 = null;
            str = null;
            i10 = 0;
            str3 = null;
        }
        if (str4 == null) {
            str4 = "homepage";
        }
        String str6 = str4;
        BillingFragment x22 = BillingFragment.x2(str6, (String) null, str3, str2, i10, str);
        K2(x22);
        this.S.j0().j(this, new a(this, str6, x22));
    }

    private boolean s2() {
        if (!this.S.B0()) {
            H2();
            return true;
        } else if (!this.S.y0()) {
            w2();
            return true;
        } else if (this.S.A0()) {
            return false;
        } else {
            G2();
            return true;
        }
    }

    private boolean t2() {
        return !this.S.B0() || !this.S.y0() || !this.S.A0();
    }

    private int u2() {
        return (getIntent() == null || !getIntent().getBooleanExtra("bind_without_billing", false)) ? c.g.homeshield_split_security_bind_title : c.g.homeshield_bind_title_without_billing;
    }

    private String v2() {
        String stringExtra = getIntent() != null ? getIntent().getStringExtra(IacContainerActivity.S) : null;
        return stringExtra == null ? "homepage" : stringExtra;
    }

    private void w2() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("NEED_TO_DASHBOARD", true);
        S1("tplink://modular.platform/feature/account/login", bundle, (Integer) null);
        finish();
    }

    private void x2() {
        Intent intent = new Intent(this, BillingFaqWebActivity.class);
        intent.putExtra("url", "https://www.tp-link.com/contact-rise/?app=deco");
        startActivity(intent);
        finish();
    }

    private boolean y2(String str) {
        return BillingPage.HOME_PAGE_NORTON.equals(str) || BillingPage.NORTON.equals(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(DialogInterface dialogInterface, int i10) {
        this.S.D();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        J2();
        if (this.S.H0()) {
            return;
        }
        if (y2(v2()) || !t2()) {
            L2();
        }
    }

    public void finish() {
        setResult(-1);
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        BillingViewModel billingViewModel;
        h.z1().y1();
        if (y2(v2()) && (billingViewModel = this.S) != null) {
            W1("N360", "N360PurchaseWeb", billingViewModel.L());
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: r2 */
    public a t1(@androidx.annotation.Nullable Bundle bundle) {
        BillingViewModel billingViewModel = (BillingViewModel) new w0(this).a(BillingViewModel.class);
        this.S = billingViewModel;
        if (billingViewModel.H0()) {
            if (getIntent() == null || !getIntent().hasExtra("extra_idx")) {
                x2();
            } else {
                I2();
            }
            return null;
        } else if (!y2(v2()) && s2()) {
            return null;
        } else {
            return a.c(getLayoutInflater());
        }
    }
}
