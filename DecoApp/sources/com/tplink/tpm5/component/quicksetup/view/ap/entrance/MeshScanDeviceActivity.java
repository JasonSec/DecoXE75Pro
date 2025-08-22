package com.tplink.tpm5.component.quicksetup.view.ap.entrance;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.p0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.design.media.g;
import com.tplink.apps.feature.smart.management.scaffold.view.SmartDetailActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTOnboardingActivity;
import com.tplink.design.text.TPTextView;
import com.tplink.tpble.l;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.QuickSetupManager;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OnboardingOcrActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.vn.MeshQRCodeGuideFragment;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.LedGuideTipFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshBleOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshLocationOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.error.MeshWifiOffModalFragment;
import com.tplink.tpm5.component.quicksetup.view.common.tips.GrantLocationPermissionFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.f;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dagger.hilt.android.AndroidEntryPoint;
import gk.bb;
import gk.e4;
import java.util.List;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGView;

@AndroidEntryPoint
public class MeshScanDeviceActivity extends a<e4> {
    private static final String E3 = "pag/onboarding/softap/mesh_onboarding_look_for_deco.pag";
    private static final int E4 = 3;
    private static final int M3 = 1000;
    public static final String O2 = "EXTRA_NONE_DEVICE";
    private static final String V2 = "pag/dashboard/plug_deco_guide.pag";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f76514w3 = "pag/dashboard/setup_led_guide.pag";
    private long V1;
    private bb X;
    /* access modifiers changed from: private */
    public f Y;
    private MenuItem Z;

    /* renamed from: b1  reason: collision with root package name */
    private g<Intent> f76515b1;

    /* renamed from: b2  reason: collision with root package name */
    private int f76516b2 = 0;

    /* renamed from: i1  reason: collision with root package name */
    private g<Intent> f76517i1;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f76518i2 = false;

    /* renamed from: v1  reason: collision with root package name */
    private QsMasterResult f76519v1 = null;

    /* renamed from: v2  reason: collision with root package name */
    private PAGView.PAGViewListener f76520v2;

    /* renamed from: w2  reason: collision with root package name */
    private g<Intent> f76521w2;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f76522x1 = false;

    /* renamed from: x2  reason: collision with root package name */
    private g<Intent> f76523x2;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f76524y1 = false;

    /* renamed from: y2  reason: collision with root package name */
    private sb.c f76525y2;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((e4) MeshScanDeviceActivity.this.J).f81541c.removeListener(this);
            MeshScanDeviceActivity.this.J3(MeshScanDeviceActivity.f76514w3, 0);
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    class b implements MeshBleOffModalFragment.a {
        b() {
        }

        public void a() {
            MeshScanDeviceActivity.this.i3();
        }

        public void b() {
            MeshScanDeviceActivity.this.Y.g();
        }
    }

    class c implements MeshWifiOffModalFragment.a {
        c() {
        }

        public void a() {
            MeshScanDeviceActivity.this.finish();
        }

        public void b() {
            MeshScanDeviceActivity.this.Y.g();
        }
    }

    class d implements MeshLocationOffModalFragment.a {
        d() {
        }

        public void a() {
            MeshScanDeviceActivity.this.finish();
        }

        public void b() {
            MeshScanDeviceActivity.this.Y.g();
        }
    }

    class e implements GrantLocationPermissionFragment.a {
        e() {
        }

        public void a() {
            MeshScanDeviceActivity.this.M3();
        }

        public void b() {
            if (MeshScanDeviceActivity.this.Y.r()) {
                MeshScanDeviceActivity.this.R3();
            } else {
                MeshScanDeviceActivity.this.Z2();
            }
        }

        public void c() {
            MeshScanDeviceActivity.this.Y.g();
        }

