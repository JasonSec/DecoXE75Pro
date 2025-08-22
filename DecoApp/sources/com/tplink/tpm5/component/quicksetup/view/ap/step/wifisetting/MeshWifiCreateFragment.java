package com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.ap.step.configbackup.MeshConfigBackupErrorFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.k0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.hd;
import java.util.Locale;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshWifiCreateFragment extends MeshOnboardingNetBaseFragment<hd, k0> {
    private static final String A = "pag/onboarding/wifisetting/mesh_onboarding_creating_network.pag";
    private static final String B = "pag/onboarding/internetdetect/mesh_onboarding_internet_detect.pag";

    /* renamed from: u  reason: collision with root package name */
    private static final int f77756u = 5;

    /* renamed from: v  reason: collision with root package name */
    private static final int f77757v = 90;

    /* renamed from: w  reason: collision with root package name */
    private static final int f77758w = 100;

    /* renamed from: x  reason: collision with root package name */
    private static final long f77759x = 1000;

    /* renamed from: y  reason: collision with root package name */
    private static final int f77760y = 5;

    /* renamed from: z  reason: collision with root package name */
    private static final int f77761z = 13;

    /* renamed from: t  reason: collision with root package name */
    private boolean f77762t = false;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3() {
        R3(false, (QsMasterResult) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B3() {
        return g.s(getString(R.string.tpds_progressing), String.format(Locale.getDefault(), "%d%%", new Object[]{Integer.valueOf(((hd) this.f21616j).f82411h.getProgress())}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3() {
        ((hd) this.f21616j).f82411h.u(90, Long.valueOf(this.f77873m.getCreateNetworkDelayTime()), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            ((k0) this.f77872l).V(this.f77875o.B0());
            ((k0) this.f77872l).E0();
            ((hd) this.f21616j).f82411h.q();
            this.f21617k.post(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        h3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        h3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(QsWirelessBean qsWirelessBean) {
        ((k0) this.f77872l).u(qsWirelessBean.getSsid(), qsWirelessBean.getPassword(), qsWirelessBean.getSsidMlo(), qsWirelessBean.getPasswordMlo(), qsWirelessBean.getSsid6g(), qsWirelessBean.getPassword6g());
        p1();
        h3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(boolean z10, QsMasterResult qsMasterResult) {
        if (z10) {
            o3(qsMasterResult);
        } else {
            i3();
        }
    }

    @NonNull
    public static MeshWifiCreateFragment K3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshWifiCreateFragment meshWifiCreateFragment = new MeshWifiCreateFragment();
        meshWifiCreateFragment.setArguments(bundle);
        return meshWifiCreateFragment;
    }

    private void L3() {
        p1();
        h3();
    }

    private void M3() {
        String str;
        Context context;
        if (getContext() != null) {
            if (this.f77875o.B1()) {
                context = getContext();
                str = B;
            } else {
                context = getContext();
                str = A;
            }
            PAGFile R = ExtensionsKt.R(context, str);
            PAGImage FromBitmap = PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1()));
            R.replaceImage(5, FromBitmap);
            R.replaceImage(13, FromBitmap);
            ((hd) this.f21616j).f82410g.setComposition(R);
            ((hd) this.f21616j).f82410g.setRepeatCount(0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((hd) this.f21616j).f82410g;
            Objects.requireNonNull(pAGView);
            bVar.post(new a(pAGView));
        }
    }

    private void N3() {
        A1(MeshConfigBackupErrorFragment.I1(MeshConfigBackupErrorFragment.f76652u));
    }

    private void O3() {
        MeshTemplateErrorPageFragment.b bVar;
        String str;
        MeshTemplateErrorPageFragment.a aVar;
        if (this.f77876p.b().getMeshInfoBean().getOnBoardingVersion() <= 1) {
            aVar = new MeshTemplateErrorPageFragment.a().A(a.d.A2).x(getString(R.string.quicksetup_setup_fail_unable)).e(getString(R.string.quicksetup_setup_fail_isp)).d(j3()).z(getString(R.string.common_try_again), new p(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new y(this);
        } else {
            aVar = new MeshTemplateErrorPageFragment.a().A(a.d.B2).x(getString(R.string.mesh_onboarding_create_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_optimize_create_network_fail_tip_1)).n(getString(R.string.onboarding_optimize_create_network_fail_tip_2)).p(getString(R.string.onboarding_optimize_create_network_fail_tip_3)).d(j3()).z(getString(R.string.common_try_again), new z(this));
            str = getString(R.string.quicksetup_common_contact_us_problem);
            bVar = new a0(this);
        }
        A1(aVar.C(str, bVar).a());
    }

    private void P3() {
        CreateWifiSameSSIDV2Fragment e22 = CreateWifiSameSSIDV2Fragment.e2(((k0) this.f77872l).Q(), this.f77876p.b().getMeshInfoBean().getExtraInfoBean().isRequireStrongPassword(), this.f77876p.b().getMeshInfoBean().getExtraInfoBean().getWirelessSpec());
        e22.g2(new u(this));
        A1(e22);
    }

    private void Q3(boolean z10) {
        if (this.f77875o.B1()) {
            E2();
        } else if (z10) {
            P3();
        } else {
            O3();
        }
    }

    private void R3(boolean z10, QsMasterResult qsMasterResult) {
        ((hd) this.f21616j).f82411h.u(100, 1000L, true);
        this.f21617k.postDelayed(new c0(this, z10, qsMasterResult), 1000);
    }

    private void h3() {
        if (this.f77875o.s1()) {
            ((k0) this.f77872l).E0();
            ((hd) this.f21616j).f82411h.q();
            this.f21617k.post(new x(this));
        }
    }

    private void i3() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    private int j3() {
        OnboardingDeviceModel onboardingDeviceModel = this.f77873m;
        return onboardingDeviceModel == null ? R.drawable.svg_create_network_failed : onboardingDeviceModel.getCreateNetworkFailedRes();
    }

    private String k3(String str, String str2) {
        String str3 = str + str2;
        return TextUtils.isEmpty(str3) ? "" : xd.a.r(str3);
    }

    private void l3() {
        if (this.f77877q != null) {
            this.f77876p.b().setConfigImport(false);
            this.f77876p.b().setAppLocalConfigImport(false);
            this.f77875o.S2((ConfigBackupBean) null);
            this.f77876p.b().setConfigBackupBean((ConfigBackupSetResult) null);
            this.f77876p.b().setNickNameBean((QsNickNameBean) null);
            this.f77877q.Z(this.f77876p);
            this.f77877q.t();
            this.f77877q.t();
            this.f77877q.G(new com.tplink.tpm5.component.quicksetup.view.ap.flow.b());
            this.f77877q.l();
        }
    }

    private void m3() {
        if (((k0) this.f77872l).i0()) {
            ((k0) this.f77872l).L0();
        } else {
            n3();
        }
    }

    private void n3() {
        long D = ((k0) this.f77872l).D();
        if (this.f77875o.B1()) {
            D = 5;
        }
        this.f21617k.postDelayed(new b0(this), D);
    }

    private void o3(@NonNull QsMasterResult qsMasterResult) {
        this.f77877q.g(MeshAPRebootFragment.L1(qsMasterResult.getRebootTime().intValue(), this.f77876p), MeshAPRebootFragment.class.getName());
    }

    private void p3() {
        if (!this.f77875o.L1() || ((k0) this.f77872l).i0()) {
            K2(false);
        }
    }

    private void q3() {
        if (!this.f77875o.L1() || ((k0) this.f77872l).i0()) {
            M2();
        }
    }

    /* access modifiers changed from: private */
    public void r3(String str) {
        if (str != null) {
            if (t0.G6.equals(str)) {
                this.f77875o.F2((String) null);
                L3();
            } else if (t0.P7.equals(str)) {
                this.f77875o.F2((String) null);
                l3();
            }
        }
    }

    /* access modifiers changed from: private */
    public void s3(k<ConfigBackupSetResult> kVar) {
        if (kVar != null && kVar.i() && !kVar.h()) {
            if (kVar.g()) {
                this.f77875o.a1(kVar.d(), this.f77762t);
            } else if (kVar.j() && kVar.c() != null) {
                ((k0) this.f77872l).E0();
            }
        }
    }

    /* access modifiers changed from: private */
    public void t3(Integer num) {
        if (num != null) {
            if (1 == num.intValue()) {
                Q3(false);
            } else if (-1 == num.intValue()) {
                N3();
            } else if (-2 == num.intValue()) {
                this.f77762t = true;
                t0 t0Var = this.f77875o;
                t0Var.Y(t0Var.k0(), true);
            }
        }
    }

    /* access modifiers changed from: private */
    public void u3(@NonNull k<QsMasterResult> kVar) {
        if (!kVar.j() || kVar.c() == null) {
            this.f77875o.a1(kVar.d(), this.f77762t);
            return;
        }
        ((k0) this.f77872l).x0();
        x3(kVar.c());
        if (this.f77875o.B1()) {
            this.f77875o.V3(this.f77876p.b());
        }
    }

    /* access modifiers changed from: private */
    public void v3(@NonNull Integer num) {
        int intValue = num.intValue();
        if (intValue == 1) {
            Q3(false);
        } else if (intValue == 2) {
            Q3(true);
        }
    }

    /* access modifiers changed from: private */
    public void w3(String str) {
        if (str != null) {
            td.a.g("wifi_create_error", str);
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1957422987:
                    if (str.equals(t0.M5)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1723770409:
                    if (str.equals(j.f75287i)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 778913008:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1687382475:
                    if (str.equals(t0.M4)) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    q3();
                    return;
                case 1:
                    H2();
                    return;
                case 2:
                    p3();
                    return;
                case 3:
                    D2();
                    return;
                case 4:
                    E2();
                    return;
                default:
                    return;
            }
        }
    }

    private void x3(QsMasterResult qsMasterResult) {
        this.f77875o.q3();
        this.f77875o.S();
        this.f77875o.d3(true);
        if (this.f77877q != null) {
            MeshInfoBean meshInfoBean = this.f77876p.b().getMeshInfoBean();
            if (meshInfoBean != null) {
                qsMasterResult.setDeviceModel(this.f77873m.getModel());
                qsMasterResult.setInetStatus(meshInfoBean.getMasterInternetStatus());
                qsMasterResult.setOnBoardingVersion(meshInfoBean.getOnBoardingVersion());
                qsMasterResult.setSupportREModelVersion(meshInfoBean.getSupportREModelVersion());
                if (meshInfoBean.getExtraInfoBean() != null) {
                    qsMasterResult.setTopologyLimit(meshInfoBean.getExtraInfoBean().getTopologyLimit() != null && meshInfoBean.getExtraInfoBean().getTopologyLimit().booleanValue());
                    qsMasterResult.setDeviceColor(meshInfoBean.getExtraInfoBean().getDeviceColor());
                }
            }
            this.f77876p.b().setMasterResult(qsMasterResult);
            this.f77877q.Z(this.f77876p);
            this.f77875o.G2(qsMasterResult);
            if (!((k0) this.f77872l).X()) {
                this.f77875o.N2(k3(qsMasterResult.getGroupId(), qsMasterResult.getMasterDeviceId()), ((k0) this.f77872l).y());
            }
            if (this.f77875o.p1()) {
                this.f77875o.K2(k3(qsMasterResult.getGroupId(), qsMasterResult.getMasterDeviceId()));
            }
        }
        if (((k0) this.f77872l).e0(qsMasterResult)) {
            R3(true, qsMasterResult);
        } else if (this.f77875o.B1()) {
            this.f77875o.H2();
            n3();
        } else {
            m3();
        }
    }

    /* access modifiers changed from: private */
    public void y3(Integer num) {
        if (num == null) {
            n3();
            return;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            R3(false, (QsMasterResult) null);
        } else if (intValue != 1) {
            n3();
        } else {
            Q3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3() {
        ((hd) this.f21616j).f82411h.u(90, Long.valueOf(this.f77873m.getCreateNetworkDelayTime()), true);
    }

    /* access modifiers changed from: protected */
    public void d2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        this.f77875o.y3(false);
    }

    /* access modifiers changed from: protected */
    public void e2() {
        h3();
    }

    /* access modifiers changed from: protected */
    /* renamed from: g3 */
    public hd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<k0> r1() {
        return k0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((k0) this.f77872l).V(this.f77875o.B0());
        ((k0) this.f77872l).B0(this.f77875o.p1());
        ((k0) this.f77872l).z0(this.f77875o.k1());
        ((k0) this.f77872l).A0(this.f77875o.j0());
        ((k0) this.f77872l).F0(this.f77875o.G0());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        TPTextView tPTextView;
        int i10;
        j1(((hd) this.f21616j).f82415l.f22378b);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        M3();
        if (this.f77875o.B1()) {
            tPTextView = ((hd) this.f21616j).f82408e;
            i10 = R.string.isp_network_bind;
        } else {
            tPTextView = ((hd) this.f21616j).f82408e;
            i10 = this.f77875o.p1() ? R.string.onboarding_config_backup_restore_setting : R.string.quicksetup_create_new_network_creating_network;
        }
        tPTextView.setText(i10);
        ((hd) this.f21616j).f82413j.setVisibility(0);
        g.g(((hd) this.f21616j).f82412i).r(new v(this));
        T t10 = this.f21616j;
        g.x(((hd) t10).f82415l.f22378b, ((hd) t10).f82408e);
        h3();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((k0) this.f77872l).G().j(getViewLifecycleOwner(), new d0(this));
        ((k0) this.f77872l).J().j(getViewLifecycleOwner(), new e0(this));
        ((k0) this.f77872l).E().j(getViewLifecycleOwner(), new f0(this));
        this.f77875o.p0().j(getViewLifecycleOwner(), new g0(this));
        this.f77875o.c0().j(getViewLifecycleOwner(), new q(this));
        this.f77875o.a0().j(getViewLifecycleOwner(), new r(this));
        this.f77875o.d0().j(getViewLifecycleOwner(), new s(this));
        this.f77875o.J0().j(getViewLifecycleOwner(), new t(this));
    }
}
