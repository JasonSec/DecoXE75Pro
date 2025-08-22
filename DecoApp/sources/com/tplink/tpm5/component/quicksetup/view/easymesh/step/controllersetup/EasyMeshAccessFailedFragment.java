package com.tplink.tpm5.component.quicksetup.view.easymesh.step.controllersetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import com.tplink.tpm5.util.spannable.d;
import gk.l9;
import nk.b;
import sb.c;

public class EasyMeshAccessFailedFragment extends MeshOnboardingBaseFragment<l9, s0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78075t = "EXTRA_NOT_SUPPORT_EASY_MESH";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78076r = false;

    /* renamed from: s  reason: collision with root package name */
    private c f78077s;

    private CharSequence H1() {
        return getContext() == null ? "" : d.H().p(getContext(), R.string.easy_mesh_setup_wps_failed_tip1_1, getString(R.string.easy_mesh_setup_wps_failed_tip1_2), true, b.j(this), b.m(this), new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new com.tplink.tpm5.component.quicksetup.view.easymesh.flow.c(true, true));
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78077s == null) {
            this.f78077s = new c();
        }
        if (!this.f78077s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllersetup/EasyMeshAccessFailedFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((s0) this.f77872l).F();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78077s == null) {
            this.f78077s = new c();
        }
        if (!this.f78077s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllersetup/EasyMeshAccessFailedFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((s0) this.f77872l).F();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78077s == null) {
            this.f78077s = new c();
        }
        if (!this.f78077s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllersetup/EasyMeshAccessFailedFragment", "lambda$initView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.s();
        }
    }

    @NonNull
    public static EasyMeshAccessFailedFragment M1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78075t, z10);
        EasyMeshAccessFailedFragment easyMeshAccessFailedFragment = new EasyMeshAccessFailedFragment();
        easyMeshAccessFailedFragment.setArguments(bundle);
        return easyMeshAccessFailedFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public l9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return l9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59614v1;
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f78076r = getArguments().getBoolean(f78075t, false);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((l9) this.f21616j).f83444p.f22378b);
        ((l9) this.f21616j).f83444p.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((l9) this.f21616j).f83444p.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((l9) this.f21616j).f83446r.setVisibility(this.f78076r ? 8 : 0);
        ((l9) this.f21616j).f83442n.setVisibility(this.f78076r ? 0 : 8);
        if (this.f77875o.E1()) {
            ((l9) this.f21616j).f83431c.setText(getString(R.string.easy_mesh_setup_wps_failed_tip1, ((s0) this.f77872l).r().getDeviceNickname(), ((s0) this.f77872l).r().getDeviceMac()));
            ((l9) this.f21616j).f83431c.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            ((l9) this.f21616j).f83431c.append(H1());
            ((l9) this.f21616j).f83431c.setMovementMethod(d.H().I());
            ((l9) this.f21616j).f83432d.setText(getString(R.string.easy_mesh_setup_wps_failed_tip2, ((s0) this.f77872l).r().getDeviceNickname()));
            ((l9) this.f21616j).f83433e.setText(R.string.easy_mesh_setup_wps_failed_tip3);
            ((l9) this.f21616j).f83434f.setText(R.string.easy_mesh_setup_wps_failed_tip4);
            ((l9) this.f21616j).f83434f.setVisibility(0);
        } else {
            ((l9) this.f21616j).f83431c.setText(getString(R.string.easy_mesh_setup_wps_failed_tip2, ((s0) this.f77872l).r().getDeviceNickname()));
            ((l9) this.f21616j).f83432d.setText(R.string.easy_mesh_setup_wps_failed_tip3);
            ((l9) this.f21616j).f83433e.setText(R.string.easy_mesh_setup_wps_failed_tip4);
            ((l9) this.f21616j).f83434f.setVisibility(8);
        }
        ((l9) this.f21616j).f83445q.setOnClickListener(new a(this));
        ((l9) this.f21616j).f83443o.setOnClickListener(new b(this));
        ((l9) this.f21616j).f83440l.setOnClickListener(new c(this));
        if (((s0) this.f77872l).m().f() == null || ((s0) this.f77872l).m().f().intValue() == 0) {
            T t10 = this.f21616j;
            g.x(((l9) t10).f83444p.f22378b, ((l9) t10).f83435g);
            return;
        }
        b.D(getString(R.string.easy_mesh_setup_wps_prepare_failed), ((l9) this.f28066b).getRoot());
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
