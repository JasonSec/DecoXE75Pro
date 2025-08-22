package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.feature.smart.onboarding.view.IoTOnboardingActivity;
import com.tplink.apps.feature.smart.onboarding.view.IoTTPLinkDeviceTypeListActivity;
import com.tplink.apps.feature.subscription.view.BillingActivity;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.base.lifecycle.h;
import com.tplink.tpm5.component.account.about.view.AppSettingsActivity;
import com.tplink.tpm5.component.account.detail.view.AccountActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.iac.g;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.dashboard.view.NetworkListActivity;
import com.tplink.tpm5.component.more.easymesh.view.EasyMeshActivity;
import com.tplink.tpm5.component.more.lab.LaboratoryFeatureActivity;
import com.tplink.tpm5.component.more.optimization.base.view.NetworkOptimizationActivity;
import com.tplink.tpm5.component.network.device.view.DeviceSetGatewayActivity;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import com.tplink.tpresourceupdate.TPResourceUpdate;
import io.reactivex.schedulers.b;
import mb.d;

public class e implements a.C0285a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f60620e = "MeshNetworkConnectionObserver";

    /* renamed from: a  reason: collision with root package name */
    private final MeshNetworkManager f60621a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f60622b;

    /* renamed from: c  reason: collision with root package name */
    private o f60623c;

    /* renamed from: d  reason: collision with root package name */
    private NetworkConnectionResult f60624d = null;

    public e(d dVar) {
        this.f60621a = (MeshNetworkManager) c.a(dVar, MeshNetworkManager.class);
    }

    private void k() {
        if (this.f60623c == null && this.f60621a.T2() != null) {
            td.a.B(f60620e, "registerStatusWatchdog");
            this.f60623c = new o(this, this.f60621a.T2());
        }
    }

    private void n() {
        if (this.f60622b == null && this.f60621a.T2() != null) {
            td.a.B(f60620e, "registerWatchdog");
            this.f60622b = new d0(this, this.f60621a.T2());
        }
    }

    private boolean p(Activity activity) {
        return (activity instanceof MeshOnboardingActivity) || (activity instanceof FeedBackWebActivity) || (activity instanceof BillingActivity) || (activity instanceof WelcomeActivity) || (activity instanceof LoginActivity) || (activity instanceof LoginGuideContainerActivity) || (activity instanceof DeviceSetGatewayActivity) || (activity instanceof MeshScanDeviceActivity) || (activity instanceof NetworkListActivity) || (activity instanceof IoTOnboardingActivity) || (activity instanceof LaboratoryFeatureActivity) || (activity instanceof NetworkOptimizationActivity) || (activity instanceof AccountActivity) || (activity instanceof AppSettingsActivity) || (activity instanceof EasyMeshActivity);
    }

    private void q() {
        if (this.f60623c != null) {
            td.a.B(f60620e, "unregisterStatusWatchdog");
            this.f60623c.I();
            this.f60623c = null;
        }
    }

    private void r() {
        if (this.f60622b != null) {
            td.a.B(f60620e, "unregisterWatchdog");
            this.f60622b.J();
            this.f60622b = null;
        }
    }

    public void a() {
        com.tplink.apps.network.manager.context.a U2 = this.f60621a.U2();
        if (U2 != null) {
            this.f60624d = U2.v().f();
        }
    }

    public void b(BaseMvvmActivity<?> baseMvvmActivity, Bundle bundle) {
        if (baseMvvmActivity.getClass().isAssignableFrom(MainActivity.class)) {
            n();
            k();
        }
        if ((baseMvvmActivity instanceof LaboratoryFeatureActivity) || (baseMvvmActivity instanceof MeshScanDeviceActivity) || (baseMvvmActivity instanceof IoTTPLinkDeviceTypeListActivity) || (baseMvvmActivity instanceof AccountActivity) || (baseMvvmActivity instanceof MeshOnboardingActivity) || (baseMvvmActivity instanceof LoginGuideContainerActivity) || (baseMvvmActivity instanceof FeedBackWebActivity) || (baseMvvmActivity instanceof NetworkOptimizationActivity) || (baseMvvmActivity instanceof BillingActivity)) {
            r();
        }
        if (p(baseMvvmActivity)) {
            q();
        }
        if (baseMvvmActivity instanceof MainActivity) {
            io.reactivex.a.V(new d()).N0(b.d()).J0();
            g.t(this.f60621a.Q2().getAccountId());
            TPResourceUpdate.J().a(this.f60621a.Q2().getAccountId());
            TPResourceUpdate.J().b(this.f60621a.Q2().getCountryCode());
        }
        if (baseMvvmActivity instanceof MeshOnboardingActivity) {
            h.b(baseMvvmActivity.getApplicationContext());
        }
    }

    public void e() {
        td.a.B(f60620e, "onRegister");
    }

    public void f(@NonNull BaseMvvmActivity<?> baseMvvmActivity) {
        if (baseMvvmActivity instanceof MainActivity) {
            n();
            k();
        }
    }

    public void g(BaseMvvmActivity<?> baseMvvmActivity) {
        if (baseMvvmActivity.getClass().isAssignableFrom(MainActivity.class)) {
            r();
            q();
        }
        Class<MeshOnboardingActivity> cls = MeshOnboardingActivity.class;
        if (((baseMvvmActivity instanceof LaboratoryFeatureActivity) || (baseMvvmActivity instanceof MeshScanDeviceActivity) || (baseMvvmActivity instanceof AccountActivity) || (baseMvvmActivity instanceof IoTTPLinkDeviceTypeListActivity) || (baseMvvmActivity instanceof LoginGuideContainerActivity) || (baseMvvmActivity instanceof FeedBackWebActivity) || (baseMvvmActivity instanceof NetworkOptimizationActivity) || (baseMvvmActivity instanceof BillingActivity)) && !e7.c.k(baseMvvmActivity, cls.getName())) {
            n();
        }
        if (p(baseMvvmActivity) && !e7.c.k(baseMvvmActivity, cls.getName()) && !e7.c.k(baseMvvmActivity, MeshScanDeviceActivity.class.getName()) && !e7.c.k(baseMvvmActivity, NetworkListActivity.class.getName()) && !e7.c.k(baseMvvmActivity, IoTOnboardingActivity.class.getName())) {
            k();
        }
        if ((baseMvvmActivity instanceof MeshOnboardingActivity) && !e7.c.k(baseMvvmActivity, cls.getName())) {
            n();
            h.a(baseMvvmActivity.getApplicationContext());
        }
    }

    public void i(@NonNull Activity activity) {
        NetworkConnectionResult networkConnectionResult;
        if (activity instanceof BaseMvvmActivity) {
            if (!activity.getClass().isAssignableFrom(MainActivity.class) || !this.f60621a.b3().isEmpty()) {
                com.tplink.apps.network.manager.context.a U2 = this.f60621a.U2();
                if (!(U2 == null || (networkConnectionResult = this.f60624d) == null)) {
                    U2.j0(networkConnectionResult);
                }
                d0 d0Var = this.f60622b;
                if (d0Var != null) {
                    d0Var.I();
                }
            }
        }
    }

    public void j() {
        td.a.B(f60620e, "onUnregister");
    }

    public void m(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (p(com.tplink.tpm5.base.lifecycle.e.p())) {
            q();
            return;
        }
        td.a.B(f60620e, "registerStatusWatchdog manually");
        com.tplink.libtpnetwork.mesh.context.c T2 = this.f60621a.T2();
        if (T2 == null || T2.equals(cVar)) {
            k();
            return;
        }
        o oVar = this.f60623c;
        this.f60623c = new o(this, T2);
        if (oVar != null) {
            oVar.I();
        }
    }

    public void o(com.tplink.libtpnetwork.mesh.context.c cVar) {
        td.a.B(f60620e, "registerWatchdog manually");
        com.tplink.libtpnetwork.mesh.context.c T2 = this.f60621a.T2();
        if (T2 == null || T2.equals(cVar)) {
            n();
            return;
        }
        d0 d0Var = this.f60622b;
        this.f60622b = new d0(this, T2);
        if (d0Var != null) {
            d0Var.J();
        }
    }
}
