package com.tplink.libtpnetwork.persistence.datastore;

import com.tplink.libtpnetwork.cloud.basic.bean.MFAInfoBean;
import com.tplink.libtpnetwork.cloud.basic.bean.MFAStatusBean;
import io.reactivex.z;
import rd.b;

public class a extends e {

    /* renamed from: c  reason: collision with root package name */
    private static final String f56894c = "user_region_";

    /* renamed from: d  reason: collision with root package name */
    private static final String f56895d = "account_subscription_timestamp_";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56896e = "connection_alerts_first_open_";

    /* renamed from: f  reason: collision with root package name */
    private static final String f56897f = "discover_entrance_show_";

    /* renamed from: g  reason: collision with root package name */
    private static final String f56898g = "last_show_time_";

    /* renamed from: h  reason: collision with root package name */
    private static final String f56899h = "multi_factor_auth_config_";

    /* renamed from: i  reason: collision with root package name */
    private static final String f56900i = "multi_factor_auth_info_";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56901j = "account_onboarding_ocr_tip_show";

    /* renamed from: k  reason: collision with root package name */
    private static final String f56902k = "parent_control_hide_free_guide_timestamp";

    /* renamed from: l  reason: collision with root package name */
    private static final String f56903l = "parent_control_hide_free_guide_forever";

    /* renamed from: m  reason: collision with root package name */
    private static final String f56904m = "kid_shield_app_list_update_timestamp";

    /* renamed from: n  reason: collision with root package name */
    private static final String f56905n = "f_secure_privacy_policy_accepted_";

    /* renamed from: o  reason: collision with root package name */
    private static final String f56906o = "parent_control_homecare_feature_movement_guide";

    /* renamed from: p  reason: collision with root package name */
    private static final String f56907p = "parent_control_insight_chart_guide";

    /* renamed from: q  reason: collision with root package name */
    private static final String f56908q = "account_backup_configs";

    /* renamed from: r  reason: collision with root package name */
    private static final String f56909r = "account_backup_config_accepted_privacy";

    /* renamed from: s  reason: collision with root package name */
    private static final String f56910s = "parent_control_profile_info";

    /* renamed from: t  reason: collision with root package name */
    private static final String f56911t = "parent_control_profile_last_sync_time";

    /* renamed from: b  reason: collision with root package name */
    private String f56912b;

    public a(String str) {
        super(m.f56930c);
        this.f56912b = str;
    }

    public void A(String str, long j10) {
        String str2 = this.f56912b;
        if (str2 != null) {
            str = str2;
        }
        m mVar = this.f56916a;
        mVar.R(f56895d + str, Long.valueOf(j10));
    }

    public void B(String str) {
        this.f56912b = str;
    }

    public void C(String str, String str2) {
        String str3 = this.f56912b;
        if (str3 != null) {
            str = str3;
        }
        m mVar = this.f56916a;
        mVar.T(f56894c + str, str2);
    }

    public void D(String str) {
        m mVar = this.f56916a;
        mVar.J(f56903l + str, Boolean.TRUE);
    }

    public void E(String str) {
        m mVar = this.f56916a;
        mVar.S(f56902k + str, Long.valueOf(System.currentTimeMillis()));
    }

    public void F(String str) {
        m mVar = this.f56916a;
        mVar.I(f56896e + str, Boolean.FALSE);
    }

    public void G(String str, boolean z10) {
        m mVar = this.f56916a;
        mVar.I(f56897f + str, Boolean.valueOf(z10));
    }

    public void H(String str, String str2, boolean z10) {
        String str3 = this.f56912b;
        if (str3 != null) {
            str = str3;
        }
        m mVar = this.f56916a;
        mVar.P(f56905n + str2 + str, Integer.valueOf(z10 ? 1 : 2));
    }

    public void I() {
        this.f56916a.J(f56906o, Boolean.FALSE);
    }

    public void J(boolean z10) {
        this.f56916a.I(f56909r, Boolean.valueOf(z10));
    }

    public void K(String str) {
        m mVar = this.f56916a;
        mVar.J(f56907p + str, Boolean.FALSE);
    }

    public void L(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(str + "is_canary_user", str2);
    }

    public void M(String str) {
        m mVar = this.f56916a;
        mVar.R(str + "last_check_canary", Long.valueOf(System.currentTimeMillis()));
    }

    public void N(String str, long j10) {
        m mVar = this.f56916a;
        mVar.R(f56898g + str, Long.valueOf(j10));
    }

    public void O(String str) {
        this.f56916a.T(f56908q, str);
    }

    public void P() {
        this.f56916a.J(f56901j, Boolean.TRUE);
    }

