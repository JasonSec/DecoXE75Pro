package com.tplink.tpm5.component.account.guide.view.step.biometric;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.BaseLoginGuideFragment;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.n8;
import nf.b;
import sb.c;
import sb.d;

@RequiresApi(api = 23)
public class BiometricGuideFragment extends BaseLoginGuideFragment<n8> {

    /* renamed from: o  reason: collision with root package name */
    private static final String f58490o = "IS_GUIDE_PAGE";

    /* renamed from: k  reason: collision with root package name */
    private b f58491k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f58492l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f58493m = true;

    /* renamed from: n  reason: collision with root package name */
    private c f58494n;

    /* access modifiers changed from: private */
    public void J1(Integer num) {
        ((n8) this.f28066b).f83863j.O();
        ((n8) this.f28066b).f83859f.setImageResource(R.drawable.svg_touch_id_guide_page);
        if (num.intValue() == 7) {
            new x2.b(requireContext()).d(false).m(R.string.biometric_limit_message).B(R.string.common_got_it_normal, new h()).O();
        }
    }

    /* access modifiers changed from: private */
    public void K1(BiometricPrompt.b bVar) {
        String string = getString(R.string.biometric_fingerprint_login);
        if (bVar == null || bVar.b() == null || bVar.b().a() == null) {
            ((n8) this.f28066b).f83863j.O();
            ((n8) this.f28066b).f83859f.setImageResource(R.drawable.svg_touch_id_guide_page);
            nk.b.D(getString(R.string.common_failed), ((n8) this.f28066b).getRoot());
            return;
        }
        g.b(((n8) this.f28066b).f83862i);
        this.f58491k.v(bVar.b().a());
        ((n8) this.f28066b).f83863j.O();
        ((n8) this.f28066b).f83859f.setImageResource(R.drawable.svg_touch_id_complete);
        if (this.f58493m) {
            ((n8) this.f28066b).f83862i.setText(getString(R.string.biometric_touch_id_turn_on_title, string));
            ((n8) this.f28066b).f83858e.setText(getString(R.string.biometric_touch_id_turn_on_description, getString(R.string.biometric_your_fingerprint)));
        } else {
            ((n8) this.f28066b).f83862i.setText(getString(R.string.biometric_touch_id_switch_title, string));
            ((n8) this.f28066b).f83858e.setText(this.f58492l ? R.string.biometric_fingerprint_switch_description_tablet : R.string.biometric_fingerprint_switch_description);
        }
        p.t().X();
        ((n8) this.f28066b).f83857d.setVisibility(0);
        ((n8) this.f28066b).f83863j.setVisibility(8);
        ((n8) this.f28066b).f83861h.setVisibility(8);
        ((n8) this.f28066b).f83860g.setVisibility(8);
    }

    private void L1(boolean z10) {
        int p10 = this.f58491k.p();
        if (p10 != -1) {
            if (p10 == 0) {
                a2(z10);
                return;
            } else if (p10 != 11) {
                ((n8) this.f28066b).f83863j.O();
                nk.b.D(getString(R.string.common_failed), ((n8) this.f28066b).getRoot());
                return;
            }
        }
        ((n8) this.f28066b).f83863j.O();
        Z1();
    }