        public void onDismiss() {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        U3(a.C0470a.Z2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3() {
        this.Y.x();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3() {
        this.Y.g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(String str) {
        if (str != null) {
            String str2 = j.f75279a;
            td.a.e(str2, "MeshScanWifiActivity: " + str);
            d3(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(Integer num) {
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 0) {
                M3();
            } else if (intValue == 1) {
                c3();
            } else if (intValue == 2) {
                Y2("");
            } else if (intValue == 3) {
                k3();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(Boolean bool) {
        W2();
    }

    private void H3(@Nullable Intent intent) {
        if (intent != null) {
            this.f76519v1 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            this.f76522x1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            this.f76524y1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            this.f76518i2 = intent.getBooleanExtra(O2, false);
            int intExtra = intent.getIntExtra(w9.a.f52661e, 0);
            List list = (List) intent.getSerializableExtra(w9.a.f52662f);
            if (intExtra >= 0 && list != null && !list.isEmpty()) {
                f3(intExtra, list);
            }
        }
    }

    private void I3() {
        new g.a(this).i(getString(R.string.onboarding_optimize_ble_permission_title)).f(getString(R.string.onboarding_optimize_ble_permission_message)).h(getString(R.string.common_go_to_settings)).g(getString(R.string.biometric_permission_navigation)).b(this.Y.p()).d(new p(this)).e(new q(this)).c(new r(this)).a();
    }

    /* access modifiers changed from: private */
    public void J3(String str, int i10) {
        ((e4) this.J).f81541c.setComposition(PAGFile.Load(getResources().getAssets(), str));
        ((e4) this.J).f81541c.setRepeatCount(i10);
        g7.b z12 = z1();
        PAGView pAGView = ((e4) this.J).f81541c;
        Objects.requireNonNull(pAGView);
        z12.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
    }

    private void K3() {
        MeshBleOffModalFragment meshBleOffModalFragment = new MeshBleOffModalFragment();
        meshBleOffModalFragment.B3(new b());
        meshBleOffModalFragment.show(B0(), MeshBleOffModalFragment.class.getSimpleName());
    }

    private void L3(boolean z10) {
        TPTextView tPTextView;
        int i10 = 0;
        if (z10) {
            this.f76516b2++;
            T3(false);
            ((e4) this.J).f81544f.setVisibility(8);
            ((e4) this.J).f81542d.setVisibility(8);
            ((e4) this.J).f81540b.setVisibility(0);
            TextView textView = this.X.f80723i;
            if (this.f76516b2 < 3) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            tPTextView = this.X.C;
        } else {
            this.Y.B();
            T3(true);
            ((e4) this.J).f81540b.setVisibility(8);
            ((e4) this.J).f81542d.setVisibility(0);
            ((e4) this.J).f81544f.setVisibility(0);
            tPTextView = ((e4) this.J).f81544f;
        }
        com.tplink.design.util.accessibility.g.b(tPTextView);
        ((e4) this.J).f81547i.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void M3() {
        new x2.b(this).m(R.string.quicksetup_quit_message).B(R.string.common_yes, new i(this)).r(R.string.common_no, (DialogInterface.OnClickListener) null).O();
    }

    private void N3() {
        GrantLocationPermissionFragment N3 = GrantLocationPermissionFragment.N3(false);
        N3.O3(new e());
        N3.show(B0(), GrantLocationPermissionFragment.class.getSimpleName());
    }

    private void O3() {
        new LedGuideTipFragment().show(B0(), LedGuideTipFragment.class.getSimpleName());
    }

    private void P3() {
        MeshLocationOffModalFragment meshLocationOffModalFragment = new MeshLocationOffModalFragment();
        meshLocationOffModalFragment.z3(new d());
        meshLocationOffModalFragment.show(B0(), MeshLocationOffModalFragment.class.getSimpleName());
    }

    private void Q3() {
        ((e4) this.J).f81547i.setVisibility(0);
        com.tplink.design.util.accessibility.g.b(((e4) this.J).f81547i);
    }

    /* access modifiers changed from: private */
    public void R3() {
        MeshQRCodeGuideFragment.M3().show(B0(), GrantLocationPermissionFragment.class.getSimpleName());
    }

    private void S3() {
        new x2.b(this).m(R.string.quicksetup_save_mode_off).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private CharSequence T2() {
        return com.tplink.tpm5.util.spannable.d.H().p(this, R.string.onboarding_optimize_use_ble_tip_1, getString(R.string.onboarding_optimize_use_ble_tip_2), true, nk.b.r(this), nk.b.u(this), new s(this));
    }

    private void T3(boolean z10) {
        MenuItem menuItem = this.Z;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    private void U2(String str, boolean z10) {
        OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
        meshOnboardingAttachmentBean.setDefaultBleOnBoarding(true);
        meshOnboardingAttachmentBean.setPreScanAddress(str);
        meshOnboardingAttachmentBean.setTlsBleDevice(z10);
        W3(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }

    private void U3(String str) {
        if (n3()) {
            b3();
        } else {
            Z2();
        }
        sk.c.k().u(a.b.f59288i1, str);
    }

    private void V2() {
        OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
        W3(onboardingDeviceModel, new MeshOnboardingAttachmentBean(onboardingDeviceModel, this.Y.n()));
    }

    private void V3() {
        MeshWifiOffModalFragment meshWifiOffModalFragment = new MeshWifiOffModalFragment();
        meshWifiOffModalFragment.E3(new c());
        meshWifiOffModalFragment.show(B0(), MeshWifiOffModalFragment.class.getSimpleName());
    }

    private void W2() {
        OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel, this.Y.m());
        meshOnboardingAttachmentBean.setConnectedWifiModified(true);
        W3(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }

    private void W3(OnboardingDeviceModel onboardingDeviceModel, MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        this.Y.E();
        MeshOnboardingActivity.H2(this, this.f76517i1, onboardingDeviceModel, meshOnboardingAttachmentBean);
    }

    private void X2() {
        Intent intent = new Intent(this, MainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, this.f76522x1);
        bundle.putSerializable(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h, this.f76519v1);
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, this.f76524y1);
        intent.putExtras(bundle);
        startActivity(intent);
        finish();
    }

    private void X3() {
        OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
        onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
        sk.c.k().v(a.b.f59285h1, a.C0470a.f59101d, rd.b.a().z(onBoardingAnalysisBean));
    }

    private void Y2(String str) {
        OnboardingDeviceModel onboardingDeviceModel = OnboardingDeviceModel.M5;
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
        meshOnboardingAttachmentBean.setManuallyGuideEntry(str);
        W3(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }

    /* access modifiers changed from: private */
    public void Z2() {
        W3(OnboardingDeviceModel.M5, (MeshOnboardingAttachmentBean) null);
    }

    private void a3(@NonNull OcrAnalyzeResult ocrAnalyzeResult) {
        OnboardingDeviceModel onboardingDeviceModel = ocrAnalyzeResult.getOnboardingDeviceModel();
        if (onboardingDeviceModel == null) {
            onboardingDeviceModel = OnboardingDeviceModel.M5;
        }
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(onboardingDeviceModel);
        meshOnboardingAttachmentBean.setOcrAnalyzeResult(ocrAnalyzeResult);
        W3(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }

    private void b3() {
        this.Y.E();
        this.f76521w2.b(new Intent(this, OnboardingOcrActivity.class));
    }

    private void c3() {
        this.f76523x2.b(new Intent(this, OnboardingOcrActivity.class));
    }

    private void d3(@NonNull String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2143949845:
                if (str.equals(j.f75280b)) {
                    c10 = 0;
                    break;
                }
                break;
            case -2037935840:
                if (str.equals(j.f75282d)) {
                    c10 = 1;
                    break;
                }
                break;
            case -1342380186:
                if (str.equals(f.f78868n)) {
                    c10 = 2;
                    break;
                }
                break;
            case -1152483334:
                if (str.equals(f.f78867m)) {
                    c10 = 3;
                    break;
                }
                break;
            case -306531264:
                if (str.equals("ERROR_CODE_LOCATION_OFF")) {
                    c10 = 4;
                    break;
                }
                break;
            case -199636170:
                if (str.equals(f.f78866l)) {
                    c10 = 5;
                    break;
                }
                break;
            case 74686622:
                if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75235h)) {
                    c10 = 6;
                    break;
                }
                break;
            case 778913008:
                if (str.equals(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d)) {
                    c10 = 7;
                    break;
                }
                break;
            case 874990798:
                if (str.equals(f.f78869o)) {
                    c10 = 8;
                    break;
                }
                break;
            case 878721494:
                if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                    c10 = 9;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i3();
                return;
            case 1:
                V3();
                return;
            case 2:
                X3();
                V2();
                return;
            case 3:
                Q3();
                return;
            case 4:
                P3();
                return;
            case 5:
                l h10 = this.Y.h();
                U2(h10 == null ? null : h10.a().getAddress(), QuickSetupManager.X2(h10));
                return;
            case 6:
                I3();
                return;
            case 7:
                K3();
                return;
            case 8:
                L3(true);
                return;
            case 9:
                N3();
                return;
            default:
                return;
        }
    }

    private void e3(int i10, Intent intent) {
        if (intent != null) {
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g)) {
                this.f76524y1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, false);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h)) {
                this.f76519v1 = (QsMasterResult) intent.getSerializableExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77930h);
            }
            if (intent.hasExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f)) {
                this.f76522x1 = intent.getBooleanExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77928f, false);
            }
        }
        if (i10 == MeshOnboardingActivity.V1) {
            com.tplink.tpm5.component.quicksetup.view.common.d.g(this, this.f76517i1, this.f76519v1, !this.f76522x1);
        } else {
            X2();
        }
    }

    private void f3(int i10, List<TssDeviceBean> list) {
        if (i10 == 1) {
            List<DeviceIotTssBean> G = this.Y.G(list);
            if (G.isEmpty()) {
                K1(SmartDetailActivity.class);
                finish();
                return;
            }
            IoTOnboardingActivity.t2(this, this.f76515b1, G);
            return;
        }
        MeshOnboardingAttachmentBean l10 = this.Y.l(i10, list);
        if (l10 == null) {
            X2();
        } else {
            W3(l10.getOnboardingDeviceModel(), l10);
        }
    }

    private void g3() {
        com.tplink.design.util.accessibility.g.g(((e4) this.J).f81543e).g();
    }

    private void h3() {
        this.f76521w2 = registerForActivityResult(new b.n(), new e(this));
        this.f76523x2 = registerForActivityResult(new b.n(), new f(this));
        this.f76515b1 = registerForActivityResult(new b.n(), new g(this));
        this.f76517i1 = registerForActivityResult(new b.n(), new h(this));
        this.f76520v2 = new a();
        H3(getIntent());
    }

    /* access modifiers changed from: private */
    public void i3() {
        if (this.Y.r()) {
            R3();
        } else {
            k3();
        }
    }

    private void j3(View view) {
        bb a10 = bb.a(view);
        this.X = a10;
        a10.F.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        this.X.F.f22378b.setContentDescription(getString(R.string.talkback_close));
        this.X.F.f22378b.setNavigationOnClickListener(new b(this));
        this.X.C.setText(R.string.onboarding_no_find_deco);
        this.X.f80727m.setText(R.string.trouble_shooting_do_the_following);
        this.X.f80728n.setVisibility(8);
        this.X.f80729o.setVisibility(8);
        this.X.f80730p.setText(R.string.quicksetup_connot_find_deco_step_one);
        this.X.f80731q.setVisibility(8);
        this.X.f80732r.setText(R.string.quicksetup_create_new_network_led_meet);
        this.X.f80732r.setOnClickListener(new m(this));
        this.X.f80733s.setText(R.string.onboarding_optimize_wifi_find_fail_tip_2);
        this.X.f80734t.setVisibility(8);
        this.X.f80735u.setText(R.string.onboarding_no_network_tip_3);
        this.X.f80736v.setVisibility(8);
        this.X.f80737w.setText(R.string.onboarding_app_update_note);
        this.X.f80738x.setVisibility(8);
        this.X.f80739y.setText(R.string.onboarding_optimize_restart_device_tip);
        this.X.f80740z.setVisibility(8);
        this.X.f80725k.setVisibility(8);
        this.X.f80722h.setText(R.string.quicksetup_isp_connot_find_deco_tips2);
        this.X.f80723i.setText(T2());
        this.X.f80723i.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        this.X.f80724j.setVisibility(8);
        this.X.D.setText(R.string.common_try_again);
        this.X.D.setOnClickListener(new n(this));
        this.X.E.setActionAsLink(false);
        this.X.E.setText(R.string.onboarding_optimize_connect_deco_wifi_manually);
        this.X.E.setOnClickListener(new o(this));
        com.tplink.design.util.accessibility.g.g(this.X.C).t();
    }

    private void k3() {
        if (this.Y.o()) {
            V2();
            return;
        }
        T3(true);
        k2(R.string.common_close);
        i2(R.drawable.mp_svg_nav_cross);
        ((e4) this.J).f81545g.setVisibility(8);
        ((e4) this.J).f81543e.setVisibility(8);
        ((e4) this.J).f81544f.setVisibility(0);
        ((e4) this.J).f81542d.setVisibility(0);
        ((e4) this.J).f81546h.setVisibility(8);
        this.V1 = System.currentTimeMillis();
        J3(E3, 0);
        this.Y.B();
        if (this.f76518i2) {
            T t10 = this.J;
            com.tplink.design.util.accessibility.g.x(((e4) t10).f81548j.f22378b, ((e4) t10).f81544f);
            return;
        }
        com.tplink.design.util.accessibility.g.b(((e4) this.J).f81544f);
    }

    private void l3() {
        T3(false);
        ((e4) this.J).f81545g.setVisibility(0);
        ((e4) this.J).f81543e.setVisibility(0);
        ((e4) this.J).f81544f.setVisibility(8);
        ((e4) this.J).f81542d.setVisibility(8);
        ((e4) this.J).f81546h.setVisibility(0);
        J3(V2, 1);
        ((e4) this.J).f81541c.addListener(this.f76520v2);
        T t10 = this.J;
        com.tplink.design.util.accessibility.g.x(((e4) t10).f81548j.f22378b, ((e4) t10).f81545g);
    }

    private void m3() {
        ((e4) this.J).f81543e.setOnClickListener(new t(this));
        ((e4) this.J).f81546h.setOnClickListener(new u(this));
        ((e4) this.J).f81547i.append("\n");
        ((e4) this.J).f81547i.append(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.onboarding_optimize_scanning_label_tip_2, getString(R.string.onboarding_optimize_scanning_label_tip_3), true, nk.b.r(this), nk.b.u(this), new c(this)));
        ((e4) this.J).f81547i.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((e4) this.J).f81540b.setOnInflateListener(new d(this));
        g3();
        if (this.f76518i2) {
            i3();
        } else {
            l3();
        }
        if (ExtensionsKt.P(this)) {
            S3();
        }
    }

    private boolean n3() {
        return checkSelfPermission("android.permission.CAMERA") == 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        U2((String) null, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() != -1 || b10 == null) {
            this.Y.B();
        } else if (b10.hasExtra("ocr")) {
            a3((OcrAnalyzeResult) b10.getSerializableExtra("ocr"));
        } else {
            Y2(OnboardingOcrActivity.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            if (b10.hasExtra("ocr")) {
                a3((OcrAnalyzeResult) b10.getSerializableExtra("ocr"));
            } else {
                Y2(OnboardingOcrActivity.class.getSimpleName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(ActivityResult activityResult) {
        if (activityResult.c() == IoTOnboardingActivity.f40989i2) {
            K1(SmartDetailActivity.class);
            finish();
            return;
        }
        X2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == MeshOnboardingActivity.f76506i1) {
            b3();
        } else if (c10 == MeshOnboardingActivity.f76508v1) {
            k3();
        } else if (c10 == MeshOnboardingActivity.f76510x1) {
            finish();
        } else {
            e3(c10, b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initErrorView$11", new Object[]{view}))) {
            M3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initErrorView$12", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initErrorView$13", new Object[]{view}))) {
            L3(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initErrorView$14", new Object[]{view}))) {
            Y2("");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(ViewStub viewStub, View view) {
        j3(view);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initView$7", new Object[]{view}))) {
            O3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(View view) {
        if (this.f76525y2 == null) {
            this.f76525y2 = new sb.c();
        }
        if (!this.f76525y2.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/entrance/MeshScanDeviceActivity", "lambda$initView$8", new Object[]{view}))) {
            ((e4) this.J).f81541c.removeListener(this.f76520v2);
            this.Y.g();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: S2 */
    public e4 t1(@Nullable Bundle bundle) {
        return e4.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f fVar = (f) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(f.class);
        this.Y = fVar;
        fVar.j().j(this, new j(this));
        this.Y.k().j(this, new k(this));
        this.Y.i().j(this, new l(this));
        h3();
        m3();
    }

    public void onBackPressed() {
        M3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(R.id.common_add);
        this.Z = findItem;
        findItem.setTitle((CharSequence) null);
        this.Z.setIcon(R.drawable.svg_ocr_scan);
        p0.p(this.Z, getString(R.string.ocr_guide_title));
        this.Z.setVisible(((e4) this.J).f81544f.getVisibility() == 0);
        return super.onCreateOptionsMenu(menu);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        H3(intent);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        U3(a.C0470a.M2);
        return true;
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
    }
}
