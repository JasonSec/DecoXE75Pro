package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.g1;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.hb;
import sb.c;

public class MeshApModeSelectFragment extends MeshOnboardingBaseFragment<hb, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76745r;

    private void E1(EnumOperationMode enumOperationMode) {
        this.f77875o.e3(MeshApModeSelectFragment.class.getName());
        this.f77875o.M3(enumOperationMode);
        p.t().t3(enumOperationMode);
        this.f77876p.b().setPoEMode(true);
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void F1() {
        g.g(((hb) this.f21616j).f82399c).g();
        T t10 = this.f21616j;
        g.x(((hb) t10).f82401e.f22378b, ((hb) t10).f82400d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f76745r == null) {
            this.f76745r = new c();
        }
        if (!this.f76745r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshApModeSelectFragment", "lambda$initView$0", new Object[]{view}))) {
            E1(EnumOperationMode.fromString((String) view.getTag()));
        }
    }

    @NonNull
    public static MeshApModeSelectFragment H1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshApModeSelectFragment meshApModeSelectFragment = new MeshApModeSelectFragment();
        meshApModeSelectFragment.setArguments(bundle);
        return meshApModeSelectFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public hb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59617v4;
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((hb) this.f21616j).f82401e.f22378b);
        if (S0()) {
            F1();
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
        ((hb) this.f21616j).f82399c.setVisibility(8);
        g1 g1Var = new g1(getContext(), this.f77873m);
        g1Var.setHasStableIds(true);
        g1Var.i(new a(this));
        ((hb) this.f21616j).f82398b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((hb) this.f21616j).f82398b.setAdapter(g1Var);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