    private void M1() {
        this.f58492l = ExtensionsKt.O(requireContext());
        if (getArguments() != null) {
            this.f58493m = getArguments().getBoolean(f58490o, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f58494n == null) {
            this.f58494n = new c();
        }
        if (!this.f58494n.b(d.b("com/tplink/tpm5/component/account/guide/view/step/biometric/BiometricGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            p.t().V();
            u1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f58494n == null) {
            this.f58494n = new c();
        }
        if (!this.f58494n.b(d.b("com/tplink/tpm5/component/account/guide/view/step/biometric/BiometricGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            p.t().V();
            u1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f58494n == null) {
            this.f58494n = new c();
        }
        if (!this.f58494n.b(d.b("com/tplink/tpm5/component/account/guide/view/step/biometric/BiometricGuideFragment", "lambda$initView$3", new Object[]{view}))) {
            L1(this.f58493m);
            p.t().W();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f58494n == null) {
            this.f58494n = new c();
        }
        if (!this.f58494n.b(d.b("com/tplink/tpm5/component/account/guide/view/step/biometric/BiometricGuideFragment", "lambda$initView$4", new Object[]{view}))) {
            u1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(View view) {
        if (this.f58494n == null) {
            this.f58494n = new c();
        }
        if (!this.f58494n.b(d.b("com/tplink/tpm5/component/account/guide/view/step/biometric/BiometricGuideFragment", "lambda$showPermissionDialog$5", new Object[]{view}))) {
            L1(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f58491k.w();
        ((n8) this.f28066b).f83859f.setImageResource(R.drawable.svg_touch_id_verify);
        ((n8) this.f28066b).f83863j.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(DialogInterface dialogInterface, int i10) {
        u1();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(DialogInterface dialogInterface, int i10) {
        startActivity(new Intent("android.settings.SETTINGS"));
        dialogInterface.dismiss();
    }

    @NonNull
    public static BiometricGuideFragment X1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f58490o, z10);
        BiometricGuideFragment biometricGuideFragment = new BiometricGuideFragment();
        biometricGuideFragment.setArguments(bundle);
        return biometricGuideFragment;
    }

    private void Y1() {
        new x2.b(requireContext()).d(false).K(getString(R.string.biometric_permission_title, getString(R.string.biometric_your_fingerprint))).n(getString(R.string.biometric_permission_message, getString(R.string.biometric_fingerprint_login))).B(R.string.common_ok, new i(this)).r(R.string.biometric_permission_navigation, new j(this)).O();
    }

    private void Z1() {
        new x2.b(requireContext()).d(false).n(getString(this.f58492l ? R.string.biometric_turn_on_touch_id_message_tablet : R.string.biometric_turn_on_touch_id_message, getString(R.string.biometric_your_fingerprint))).B(R.string.common_go_to_settings, new a(this)).r(R.string.common_cancel, new d()).O();
    }

    private void a2(boolean z10) {
        if (z10) {
            Y1();
            return;
        }
        this.f58491k.w();
        ((n8) this.f28066b).f83859f.setImageResource(R.drawable.svg_touch_id_verify);
    }

    private void b2() {
        this.f58491k.i().j(this, new e(this));
        this.f58491k.j().j(this, new f(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: I1 */
    public n8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return n8.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        u1();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        g.g(((n8) this.f28066b).f83862i).t();
        T t10 = this.f28066b;
        g.x(((n8) t10).f83856c.f22378b, ((n8) t10).f83862i);
    }

    /* access modifiers changed from: protected */
    public void r1() {
        View.OnClickListener onClickListener;
        View view;
        j1(((n8) this.f28066b).f83856c.f22378b);
        ((n8) this.f28066b).f83856c.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((n8) this.f28066b).f83856c.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        String string = getString(R.string.biometric_fingerprint_login);
        if (this.f58493m) {
            ((n8) this.f28066b).f83862i.setText(getString(R.string.biometric_turn_on_touch_id, string));
            ((n8) this.f28066b).f83858e.setText(this.f58492l ? R.string.biometric_fingerprint_description_tablet : R.string.biometric_fingerprint_description);
            ((n8) this.f28066b).f83861h.setVisibility(8);
            ((n8) this.f28066b).f83860g.setVisibility(0);
            view = ((n8) this.f28066b).f83860g;
            onClickListener = new k(this);
        } else {
            ((n8) this.f28066b).f83862i.setText(getString(R.string.biometric_switch_touch_id, string));
            ((n8) this.f28066b).f83858e.setText(this.f58492l ? R.string.biometric_switch_fingerprint_description_tablet : R.string.biometric_switch_fingerprint_description);
            ((n8) this.f28066b).f83860g.setVisibility(8);
            ((n8) this.f28066b).f83861h.setVisibility(0);
            view = ((n8) this.f28066b).f83861h;
            onClickListener = new l(this);
        }
        view.setOnClickListener(onClickListener);
        ((n8) this.f28066b).f83863j.setOnClickListener(new b(this));
        ((n8) this.f28066b).f83857d.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: protected */
    public void s1() {
        b bVar = (b) new w0(this).a(b.class);
        this.f58491k = bVar;
        bVar.o(requireActivity());
        M1();
        b2();
    }
}
