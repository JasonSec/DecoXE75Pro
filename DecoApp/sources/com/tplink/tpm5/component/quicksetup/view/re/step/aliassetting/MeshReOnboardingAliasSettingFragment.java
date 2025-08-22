package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.ArrayList;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshReOnboardingAliasSettingFragment extends MeshOnboardingBaseFragment<yb, k> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f78222s = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* renamed from: r  reason: collision with root package name */
    private int f78223r;

    private void I1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshReOnboardingAddFailFragment.H1(this.f77876p), MeshReOnboardingAddFailFragment.class.getSimpleName());
        }
    }

    private void J1() {
        if (this.f77876p.b().isTssSetup()) {
            ArrayList arrayList = new ArrayList(((k) this.f77872l).v());
            if (!O1()) {
                arrayList.addAll(this.f77876p.b().getTssBindDeviceList());
            }
            this.f77876p.b().setDeviceAliasList(arrayList);
        } else {
            this.f77876p.b().setDeviceAliasList(((k) this.f77872l).v());
        }
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            S1();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: com.tplink.tpm5.component.quicksetup.view.re.flow.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: com.tplink.tpm5.component.quicksetup.view.re.flow.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: com.tplink.tpm5.component.quicksetup.view.re.flow.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: com.tplink.tpm5.component.quicksetup.view.re.flow.b} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K1(java.lang.Boolean r3) {
        /*
            r2 = this;
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            V r1 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.re.k r1 = (com.tplink.tpm5.component.quicksetup.viewmodel.re.k) r1
            boolean r1 = r1.b0()
            r0.setHasPoeDevice(r1)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            V r1 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.re.k r1 = (com.tplink.tpm5.component.quicksetup.viewmodel.re.k) r1
            boolean r1 = r1.a0()
            r0.setHasOutdoorDevice(r1)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77876p
            java.lang.Object r0 = r0.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r0
            V r1 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.re.k r1 = (com.tplink.tpm5.component.quicksetup.viewmodel.re.k) r1
            boolean r1 = r1.Z()
            r0.setHasIndoorOutdoorSuitDevice(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x00ab
            com.tplink.tpm5.component.onboarding.template.d<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r3 = r2.f77877q
            if (r3 == 0) goto L_0x00ae
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r3 = r2.f77876p
            java.lang.Object r3 = r3.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r3 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r3
            V r0 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.re.k r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.re.k) r0
            java.util.List r0 = r0.v()
            r3.setDeviceAliasList(r0)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r3 = r2.f77876p
            java.lang.Object r3 = r3.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r3 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r3
            V r0 = r2.f77872l
            com.tplink.tpm5.component.quicksetup.viewmodel.re.k r0 = (com.tplink.tpm5.component.quicksetup.viewmodel.re.k) r0
            java.util.List r0 = r0.y()
            r3.setAvsDeviceList(r0)
            com.tplink.tpm5.component.onboarding.template.d<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r3 = r2.f77877q
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77876p
            r3.Z(r0)
            com.tplink.tpm5.component.onboarding.flow.b<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r3 = r2.f77876p
            java.lang.Object r3 = r3.b()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r3 = (com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria) r3
            boolean r3 = r3.isTssSetup()
            if (r3 == 0) goto L_0x0092
            com.tplink.tpm5.component.quicksetup.view.re.flow.c r3 = new com.tplink.tpm5.component.quicksetup.view.re.flow.c
            r0 = 0
            r3.<init>(r0)
            int r0 = r3.n()
            int r0 = r0 + -1
            com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_AVS_SETTING
            r3.m(r0, r1)
            goto L_0x00a2
        L_0x0092:
            com.tplink.tpm5.component.quicksetup.view.re.flow.b r3 = new com.tplink.tpm5.component.quicksetup.view.re.flow.b
            r3.<init>()
            int r0 = r3.n()
            int r0 = r0 + -1
            com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = com.tplink.tpm5.component.onboarding.flow.OnboardingStep.RE_DEVICE_AVS_SETTING
            r3.m(r0, r1)
        L_0x00a2:
            com.tplink.tpm5.component.onboarding.template.d<com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria> r0 = r2.f77877q
            r0.G(r3)
            r2.S1()
            goto L_0x00ae
        L_0x00ab:
            r2.J1()
        L_0x00ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSettingFragment.K1(java.lang.Boolean):void");
    }

    /* access modifiers changed from: private */
    public void L1(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            I1();
        } else if (O1()) {
            M1();
        } else {
            ((k) this.f77872l).x0(this.f77876p.b().getTssBindDeviceList());
        }
    }

    private void M1() {
        this.f77876p.b().setHasPoeDevice(((k) this.f77872l).b0());
        this.f77876p.b().setHasOutdoorDevice(((k) this.f77872l).a0());
        this.f77876p.b().setHasIndoorOutdoorSuitDevice(((k) this.f77872l).Z());
        this.f77875o.S();
        if (!((k) this.f77872l).y().isEmpty()) {
            ((k) this.f77872l).A();
        } else {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public void N1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.l();
                return;
            }
            return;
        }
        I1();
    }

    private boolean O1() {
        return this.f77876p.b().getTssBindDeviceList() == null || this.f77876p.b().getTssBindDeviceList().isEmpty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Boolean bool) {
        M1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    @NonNull
    public static MeshReOnboardingAliasSettingFragment R1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingAliasSettingFragment meshReOnboardingAliasSettingFragment = new MeshReOnboardingAliasSettingFragment();
        meshReOnboardingAliasSettingFragment.setArguments(bundle);
        return meshReOnboardingAliasSettingFragment;
    }

    private void S1() {
        ((yb) this.f21616j).f86657b.setText(R.string.mesh_onboarding_add_deco_success);
        T t10 = this.f21616j;
        ((yb) t10).f86657b.announceForAccessibility(((yb) t10).f86657b.getText());
        ((yb) this.f21616j).f86658c.setImageResource(this.f78223r);
        ((yb) this.f21616j).f86661f.setVisibility(0);
        ((yb) this.f21616j).f86660e.setVisibility(4);
        ((yb) this.f21616j).f86660e.freeCache();
        ((yb) this.f21616j).f86660e.stop();
        this.f21617k.postDelayed(new i0(this), 1000);
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        int i10;
        super.h1();
        PAGFile R = ExtensionsKt.R(requireContext(), f78222s);
        if (((k) this.f77872l).e0()) {
            if (((k) this.f77872l).K().size() == 1) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = ((k) this.f77872l).K().get(0);
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel());
                if (fromModelOrDefault != null) {
                    i10 = fromModelOrDefault.getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor());
                }
            } else {
                i10 = R.mipmap.ill_general_deco_style;
            }
            this.f78223r = i10;
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f78223r)));
            ((yb) this.f21616j).f86660e.setComposition(R);
            ((yb) this.f21616j).f86660e.setRepeatCount(0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f21616j).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new a(pAGView));
            ((k) this.f77872l).y0();
        }
        i10 = this.f77873m.getCategoryImageResource();
        this.f78223r = i10;
        R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f78223r)));
        ((yb) this.f21616j).f86660e.setComposition(R);
        ((yb) this.f21616j).f86660e.setRepeatCount(0);
        g7.b bVar2 = this.f21617k;
        PAGView pAGView2 = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView2);
        bVar2.post(new a(pAGView2));
        ((k) this.f77872l).y0();
    }

    /* access modifiers changed from: protected */
    public Class<k> r1() {
        return k.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (this.f77876p.b().isTssSetup()) {
            ((k) this.f77872l).V(this.f77876p.b());
            ((k) this.f77872l).B0(this.f77876p.b().getDeviceAliasList());
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10;
        TPTextView tPTextView;
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f77876p.b().isTssSetup()) {
            tPTextView = ((yb) this.f21616j).f86657b;
            i10 = R.string.deco_tss_sync_settings;
        } else {
            tPTextView = ((yb) this.f21616j).f86657b;
            i10 = R.string.mesh_onboarding_apply_settings;
        }
        tPTextView.setText(i10);
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((k) this.f77872l).w().j(getViewLifecycleOwner(), new j0(this));
        ((k) this.f77872l).L().j(getViewLifecycleOwner(), new k0(this));
        ((k) this.f77872l).z().j(getViewLifecycleOwner(), new l0(this));
        ((k) this.f77872l).J().j(getViewLifecycleOwner(), new m0(this));
    }
}
