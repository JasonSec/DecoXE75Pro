package com.tplink.libtpnetwork.persistence.datastore;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;

public class n extends e {
    private static final String A = "led_analysis_upload_";
    private static final String B = "auto_upgrade_analysis_upload_";
    private static final String C = "network_device_display_list_";
    private static final String D = "antivirus_security_scan_timestamp_network_security_";
    private static final String E = "antivirus_security_scan_timestamp_client_security_";
    private static final String F = "antivirus_web_protection_ignore_";
    private static final String G = "antivirus_intrusion_ignore_";
    private static final String H = "antivirus_iot_protection_ignore_";
    private static final String I = "antivirus_web_protection_introduce_not_show_";
    private static final String J = "antivirus_intrusion_prevention_introduce_not_show_";
    private static final String K = "antivirus_iot_protection_introduce_not_show_";
    private static final String L = "help_is_first_optimize_";
    private static final String M = "first_same_name_profile_tip_";
    private static final String N = "is_led_first_set_";
    private static final String O = "channel_limits_last_set_time_";
    private static final String P = "gateway_update_info_";
    private static final String Q = "widget_parent_control_widget_tag_";
    private static final String R = "widget_parent_control_widget_status_";
    private static final String S = "parent_control_page_tag";
    private static final String T = "first_add_by_mac_address";
    private static final String U = "first_switch_whit_list_mode";
    private static final String V = "first_show_access_client_dialog";
    private static final String W = "camera_security_report_timestamp_";
    private static final String X = "notification_upload_prefix_";
    private static final String Y = "smart_entry_prefix_";
    private static final String Z = "client_last_sort_mode_online_";

    /* renamed from: a0  reason: collision with root package name */
    private static final String f56936a0 = "client_last_sort_mode_offline_";

    /* renamed from: b0  reason: collision with root package name */
    private static final String f56937b0 = "re_low_connection_remind_";

    /* renamed from: c  reason: collision with root package name */
    private static final String f56938c = "hathway_ip_warning_trigger_";

    /* renamed from: c0  reason: collision with root package name */
    private static final String f56939c0 = "fing_authorize_status_";

    /* renamed from: d  reason: collision with root package name */
    private static final String f56940d = "fw_update_shown_";

    /* renamed from: d0  reason: collision with root package name */
    private static final String f56941d0 = "fing_authorize_skip_tip_time_";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56942e = "vlan_iptv_migrate_";

    /* renamed from: e0  reason: collision with root package name */
    private static final String f56943e0 = "last_locale_default_sync_";

    /* renamed from: f  reason: collision with root package name */
    private static final String f56944f = "antivirus_usage_";

    /* renamed from: f0  reason: collision with root package name */
    private static final String f56945f0 = "parent_control_profile_info_";

    /* renamed from: g  reason: collision with root package name */
    private static final String f56946g = "speed_test_usage_";

    /* renamed from: g0  reason: collision with root package name */
    private static final String f56947g0 = "parent_control_profile_last_sync_time_";

    /* renamed from: h  reason: collision with root package name */
    private static final String f56948h = "mesh_networking_";

    /* renamed from: h0  reason: collision with root package name */
    private static final String f56949h0 = "vpn_guide_card_manually_closed_";

    /* renamed from: i  reason: collision with root package name */
    private static final String f56950i = "first_guide_homecare_update_";

    /* renamed from: i0  reason: collision with root package name */
    private static final String f56951i0 = "auto_backup_config_enable";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56952j = "need_show_avs_guide_tip_";

    /* renamed from: j0  reason: collision with root package name */
    private static final String f56953j0 = "wireless_sync_afc_info";

    /* renamed from: k  reason: collision with root package name */
    private static final String f56954k = "home_shield_close_trial_tip_timestamp_prefix_";

    /* renamed from: k0  reason: collision with root package name */
    private static final String f56955k0 = "bandwidth_switch_ca_tip_";

    /* renamed from: l  reason: collision with root package name */
    private static final String f56956l = "NEED_SHOW_LOCATION_OPTIMIZE_TIP_";

    /* renamed from: l0  reason: collision with root package name */
    private static final String f56957l0 = "local_connection_un_support_tip_time_";

    /* renamed from: m  reason: collision with root package name */
    private static final String f56958m = "last_internet_ipv4_";

    /* renamed from: m0  reason: collision with root package name */
    private static final String f56959m0 = "access_control_config_backup_tip_flag_";

