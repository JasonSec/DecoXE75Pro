package com.tplink.tpm5.component.quicksetup.view.re.step.discover;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshBleOffFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshNotFoundDeviceFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshReOnboardingDiscoverFragment extends MeshOnboardingNetBaseFragment<yb, k0> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f78313u = "pag/onboarding/softap/mesh_onboarding_ble_scan.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f78314v = "pag/onboarding/softap/mesh_onboarding_wifi_scan.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f78315w = "pag/onboarding/softap/mesh_onboarding_ble_appear.pag";

    /* renamed from: x  reason: collision with root package name */
    private static final String f78316x = "pag/onboarding/softap/mesh_onboarding_wifi_appear.pag";

    /* renamed from: y  reason: collision with root package name */
    private static final String f78317y = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* renamed from: t  reason: collision with root package name */
    private boolean f78318t;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            MeshReOnboardingDiscoverFragment meshReOnboardingDiscoverFragment = MeshReOnboardingDiscoverFragment.this;
            meshReOnboardingDiscoverFragment.G3(meshReOnboardingDiscoverFragment.g3(), 0);
            MeshReOnboardingDiscoverFragment.this.J3();
            ((yb) MeshReOnboardingDiscoverFragment.this.f21616j).f86660e.removeListener(this);
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    class b implements PAGView.PAGViewListener {
        b() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
        }

        public void onAnimationRepeat(PAGView pAGView) {
            ((yb) MeshReOnboardingDiscoverFragment.this.f21616j).f86660e.removeListener(this);
            MeshReOnboardingDiscoverFragment.this.w3();
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(DialogInterface dialogInterface, int i10) {
        k3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(DialogInterface dialogInterface) {
        z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            T0("tplink://modular.platform/feature/more/ecomode/general");
            getActivity().finish();
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(DialogInterface dialogInterface, int i10) {
        k3();
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshReOnboardingDiscoverFragment E3(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingDiscoverFragment meshReOnboardingDiscoverFragment = new MeshReOnboardingDiscoverFragment();
        meshReOnboardingDiscoverFragment.setArguments(bundle);
        return meshReOnboardingDiscoverFragment;
    }

    private void F3(QsNegotiationResult qsNegotiationResult) {
        if (qsNegotiationResult == null) {
            k3();
            return;
        }
        int componentVersion = qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP);
        this.f77876p.b().setOnboardingApVersion(componentVersion);
        QsMasterResult masterResult = this.f77876p.b().getMasterResult();
        if (masterResult == null) {
            masterResult = new QsMasterResult();
        }
        masterResult.setOnBoardingVersion(componentVersion);
        masterResult.setSupportREModelVersion(qsNegotiationResult.getComponentVersion(EnumComponent.QS_SUPPORT_RE_MODEL));
        this.f77876p.b().setMasterResult(masterResult);
        if (componentVersion >= 1) {
            ComponentExtraInfoBean extraInfo = qsNegotiationResult.getExtraInfo();
            if (extraInfo != null) {
                String deviceModel = extraInfo.getDeviceModel();
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(extraInfo.getDeviceModel());
                if (fromModelOrDefault != null) {
                    deviceModel = fromModelOrDefault.getModel();
                }
                if (!TextUtils.isEmpty(deviceModel)) {
                    ((k0) this.f77872l).T(componentVersion);
                    ((k0) this.f77872l).S(fromModelOrDefault);
                    e3();
                    return;
                }
            } else {
                return;
            }
        }
        k3();
    }

    private void H3() {
        if (getContext() != null) {
            new x2.b(getContext()).d(false).m(R.string.dashboard_add_new_device_need_to_update_firmware).B(R.string.update, new g(this)).r(R.string.common_cancel, new h(this)).y(new i(this)).O();
        }
    }

    private void I3() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.wifi_schedule_cannot_add_deco).B(R.string.wifi_schedule_go_to_set, new o(this)).r(R.string.common_cancel, new p(this)).O();
        }
    }

    /* access modifiers changed from: private */
    public void J3() {
        if (!((k0) this.f77872l).J()) {
            this.f77875o.S();
        }
        ((k0) this.f77872l).Y(((yb) this.f21616j).f86660e.duration() / 1000);
    }

    private void e3() {
        if (!this.f77875o.j1(this.f77876p.b().getMasterResult())) {
            H3();
        } else if (((k0) this.f77872l).J()) {
            if (((k0) this.f77872l).K()) {
                I3();
                return;
            }
            this.f77875o.u3();
            n3();
        } else if (((k0) this.f77872l).z() >= 2) {
            q3();
        } else {
            p3();
        }
    }

    private String f3() {
        return this.f77876p.b().isTssSetup() ? f78317y : ((k0) this.f77872l).J() ? f78316x : f78315w;
    }

    /* access modifiers changed from: private */
    public String g3() {
        return this.f77876p.b().isTssSetup() ? f78317y : ((k0) this.f77872l).J() ? f78314v : f78313u;
    }

    private void h3() {
        ((k0) this.f77872l).o();
        ((k0) this.f77872l).l();
        if (this.f77877q != null) {
            this.f77877q.g(MeshNotFoundDeviceFragment.N1(false, false, true), MeshNotFoundDeviceFragment.class.getSimpleName());
        }
    }

    private void i3() {
        ((k0) this.f77872l).o();
        ((k0) this.f77872l).l();
        if (this.f77877q != null) {
            this.f77877q.g(MeshNotFoundDeviceFragment.N1(false, true, true), MeshNotFoundDeviceFragment.class.getSimpleName());
        }
    }

    private void j3() {
        ((k0) this.f77872l).Z();
        ((k0) this.f77872l).l();
        if (this.f77877q != null) {
            this.f77877q.g(new MeshBleOffFragment(), MeshBleOffFragment.class.getSimpleName());
        }
    }

    private void k3() {
        this.f77877q.g(this.f77876p.b().isReWifiOnboarding() ? MeshNotFoundDeviceFragment.N1(true, false, true) : MeshNotFoundDeviceFragment.N1(false, true, true), MeshNotFoundDeviceFragment.class.getSimpleName());
    }

    private void l3() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshDisconnectionErrorFragment(), MeshDisconnectionErrorFragment.class.getName());
        }
    }

    private void m3() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshReOnboardingOldFirmwareFragment(), MeshReOnboardingOldFirmwareFragment.class.getName());
        }
    }

    private void n3() {
        if (((yb) this.f21616j).f86660e.getAnimationScale(requireContext()) == 0.0f) {
            w3();
        } else {
            ((yb) this.f21616j).f86660e.addListener(new b());
        }
    }

    private void o3() {
        if (this.f77877q != null) {
            this.f77877q.g(new MeshAPNoInternetFragment(), MeshAPNoInternetFragment.class.getSimpleName());
        }
    }

    private void p3() {
        if (((k0) this.f77872l).B() >= 2) {
            m3();
        } else {
            n3();
        }
    }

    private void q3() {
        if (((k0) this.f77872l).B() >= 2) {
            t3();
        } else if (((k0) this.f77872l).I()) {
            n3();
        } else {
            o3();
        }
    }

    /* access modifiers changed from: private */
    public void r3(@NonNull Integer num) {
        int intValue = num.intValue();
        if (intValue == 1) {
            j3();
        } else if (intValue == 2) {
            I2();
        } else if (intValue == 3) {
            A2();
        } else if (intValue == 4) {
            z2();
        }
    }

    /* access modifiers changed from: private */
    public void s3(@NonNull com.tplink.tpm5.component.quicksetup.bean.b bVar) {
        ((k0) this.f77872l).Z();
        if (bVar.b() == 0) {
            ((k0) this.f77872l).w();
        } else if (bVar.b() == -1500) {
            i3();
        } else {
            h3();
        }
    }

    private void t3() {
        this.f78318t = true;
        if (this.f77877q != null) {
            this.f77877q.g(MeshReOnboardingTooFarFragment.H1(true), MeshReOnboardingTooFarFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void u3(k<QsNegotiationResult> kVar) {
        if (kVar != null) {
            if (kVar.j()) {
                F3(kVar.c());
                return;
            } else if (((k0) this.f77872l).G(kVar.d())) {
                l3();
                return;
            }
        }
        k3();
    }

    private void v3() {
        G3(f3(), 1);
        ((yb) this.f21616j).f86660e.addListener(new a());
    }

    /* access modifiers changed from: private */
    public void w3() {
        if (this.f77877q != null) {
            this.f77875o.O2(((k0) this.f77872l).r());
            if (!((k0) this.f77872l).J()) {
                this.f77876p.b().setDeviceModel(((k0) this.f77872l).A());
            }
            this.f77876p.b().setReWifiOnboarding(((k0) this.f77872l).J());
            this.f77876p.b().setAlreadyShowDeviceTooFar(this.f78318t);
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(Void voidR) {
        v3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(Void voidR) {
        j3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(DialogInterface dialogInterface, int i10) {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), FirmwareActivity.class));
            getActivity().finish();
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: protected */
    public void G3(String str, int i10) {
        int i11;
        PAGFile R = ExtensionsKt.R(requireContext(), str);
        if (this.f77876p.b().isTssSetup()) {
            if (this.f77876p.b().getDeviceTssResult().size() == 1) {
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(this.f77876p.b().getDeviceTssResult().get(0).getDeviceModel());
                if (fromModelOrDefault == null) {
                    fromModelOrDefault = this.f77873m;
                }
                i11 = fromModelOrDefault.getCategoryImageResource();
            } else {
                i11 = R.mipmap.ill_general_deco_style;
            }
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), i11)));
        }
        ((yb) this.f21616j).f86660e.setComposition(R);
        ((yb) this.f21616j).f86660e.setRepeatCount(i10);
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView);
        bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
    }

    /* access modifiers changed from: protected */
    /* renamed from: d3 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        v3();
    }

    public void onDestroy() {
        super.onDestroy();
        V v10 = this.f77872l;
        if (v10 != null) {
            ((k0) v10).l();
        }
    }

    public void onResume() {
        super.onResume();
        this.f77875o.n3(System.currentTimeMillis());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
        }
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((k0) this.f77872l).E(this.f77876p.b().getMasterResult());
        if (!this.f77876p.b().isReWifiOnboarding()) {
            ((k0) this.f77872l).U(false);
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
            i10 = R.string.quicksetup_add_new_device_looking_for_m5;
        }
        tPTextView.setText(i10);
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((k0) this.f77872l).u().j(getViewLifecycleOwner(), new j(this));
        ((k0) this.f77872l).t().j(getViewLifecycleOwner(), new k(this));
        ((k0) this.f77872l).q().j(getViewLifecycleOwner(), new l(this));
        ((k0) this.f77872l).v().j(getViewLifecycleOwner(), new m(this));
        ((k0) this.f77872l).s().j(getViewLifecycleOwner(), new n(this));
    }
}
