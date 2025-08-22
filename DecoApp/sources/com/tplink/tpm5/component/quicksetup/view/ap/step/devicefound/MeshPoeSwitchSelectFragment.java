package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.ub;
import sb.c;
import sb.d;

public class MeshPoeSwitchSelectFragment extends MeshOnboardingBaseFragment<ub, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76750r;

    private void F1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshApModeSelectFragment.H1(this.f77876p), MeshApModeSelectFragment.class.getName());
        }
    }

    private void G1(boolean z10) {
        this.f77875o.M3(EnumOperationMode.MODE_ROUTER);
        this.f77875o.e3(MeshPoeSwitchSelectFragment.class.getName());
        if (this.f77877q != null) {
            this.f77876p.b().setPoEMode(z10);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void H1() {
        T t10 = this.f21616j;
        g.x(((ub) t10).f85701h.f22378b, ((ub) t10).f85700g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f76750r == null) {
            this.f76750r = new c();
        }
        if (!this.f76750r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshPoeSwitchSelectFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f77873m.getSupportedOperationMode() != null) {
                F1();
            } else {
                G1(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f76750r == null) {
            this.f76750r = new c();
        }
        if (!this.f76750r.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshPoeSwitchSelectFragment", "lambda$initView$1", new Object[]{view}))) {
            G1(false);
        }
    }

    @NonNull
    public static MeshPoeSwitchSelectFragment K1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshPoeSwitchSelectFragment meshPoeSwitchSelectFragment = new MeshPoeSwitchSelectFragment();
        meshPoeSwitchSelectFragment.setArguments(bundle);
        return meshPoeSwitchSelectFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public ub q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ub.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? super.L0() : onboardingDeviceModel.isPoE() ? a.d.f59611u4 : this.f77873m.isOutdoor() ? a.d.B4 : super.L0();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((ub) this.f21616j).f85701h.f22378b);
        if (S0()) {
            H1();
        }
        super.g1();
    }

    public boolean m() {
        sk.c.k().v(a.b.f59268c, a.C0470a.f59102d0, a.c.f59417o2);
        p1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((ub) this.f21616j).f85698e.setText(getString(R.string.poe_switch_select_title_new, OnboardingDeviceModel.getDisplayDeviceModel(this.f77876p.b().getRealDeviceModel())));
        ((ub) this.f21616j).f85697d.setImageResource(this.f77873m.isPoE() ? R.drawable.svg_poe_deco_poe_switch_supply : R.drawable.svg_outdoor_deco_poe_switch_supply);
        ((ub) this.f21616j).f85696c.setOnClickListener(new k(this));
        ((ub) this.f21616j).f85695b.setOnClickListener(new l(this));
        if (MeshApModeSelectFragment.class.getName().equals(this.f77875o.t0())) {
            F1();
        }
        this.f77875o.e3((String) null);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
