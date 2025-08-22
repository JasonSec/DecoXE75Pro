package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.a0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import g7.b;
import gk.t9;
import java.util.Objects;
import org.libpag.PAGView;
import sb.c;

public class EasyMeshTssAgentGuideFragment extends MeshOnboardingBaseFragment<t9, a0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78405t = "pag/onboarding/easymesh/easy_mesh_agent_guide.pag";

    /* renamed from: r  reason: collision with root package name */
    private int f78406r;

    /* renamed from: s  reason: collision with root package name */
    private c f78407s;

    private void E1() {
        this.f77876p.b().setTssDeviceList(((a0) this.f77872l).x());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void F1() {
        if (getContext() != null) {
            ((t9) this.f28066b).f85458b.setComposition(ExtensionsKt.R(getContext(), f78405t));
            ((t9) this.f28066b).f85458b.setRepeatCount(1);
            b bVar = this.f21617k;
            PAGView pAGView = ((t9) this.f21616j).f85458b;
            Objects.requireNonNull(pAGView);
            bVar.post(new a(pAGView));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78407s == null) {
            this.f78407s = new c();
        }
        if (!this.f78407s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/agent/guide/EasyMeshTssAgentGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f78406r == 1) {
                V v10 = this.f77872l;
                ((a0) v10).A(((a0) v10).u().get(0).getDeviceMac());
                E1();
                return;
            }
            I1();
        }
    }

    @NonNull
    public static EasyMeshTssAgentGuideFragment H1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAgentGuideFragment easyMeshTssAgentGuideFragment = new EasyMeshTssAgentGuideFragment();
        easyMeshTssAgentGuideFragment.setArguments(bundle);
        return easyMeshTssAgentGuideFragment;
    }

    private void I1() {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssControllerSelectFragment.G1(this.f77876p), EasyMeshTssControllerSelectFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: protected */
    public void B1() {
        if (getActivity() == null) {
            super.B1();
            return;
        }
        getActivity().setResult(MeshOnboardingActivity.f76510x1);
        getActivity().finish();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public t9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return t9.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<a0> r1() {
        return a0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((a0) this.f77872l).B(this.f77876p.b().getTssDeviceList());
        this.f78406r = ((a0) this.f77872l).u().size();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((t9) this.f21616j).f85463g.f22378b);
        F1();
        ((t9) this.f21616j).f85462f.setOnClickListener(new a(this));
        T t10 = this.f21616j;
        g.x(((t9) t10).f85463g.f22378b, ((t9) t10).f85461e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
