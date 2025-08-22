package com.tplink.tpm5.component.quicksetup.view.ap.step.wificonnect;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshTemplateErrorPageFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.f;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.hd;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshNetworkConnectFragment extends MeshOnboardingNetBaseFragment<hd, f> {

    /* renamed from: t  reason: collision with root package name */
    private static final int f77692t = 0;

    /* renamed from: u  reason: collision with root package name */
    private static final int f77693u = 7;

    /* renamed from: v  reason: collision with root package name */
    private static final String f77694v = "pag/onboarding/wificonnect/mesh_onboarding_wifi_connecting.pag";

    /* renamed from: w  reason: collision with root package name */
    private static final String f77695w = "pag/onboarding/wificonnect/mesh_onboarding_wifi_connect_succeed.pag";

    class a implements PAGView.PAGViewListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f77696a;

        a(String str) {
            this.f77696a = str;
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
            ((hd) MeshNetworkConnectFragment.this.f21616j).f82410g.removeListener(this);
            ((hd) MeshNetworkConnectFragment.this.f21616j).f82410g.freeCache();
            ((hd) MeshNetworkConnectFragment.this.f21616j).f82410g.stop();
            if (MeshNetworkConnectFragment.this.f77877q != null) {
                MeshNetworkConnectFragment.this.f77877q.l();
            }
        }

        public void onAnimationRepeat(PAGView pAGView) {
            MeshNetworkConnectFragment.this.b3(this.f77696a);
            ((hd) MeshNetworkConnectFragment.this.f21616j).f82410g.removeListener(this);
        }

        public void onAnimationStart(PAGView pAGView) {
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    /* access modifiers changed from: private */
    public void b3(String str) {
        if (f77694v.equals(str)) {
            this.f77875o.T();
        }
    }

    private void c3() {
        String str;
        String str2 = "";
        if (this.f77876p.b().getMasterResult() == null || this.f77876p.b().getMasterResult().getWireless() == null) {
            str = str2;
        } else {
            QsWirelessBean wireless = this.f77876p.b().getMasterResult().getWireless();
            String ssid = wireless.getSsid() == null ? str2 : wireless.getSsid();
            if (wireless.getPassword() != null) {
                str2 = wireless.getPassword();
            }
            str = str2;
            str2 = ssid;
        }
        if (this.f77877q != null) {
            MeshWifiConnectFailedFragment k32 = MeshWifiConnectFailedFragment.k3(str2, str);
            k32.l3(new e(this));
            this.f77877q.g(k32, k32.getClass().getName());
        }
    }

    /* access modifiers changed from: private */
    public void d3(String str) {
        if (str != null) {
            td.a.g("wifi_connect_error", str);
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
                case -1462794385:
                    if (str.equals(t0.G5)) {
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
                case 878721494:
                    if (str.equals("ERROR_CODE_NO_LOCATION_PERMISSION")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    M2();
                    return;
                case 1:
                    H2();
                    return;
                case 2:
                    c3();
                    return;
                case 3:
                    if (this.f77875o.p1()) {
                        l3();
                        return;
                    } else {
                        G2();
                        return;
                    }
                case 4:
                    I2();
                    return;
                case 5:
                    A2();
                    return;
                default:
                    return;
            }
        }
    }

    private boolean e3() {
        return ((hd) this.f21616j).f82410g.getAnimationScale(requireContext()) == 0.0f;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3() {
        k3(f77694v, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            ((f) this.f77872l).h(this.f77875o.B0());
            k3(f77695w, 1);
            ((hd) this.f21616j).f82408e.setText(R.string.quicksetup_no_bluetooth_found_m5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        p1();
        c2(meshTemplateErrorPageFragment);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment, View view) {
        s1();
    }

    @NonNull
    public static MeshNetworkConnectFragment j3(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshNetworkConnectFragment meshNetworkConnectFragment = new MeshNetworkConnectFragment();
        meshNetworkConnectFragment.setArguments(bundle);
        return meshNetworkConnectFragment;
    }

    private void k3(String str, int i10) {
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), str);
            PAGImage FromBitmap = PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1()));
            R.replaceImage(0, FromBitmap);
            R.replaceImage(7, FromBitmap);
            ((hd) this.f21616j).f82410g.setComposition(R);
            ((hd) this.f21616j).f82410g.setRepeatCount(i10);
            g7.b bVar = this.f21617k;
            PAGView pAGView = ((hd) this.f21616j).f82410g;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
            if (!f77694v.equals(str) || !e3()) {
                ((hd) this.f21616j).f82410g.addListener(new a(str));
            } else {
                b3(str);
            }
        }
    }

    private void l3() {
        A1(new MeshTemplateErrorPageFragment.a().A(a.d.C2).x(getString(R.string.onboarding_optimize_connect_wifi_failed_title)).e(getString(R.string.trouble_shooting_do_the_following)).j(getString(R.string.onboarding_config_backup_restore_fail_reason1)).n(Y1(true)).o(getString(R.string.quicksetup_failed_to_connect_wifi_step_two)).p(getString(R.string.onboarding_optimize_turn_off_cellular_data)).r(getString(R.string.onboarding_config_backup_restore_fail_reason3)).t(getString(R.string.quicksetup_cannot_find_deco_step_latest)).z(getString(R.string.common_try_again), new a(this)).C(getString(R.string.quicksetup_common_contact_us_problem), new b(this)).a());
    }

    /* access modifiers changed from: protected */
    /* renamed from: a3 */
    public hd q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return hd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void c2(MeshTemplateErrorPageFragment meshTemplateErrorPageFragment) {
        k3(f77694v, 0);
    }

    /* access modifiers changed from: protected */
    public void e2() {
        k3(f77694v, 0);
    }

    /* access modifiers changed from: protected */
    public Class<f> r1() {
        return f.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77875o.q3();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((hd) this.f21616j).f82415l.f22378b);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((hd) this.f21616j).f82415l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((hd) this.f21616j).f82408e.setText(String.format(getString(R.string.quicksetup_connecting_ssid), new Object[]{this.f77876p.b().getMasterResult() == null ? "" : this.f77876p.b().getMasterResult().getWirelessSsid()}));
        k3(f77694v, 0);
        g.g(((hd) this.f21616j).f82408e).t();
        T t10 = this.f21616j;
        g.x(((hd) t10).f82415l.f22378b, ((hd) t10).f82408e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.D0().j(getViewLifecycleOwner(), new c(this));
        this.f77875o.p0().j(getViewLifecycleOwner(), new d(this));
    }
}
