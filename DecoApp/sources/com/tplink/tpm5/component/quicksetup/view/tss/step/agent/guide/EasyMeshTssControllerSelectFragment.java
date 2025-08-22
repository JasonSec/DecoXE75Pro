package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.x0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.a0;
import gk.nc;
import sb.c;

public class EasyMeshTssControllerSelectFragment extends MeshOnboardingBaseFragment<nc, a0> {

    /* renamed from: r  reason: collision with root package name */
    private c f78408r;

    private void E1() {
        this.f77876p.b().setTssDeviceList(((a0) this.f77872l).x());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f78408r == null) {
            this.f78408r = new c();
        }
        if (!this.f78408r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/agent/guide/EasyMeshTssControllerSelectFragment", "lambda$initView$0", new Object[]{view}))) {
            ((a0) this.f77872l).A((String) view.getTag());
            E1();
        }
    }

    @NonNull
    public static EasyMeshTssControllerSelectFragment G1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssControllerSelectFragment easyMeshTssControllerSelectFragment = new EasyMeshTssControllerSelectFragment();
        easyMeshTssControllerSelectFragment.setArguments(bundle);
        return easyMeshTssControllerSelectFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public nc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return nc.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        p1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a0> r1() {
        return a0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((nc) this.f21616j).f83895b.f22378b);
        ((nc) this.f28066b).f83898e.setText(R.string.tss_v2_easy_mesh_agent_select_controller);
        ((nc) this.f28066b).f83896c.setVisibility(8);
        x0 x0Var = new x0(((a0) this.f77872l).u());
        x0Var.i(new b(this));
        ((nc) this.f28066b).f83897d.setAdapter(x0Var);
        T t10 = this.f21616j;
        g.x(((nc) t10).f83895b.f22378b, ((nc) t10).f83898e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
