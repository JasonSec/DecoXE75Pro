package com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.step.successfulsetup.MeshAutoMeshGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import gk.cc;
import kotlin.d1;
import sb.c;
import sb.d;

public class EasyMeshSuccessfulFragment extends MeshOnboardingBaseFragment<cc, t0> {

    /* renamed from: t  reason: collision with root package name */
    private static final float f78110t = 50.0f;

    /* renamed from: r  reason: collision with root package name */
    private boolean f78111r;

    /* renamed from: s  reason: collision with root package name */
    private c f78112s;

    private void E1() {
        if (getContext() != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) ((cc) this.f21616j).f80999d.getLayoutParams();
            bVar.bottomMargin = a.b(getContext(), 50.0f);
            ((cc) this.f21616j).f80999d.setLayoutParams(bVar);
        }
    }

    private void G1() {
        if (this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, true);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            this.f77877q.l();
        }
    }

    private void H1() {
        if (this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
            requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            this.f77877q.l();
        }
    }

    private String I1() {
        String deviceColor = this.f77876p.b().getMasterResult().getDeviceColor();
        return (this.f77876p.b().getMeshInfoBean() == null || this.f77876p.b().getMeshInfoBean().getExtraInfoBean() == null) ? deviceColor : this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor();
    }

    private void J1() {
        if (this.f77877q != null) {
            MeshAutoMeshGuideFragment N1 = MeshAutoMeshGuideFragment.N1(this.f77876p);
            this.f77877q.g(N1, N1.getClass().getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 K1(Drawable drawable) {
        ((cc) this.f28066b).f81003h.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(boolean z10, View view) {
        if (this.f78112s == null) {
            this.f78112s = new c();
        }
        if (!this.f78112s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/successful/EasyMeshSuccessfulFragment", "lambda$initView$1", new Object[]{view}))) {
            if (!this.f78111r) {
                H1();
            } else if (z10) {
                J1();
            } else {
                G1();
            }
        }
    }

    @NonNull
    public static EasyMeshSuccessfulFragment M1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshSuccessfulFragment easyMeshSuccessfulFragment = new EasyMeshSuccessfulFragment();
        easyMeshSuccessfulFragment.setArguments(bundle);
        return easyMeshSuccessfulFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: F1 */
    public cc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return cc.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return this.f78111r ? a.d.J1 : a.d.f59632y1;
    }

    /* access modifiers changed from: protected */
    public Class<t0> r1() {
        return t0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        boolean equals = OnboardingStep.EASY_MESH_AGENT_SETUP_SUCCESSFUL.equals(this.f77876p.a());
        this.f78111r = equals;
        this.f77875o.Q3(equals);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u1() {
        /*
            r4 = this;
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            a7.g r0 = r0.f81007l
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.getRoot()
            r1 = 4
            r0.setVisibility(r1)
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            com.tplink.design.text.TPTextView r0 = r0.f81005j
            r1 = 17
            r0.setGravity(r1)
            boolean r0 = r4.f78111r
            r1 = 0
            if (r0 == 0) goto L_0x003e
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            com.tplink.design.text.TPTextView r0 = r0.f81005j
            r2 = 2131954971(0x7f130d1b, float:1.9546456E38)
            r0.setText(r2)
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            android.widget.ImageView r0 = r0.f81003h
            com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel r2 = r4.f77873m
            java.lang.String r3 = r4.I1()
            int r2 = r2.getCategoryImageResource(r3)
        L_0x003a:
            r0.setImageResource(r2)
            goto L_0x008f
        L_0x003e:
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            com.tplink.design.text.TPTextView r0 = r0.f81005j
            r2 = 2131953770(0x7f13086a, float:1.954402E38)
            r0.setText(r2)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r4.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            java.util.List r0 = r0.getTssDeviceList()
            boolean r0 = x9.a.c(r0)
            if (r0 == 0) goto L_0x0085
            T r0 = r4.f28066b
            gk.cc r0 = (gk.cc) r0
            android.widget.ImageView r0 = r0.f81003h
            android.content.Context r0 = r0.getContext()
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r2 = r4.f77876p
            java.lang.Object r2 = r2.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r2 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r2
            java.util.List r2 = r2.getTssDeviceList()
            java.lang.Object r2 = r2.get(r1)
            com.tplink.apps.data.tss.model.TssDeviceBean r2 = (com.tplink.apps.data.tss.model.TssDeviceBean) r2
            com.tplink.apps.data.tss.model.TssResourceBean r2 = com.tplink.tpm5.util.extensions.b.b(r2)
            com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.a r3 = new com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.a
            r3.<init>(r4)
            com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils.d(r0, r2, r3)
            goto L_0x008f
        L_0x0085:
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            android.widget.ImageView r0 = r0.f81003h
            r2 = 2131689699(0x7f0f00e3, float:1.900842E38)
            goto L_0x003a
        L_0x008f:
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            android.widget.TextView r0 = r0.f81004i
            r2 = 8
            r0.setVisibility(r2)
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            android.widget.Button r0 = r0.f81000e
            r0.setVisibility(r2)
            T r0 = r4.f21616j
            gk.cc r0 = (gk.cc) r0
            android.widget.Button r0 = r0.f80999d
            r0.setVisibility(r1)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r4.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            boolean r0 = r0.isSupportAutoMesh()
            T r1 = r4.f21616j
            gk.cc r1 = (gk.cc) r1
            android.widget.Button r1 = r1.f80999d
            if (r0 == 0) goto L_0x00c4
            r3 = 2131953182(0x7f13061e, float:1.9542828E38)
            goto L_0x00c7
        L_0x00c4:
            r3 = 2131953080(0x7f1305b8, float:1.954262E38)
        L_0x00c7:
            r1.setText(r3)
            r4.E1()
            T r1 = r4.f21616j
            gk.cc r1 = (gk.cc) r1
            android.widget.Button r1 = r1.f80998c
            r1.setVisibility(r2)
            T r1 = r4.f21616j
            gk.cc r1 = (gk.cc) r1
            com.tplink.design.card.TPConstraintCardView r1 = r1.f81006k
            r1.setVisibility(r2)
            T r1 = r4.f21616j
            gk.cc r1 = (gk.cc) r1
            android.widget.Button r1 = r1.f80999d
            com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.b r2 = new com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.b
            r2.<init>(r4, r0)
            r1.setOnClickListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.easymesh.step.successful.EasyMeshSuccessfulFragment.u1():void");
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
