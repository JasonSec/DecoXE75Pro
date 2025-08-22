package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;
import gk.zb;
import sb.c;
import sb.d;

public class MeshFastSwitchFapErrorFragment extends MeshOnboardingBaseFragment<zb, v> {

    /* renamed from: v  reason: collision with root package name */
    protected static final String f78160v = "IS_CHECK_FAP_ENABLED_ERROR";

    /* renamed from: w  reason: collision with root package name */
    protected static final String f78161w = "IS_SWITCH_FAP_ERROR";

    /* renamed from: x  reason: collision with root package name */
    protected static final String f78162x = "IS_SWITCH_MODE_ERROR";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78163r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f78164s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f78165t;

    /* renamed from: u  reason: collision with root package name */
    private c f78166u;

    private void H1() {
        ((zb) this.f21616j).f86892l.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78166u == null) {
            this.f78166u = new c();
        }
        if (!this.f78166u.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/setfap/MeshFastSwitchFapErrorFragment", "lambda$initTryAgainButton$1", new Object[]{view}))) {
            if (this.f78163r) {
                ((v) this.f77872l).c1(0);
            } else if (this.f78164s) {
                ((v) this.f77872l).X1();
            } else if (this.f78165t) {
                ((v) this.f77872l).T1(0, true);
            } else if (this.f77875o.L1()) {
                ((v) this.f77872l).T1(0, false);
            } else {
                F1();
            }
            ((v) this.f77872l).V1();
            p1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78166u == null) {
            this.f78166u = new c();
        }
        if (!this.f78166u.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/setfap/MeshFastSwitchFapErrorFragment", "lambda$initView$0", new Object[]{view}))) {
            Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
            intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1447/?app=deco");
            startActivity(intent);
        }
    }

    @NonNull
    public static MeshFastSwitchFapErrorFragment K1(boolean z10, boolean z11, boolean z12, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78160v, z10);
        bundle.putBoolean(f78161w, z11);
        bundle.putBoolean(f78162x, z12);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchFapErrorFragment meshFastSwitchFapErrorFragment = new MeshFastSwitchFapErrorFragment();
        meshFastSwitchFapErrorFragment.setArguments(bundle);
        return meshFastSwitchFapErrorFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public zb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return zb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void F1() {
        ((v) this.f77872l).v0();
    }

    /* access modifiers changed from: protected */
    public void G1() {
        int i10;
        TPTextViewDrawable tPTextViewDrawable;
        if (this.f78163r || this.f78164s || this.f78165t || this.f77875o.L1()) {
            ((zb) this.f21616j).f86883c.setText(R.string.fast_switch_switch_fap_error_tip_1);
            ((zb) this.f21616j).f86886f.setText(R.string.fast_switch_switch_fap_error_tip_2);
            ((zb) this.f21616j).f86888h.setText(R.string.fast_switch_switch_fap_error_tip_3);
            tPTextViewDrawable = ((zb) this.f21616j).f86885e;
            i10 = R.string.fast_switch_switch_fap_error_tip_4;
        } else {
            ((zb) this.f21616j).f86883c.setText(R.string.fast_switch_switch_fap_error_tip_1);
            ((zb) this.f21616j).f86886f.setText(R.string.fast_switch_found_no_deco_tip_2);
            ((zb) this.f21616j).f86888h.setText(R.string.fast_switch_switch_fap_error_tip_3);
            tPTextViewDrawable = ((zb) this.f21616j).f86885e;
            i10 = R.string.fast_switch_found_no_deco_tip_4;
        }
        tPTextViewDrawable.setText(i10);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return this.f77875o.G1() ? a.d.S0 : (this.f78163r || this.f78164s || this.f78165t) ? a.d.R0 : a.d.Q0;
    }

    /* access modifiers changed from: protected */
    public Class<v> r1() {
        return v.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            if (getArguments().containsKey(f78160v)) {
                this.f78163r = getArguments().getBoolean(f78160v, false);
            }
            if (getArguments().containsKey(f78161w)) {
                this.f78164s = getArguments().getBoolean(f78161w, false);
            }
            if (getArguments().containsKey(f78162x)) {
                this.f78165t = getArguments().getBoolean(f78162x, false);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((zb) this.f21616j).f86891k.f22378b);
        ((zb) this.f21616j).f86891k.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((zb) this.f21616j).f86891k.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((zb) this.f21616j).f86890j.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        ((zb) this.f21616j).f86884d.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        ((zb) this.f21616j).f86890j.setText(R.string.fast_switch_switch_fap_error_title);
        ((zb) this.f21616j).f86882b.setVisibility(0);
        ((zb) this.f21616j).f86884d.setVisibility(8);
        ((zb) this.f21616j).f86889i.setOnClickListener(new a(this));
        G1();
        H1();
        g.g(((zb) this.f21616j).f86890j).t();
        T t10 = this.f21616j;
        g.x(((zb) t10).f86891k.f22378b, ((zb) t10).f86890j);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
