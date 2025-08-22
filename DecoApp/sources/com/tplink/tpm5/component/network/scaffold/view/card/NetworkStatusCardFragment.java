package com.tplink.tpm5.component.network.scaffold.view.card;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInetStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.view.VerifyAccountFragment;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.NetworkErrorAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.more.pin.view.PinVerifyFragment;
import com.tplink.tpm5.component.network.device.view.DeviceDetailActivity;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;
import com.tplink.tpm5.component.network.scaffold.view.CardViewFragment;
import com.tplink.tpm5.component.network.scaffold.view.tips.DashboardErrorTipFragment;
import com.tplink.tpm5.component.network.scaffold.view.tips.GatewayDisconnectTipSheet;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import gk.dd;
import gk.p8;
import java.util.List;
import sb.c;
import sb.d;

public class NetworkStatusCardFragment extends CardViewFragment<dd> {

    /* renamed from: u  reason: collision with root package name */
    private static final int f74847u = 5;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public d1 f74848m;

    /* renamed from: n  reason: collision with root package name */
    private s1 f74849n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public Button f74850o = null;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f74851p = 5;

    /* renamed from: q  reason: collision with root package name */
    private final Runnable f74852q = new a();

    /* renamed from: r  reason: collision with root package name */
    private EnumDeviceInternetErrorType f74853r;

    /* renamed from: s  reason: collision with root package name */
    private String f74854s = null;

    /* renamed from: t  reason: collision with root package name */
    private c f74855t;

    class a implements Runnable {
        a() {
        }

        public void run() {
            NetworkStatusCardFragment.I1(NetworkStatusCardFragment.this);
            if (NetworkStatusCardFragment.this.f74851p == 0) {
                NetworkStatusCardFragment.this.f74850o.setEnabled(true);
                NetworkStatusCardFragment.this.f74850o.setTextColor(v.a.f16446c);
                NetworkStatusCardFragment.this.f74850o.setText(R.string.iot_lights_device_not_compatible_continue_text);
                int unused = NetworkStatusCardFragment.this.f74851p = 5;
                NetworkStatusCardFragment.this.f21617k.removeCallbacks(this);
                return;
            }
            NetworkStatusCardFragment.this.f74850o.setEnabled(false);
            Button J1 = NetworkStatusCardFragment.this.f74850o;
            NetworkStatusCardFragment networkStatusCardFragment = NetworkStatusCardFragment.this;
            J1.setText(networkStatusCardFragment.getString(R.string.network_unreachable_continue_delay, Integer.valueOf(networkStatusCardFragment.f74851p)));
            NetworkStatusCardFragment.this.f21617k.postDelayed(this, 1000);
        }
    }

    class b implements DashboardErrorTipFragment.a {
        b() {
        }

        public void a() {
            NetworkStatusCardFragment.this.i2();
        }

        public void b() {
            NetworkStatusCardFragment.this.f74848m.b0();
        }
    }

    static /* synthetic */ int I1(NetworkStatusCardFragment networkStatusCardFragment) {
        int i10 = networkStatusCardFragment.f74851p;
        networkStatusCardFragment.f74851p = i10 - 1;
        return i10;
    }

    private String P1(@NonNull GenericNetwork genericNetwork) {
        GenericDevice p10 = genericNetwork.p();
        return (!this.f74849n.R1() || !ld.b.y0(p10)) ? (!ld.b.s0(p10) || ld.b.F0(p10)) ? "no_network" : !ld.b.z(genericNetwork).isEmpty() ? EnumDeviceInetStatus.DEVICE_INET_STATUS_OFFLINE.getName() : "" : ld.b.t(p10).getName();
    }

    private void Q1() {
        Class cls;
        int k10 = this.f74849n.S0().k();
        if (k10 > 1) {
            cls = DeviceListActivity.class;
        } else if (k10 == 1) {
            cls = DeviceDetailActivity.class;
        } else {
            return;
        }
        O0(cls);
    }