    /* renamed from: n  reason: collision with root package name */
    private static final String f56960n = "last_internet_ipv6_";

    /* renamed from: o  reason: collision with root package name */
    private static final String f56961o = "help_first_turn_on_guest_network_";

    /* renamed from: p  reason: collision with root package name */
    private static final String f56962p = "help_first_turn_on_mlo_network_";

    /* renamed from: q  reason: collision with root package name */
    private static final String f56963q = "client_isolation_first_set_prefix_";

    /* renamed from: r  reason: collision with root package name */
    private static final String f56964r = "mesh_network_analysis_upload_";

    /* renamed from: s  reason: collision with root package name */
    private static final String f56965s = "guest_network_analysis_upload_";

    /* renamed from: t  reason: collision with root package name */
    private static final String f56966t = "guest_network_6g_analysis_upload_";

    /* renamed from: u  reason: collision with root package name */
    private static final String f56967u = "wan_connection_status_analysis_upload_";

    /* renamed from: v  reason: collision with root package name */
    private static final String f56968v = "iptv_vlan_analysis_upload_";

    /* renamed from: w  reason: collision with root package name */
    private static final String f56969w = "mac_clone_analysis_upload_";

    /* renamed from: x  reason: collision with root package name */
    private static final String f56970x = "ddns_analysis_upload_";

    /* renamed from: y  reason: collision with root package name */
    private static final String f56971y = "connection_alerts_analysis_upload_";

    /* renamed from: z  reason: collision with root package name */
    private static final String f56972z = "manager_analysis_upload_";

    /* renamed from: b  reason: collision with root package name */
    private c f56973b;

    public n(c cVar) {
        super(m.f56930c);
        this.f56973b = cVar;
    }

