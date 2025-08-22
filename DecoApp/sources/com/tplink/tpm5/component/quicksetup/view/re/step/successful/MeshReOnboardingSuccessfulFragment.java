package com.tplink.tpm5.component.quicksetup.view.re.step.successful;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.util.n;
import b.b;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.QsReAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.f;
import gk.cc;
import java.util.Iterator;
import sb.c;
import sb.d;

public class MeshReOnboardingSuccessfulFragment extends MeshOnboardingBaseFragment<cc, f> {

    /* renamed from: t  reason: collision with root package name */
    private static final float f78368t = 50.0f;

    /* renamed from: r  reason: collision with root package name */
    private final g<Intent> f78369r = L1();

    /* renamed from: s  reason: collision with root package name */
    private c f78370s;

    private void J1() {
        if (getContext() != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) ((cc) this.f21616j).f80999d.getLayoutParams();
            bVar.bottomMargin = a.b(getContext(), 50.0f);
            ((cc) this.f21616j).f80999d.setLayoutParams(bVar);
        }
    }

    @NonNull
    private g<Intent> L1() {
        return registerForActivityResult(new b.n(), new g(this));
    }

    private void M1() {
        n<String, Bundle> c10 = rf.a.c("trial", a.c.Z4, "security", a.c.Z4);
        this.f78369r.b(r0((String) c10.f9452a, (Bundle) c10.f9453b, (Integer) null));
    }

    private void N1() {
        if (this.f77877q != null) {
            if (this.f77876p.b().isFastSwitchSetup()) {
                O1();
            } else {
                Intent intent = new Intent();
                intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
                requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            }
            this.f77877q.l();
        }
    }

    private void O1() {
        com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b bVar;
        int m10;
        OnboardingStep onboardingStep;
        p.t().u0((int) ((System.currentTimeMillis() - this.f77876p.b().getStartReplaceTime()) / 1000), this.f77875o.G1());
        if (this.f77873m.isPoE()) {
            bVar = new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b();
            bVar.l(bVar.m(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
            m10 = bVar.m();
            onboardingStep = OnboardingStep.POE_MOUNT_GUIDE;
        } else if (this.f77873m.isOutdoor()) {
            bVar = new com.tplink.tpm5.component.quicksetup.view.fastswitch.flow.b();
            if (this.f77876p.b().isHasIndoorOutdoorSuitDevice()) {
                bVar.l(bVar.m(), OnboardingStep.PLUG_IN_SUIT);
                bVar.l(bVar.m(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                m10 = bVar.m();
                onboardingStep = OnboardingStep.SUCCESSFUL_SUIT_SETUP;
            } else {
                bVar.l(bVar.m(), OnboardingStep.RE_DEVICE_OUTDOOR_WIRED_GUIDE);
                m10 = bVar.m();
                onboardingStep = OnboardingStep.OUTDOOR_MOUNT_GUIDE;
            }
        } else {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f77876p.b().getMasterResult());
            requireActivity().setResult(MeshOnboardingActivity.f76511y1, intent);
            return;
        }
        bVar.l(m10, onboardingStep);
        this.f77875o.f3(onboardingStep);
        this.f77877q.G(bVar);
    }

    private void P1() {
        ((cc) this.f21616j).f80999d.setOnClickListener(new e(this));
        ((cc) this.f21616j).f80998c.setOnClickListener(new f(this));
    }

    private void Q1() {
        ImageView imageView;
        int categoryImageResource;
        if (!this.f77876p.b().isReWifiOnboarding()) {
            imageView = ((cc) this.f21616j).f81003h;
            categoryImageResource = this.f77873m.getCategoryImageResource();
        } else if (this.f77876p.b().isFastSwitchSetup()) {
            imageView = ((cc) this.f21616j).f81003h;
            categoryImageResource = this.f77873m.getCategoryImageResource(this.f77876p.b().getMasterResult().getDeviceColor());
        } else {
            boolean z10 = false;
            if (this.f77876p.b().getDeviceAliasList().size() == 1) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f77876p.b().getDeviceAliasList().get(0);
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel());
                if (fromModelOrDefault != null) {
                    ((cc) this.f21616j).f81003h.setImageResource(fromModelOrDefault.getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor()));
                } else {
                    ((cc) this.f21616j).f81003h.setImageResource(this.f77873m.getCategoryImageResource());
                }
                if (fromModelOrDefault == null || !fromModelOrDefault.isIndoorOutdoorSuit() || !fromModelOrDefault.isOutdoor()) {
                    return;
                }
            } else {
                ((cc) this.f21616j).f81003h.setImageResource(R.mipmap.ill_general_deco_style);
                ((cc) this.f21616j).f81005j.setText(getString(R.string.mesh_onboarding_add_multi_deco_success, Integer.valueOf(this.f77876p.b().getDeviceAliasList().size())));
                Iterator<DiscoveredDeviceAliasBean> it2 = this.f77876p.b().getDeviceAliasList().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        OnboardingDeviceModel fromModelOrDefault2 = OnboardingDeviceModel.fromModelOrDefault(it2.next().getDeviceModel());
                        if (fromModelOrDefault2 != null && fromModelOrDefault2.isIndoorOutdoorSuit() && fromModelOrDefault2.isOutdoor()) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z10) {
                    return;
                }
            }
            ((cc) this.f21616j).f81005j.setText(R.string.onboarding_mount_the_outdoor_deco_title);
            ((cc) this.f21616j).f81004i.setText(R.string.onboarding_mount_the_outdoor_deco_tips);
            return;
        }
        imageView.setImageResource(categoryImageResource);
    }

    private void R1() {
        boolean isHasOutdoorDevice = this.f77876p.b().isHasOutdoorDevice();
        boolean isHasPoeDevice = this.f77876p.b().isHasPoeDevice();
        if (isHasOutdoorDevice && isHasPoeDevice) {
            ((cc) this.f21616j).f81007l.getRoot().setVisibility(0);
            ((cc) this.f21616j).f81004i.setVisibility(0);
            ((cc) this.f21616j).f80999d.setVisibility(8);
            ((cc) this.f21616j).f80998c.setVisibility(8);
            ((cc) this.f21616j).f81000e.setVisibility(8);
            ((cc) this.f21616j).f81006k.setVisibility(0);
            ((cc) this.f21616j).f81001f.setTitleText(getString(R.string.quicksetup_add_new_device_success_outdoor_mount, getString(R.string.outdoor_mounting_outdoor_model)));
            ((cc) this.f21616j).f81002g.setTitleText(getString(R.string.quicksetup_add_new_device_success_outdoor_mount, getString(R.string.outdoor_mounting_poe_model)));
        } else if (isHasOutdoorDevice || isHasPoeDevice) {
            ((cc) this.f21616j).f81007l.getRoot().setVisibility(4);
            ((cc) this.f21616j).f81004i.setVisibility(0);
            ((cc) this.f21616j).f80999d.setVisibility(8);
            ((cc) this.f21616j).f80998c.setVisibility(8);
            ((cc) this.f21616j).f81000e.setVisibility(0);
            ((cc) this.f21616j).f81006k.setVisibility(8);
            ((cc) this.f21616j).f81000e.setText(R.string.quicksetup_add_new_device_success_outdoor_mount_deco);
        } else {
            ((cc) this.f21616j).f81007l.getRoot().setVisibility(4);
            ((cc) this.f21616j).f81005j.setGravity(17);
            ((cc) this.f21616j).f81004i.setVisibility(8);
            ((cc) this.f21616j).f80999d.setVisibility(0);
            if (this.f77876p.b().isTssSetup()) {
                J1();
                ((cc) this.f21616j).f80998c.setVisibility(8);
            } else {
                ((cc) this.f21616j).f80998c.setVisibility(0);
            }
            ((cc) this.f21616j).f81000e.setVisibility(8);
            ((cc) this.f21616j).f81006k.setVisibility(8);
        }
    }

    private void S1() {
        ((cc) this.f21616j).f81000e.setOnClickListener(new b(this));
        ((cc) this.f21616j).f81002g.setOnClickListener(new c(this));
        ((cc) this.f21616j).f81001f.setOnClickListener(new d(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(ActivityResult activityResult) {
        if (activityResult.c() == -1) {
            N1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f78370s == null) {
            this.f78370s = new c();
        }
        if (!this.f78370s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/successful/MeshReOnboardingSuccessfulFragment", "lambda$initCommonButtonClickListener$0", new Object[]{view}))) {
            if (((f) this.f77872l).l()) {
                M1();
            } else {
                c2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f78370s == null) {
            this.f78370s = new c();
        }
        if (!this.f78370s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/successful/MeshReOnboardingSuccessfulFragment", "lambda$initCommonButtonClickListener$1", new Object[]{view}))) {
            if (this.f77876p.b().isFastSwitchSetup()) {
                p.t().u0((int) ((System.currentTimeMillis() - this.f77876p.b().getStartReplaceTime()) / 1000), this.f77875o.G1());
            } else {
                sk.c.k().v(a.b.f59313s0, a.C0470a.f59091b5, new QsReAnalysisBean(this.f77875o.w0()).toString());
            }
            if (this.f77877q != null) {
                Intent intent = new Intent();
                intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
                requireActivity().setResult(MeshOnboardingActivity.V1, intent);
                this.f77877q.l();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(View view) {
        int n10;
        OnboardingStep onboardingStep;
        if (this.f78370s == null) {
            this.f78370s = new c();
        }
        if (!this.f78370s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/successful/MeshReOnboardingSuccessfulFragment", "lambda$initSpecialButtonClickListener$2", new Object[]{view})) && this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.re.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.re.flow.b();
            if (this.f77876p.b().isHasIndoorOutdoorSuitDevice()) {
                bVar.m(bVar.n(), OnboardingStep.PLUG_IN_SUIT);
                bVar.m(bVar.n(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                n10 = bVar.n();
                onboardingStep = OnboardingStep.SUCCESSFUL_SUIT_SETUP;
            } else {
                if (this.f77876p.b().isHasPoeDevice()) {
                    bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
                    int n11 = bVar.n();
                    OnboardingStep onboardingStep2 = OnboardingStep.POE_MOUNT_GUIDE;
                    bVar.m(n11, onboardingStep2);
                    this.f77875o.f3(onboardingStep2);
                }
                if (this.f77876p.b().isHasOutdoorDevice()) {
                    bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_OUTDOOR_WIRED_GUIDE);
                    n10 = bVar.n();
                    onboardingStep = OnboardingStep.OUTDOOR_MOUNT_GUIDE;
                }
                this.f77877q.G(bVar);
                this.f77877q.l();
                d2();
            }
            bVar.m(n10, onboardingStep);
            this.f77875o.f3(onboardingStep);
            this.f77877q.G(bVar);
            this.f77877q.l();
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        OnboardingStep onboardingStep;
        int i10;
        if (this.f78370s == null) {
            this.f78370s = new c();
        }
        if (!this.f78370s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/successful/MeshReOnboardingSuccessfulFragment", "lambda$initSpecialButtonClickListener$3", new Object[]{view})) && this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.re.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.re.flow.b();
            if (this.f77876p.b().isHasIndoorOutdoorSuitDevice()) {
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.POE_MOUNT_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.PLUG_IN_SUIT);
                bVar.m(bVar.n(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                i10 = bVar.n();
                onboardingStep = OnboardingStep.SUCCESSFUL_SUIT_SETUP;
            } else {
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.POE_MOUNT_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_OUTDOOR_WIRED_GUIDE);
                i10 = bVar.n();
                onboardingStep = OnboardingStep.OUTDOOR_MOUNT_GUIDE;
            }
            bVar.m(i10, onboardingStep);
            this.f77875o.f3(onboardingStep);
            this.f77877q.G(bVar);
            this.f77877q.l();
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        OnboardingStep onboardingStep;
        int i10;
        if (this.f78370s == null) {
            this.f78370s = new c();
        }
        if (!this.f78370s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/successful/MeshReOnboardingSuccessfulFragment", "lambda$initSpecialButtonClickListener$4", new Object[]{view})) && this.f77877q != null) {
            com.tplink.tpm5.component.quicksetup.view.re.flow.b bVar = new com.tplink.tpm5.component.quicksetup.view.re.flow.b();
            if (this.f77876p.b().isHasIndoorOutdoorSuitDevice()) {
                bVar.m(bVar.n(), OnboardingStep.PLUG_IN_SUIT);
                bVar.m(bVar.n(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.POE_MOUNT_GUIDE);
                i10 = bVar.n();
                onboardingStep = OnboardingStep.SUCCESSFUL_SUIT_SETUP;
            } else {
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_OUTDOOR_WIRED_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.OUTDOOR_MOUNT_GUIDE);
                bVar.m(bVar.n(), OnboardingStep.RE_DEVICE_POE_POWER_GUIDE);
                i10 = bVar.n();
                onboardingStep = OnboardingStep.POE_MOUNT_GUIDE;
            }
            bVar.m(i10, onboardingStep);
            this.f77875o.f3(onboardingStep);
            this.f77877q.G(bVar);
            this.f77877q.l();
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(DialogInterface dialogInterface, int i10) {
        if (this.f77877q != null) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.y(Integer.valueOf(MeshOnboardingActivity.f76511y1), intent);
            }
        }
    }

    @NonNull
    public static MeshReOnboardingSuccessfulFragment a2(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingSuccessfulFragment meshReOnboardingSuccessfulFragment = new MeshReOnboardingSuccessfulFragment();
        meshReOnboardingSuccessfulFragment.setArguments(bundle);
        return meshReOnboardingSuccessfulFragment;
    }

    private void b2() {
        new x2.b(requireContext()).n(Html.fromHtml(getString(R.string.poe_mounting_guide_entry_tips))).B(R.string.common_ok, new a(this)).O();
    }

    private void c2() {
        Intent intent = new Intent(requireContext(), IacContainerActivity.class);
        intent.putExtra(IacContainerActivity.W, this.f77876p.b().getRealDeviceModel());
        intent.putExtra(IacContainerActivity.S, IAMPageId.PAGE_RE_ONBOARDING_DONE);
        intent.putExtra(IacContainerActivity.X, this.f77875o.i1());
        this.f78369r.b(intent);
    }

    private void d2() {
        sk.c.k().v(a.b.f59313s0, a.C0470a.f59099c5, new QsReAnalysisBean(this.f77876p.b().isHasPoeDevice(), this.f77876p.b().isHasOutdoorDevice()).toString());
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public cc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return cc.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (((cc) this.f21616j).f81007l.getRoot().getVisibility() != 0) {
            return true;
        }
        b2();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<f> r1() {
        return f.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (this.f77876p.b().getDeviceAliasList() != null) {
            this.f77875o.H3(this.f77876p.b().getDeviceAliasList(), this.f77876p.b().isTssSetup() || this.f77876p.b().isTssV2Setup());
        }
        if (!this.f77876p.b().isFastSwitchSetup()) {
            this.f77875o.W3();
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((cc) this.f21616j).f81007l.f22378b);
        ((cc) this.f21616j).f81007l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((cc) this.f21616j).f81007l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        R1();
        Q1();
        P1();
        S1();
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((cc) t10).f81007l.f22378b, ((cc) t10).f81005j);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