    private void R1(String str) {
        if (str != null && !str.equals(this.f74854s)) {
            if (!s1.f75095i2.equals(str) && !s1.f75096v2.equals(str)) {
                J0().postDelayed(new r(this), 500);
            }
            this.f74854s = str;
            ((dd) this.f74768l).f81297c.sendAccessibilityEvent(8);
        }
    }

    private void S1(GenericNetwork genericNetwork) {
        String str;
        int i10;
        String string;
        int i11;
        int i12;
        if (genericNetwork != null) {
            this.f74853r = ld.b.t(genericNetwork.p());
            boolean z10 = false;
            String str2 = null;
            if (this.f74849n.i2()) {
                if (this.f74849n.o2()) {
                    str = getString(R.string.internet_backup_hotspot_backup_in_use);
                    str2 = getString(R.string.network_help_guide);
                } else {
                    str = getString(R.string.internet_backup_hotspot_backup_in_use_no_network);
                    z10 = true;
                }
                t2();
            } else if (!this.f74849n.k2() || !this.f74849n.o2()) {
                if (EnumDeviceInternetErrorType.SIM_UNPLUGGED.equals(this.f74853r)) {
                    i11 = R.string.no_sim_card_detected;
                } else {
                    if (EnumDeviceInternetErrorType.SIM_PIN_LOCK.equals(this.f74853r)) {
                        i12 = R.string.sim_card_is_locked;
                    } else if (EnumDeviceInternetErrorType.SIM_PUK_LOCK.equals(this.f74853r)) {
                        i12 = R.string.sim_card_pin_locked;
                    } else if (EnumDeviceInternetErrorType.SIM_BLOCKED.equals(this.f74853r)) {
                        i11 = R.string.sim_card_is_blocked;
                    } else {
                        if (EnumDeviceInternetErrorType.SIM_NO_SERVICE.equals(this.f74853r)) {
                            i10 = R.string.common_no_service;
                        } else if (EnumDeviceInternetErrorType.CPE_DATA_DISABLE.equals(this.f74853r)) {
                            string = getString(R.string.cpe_data_off);
                            str2 = getString(R.string.cpe_data_turn_on);
                            z10 = true;
                        } else if (EnumDeviceInternetErrorType.CPE_DATA_LIMITED.equals(this.f74853r) || !ld.b.s0(genericNetwork.p())) {
                            i10 = R.string.network_device_unable_to_connect;
                        } else {
                            U1(genericNetwork);
                            return;
                        }
                        string = getString(i10);
                        str2 = getString(R.string.network_help_guide);
                        z10 = true;
                    }
                    string = getString(i12);
                    str2 = getString(R.string.common_unlock);
                    z10 = true;
                }
                string = getString(i11);
                z10 = true;
            } else {
                str = getString(R.string.internet_backup_hybrid_mesh_backup_in_use);
                str2 = getString(R.string.network_help_guide);
            }
            s2(str, str2, z10);
        }
    }

    private void T1(@NonNull GenericNetwork genericNetwork) {
        String str;
        String str2;
        GenericDevice p10 = genericNetwork.p();
        boolean z10 = true;
        if (this.f74849n.i2()) {
            if (this.f74849n.o2()) {
                str = getString(R.string.internet_backup_hotspot_backup_in_use);
                str2 = getString(R.string.network_help_guide);
                z10 = false;
            } else {
                str = getString(R.string.internet_backup_hotspot_backup_in_use_no_network);
                str2 = null;
            }
            t2();
        } else if (!ld.b.s0(p10) || ld.b.F0(p10)) {
            str = getString(R.string.network_device_unable_to_connect);
            str2 = getString(R.string.network_help_guide);
        } else {
            U1(genericNetwork);
            return;
        }
        s2(str, str2, z10);
    }

