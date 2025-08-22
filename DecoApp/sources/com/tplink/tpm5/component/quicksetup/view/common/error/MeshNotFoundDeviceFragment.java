package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k0;
import com.tplink.tpm5.util.spannable.d;
import gk.zb;
import nk.b;
import sb.c;

public class MeshNotFoundDeviceFragment extends MeshOnboardingBaseFragment<zb, a> {
    private static final String A = "IS_RE_ONBOARDING_WIFI_TO_BLE";

    /* renamed from: x  reason: collision with root package name */
    private static final String f77958x = "IS_WIFI_ONBOARFING";

    /* renamed from: y  reason: collision with root package name */
    private static final String f77959y = "BLE_SCAN_DISCONNECT";

    /* renamed from: z  reason: collision with root package name */
    private static final String f77960z = "IS_RE_ONBOARDING_DISCOVER";

    /* renamed from: r  reason: collision with root package name */
    private boolean f77961r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f77962s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f77963t;

    /* renamed from: u  reason: collision with root package name */
    private k0 f77964u;

    /* renamed from: v  reason: collision with root package name */
    private c0 f77965v;

    /* renamed from: w  reason: collision with root package name */
    private c f77966w;

    private SpannableString G1() {
        return d.H().p(requireContext(), R.string.quick_setup_found_no_device_ble_tip, getString(R.string.quick_setup_via_ble), false, b.t(this), b.w(this), new w(this));
    }

    private void H1() {
        ((zb) this.f21616j).f86890j.setText(R.string.fast_switch_found_no_deco);
        ((zb) this.f21616j).f86890j.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        ((zb) this.f21616j).f86882b.setVisibility(8);
        ((zb) this.f21616j).f86883c.setText(R.string.fast_switch_found_no_deco_tip_1);
        ((zb) this.f21616j).f86886f.setText(R.string.fast_switch_found_no_deco_tip_2);
        ((zb) this.f21616j).f86888h.setText(R.string.fast_switch_found_no_deco_tip_3_new);
        ((zb) this.f21616j).f86885e.setText(R.string.fast_switch_found_no_deco_tip_4);
        ((zb) this.f21616j).f86884d.setVisibility(8);
    }

    private void I1() {
        ((zb) this.f21616j).f86882b.setVisibility(8);
        if (this.f77961r) {
            ((zb) this.f21616j).f86888h.setText(R.string.quicksetup_no_find_m5_restart_your_aria);
            ((zb) this.f21616j).f86885e.setVisibility(8);
        }
        if (!this.f77963t || this.f77875o == null) {
            ((zb) this.f21616j).f86887g.setVisibility(8);
            return;
        }
        ((zb) this.f21616j).f86887g.setVisibility(0);
        ((zb) this.f21616j).f86887g.setText(G1());
        ((zb) this.f21616j).f86887g.setMovementMethod(d.H().I());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        this.f77965v.P();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f77966w == null) {
            this.f77966w = new c();
        }
        if (!this.f77966w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshNotFoundDeviceFragment", "lambda$initView$0", new Object[]{view}))) {
            p.t().r1(a.C0470a.f59089b3);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.e();
                if (this.f77962s) {
                    this.f77964u.X();
                } else {
                    this.f77965v.p0();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f77966w == null) {
            this.f77966w = new c();
        }
        if (!this.f77966w.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshNotFoundDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            p.t().r1(a.C0470a.f59105d3);
            Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
            intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1447/?app=deco");
            startActivity(intent);
        }
    }

    @NonNull
    public static MeshNotFoundDeviceFragment M1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f77958x, true);
        bundle.putBoolean(f77959y, true);
        bundle.putBoolean(f77960z, false);
        bundle.putBoolean(A, z10);
        MeshNotFoundDeviceFragment meshNotFoundDeviceFragment = new MeshNotFoundDeviceFragment();
        meshNotFoundDeviceFragment.setArguments(bundle);
        return meshNotFoundDeviceFragment;
    }

    @NonNull
    public static MeshNotFoundDeviceFragment N1(boolean z10, boolean z11, boolean z12) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f77958x, z10);
        bundle.putBoolean(f77959y, z11);
        bundle.putBoolean(f77960z, z12);
        MeshNotFoundDeviceFragment meshNotFoundDeviceFragment = new MeshNotFoundDeviceFragment();
        meshNotFoundDeviceFragment.setArguments(bundle);
        return meshNotFoundDeviceFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public zb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return zb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        c0 c0Var = this.f77965v;
        if (c0Var != null && c0Var.T()) {
            return a.d.P0;
        }
        k0 k0Var = this.f77964u;
        return (k0Var == null || !k0Var.H()) ? super.L0() : a.d.P0;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f77958x)) {
                this.f77961r = getArguments().getBoolean(f77958x);
            }
            if (getArguments().containsKey(f77960z)) {
                this.f77962s = getArguments().getBoolean(f77960z);
            }
            if (getArguments().containsKey(A)) {
                this.f77963t = getArguments().getBoolean(A);
            }
            if (this.f77962s) {
                this.f77964u = (k0) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity())).a(k0.class);
            } else {
                this.f77965v = (c0) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity())).a(c0.class);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        k0 k0Var;
        j1(((zb) this.f21616j).f86891k.f22378b);
        ((zb) this.f21616j).f86891k.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((zb) this.f21616j).f86891k.f22378b.setImportantForAccessibility(2);
        ((zb) this.f21616j).f86891k.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        c0 c0Var = this.f77965v;
        if ((c0Var == null || !c0Var.T()) && ((k0Var = this.f77964u) == null || !k0Var.H())) {
            I1();
        } else {
            H1();
        }
        ((zb) this.f21616j).f86892l.setOnClickListener(new u(this));
        ((zb) this.f21616j).f86889i.setOnClickListener(new v(this));
        g.g(((zb) this.f28066b).f86890j).t();
        T t10 = this.f28066b;
        g.x(((zb) t10).f86891k.f22378b, ((zb) t10).f86890j);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