    public void Q(String str, String str2, String str3, String str4) {
        String str5 = this.f56912b;
        if (str5 != null) {
            str = str5;
        }
        m mVar = this.f56916a;
        mVar.T(f56910s + str + str2 + str3, str4);
    }

    public void R(String str, String str2, long j10) {
        String str3 = this.f56912b;
        if (str3 != null) {
            str = str3;
        }
        m mVar = this.f56916a;
        mVar.R(f56911t + str + str2, Long.valueOf(j10));
    }

    public void S(String str, boolean z10) {
        m mVar = this.f56916a;
        mVar.I(str + "is_need_to_show_ap_changed_dialog", Boolean.valueOf(z10));
    }

    public void T(String str, long j10) {
        m mVar = this.f56916a;
        mVar.S(f56904m + str, Long.valueOf(System.currentTimeMillis()));
    }

    public m a() {
        return this.f56916a;
    }

    public z<String> b(String str) {
        return this.f56916a.A(str, "");
    }

    public z<String> c(String str) {
        m mVar = this.f56916a;
        return mVar.A(f56899h + str, b.a().z(new MFAStatusBean(0, "", true)));
    }

    public z<String> d(String str) {
        m mVar = this.f56916a;
        return mVar.A(f56900i + str, b.a().z(new MFAInfoBean(true, true, 0)));
    }

    public long e(String str) {
        String str2 = this.f56912b;
        if (str2 != null) {
            str = str2;
        }
        m mVar = this.f56916a;
        return mVar.t(f56895d + str, 0);
    }

    public String f(String str) {
        String str2 = this.f56912b;
        if (str2 != null) {
            str = str2;
        }
        m mVar = this.f56916a;
        return mVar.w(f56894c + str, "");
    }

    public z<Long> g(String str) {
        m mVar = this.f56916a;
        return mVar.v(f56902k + str, -1);
    }

    public z<String> h(String str) {
        m mVar = this.f56916a;
        return mVar.A(str + "is_canary_user", "");
    }

    public z<Boolean> i(String str) {
        m mVar = this.f56916a;
        return mVar.l(f56897f + str, false);
    }

    public z<Integer> j(String str, String str2) {
        String str3 = this.f56912b;
        if (str3 != null) {
            str = str3;
        }
        m mVar = this.f56916a;
        return mVar.s(f56905n + str2 + str, 0);
    }

    public z<Boolean> k() {
        return this.f56916a.l(f56906o, true);
    }

    public z<Boolean> l() {
        return this.f56916a.l(f56909r, false);
    }

    public z<Long> m(String str) {
        m mVar = this.f56916a;
        return mVar.v(str + "last_check_canary", -1);
    }

    public z<Long> n(String str) {
        m mVar = this.f56916a;
        return mVar.v(f56898g + str, 0);
    }

    public z<String> o() {
        return this.f56916a.A(f56908q, "");
    }

    public z<String> p(String str, String str2, String str3) {
        String str4 = this.f56912b;
        if (str4 != null) {
            str = str4;
        }
        m mVar = this.f56916a;
        return mVar.A(f56910s + str + str2 + str3, "");
    }

    public z<Long> q(String str, String str2) {
        String str3 = this.f56912b;
        if (str3 != null) {
            str = str3;
        }
        m mVar = this.f56916a;
        return mVar.v(f56911t + str + str2, 0);
    }

    public z<Long> r(String str) {
        m mVar = this.f56916a;
        return mVar.v(f56904m + str, System.currentTimeMillis());
    }

    public z<Boolean> s(String str) {
        m mVar = this.f56916a;
        return mVar.l(f56903l + str, false);
    }

    public boolean t(String str) {
        m mVar = this.f56916a;
        return mVar.j(f56896e + str, true);
    }

    public z<Boolean> u(String str) {
        m mVar = this.f56916a;
        return mVar.l(f56907p + str, true);
    }

    public z<Boolean> v() {
        return this.f56916a.k(f56901j, false).p2(Boolean.FALSE).v1();
    }

    public boolean w(String str) {
        m mVar = this.f56916a;
        return mVar.j(str + "is_need_to_show_ap_changed_dialog", false);
    }

    public void x(String str, String str2) {
        this.f56916a.T(str, str2);
    }

    public void y(String str, MFAStatusBean mFAStatusBean) {
        m mVar = this.f56916a;
        mVar.T(f56899h + str, b.a().z(mFAStatusBean));
    }

    public void z(String str, MFAInfoBean mFAInfoBean) {
        m mVar = this.f56916a;
        mVar.T(f56900i + str, b.a().z(mFAInfoBean));
    }
}