    private void U1(GenericNetwork genericNetwork) {
        String str;
        List<GenericDevice> z10 = ld.b.z(genericNetwork);
        if (z10.isEmpty()) {
            str = getString(R.string.network_device_unable_to_connect);
        } else if (z10.size() > 1) {
            str = getString(ld.b.V(genericNetwork) ? R.string.network_easy_mesh_device_status_offline_plural : R.string.network_device_status_offline_plural, Integer.valueOf(z10.size()));
        } else {
            str = getString(R.string.network_device_status_offline_singular, "\"" + z10.get(0).getDeviceNickname() + "\"");
        }
        s2(str, getString(R.string.network_help_guide), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1() {
        ((dd) this.f74768l).getRoot().announceForAccessibility(getString(R.string.network_scaffold_refresh_failed_announce));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f74851p = 5;
        this.f21617k.removeCallbacks(this.f74852q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f74848m.X();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        this.f74848m.b0();
        sk.c.k().u(a.b.f59283h, a.C0470a.G);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateGatewayDisconnectView$5", new Object[]{view}))) {
            GatewayDisconnectTipSheet gatewayDisconnectTipSheet = new GatewayDisconnectTipSheet();
            gatewayDisconnectTipSheet.J3(new g(this));
            gatewayDisconnectTipSheet.show(getChildFragmentManager(), GatewayDisconnectTipSheet.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateInternetUnavailableView$1", new Object[]{view}))) {
            this.f74848m.b0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateNetworkAccountView$6", new Object[]{view}))) {
            VerifyAccountFragment.Z3(OperationType.TURN_ON_2FA).show(getParentFragmentManager(), VerifyAccountFragment.class.getName());
            this.f74849n.G3(false, false);
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateNetworkAccountView$7", new Object[]{view}))) {
            this.f74849n.G3(false, true);
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(View view) {
        int i10;
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateNetworkInternetView$8", new Object[]{view}))) {
            if (this.f74849n.R1()) {
                Class<PinVerifyFragment> cls = PinVerifyFragment.class;
                if (EnumDeviceInternetErrorType.SIM_PIN_LOCK.equals(this.f74853r)) {
                    i10 = 2;
                } else if (EnumDeviceInternetErrorType.SIM_PUK_LOCK.equals(this.f74853r)) {
                    i10 = 3;
                } else if (EnumDeviceInternetErrorType.CPE_DATA_DISABLE.equals(this.f74853r)) {
                    this.f74849n.L3(true);
                    this.f74849n.M3(false);
                    h2();
                }
                PinVerifyFragment.Y3(i10, -1).show(getParentFragmentManager(), cls.getName());
                this.f74849n.M3(false);
                h2();
            }
            Q1();
            this.f74849n.M3(false);
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateNetworkInternetView$9", new Object[]{view}))) {
            this.f74849n.M3(false);
            h2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        this.f74848m.b0();
        sk.c.k().u(a.b.f59283h, a.C0470a.G);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f74855t == null) {
            this.f74855t = new c();
        }
        if (!this.f74855t.b(d.b("com/tplink/tpm5/component/network/scaffold/view/card/NetworkStatusCardFragment", "lambda$updateNetworkUnreachableView$3", new Object[]{view}))) {
            DashboardErrorTipFragment dashboardErrorTipFragment = new DashboardErrorTipFragment();
            dashboardErrorTipFragment.L3(new b());
            dashboardErrorTipFragment.show(getChildFragmentManager(), DashboardErrorTipFragment.class.getName());
            sk.c.k().u(a.b.f59283h, a.C0470a.H);
        }
    }

    private void h2() {
        if (isAdded()) {
            f0 u10 = getParentFragmentManager().u();
            u10.B(this);
            u10.r();
        }
    }

    /* access modifiers changed from: private */
    public void i2() {
        sk.c.k().u(a.b.f59283h, a.C0470a.J);
        if (getContext() != null) {
            androidx.appcompat.app.c a10 = new x2.b(getContext()).d(false).J(this.f74848m.r1() ? R.string.network_unreachable_delete_title : R.string.manager_stop_managing_this_network).m(this.f74848m.r1() ? R.string.dashboard_delete_this_network_unable_manage : R.string.managers_remove_user_notice).r(R.string.common_cancel, new h(this)).C(getString(R.string.network_unreachable_continue_delay, Integer.valueOf(this.f74851p)), new i(this)).a();
            a10.show();
            Button l10 = a10.l(-1);
            this.f74850o = l10;
            l10.setEnabled(false);
            this.f21617k.postDelayed(this.f74852q, 1000);
        }
    }

    /* access modifiers changed from: private */
    public void j2(Integer num) {
        if (getContext() == null) {
            com.tplink.design.dialog.b.d();
        } else if (num == null) {
            com.tplink.design.dialog.b.o(getContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        } else {
            com.tplink.design.dialog.b.d();
            if (num.intValue() == 0) {
                Intent intent = new Intent(requireContext(), MainActivity.class);
                intent.putExtra("is_delete_network", true);
                intent.addFlags(67108864);
                startActivity(intent);
                return;
            }
            nk.b.D(getString(R.string.dashboard_delete_this_network_failed), ((p8) this.f21616j).getRoot());
        }
    }

    private void k2() {
        ((dd) this.f74768l).f81296b.setVisibility(8);
        ((dd) this.f74768l).f81299e.setVisibility(0);
        ((dd) this.f74768l).f81299e.setImageResource(R.drawable.svg_warning_fail);
        ((dd) this.f74768l).f81300f.setText(R.string.bridge_mode_remote_tip);
        ((dd) this.f74768l).f81298d.setVisibility(8);
        ((dd) this.f74768l).getRoot().setOnClickListener((View.OnClickListener) null);
    }

    private void l2(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            if (this.f74849n.R1()) {
                S1(genericNetwork);
            } else {
                T1(genericNetwork);
            }
        }
    }

    private void m2() {
        ((dd) this.f74768l).f81296b.setVisibility(8);
        ((dd) this.f74768l).f81299e.setVisibility(0);
        ((dd) this.f74768l).f81299e.setImageResource(R.drawable.svg_warning_fail);
        String string = getString(R.string.common_reconnect);
        String str = getString(R.string.dashboard_unable_connect_deco_tip1) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.dashboard_unable_connect_deco_tip2_alternatively);
        ((dd) this.f74768l).f81300f.setText(com.tplink.tpm5.util.spannable.d.H().q(requireContext(), str, str.indexOf(string), str.indexOf(string) + string.length(), true, nk.b.s(requireContext()), nk.b.v(requireContext()), new e(this)));
        ((dd) this.f74768l).f81300f.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((dd) this.f74768l).f81298d.setText(R.string.common_need_more_help);
        ((dd) this.f74768l).f81298d.setOnClickListener(new f(this));
        ((dd) this.f74768l).getRoot().setOnClickListener((View.OnClickListener) null);
    }

    private void n2() {
        ((dd) this.f74768l).f81296b.setVisibility(8);
        ((dd) this.f74768l).f81299e.setVisibility(0);
        ((dd) this.f74768l).f81299e.setImageResource(R.drawable.svg_warning_fail);
        ((dd) this.f74768l).f81300f.setText(String.format("%s\n%s", new Object[]{getString(R.string.dashboard_internet_unavailable_hint1), getString(R.string.dashboard_internet_unavailable_hint2)}));
        ((dd) this.f74768l).f81298d.setText(R.string.common_try_again);
        ((dd) this.f74768l).f81298d.setOnClickListener(new o(this));
        ((dd) this.f74768l).getRoot().setOnClickListener((View.OnClickListener) null);
        sk.c.k().v(a.b.f59283h, a.C0470a.F, this.f74848m.x0().toString());
    }

    private void o2() {
        ((dd) this.f74768l).f81299e.setVisibility(8);
        ((dd) this.f74768l).f81300f.setText(R.string.mfa_account_risk_title);
        ((dd) this.f74768l).f81298d.setText(R.string.mfa_turn_on);
        ((dd) this.f74768l).f81298d.setOnClickListener(new m(this));
        ((dd) this.f74768l).f81296b.setOnClickListener(new n(this));
        ((dd) this.f74768l).getRoot().setOnClickListener((View.OnClickListener) null);
    }

    private void p2() {
        ((dd) this.f74768l).f81299e.setVisibility(0);
        ((dd) this.f74768l).getRoot().setOnClickListener(new d(this));
        ((dd) this.f74768l).f81298d.setOnClickListener((View.OnClickListener) null);
        ((dd) this.f74768l).f81298d.setClickable(false);
        ((dd) this.f74768l).f81296b.setOnClickListener(new j(this));
        l2(this.f74849n.S0());
    }

    /* access modifiers changed from: private */
    public void q2(String str) {
        String str2;
        if (str == null) {
            h2();
            return;
        }
        R1(str);
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1830107685:
                if (str.equals(s1.f75096v2)) {
                    c10 = 0;
                    break;
                }
                break;
            case -607120523:
                if (str.equals(s1.f75099x1)) {
                    c10 = 1;
                    break;
                }
                break;
            case -388577291:
                if (str.equals(s1.f75095i2)) {
                    c10 = 2;
                    break;
                }
                break;
            case 587861498:
                if (str.equals(s1.f75101y1)) {
                    c10 = 3;
                    break;
                }
                break;
            case 866499111:
                if (str.equals(s1.f75094b2)) {
                    c10 = 4;
                    break;
                }
                break;
            case 1225409702:
                if (str.equals(s1.V1)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                p2();
                str2 = P1(this.f74849n.S0());
                break;
            case 1:
                n2();
                break;
            case 2:
                o2();
                str2 = "account_risk";
                break;
            case 3:
                if (!this.f74848m.o1()) {
                    r2();
                    break;
                } else {
                    k2();
                    break;
                }
            case 4:
            case 5:
                m2();
                break;
        }
        str2 = null;
        if (str2 != null) {
            sk.c.k().v("CategoryNetwork", a.C0470a.f59128g5, rd.b.a().z(new NetworkErrorAnalysisBean(str2)));
        }
    }

    private void r2() {
        ((dd) this.f74768l).f81296b.setVisibility(8);
        ((dd) this.f74768l).f81299e.setVisibility(0);
        ((dd) this.f74768l).f81299e.setImageResource(R.drawable.svg_warning_fail);
        String string = getString(R.string.common_reconnect);
        String str = getString(R.string.dashboard_unable_connect_deco_tip1) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.dashboard_unable_connect_deco_tip2_alternatively);
        ((dd) this.f74768l).f81300f.setText(com.tplink.tpm5.util.spannable.d.H().q(requireContext(), str, str.indexOf(string), str.indexOf(string) + string.length(), true, nk.b.s(requireContext()), nk.b.v(requireContext()), new p(this)));
        ((dd) this.f74768l).f81300f.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        ((dd) this.f74768l).f81298d.setText(R.string.common_need_more_help);
        ((dd) this.f74768l).f81298d.setOnClickListener(new q(this));
        ((dd) this.f74768l).getRoot().setOnClickListener((View.OnClickListener) null);
    }

    private void s2(String str, String str2, boolean z10) {
        ((dd) this.f74768l).f81299e.setImageResource(z10 ? R.drawable.svg_warning_fail : R.drawable.svg_emergency);
        if (str != null) {
            ((dd) this.f74768l).f81300f.setText(str);
        }
        TPUnderlineButton tPUnderlineButton = ((dd) this.f74768l).f81298d;
        if (str2 == null) {
            tPUnderlineButton.setVisibility(8);
            return;
        }
        tPUnderlineButton.setVisibility(0);
        ((dd) this.f74768l).f81298d.setText(str2);
    }

    private void t2() {
        String J = this.f74849n.S0().J();
        if (J != null) {
            p.t().M2(J);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: O1 */
    public dd o1(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return dd.d(layoutInflater, viewGroup, true);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f74848m = (d1) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(d1.class);
        s1 s1Var = (s1) new w0((a1) requireParentFragment(), (w0.b) new com.tplink.tpm5.component.core.b(requireParentFragment())).a(s1.class);
        this.f74849n = s1Var;
        s1Var.Y0().j(getViewLifecycleOwner(), new k(this));
        this.f74848m.J0().j(getViewLifecycleOwner(), new l(this));
        g.g(((dd) this.f74768l).f81298d).g();
        ((dd) this.f74768l).f81300f.setAccessibilityLiveRegion(0);
    }

    /* access modifiers changed from: protected */
    public void q1() {
    }
}
