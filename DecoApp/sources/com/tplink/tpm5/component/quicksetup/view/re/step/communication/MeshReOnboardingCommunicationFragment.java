package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsLocationResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshNotFoundDeviceFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.discover.MeshReOnboardingTooFarFragment;
import com.tplink.tpm5.component.quicksetup.view.re.step.tss.MeshTssOnboardingNotFoundFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.List;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sk.c;

public class MeshReOnboardingCommunicationFragment extends MeshOnboardingBaseFragment<yb, c0> {

    /* renamed from: u  reason: collision with root package name */
    private static final String f78278u = "pag/onboarding/softap/mesh_onboarding_ble_scan.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f78279v = "pag/onboarding/softap/mesh_onboarding_wifi_scan.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f78280w = "pag/onboarding/softap/mesh_onboarding_search_device_success.pag";

    /* renamed from: x  reason: collision with root package name */
    private static final String f78281x = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* renamed from: r  reason: collision with root package name */
    private int f78282r = 0;

    /* renamed from: s  reason: collision with root package name */
    private long f78283s = 0;

    /* renamed from: t  reason: collision with root package name */
    private long f78284t = 0;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((yb) MeshReOnboardingCommunicationFragment.this.f21616j).f86660e.removeListener(this);
            MeshReOnboardingCommunicationFragment.this.U1();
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
            ((yb) MeshReOnboardingCommunicationFragment.this.f21616j).f86660e.removeListener(this);
            MeshReOnboardingCommunicationFragment.this.Q1();
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void O1() {
        k2(f78280w, 1);
        ((yb) this.f21616j).f86660e.addListener(new a());
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView);
        bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
    }

    private void P1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshReOnboardingTooFarFragment.H1(false), MeshReOnboardingTooFarFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public void Q1() {
        if (this.f77877q != null) {
            this.f77876p.b().setIptvIncompatible(((c0) this.f77872l).U());
            this.f77876p.b().setDeviceAliasList(((c0) this.f77872l).x());
            this.f77876p.b().setTssBindDeviceList(((c0) this.f77872l).J());
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    private void R1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshTssOnboardingNotFoundFragment.N1(this.f77876p), MeshTssOnboardingNotFoundFragment.class.getSimpleName());
        }
    }

    private void S1(boolean z10) {
        if (this.f77877q != null) {
            this.f77877q.g(MeshNotFoundDeviceFragment.M1(z10), MeshNotFoundDeviceFragment.class.getSimpleName());
        }
    }

    private void T1() {
        if (this.f77877q != null) {
            this.f77876p.b().setReWifiOnboarding(true);
            this.f77877q.Z(this.f77876p);
            this.f77877q.t();
        }
    }

    /* access modifiers changed from: private */
    public void U1() {
        if (this.f77876p.b().isReWifiOnboarding()) {
            Q1();
        } else {
            n2();
        }
    }

    private void V1() {
        if (this.f77876p.b().isAlreadyShowDeviceTooFar()) {
            P1();
            return;
        }
        int i10 = this.f78282r + 1;
        this.f78282r = i10;
        if (i10 <= 2) {
            S1(false);
            return;
        }
        this.f78282r = 2;
        S1(true);
    }

    /* access modifiers changed from: private */
    public void W1(Boolean bool) {
        TPTextView tPTextView;
        String str;
        if (!Boolean.TRUE.equals(bool)) {
            V1();
        } else if (this.f77876p.b().isFastSwitchSetup()) {
            Q1();
        } else if (this.f77876p.b().isTssSetup()) {
            b2();
        } else {
            if (((c0) this.f77872l).x().size() == 1) {
                tPTextView = ((yb) this.f21616j).f86657b;
                str = getString(R.string.quicksetup_no_bluetooth_found_m5);
            } else {
                tPTextView = ((yb) this.f21616j).f86657b;
                str = getString(R.string.quicksetup_find_some_decos, Integer.toString(((c0) this.f77872l).x().size()));
            }
            tPTextView.setText(str);
            this.f78282r = 0;
            O1();
        }
    }

    /* access modifiers changed from: private */
    public void X1(k<QsLocationResult> kVar) {
        if ((System.currentTimeMillis() - this.f78283s) / 1000 > 50) {
            ((yb) this.f21616j).f86657b.setText(getString(R.string.quicksetup_no_bluetooth_testing_current_position_long_time));
        }
        if (kVar == null || !kVar.j()) {
            ((c0) this.f77872l).n0();
        } else {
            j2(kVar.c());
        }
    }

    private void Y1(@NonNull QsLocationResult qsLocationResult) {
        if (QsLocationResult.LocationStatus.GOOD.equals(qsLocationResult.getLocation())) {
            Q1();
        } else if ("close".equals(qsLocationResult.getLocation())) {
            c.k().v(a.b.f59301n, a.C0470a.W, a.c.f59331a2);
            l2(false, false, false);
        } else if (QsLocationResult.LocationStatus.FAR.equals(qsLocationResult.getLocation())) {
            c.k().v(a.b.f59301n, a.C0470a.W, a.c.f59338b2);
            l2(false, true, false);
        } else {
            c.k().v(a.b.f59301n, a.C0470a.W, a.c.f59345c2);
            l2(false, false, true);
        }
    }

    private void Z1(@NonNull QsLocationResult qsLocationResult) {
        if (QsLocationResult.LocationStatus.GOOD.equals(qsLocationResult.getLocation())) {
            Q1();
        } else if (QsLocationResult.LocationStatus.BAD.equals(qsLocationResult.getLocation())) {
            c.k().v(a.b.f59301n, a.C0470a.W, a.c.Y1);
            l2(true, false, false);
        } else {
            c.k().v(a.b.f59301n, a.C0470a.W, a.c.Z1);
            l2(true, false, true);
        }
    }

    /* access modifiers changed from: private */
    public void a2(k<Boolean> kVar) {
        if (kVar == null || !kVar.j()) {
            ((c0) this.f77872l).t0();
            return;
        }
        this.f78283s = System.currentTimeMillis();
        ((yb) this.f21616j).f86657b.setText(getString(R.string.quicksetup_no_bluetooth_testing_current_position));
        ((c0) this.f77872l).n0();
    }

    private void b2() {
        List<DiscoveredDeviceAliasBean> o02 = ((c0) this.f77872l).o0(this.f77876p.b().getDeviceTssResult());
        if ((System.currentTimeMillis() - this.f78284t) / 1000 > ((long) ((c0) this.f77872l).E())) {
            if (o02.isEmpty()) {
                R1();
                return;
            }
        } else if (o02.size() < this.f77876p.b().getDeviceTssResult().size()) {
            ((c0) this.f77872l).s(5);
            return;
        }
        ((c0) this.f77872l).t();
        d2();
    }

    private void c2() {
        if (this.f77877q != null) {
            this.f77876p.b().setReWifiOnboarding(false);
            this.f77877q.Z(this.f77876p);
            this.f77877q.t();
        }
    }

    private void d2() {
        if (((yb) this.f21616j).f86660e.getAnimationScale(requireContext()) == 0.0f) {
            Q1();
        } else {
            ((yb) this.f21616j).f86660e.addListener(new b());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(Void voidR) {
        u1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(Void voidR) {
        c2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(Void voidR) {
        T1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(Void voidR) {
        m2();
    }

    @NonNull
    public static MeshReOnboardingCommunicationFragment i2(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingCommunicationFragment meshReOnboardingCommunicationFragment = new MeshReOnboardingCommunicationFragment();
        meshReOnboardingCommunicationFragment.setArguments(bundle);
        return meshReOnboardingCommunicationFragment;
    }

    private void j2(QsLocationResult qsLocationResult) {
        if (qsLocationResult == null || !QsLocationResult.LocationGetStatus.DONE.equals(qsLocationResult.getStatus())) {
            ((c0) this.f77872l).n0();
        } else if (qsLocationResult.isSupportPlc()) {
            Z1(qsLocationResult);
        } else {
            Y1(qsLocationResult);
        }
    }

    private void l2(boolean z10, boolean z11, boolean z12) {
        if (this.f77877q != null) {
            this.f77877q.g(MeshReOnboardingSignalFragment.J1(z10, z11, z12, this.f77876p), MeshReOnboardingSignalFragment.class.getSimpleName());
        }
    }

    private void m2() {
        if (this.f77876p.b().isReWifiOnboarding()) {
            this.f78284t = System.currentTimeMillis();
            V v10 = this.f77872l;
            ((c0) v10).s(((c0) v10).x().isEmpty() ? 0 : 5);
            return;
        }
        ((yb) this.f21616j).f86657b.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
        O1();
    }

    private void n2() {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), f78281x);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), this.f77873m.getCategoryImageResource())));
            ((yb) this.f21616j).f86660e.setComposition(R);
            ((yb) this.f21616j).f86660e.setRepeatCount(0);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((yb) this.f21616j).f86660e;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
            ((c0) this.f77872l).r0();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: N1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        k2(this.f77876p.b().isTssSetup() ? f78281x : this.f77876p.b().isReWifiOnboarding() ? f78279v : f78278u, 0);
        m2();
    }

    /* access modifiers changed from: protected */
    public void k2(String str, int i10) {
        PAGFile R = ExtensionsKt.R(requireContext(), str);
        boolean equals = Objects.equals(str, f78280w);
        int i11 = R.mipmap.ill_general_deco_style;
        if (equals) {
            if (!this.f77876p.b().isReWifiOnboarding()) {
                i11 = this.f77873m.getCategoryImageResource();
            } else if (((c0) this.f77872l).x().size() == 1) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = ((c0) this.f77872l).x().get(0);
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel());
                i11 = fromModelOrDefault != null ? fromModelOrDefault.getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor()) : this.f77873m.getCategoryImageResource();
            }
            R.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), i11)));
        } else if (Objects.equals(str, f78281x)) {
            int categoryImageResource = this.f77873m.getCategoryImageResource();
            if (!this.f77876p.b().isTssSetup()) {
                i11 = categoryImageResource;
            } else if (this.f77876p.b().getDeviceTssResult().size() == 1) {
                OnboardingDeviceModel fromModelOrDefault2 = OnboardingDeviceModel.fromModelOrDefault(this.f77876p.b().getDeviceTssResult().get(0).getDeviceModel());
                if (fromModelOrDefault2 == null) {
                    fromModelOrDefault2 = this.f77873m;
                }
                i11 = fromModelOrDefault2.getCategoryImageResource();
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
    public Class<c0> r1() {
        return c0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((c0) this.f77872l).Q(this.f77875o.f0());
        if (this.f77876p.b().isReWifiOnboarding()) {
            this.f77875o.u3();
        }
        ((c0) this.f77872l).S(this.f77876p.b().getMasterResult());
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
        ((c0) this.f77872l).I().j(getViewLifecycleOwner(), new a(this));
        ((c0) this.f77872l).F().j(getViewLifecycleOwner(), new b(this));
        ((c0) this.f77872l).D().j(getViewLifecycleOwner(), new c(this));
        ((c0) this.f77872l).K().j(getViewLifecycleOwner(), new d(this));
        ((c0) this.f77872l).w().j(getViewLifecycleOwner(), new e(this));
        ((c0) this.f77872l).H().j(getViewLifecycleOwner(), new f(this));
        ((c0) this.f77872l).z().j(getViewLifecycleOwner(), new g(this));
    }
}
