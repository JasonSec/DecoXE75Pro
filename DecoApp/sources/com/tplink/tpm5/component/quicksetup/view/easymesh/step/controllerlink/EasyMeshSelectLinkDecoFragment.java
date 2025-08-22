package com.tplink.tpm5.component.quicksetup.view.easymesh.step.controllerlink;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import gk.oo;
import gk.r9;
import java.util.List;
import sb.c;
import sb.d;

public class EasyMeshSelectLinkDecoFragment extends MeshOnboardingBaseFragment<r9, s0> {

    /* renamed from: t  reason: collision with root package name */
    private static c f78068t;

    /* renamed from: r  reason: collision with root package name */
    private com.tplink.tpm5.component.quicksetup.adapter.c f78069r;

    /* renamed from: s  reason: collision with root package name */
    private c f78070s;

    private void I1() {
        if (this.f77877q != null) {
            this.f77876p.b().setDeviceModel(((s0) this.f77872l).s());
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78070s == null) {
            this.f78070s = new c();
        }
        if (!this.f78070s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllerlink/EasyMeshSelectLinkDecoFragment", "lambda$initView$1", new Object[]{view}))) {
            ((s0) this.f77872l).E((GenericDevice) view.getTag());
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78070s == null) {
            this.f78070s = new c();
        }
        if (!this.f78070s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllerlink/EasyMeshSelectLinkDecoFragment", "lambda$initView$2", new Object[]{view}))) {
            P1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(List list) {
        this.f78069r.h(list);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void M1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78068t == null) {
            f78068t = new c();
        }
        if (!f78068t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controllerlink/EasyMeshSelectLinkDecoFragment", "lambda$showEasyMeshHelpFragment$3", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void N1(TPModalBottomSheet tPModalBottomSheet, View view) {
        oo a10 = oo.a(view);
        a10.f84251b.setOnClickListener(new b(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f84254e);
    }

    @NonNull
    public static EasyMeshSelectLinkDecoFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshSelectLinkDecoFragment easyMeshSelectLinkDecoFragment = new EasyMeshSelectLinkDecoFragment();
        easyMeshSelectLinkDecoFragment.setArguments(bundle);
        return easyMeshSelectLinkDecoFragment;
    }

    private void P1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_warning_ring_error).K(true).z(false).m(R.drawable.mp_svg_cross_circle_surface).f(R.layout.sheet_easy_mesh_link_device_guide).g(new a()).L(getChildFragmentManager(), EasyMeshSelectLinkDecoFragment.class.getSimpleName());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: H1 */
    public r9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return r9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59596s1;
    }

    public boolean m() {
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.G(new com.tplink.tpm5.component.quicksetup.view.easymesh.flow.c(false, true));
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((r9) this.f21616j).f84962f.f22378b);
        com.tplink.tpm5.component.quicksetup.adapter.c cVar = new com.tplink.tpm5.component.quicksetup.adapter.c();
        this.f78069r = cVar;
        cVar.g(new c(this));
        ((r9) this.f21616j).f84959c.setAdapter(this.f78069r);
        ((r9) this.f21616j).f84958b.setOnClickListener(new d(this));
        g.g(((r9) this.f21616j).f84958b).g();
        T t10 = this.f21616j;
        g.x(((r9) t10).f84962f.f22378b, ((r9) t10).f84961e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((s0) this.f77872l).q().j(getViewLifecycleOwner(), new e(this));
    }
}
