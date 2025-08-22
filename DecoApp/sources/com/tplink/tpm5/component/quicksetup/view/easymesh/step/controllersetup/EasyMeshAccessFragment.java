package com.tplink.tpm5.component.quicksetup.view.easymesh.step.controllersetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGView;

public class EasyMeshAccessFragment extends MeshOnboardingBaseFragment<yb, s0> {

    /* renamed from: r  reason: collision with root package name */
    private static final String f78078r = "pag/onboarding/softap/mesh_onboarding_wifi_scan.pag";

    /* renamed from: s  reason: collision with root package name */
    private static final String f78079s = "pag/onboarding/softap/mesh_onboarding_wifi_appear.pag";

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            EasyMeshAccessFragment.this.M1(EasyMeshAccessFragment.f78078r, 0);
            ((s0) EasyMeshAccessFragment.this.f77872l).F();
            ((yb) EasyMeshAccessFragment.this.f21616j).f86660e.removeListener(this);
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void I1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public void J1(QsEasyMeshBean qsEasyMeshBean) {
        if (qsEasyMeshBean == null || !qsEasyMeshBean.isEasyMeshWpsSuccess()) {
            N1(qsEasyMeshBean != null && qsEasyMeshBean.isNotSupportEasyMesh());
        } else {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public void K1(Integer num) {
        if (num.intValue() == 0) {
            ((s0) this.f77872l).p();
        } else {
            N1(false);
        }
    }

    @NonNull
    public static EasyMeshAccessFragment L1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAccessFragment easyMeshAccessFragment = new EasyMeshAccessFragment();
        easyMeshAccessFragment.setArguments(bundle);
        return easyMeshAccessFragment;
    }

    /* access modifiers changed from: private */
    public void M1(String str, int i10) {
        if (getContext() != null) {
            ((yb) this.f21616j).f86660e.setComposition(ExtensionsKt.R(getContext(), str));
            ((yb) this.f21616j).f86660e.setRepeatCount(i10);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f21616j).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
        }
    }

    private void N1(boolean z10) {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshAccessFailedFragment.M1(z10), EasyMeshAccessFailedFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: H1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59608u1;
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        M1(f78079s, 1);
        ((yb) this.f21616j).f86660e.addListener(new a());
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((yb) this.f21616j).f86657b.setText(R.string.easy_mesh_setup_look_for_device);
        ((yb) this.f21616j).f86659d.setText(R.string.easy_mesh_setup_look_for_device_tip2);
        ((yb) this.f21616j).f86659d.setVisibility(0);
        g.g(((yb) this.f21616j).f86657b).t();
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((s0) this.f77872l).m().j(getViewLifecycleOwner(), new e(this));
        ((s0) this.f77872l).l().j(getViewLifecycleOwner(), new f(this));
    }
}