    public z<Long> A(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56966t + str, -1);
    }

    public void A0(Long l10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(W + z10, l10);
    }

    public z<Long> B(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56965s + str, -1);
    }

    public void B0(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.S(O + z10, Long.valueOf(j10));
    }

    public long C(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.t(f56954k + str, -1);
    }

    public void C0(String str) {
        m mVar = this.f56916a;
        mVar.I(f56955k0 + str, Boolean.TRUE);
    }

    public z<Long> D(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56968v + str, -1);
    }

    public void D0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(f56963q + z10, Boolean.FALSE);
    }

    public z<Boolean> E() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(L + z10, true);
    }

    public void E0(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(E + z10, Long.valueOf(j10));
    }

    public z<Boolean> F(int i10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(R + z10 + i10, true);
    }

    public void F0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56971y + str, Long.valueOf(j10));
    }

    public z<Long> G(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(A + str, -1);
    }

    public void G0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56970x + str, Long.valueOf(j10));
    }

    public z<Integer> H(boolean z10, int i10) {
        c cVar = this.f56973b;
        String z11 = cVar != null ? cVar.z() : null;
        String str = z10 ? f56936a0 : Z;
        m mVar = this.f56916a;
        return mVar.s(str + z11, i10);
    }

    public void H0(String str, boolean z10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.I(C + str, Boolean.valueOf(z10));
    }

    public z<String> I() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.A(f56943e0 + z10, "");
    }

    public void I0(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(f56941d0 + z10, Long.valueOf(j10));
    }

    public String J(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.w(f56958m + str, "");
    }

    public void J0(boolean z10) {
        c cVar = this.f56973b;
        String z11 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(f56939c0 + z11, Boolean.valueOf(z10));
    }

    public String K(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.w(f56960n + str, "");
    }

    public void K0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.J(T + z10, Boolean.FALSE);
    }

    public z<Boolean> L() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(f56957l0 + z10, true);
    }

    public void L0(String str, boolean z10) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.x();
        }
        this.f56916a.I(f56950i + str, Boolean.valueOf(z10));
    }

    public z<Long> M(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56969w + str, -1);
    }

    public void M0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.J(V + z10, Boolean.FALSE);
    }

    public z<Long> N(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56972z + str, -1);
    }

    public void N0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.J(U + z10, Boolean.FALSE);
    }

    public z<Long> O(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56964r + str, -1);
    }

    public void O0(String str, boolean z10) {
        c cVar;
        if (str == null && (cVar = this.f56973b) != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.I(f56961o + str, Boolean.valueOf(z10));
    }

    public String P(String str) {
        m mVar = this.f56916a;
        return mVar.w(f56948h + str, "");
    }

    public void P0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.I(f56962p + str, Boolean.FALSE);
    }

    public z<Long> Q() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(D + z10, -1);
    }

    public void Q0(String str) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.T(P + z10, str);
    }

    public z<Long> R() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(X + z10, 0);
    }

    public void R0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56966t + str, Long.valueOf(j10));
    }

    public z<String> S(String str) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.A(f56945f0 + z10 + "_" + str, "");
    }

    public void S0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56965s + str, Long.valueOf(j10));
    }

    public z<Long> T() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(f56947g0 + z10, 0);
    }

    public void T0(String str) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.B0();
        }
        this.f56916a.I(f56938c + str, Boolean.FALSE);
    }

    public z<String> U(int i10) {
        m mVar = this.f56916a;
        return mVar.A(Q + i10, "");
    }

    public void U0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56954k + str, Long.valueOf(j10));
    }

    public z<Integer> V() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.s(S + z10, 0);
    }

    public void V0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56968v + str, Long.valueOf(j10));
    }

    public z<Boolean> W() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(f56937b0 + z10, true);
    }

    public void W0(boolean z10) {
        c cVar = this.f56973b;
        String z11 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.J(L + z11, Boolean.valueOf(z10));
    }

    public z<Long> X() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(Y + z10, 0);
    }

    public void X0(int i10, Boolean bool) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.J(R + z10 + i10, bool);
    }

    public long Y(String str) {
        m mVar = this.f56916a;
        return mVar.t(f56946g + str, -1);
    }

    public void Y0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(A + str, Long.valueOf(j10));
    }

    public z<Boolean> Z() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(f56949h0 + z10, false);
    }

    public void Z0(boolean z10, int i10) {
        c cVar = this.f56973b;
        String z11 = cVar != null ? cVar.z() : null;
        String str = z10 ? f56936a0 : Z;
        m mVar = this.f56916a;
        mVar.Q(str + z11, Integer.valueOf(i10));
    }

    public z<Long> a0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56967u + str, -1);
    }

    public void a1(String str) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.T(f56943e0 + z10, str);
    }

    public void b(String str) {
        m mVar = this.f56916a;
        mVar.I(f56944f + str, (Boolean) null);
    }

    public z<String> b0(String str) {
        m mVar = this.f56916a;
        return mVar.A(f56953j0 + str, "");
    }

    public void b1() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(N + z10, Boolean.FALSE);
    }

    public void c(String str) {
        m mVar = this.f56916a;
        mVar.T(f56948h + str, (String) null);
    }

    public boolean c0(String str) {
        m mVar = this.f56916a;
        return mVar.j(f56944f + str, false);
    }

    public void c1() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(f56957l0 + z10, Boolean.FALSE);
    }

    public void d(String str) {
        m mVar = this.f56916a;
        mVar.R(f56946g + str, (Long) null);
    }

    public boolean d0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.j(f56963q + z10, true);
    }

    public void d1(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56969w + str, Long.valueOf(j10));
    }

    public z<Boolean> e() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(f56959m0 + z10, false);
    }

    public z<Boolean> e0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.l(C + str, false);
    }

    public void e1(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56972z + str, Long.valueOf(j10));
    }

    public z<Boolean> f() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(G + z10, false);
    }

    public z<Boolean> f0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.l(f56961o + str, true);
    }

    public void f1(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56964r + str, Long.valueOf(j10));
    }

    public boolean g() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.j(J + z10, false);
    }

    public z<Boolean> g0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.l(f56962p + str, true);
    }

    public void g1(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(f56948h + str, str2);
    }

    public z<Boolean> h() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(H + z10, false);
    }

    public boolean h0(String str) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.B0();
        }
        return this.f56916a.j(f56938c + str, true);
    }

    public void h1(String str, boolean z10) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.B0();
        }
        this.f56916a.I(f56952j + str, Boolean.valueOf(z10));
    }

    public boolean i() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.j(K + z10, false);
    }

    public z<Boolean> i0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(N + z10, true);
    }

    public void i1(String str, boolean z10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.I(f56956l + str, Boolean.valueOf(z10));
    }

    public z<Boolean> j() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(F + z10, false);
    }

    public boolean j0(String str) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.B0();
        }
        return this.f56916a.j(f56952j + str, true);
    }

    public void j1(c cVar) {
        this.f56973b = cVar;
    }

    public boolean k() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.j(I + z10, false);
    }

    public boolean k0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.j(f56956l + str, true);
    }

    public void k1(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(D + z10, Long.valueOf(j10));
    }

    public z<Boolean> l(String str) {
        m mVar = this.f56916a;
        return mVar.l(f56951i0 + str, false);
    }

    public z<Boolean> l0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.l(M + str, true);
    }

    public void l1(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(X + z10, Long.valueOf(j10));
    }

    public z<Long> m(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(B + str, -1);
    }

    public boolean m0(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.y();
        }
        m mVar = this.f56916a;
        return mVar.j(f56942e + str, false);
    }

    public void m1(int i10, String str) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        this.f56916a.T(Q + i10, str + AppInfo.f17638o + z10);
    }

    public z<Long> n() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(W + z10, -1);
    }

    public boolean n0(String str, long j10) {
        m mVar = this.f56916a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f56940d);
        sb2.append(str);
        return mVar.t(sb2.toString(), 0) >= j10;
    }

    public void n1(int i10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.P(S + z10, Integer.valueOf(i10));
    }

    public z<Long> o() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(O + z10, 0);
    }

    public void o0(String str, String str2) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.T(f56958m + str, str2);
    }

    public void o1() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(f56937b0 + z10, Boolean.FALSE);
    }

    public z<Boolean> p(String str) {
        m mVar = this.f56916a;
        return mVar.l(f56955k0 + str, false);
    }

    public void p0(String str, String str2) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.T(f56960n + str, str2);
    }

    public void p1(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.I(M + str, Boolean.FALSE);
    }

    public z<Long> q() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(E + z10, -1);
    }

    public void q0(String str, boolean z10) {
        m mVar = this.f56916a;
        mVar.I(f56959m0 + str, Boolean.valueOf(z10));
    }

    public void q1(long j10) {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.R(Y + z10, Long.valueOf(j10));
    }

    public z<Long> r(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56971y + str, -1);
    }

    public void r0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(G + z10, Boolean.TRUE);
    }

    public void r1(String str, long j10) {
        m mVar = this.f56916a;
        mVar.R(f56946g + str, Long.valueOf(j10));
    }

    public z<Long> s(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        return mVar.v(f56970x + str, -1);
    }

    public void s0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(J + z10, Boolean.TRUE);
    }

    public void s1(String str, long j10) {
        m mVar = this.f56916a;
        mVar.R(f56940d + str, Long.valueOf(j10));
    }

    public z<Long> t() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.v(f56941d0 + z10, 0);
    }

    public void t0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(H + z10, Boolean.TRUE);
    }

    public void t1() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(f56949h0 + z10, Boolean.TRUE);
    }

    public z<Boolean> u() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(f56939c0 + z10, true);
    }

    public void u0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(K + z10, Boolean.TRUE);
    }

    public void u1(String str) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.y();
        }
        m mVar = this.f56916a;
        mVar.I(f56942e + str, Boolean.TRUE);
    }

    public z<Boolean> v() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(T + z10, true);
    }

    public void v0(String str) {
        m mVar = this.f56916a;
        mVar.I(f56944f + str, Boolean.TRUE);
    }

    public void v1(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(f56967u + str, Long.valueOf(j10));
    }

    public boolean w(String str) {
        if (this.f56973b != null) {
            str = this.f56973b.B() + this.f56973b.x();
        }
        return this.f56916a.j(f56950i + str, true);
    }

    public void w0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(F + z10, Boolean.TRUE);
    }

    public void w1(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(f56953j0 + str, str2);
    }

    public z<Boolean> x() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(V + z10, true);
    }

    public void x0() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        mVar.I(I + z10, Boolean.TRUE);
    }

    public z<Boolean> y() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.l(U + z10, true);
    }

    public void y0(String str, boolean z10) {
        m mVar = this.f56916a;
        mVar.I(f56951i0 + str, Boolean.valueOf(z10));
    }

    public z<String> z() {
        c cVar = this.f56973b;
        String z10 = cVar != null ? cVar.z() : null;
        m mVar = this.f56916a;
        return mVar.A(P + z10, "");
    }

    public void z0(String str, long j10) {
        c cVar = this.f56973b;
        if (cVar != null) {
            str = cVar.z();
        }
        m mVar = this.f56916a;
        mVar.R(B + str, Long.valueOf(j10));
    }
}
