package com.tplink.tpm5.component.dashboard.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.design.media.g;
import com.tplink.apps.feature.tss.view.TssFoundIoTDeviceFragment;
import com.tplink.apps.feature.tss.view.TssFoundMeshDeviceFragment;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.dashboard.viewmodel.l1;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshISPInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshBleOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshLocationOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshWifiOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.tips.FoundNearbyDeviceFragment;
import com.tplink.tpm5.component.quicksetup.view.common.tips.GrantLocationPermissionFragment;
import com.tplink.tpm5.component.quicksetup.view.tss.DecoTssResultFragment;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.uc;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.libpag.PAGView;

public class NetworkNoneFragment extends BaseFragment<uc> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f60747t = "pag/dashboard/no_device_start_pad.pag";

    /* renamed from: u  reason: collision with root package name */
    private static final String f60748u = "pag/dashboard/no_device_start.pag";

    /* renamed from: v  reason: collision with root package name */
    private static final String f60749v = "pag/dashboard/plug_deco_guide.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f60750w = "pag/dashboard/setup_led_guide.pag";

    /* renamed from: x  reason: collision with root package name */
    private static final int f60751x = 2;

    /* renamed from: y  reason: collision with root package name */
    private static final long f60752y = 30000;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public d1 f60753l = null;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public l1 f60754m = null;

    /* renamed from: n  reason: collision with root package name */
    private final androidx.activity.result.g<Intent> f60755n = M1();

    /* renamed from: o  reason: collision with root package name */
    private boolean f60756o = false;

    /* renamed from: p  reason: collision with root package name */
    private QsMasterResult f60757p = null;

    /* renamed from: q  reason: collision with root package name */
    private boolean f60758q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f60759r = false;

    /* renamed from: s  reason: collision with root package name */
    private sb.c f60760s;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((uc) NetworkNoneFragment.this.f28066b).f85704c.removeListener(this);
            ((uc) NetworkNoneFragment.this.f28066b).f85708g.setVisibility(0);
            ((uc) NetworkNoneFragment.this.f28066b).f85705d.setVisibility(0);
            ((uc) NetworkNoneFragment.this.f28066b).f85703b.setVisibility(0);
            NetworkNoneFragment.this.p2();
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
            NetworkNoneFragment.this.f60754m.e();
            ((uc) NetworkNoneFragment.this.f28066b).f85704c.removeListener(this);
            NetworkNoneFragment.this.j2(NetworkNoneFragment.f60750w, 0);
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    class c implements MeshBleOffModalFragment.a {
        c() {
        }

        public void a() {
            NetworkNoneFragment.this.f60754m.I();
        }

        public void b() {
            NetworkNoneFragment.this.f60754m.f();
        }
    }

    class d implements MeshWifiOffModalFragment.a {
        d() {
        }

        public void a() {
        }

        public void b() {
            NetworkNoneFragment.this.f60754m.f();
        }
    }

    class e implements MeshLocationOffModalFragment.a {
        e() {
        }

        public void a() {
        }

        public void b() {
            NetworkNoneFragment.this.f60754m.f();
        }
    }

    class f implements GrantLocationPermissionFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f60766a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ GrantLocationPermissionFragment f60767b;

        f(boolean z10, GrantLocationPermissionFragment grantLocationPermissionFragment) {
            this.f60766a = z10;
            this.f60767b = grantLocationPermissionFragment;
        }

        public void a() {
            this.f60767b.dismiss();
        }

        public void b() {
            NetworkNoneFragment.this.R1();
        }

        public void c() {
            if (this.f60766a) {
                NetworkNoneFragment.this.f60754m.A();
            } else {
                NetworkNoneFragment.this.f60754m.f();
            }
        }

        public void onDismiss() {
            if (this.f60766a) {
                NetworkNoneFragment.this.f60753l.t2();
            }
        }
    }

    class g implements DecoTssResultFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DeviceTssBean f60769a;

        g(DeviceTssBean deviceTssBean) {
            this.f60769a = deviceTssBean;
        }

        public void a(List<DeviceTssBean> list) {
            NetworkNoneFragment.this.N1(this.f60769a.getDeviceModel(), NetworkNoneFragment.this.f60754m.n());
        }

        public void onDismiss() {
            NetworkNoneFragment.this.f60753l.t2();
        }
    }

    class h implements FoundNearbyDeviceFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f60771a;

        h(List list) {
            this.f60771a = list;
        }

        public void a() {
            String g10 = NetworkNoneFragment.this.f60754m.g();
            NetworkNoneFragment.this.O1(TextUtils.isEmpty(g10) ? this.f60771a : Collections.singletonList(g10));
        }

        public void onDismiss() {
            NetworkNoneFragment.this.f60754m.v();
            NetworkNoneFragment.this.f60753l.t2();
            NetworkNoneFragment.this.f60754m.G();
        }
    }

    @NonNull
    private androidx.activity.result.g<Intent> M1() {
        return registerForActivityResult(new b.n(), new j3(this));
    }

    /* access modifiers changed from: private */
    public void N1(String str, boolean z10) {
        if (isAdded() && getActivity() != null) {
            MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(OnboardingDeviceModel.fromModelOrDefault(str));
            meshOnboardingAttachmentBean.setPreConnected(true);
            meshOnboardingAttachmentBean.setDefaultBleOnBoarding(z10);
            MeshOnboardingActivity.H2(getActivity(), this.f60755n, meshOnboardingAttachmentBean.getOnboardingDeviceModel(), meshOnboardingAttachmentBean);
        }
    }

    /* access modifiers changed from: private */
    public void O1(List<String> list) {
        if (isAdded() && getActivity() != null) {
            OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
            MeshOnboardingActivity.H2(getActivity(), this.f60755n, onboardingDeviceModel, new MeshOnboardingAttachmentBean(onboardingDeviceModel, list));
        }
    }

    /* access modifiers changed from: private */
    public void P1(TDPMeshDevice tDPMeshDevice) {
        OnboardingDeviceModel fromModelOrDefault;
        ProviderExtraBean o10 = ld.b.o(new GenericDevice(tDPMeshDevice));
        if (!this.f60756o && tDPMeshDevice != null && tDPMeshDevice.getGroupName() != null && o10 != null && (fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(tDPMeshDevice.getDeviceModel())) != null) {
            MeshOnboardingActivity.H2(requireActivity(), this.f60755n, fromModelOrDefault, new MeshOnboardingAttachmentBean(new MeshISPInfoBean(fromModelOrDefault, tDPMeshDevice.getGroupName(), o10.getProvider(), o10.getDisplayName())));
        }
    }

    private void Q1() {
        Intent intent = new Intent(requireActivity(), MainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, this.f60759r);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f60758q);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f60757p);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void R1() {
        if (isAdded() && getActivity() != null) {
            OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
            MeshOnboardingActivity.H2(getActivity(), this.f60755n, onboardingDeviceModel, new MeshOnboardingAttachmentBean(onboardingDeviceModel));
        }
    }

    private void S1() {
        if (isAdded() && getActivity() != null) {
            Intent intent = new Intent(getActivity(), MeshScanDeviceActivity.class);
            intent.putExtra(MeshScanDeviceActivity.O2, true);
            startActivity(intent);
        }
    }

    private void T1(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f60759r = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f60758q = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f60757p = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
            com.tplink.tpm5.component.quicksetup.view.common.d.g(getActivity(), this.f60755n, this.f60757p, !intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false));
        }
    }

    private void U1(DeviceTssBean deviceTssBean) {
        if (deviceTssBean == null || this.f60754m.k()) {
            this.f60753l.t2();
            return;
        }
        Class<DecoTssResultFragment> cls = DecoTssResultFragment.class;
        if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
            DecoTssResultFragment K3 = DecoTssResultFragment.K3(deviceTssBean);
            K3.M3(new g(deviceTssBean));
            K3.show(getChildFragmentManager(), cls.getSimpleName());
            this.f60754m.u();
        }
    }

    private void V1(Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f60759r = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f60758q = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f60757p = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
        }
        Q1();
    }

    private void W1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            if (this.f60754m.p()) {
                this.f60753l.t2();
            } else {
                m2(true);
            }
            this.f60754m.w();
        }
    }

    /* access modifiers changed from: private */
    public void X1(yf.a<?> aVar) {
        List list;
        String str;
        if (aVar != null && aVar.b() != null) {
            String b10 = aVar.b();
            b10.hashCode();
            char c10 = 65535;
            switch (b10.hashCode()) {
                case -1892006399:
                    if (b10.equals(yf.e.Q)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1410631265:
                    if (b10.equals(yf.e.P)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -332513699:
                    if (b10.equals(yf.e.O)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 578114480:
                    if (b10.equals(yf.e.H)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1640136285:
                    if (b10.equals(yf.e.E)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1872938964:
                    if (b10.equals(yf.e.F)) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1883258311:
                    if (b10.equals(yf.e.G)) {
                        c10 = 6;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    Z1((List) aVar.a());
                    return;
                case 1:
                    U1((DeviceTssBean) aVar.a());
                    return;
                case 2:
                    W1((Boolean) aVar.a());
                    return;
                case 3:
                    list = (List) aVar.a();
                    str = "Aginet";
                    break;
                case 4:
                    list = (List) aVar.a();
                    str = "Deco";
                    break;
                case 5:
                    list = (List) aVar.a();
                    str = "Tapo";
                    break;
                case 6:
                    list = (List) aVar.a();
                    str = "Archer";
                    break;
                default:
                    return;
            }
            q2(list, str);
        }
    }

    /* access modifiers changed from: private */
    public void Y1(String str) {
        if (str != null) {
            char c10 = 65535;
            switch (str.hashCode()) {
                case -2037935840:
                    if (str.equals(j.f75282d)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -306531264:
                    if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -292054176:
                    if (str.equals(l1.f61006k)) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 74686622:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75235h)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 778913008:
                    if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d)) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 811656211:
                    if (str.equals(l1.f61007l)) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 6;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    r2();
                    return;
                case 1:
                    o2();
                    return;
                case 2:
                    S1();
                    return;
                case 3:
                    i2();
                    return;
                case 4:
                    k2();
                    return;
                case 5:
                    R1();
                    return;
                case 6:
                    m2(false);
                    return;
                default:
                    return;
            }
        }
    }

    private void Z1(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.f60753l.t2();
            return;
        }
        Class<FoundNearbyDeviceFragment> cls = FoundNearbyDeviceFragment.class;
        if (getChildFragmentManager().s0(cls.getName()) == null) {
            FoundNearbyDeviceFragment foundNearbyDeviceFragment = new FoundNearbyDeviceFragment();
            foundNearbyDeviceFragment.v3(new h(list));
            foundNearbyDeviceFragment.show(getChildFragmentManager(), cls.getName());
        }
    }

    private void a2() {
        j1(((uc) this.f21616j).f85706e.f22378b);
        ((uc) this.f21616j).f85706e.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
        ((uc) this.f21616j).f85706e.f22378b.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
        ((uc) this.f21616j).f85705d.setOnClickListener(new t3(this));
        ((uc) this.f21616j).f85703b.setOnClickListener(new k3(this));
        j2((!ExtensionsKt.O(requireContext()) || getResources().getConfiguration().orientation != 2) ? f60748u : f60747t, 2);
        ((uc) this.f28066b).f85704c.addListener(new a());
        com.tplink.design.util.accessibility.g.g(((uc) this.f28066b).f85705d).g();
        T t10 = this.f21616j;
        com.tplink.design.util.accessibility.g.x(((uc) t10).f85706e.f22378b, ((uc) t10).f85709h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2() {
        this.f60756o = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76511y1) {
            V1(b10);
        } else if (c10 == MeshOnboardingActivity.V1) {
            T1(b10);
        } else if (c10 == MeshOnboardingActivity.f76505b2) {
            this.f60756o = true;
            this.f21617k.postDelayed(new l3(this), 30000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        if (this.f60760s == null) {
            this.f60760s = new sb.c();
        }
        if (!this.f60760s.b(sb.d.b("com/tplink/tpm5/component/dashboard/view/NetworkNoneFragment", "lambda$initView$0", new Object[]{view}))) {
            n2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f60760s == null) {
            this.f60760s = new sb.c();
        }
        if (!this.f60760s.b(sb.d.b("com/tplink/tpm5/component/dashboard/view/NetworkNoneFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f60754m.f();
            sk.c.k().v("CategoryButtonClicks", a.C0470a.f59094c0, a.c.f59399l2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2() {
        this.f60754m.x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2() {
        this.f60754m.f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2() {
        this.f60754m.I();
    }

    private void i2() {
        new g.a(requireActivity()).i(getString(R.string.onboarding_optimize_ble_permission_title)).f(getString(R.string.onboarding_optimize_ble_permission_message)).h(getString(R.string.common_go_to_settings)).g(getString(R.string.biometric_permission_navigation)).b(this.f60754m.o()).d(new m3(this)).e(new n3(this)).c(new o3(this)).a();
    }

    /* access modifiers changed from: private */
    public void j2(String str, int i10) {
        ((uc) this.f28066b).f85704c.setComposition(ExtensionsKt.R(requireContext(), str));
        ((uc) this.f28066b).f85704c.setRepeatCount(i10);
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((uc) this.f28066b).f85704c;
        Objects.requireNonNull(pAGView);
        bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
    }

    private void k2() {
        MeshBleOffModalFragment meshBleOffModalFragment = new MeshBleOffModalFragment();
        meshBleOffModalFragment.B3(new c());
        meshBleOffModalFragment.show(getChildFragmentManager(), MeshBleOffModalFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public void l2(Boolean bool) {
        TPMaterialToolBar tPMaterialToolBar;
        String str;
        if (Boolean.TRUE.equals(bool)) {
            ((uc) this.f21616j).f85706e.f22378b.setNavigationIcon((int) R.drawable.layer_svg_nav_drawer_message_new);
            tPMaterialToolBar = ((uc) this.f21616j).f85706e.f22378b;
            str = com.tplink.design.util.accessibility.g.s(getString(R.string.sidebar_app_settings), getString(R.string.dashboard_network_unread));
        } else {
            ((uc) this.f21616j).f85706e.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
            tPMaterialToolBar = ((uc) this.f21616j).f85706e.f22378b;
            str = getString(R.string.sidebar_app_settings);
        }
        tPMaterialToolBar.setNavigationContentDescription((CharSequence) str);
    }

    private void m2(boolean z10) {
        GrantLocationPermissionFragment N3 = GrantLocationPermissionFragment.N3(z10);
        N3.O3(new f(z10, N3));
        N3.show(getChildFragmentManager(), GrantLocationPermissionFragment.class.getSimpleName());
    }

    private void n2() {
        new LedGuideTipFragment().show(getChildFragmentManager(), LedGuideTipFragment.class.getSimpleName());
    }

    private void o2() {
        MeshLocationOffModalFragment meshLocationOffModalFragment = new MeshLocationOffModalFragment();
        meshLocationOffModalFragment.z3(new e());
        meshLocationOffModalFragment.show(getChildFragmentManager(), MeshLocationOffModalFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public void p2() {
        j2(f60749v, 1);
        ((uc) this.f28066b).f85704c.addListener(new b());
    }

    private void q2(List<TssDeviceBean> list, String str) {
        if (!isAdded() || list == null || list.isEmpty()) {
            this.f60753l.t2();
        } else if (getChildFragmentManager().s0(str) == null) {
            td.a.c("## NetworkNoneFragment showTssV2ResultFragment: " + str);
            if ("Tapo".equals(str)) {
                TssFoundIoTDeviceFragment.V3(list).show(getChildFragmentManager(), "Tapo");
            } else {
                TssFoundMeshDeviceFragment.m4(list).show(getChildFragmentManager(), str);
            }
            this.f60754m.y(str);
        }
    }

    private void r2() {
        MeshWifiOffModalFragment meshWifiOffModalFragment = new MeshWifiOffModalFragment();
        meshWifiOffModalFragment.E3(new d());
        meshWifiOffModalFragment.show(getChildFragmentManager(), MeshWifiOffModalFragment.class.getSimpleName());
    }

    private void s2() {
        this.f60753l.B0().j(getViewLifecycleOwner(), new p3(this));
        this.f60753l.S0().j(getViewLifecycleOwner(), new q3(this));
        this.f60754m.h().j(getViewLifecycleOwner(), new r3(this));
        this.f60754m.i().j(getViewLifecycleOwner(), new s3(this));
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59522g;
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public uc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return uc.d(layoutInflater, viewGroup, false);
    }

    public void f1() {
        super.f1();
        this.f60754m.F();
        this.f60754m.E();
        this.f60754m.H();
    }

    public void g1() {
        super.g1();
        this.f60754m.B();
        this.f60754m.A();
        this.f60754m.j();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f60753l = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        this.f60754m = (l1) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(l1.class);
        a2();
        s2();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onStart() {
        super.onStart();
        this.f60754m.t();
    }
}
