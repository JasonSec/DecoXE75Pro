package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.setup;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.a0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGView;

public class EasyMeshTssAgentSetupFragment extends MeshOnboardingNetBaseFragment<yb, a0> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f78414u = "pag/onboarding/easymesh/easy_mesh_agent_setup.pag";

    /* renamed from: t  reason: collision with root package name */
    private g<Intent> f78415t;

    private void V2() {
        this.f77876p.b().setMasterResult(((a0) this.f77872l).w());
        this.f77876p.b().setDeviceModel(OnboardingDeviceModel.fromModelOrDefault(this.f77876p.b().getMasterResult().getDeviceModel()));
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(ActivityResult activityResult) {
        if (this.f77875o.t1(((a0) this.f77872l).v())) {
            ((a0) this.f77872l).n();
        } else {
            d3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            f3();
        } else if (this.f77875o.t1(((a0) this.f77872l).v())) {
            ((a0) this.f77872l).n();
        } else {
            d3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            V2();
        } else {
            f3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(DialogInterface dialogInterface, int i10) {
        b2(this.f78415t);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(DialogInterface dialogInterface, int i10) {
        e3();
        dialogInterface.dismiss();
    }

    @NonNull
    public static EasyMeshTssAgentSetupFragment c3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAgentSetupFragment easyMeshTssAgentSetupFragment = new EasyMeshTssAgentSetupFragment();
        easyMeshTssAgentSetupFragment.setArguments(bundle);
        return easyMeshTssAgentSetupFragment;
    }

    private void d3() {
        if (getContext() != null) {
            new x2.b(getContext()).d(false).n(getString(R.string.tss_v2_easy_mesh_agent_join_controller_wifi, ((a0) this.f77872l).v())).B(R.string.tss_v2_easy_mesh_agent_join, new g(this)).r(R.string.common_cancel, new h(this)).O();
        }
    }

    private void e3() {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssAgentFailedFragment.K1(true), EasyMeshTssAgentFailedFragment.class.getName());
        }
    }

    private void f3() {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssAgentFailedFragment.K1(false), EasyMeshTssAgentFailedFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: U2 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a0> r1() {
        return a0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((a0) this.f77872l).M();
        this.f78415t = registerForActivityResult(new b.n(), new i(this));
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((Drawable) null);
        ((yb) this.f21616j).f86657b.setText(R.string.easy_mesh_agent_add_deco_to_easy_mesh_network);
        ((yb) this.f21616j).f86659d.setText(R.string.easy_mesh_setup_look_for_device_tip1);
        ((yb) this.f21616j).f86659d.setVisibility(0);
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), f78414u);
            TPResUpdateUtils.c(getContext(), com.tplink.tpm5.util.extensions.b.f(((a0) this.f77872l).y().get(0)), new d(R));
            ((yb) this.f28066b).f86660e.setComposition(R);
            ((yb) this.f28066b).f86660e.setRepeatCount(0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f28066b).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new a(pAGView));
            T t10 = this.f21616j;
            com.tplink.design.util.accessibility.g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((a0) this.f77872l).p().j(getViewLifecycleOwner(), new e(this));
        ((a0) this.f77872l).s().j(getViewLifecycleOwner(), new f(this));
    }
}
