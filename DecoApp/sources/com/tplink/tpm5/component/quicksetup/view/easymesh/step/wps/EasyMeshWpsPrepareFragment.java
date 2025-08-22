package com.tplink.tpm5.component.quicksetup.view.easymesh.step.wps;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.po;
import gk.v9;
import ld.b;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class EasyMeshWpsPrepareFragment extends MeshOnboardingBaseFragment<v9, t0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78116t = "pag/onboarding/easymesh/easy_mesh_prepare_device.pag";

    /* renamed from: r  reason: collision with root package name */
    private s0 f78117r;

    /* renamed from: s  reason: collision with root package name */
    private c f78118s;

    private void J1() {
        String str;
        OnboardingDeviceModel onboardingDeviceModel;
        if (getContext() != null) {
            PAGView pAGView = new PAGView(getContext());
            pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ((v9) this.f28066b).f85892j.addView(pAGView);
            PAGFile R = ExtensionsKt.R(getContext(), f78116t);
            if (this.f77876p.b().isEasyMeshSetup()) {
                onboardingDeviceModel = OnboardingDeviceModel.fromModelOrDefault(this.f78117r.r().getDeviceModel());
                str = b.d(this.f78117r.r());
            } else {
                onboardingDeviceModel = this.f77876p.b().getDeviceModel();
                str = this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getDeviceColor();
            }
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), onboardingDeviceModel.getCategoryImageResource(str))));
            pAGView.freeCache();
            pAGView.setComposition(R);
            pAGView.setRepeatCount(1);
            pAGView.play();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78118s == null) {
            this.f78118s = new c();
        }
        if (!this.f78118s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/wps/EasyMeshWpsPrepareFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78118s == null) {
            this.f78118s = new c();
        }
        if (!this.f78118s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/wps/EasyMeshWpsPrepareFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f78118s == null) {
            this.f78118s = new c();
        }
        if (!this.f78118s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/wps/EasyMeshWpsPrepareFragment", "lambda$initView$2", new Object[]{view}))) {
            if (this.f77876p.b().isEasyMeshSetup()) {
                S1(true);
            } else {
                R1();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f78118s == null) {
            this.f78118s = new c();
        }
        if (!this.f78118s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/wps/EasyMeshWpsPrepareFragment", "lambda$initView$3", new Object[]{view})) && getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f78118s == null) {
            this.f78118s = new c();
        }
        if (!this.f78118s.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/wps/EasyMeshWpsPrepareFragment", "lambda$showConnectionGuideDialog$4", new Object[]{view}))) {
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.l();
            }
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(TPModalBottomSheet tPModalBottomSheet, View view) {
        po a10 = po.a(view);
        a10.f84503b.setOnClickListener(new e(this, tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f84506e);
    }

    @NonNull
    public static EasyMeshWpsPrepareFragment Q1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshWpsPrepareFragment easyMeshWpsPrepareFragment = new EasyMeshWpsPrepareFragment();
        easyMeshWpsPrepareFragment.setArguments(bundle);
        return easyMeshWpsPrepareFragment;
    }

    private void R1() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_warning_ring_error).K(true).z(false).m(R.drawable.mp_svg_cross_circle_surface).x(R.string.talkback_close).f(R.layout.sheet_easy_mesh_wired_connect_guide).g(new f(this)).L(getChildFragmentManager(), "EasyMeshWiredConnectGuideModalBottomSheet");
    }

    private void S1(boolean z10) {
        int i10 = 8;
        ((v9) this.f28066b).f85903u.setVisibility(z10 ? 8 : 0);
        ConstraintLayout constraintLayout = ((v9) this.f28066b).f85902t;
        if (z10) {
            i10 = 0;
        }
        constraintLayout.setVisibility(i10);
        g.b(z10 ? ((v9) this.f21616j).f85889g : ((v9) this.f21616j).f85898p);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: I1 */
    public v9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return v9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return this.f77876p.b().isEasyMeshSetup() ? a.d.f59602t1 : a.d.D1;
    }

    public boolean m() {
        if (((v9) this.f28066b).f85902t.getVisibility() == 0) {
            S1(false);
            return true;
        } else if (!this.f77876p.b().isEasyMeshSetup()) {
            return super.m();
        } else {
            B1();
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public Class<t0> r1() {
        return t0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((v9) this.f21616j).f85901s.f22378b);
        ((v9) this.f21616j).f85901s.f22378b.setNavigationOnClickListener(new a(this));
        ((v9) this.f21616j).f85891i.setOnClickListener(new b(this));
        ((v9) this.f21616j).f85885c.setOnClickListener(new c(this));
        if (this.f77876p.b().isEasyMeshSetup()) {
            J1();
        } else {
            ((v9) this.f21616j).f85898p.setText(R.string.easy_mesh_agent_add_deco_as_agent_via_wps_title);
            ((v9) this.f21616j).f85895m.setVisibility(0);
            ((v9) this.f21616j).f85884b.setVisibility(8);
        }
        ((v9) this.f21616j).f85899q.setOnClickListener(new d(this));
        T t10 = this.f21616j;
        g.x(((v9) t10).f85901s.f22378b, ((v9) t10).f85898p);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        if (this.f77876p.b().isEasyMeshSetup()) {
            this.f78117r = (s0) new w0(getActivity() == null ? this : getActivity(), (w0.b) new u0(getActivity(), this.f77876p.b())).a(s0.class);
        }
    }
}
