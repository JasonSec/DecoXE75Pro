package com.tplink.libtpnetwork.persistence.datastore;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.Keep;
import com.tplink.apps.network.cloud.nbu.repo.afc.NbuAfcIntegratedRepository;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.libtpnetwork.cloud.basic.bean.AppPostPushInfoBean;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import com.tplink.nbu.bean.routerserver.afc.AfcCountryBean;
import io.reactivex.j;
import io.reactivex.z;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xd.b;

public class AppDataStoreDAO extends e {
    private static final String A = "laboratory_guide_showed";
    private static final String B = "is_external_antenna_first_in";
    private static final String C = "cpe_isp_update_etag";
    private static final String D = "cpe_isp_update_last_modify_info";
    private static final String E = "cpe_isp_update_version";
    private static final String F = "is_smart_first_in";
    private static final String G = "touch_id";
    private static final String H = "help_first_scene";
    private static final String I = "help_first_alexa_scene";
    private static final String J = "help_second_scene";
    private static final String K = "help_first_add_alexa_scene";
    private static final String L = "first_trigger_complete";
    private static final String M = "help_first_random_mac_address";
    private static final String N = "parent_control_first_random_mac_address";
    private static final String O = "parent_control_random_mac_guide";
    private static final String P = "speed_test_privacy_agree";
    private static final String Q = "deco_billing_storage_key";
    private static final String R = "parent_control_add_member_type";
    private static final String S = "parent_control_custom_avatar_path";
    private static final String T = "parent_control_avira_age_wheel_position";
    private static final String U = "before_update_app_version";
    private static final String V = "guest_widget_show_passwd";
    private static final String W = "guest_widget_passwd_value";
    private static final String X = "guest_widget_enable_value";
    private static final String Y = "vpn_widget_enable_value";
    private static final String Z = "is_first_open_discover";

    /* renamed from: a0  reason: collision with root package name */
    private static final String f56846a0 = "guide_first_time_machine_open";

    /* renamed from: b0  reason: collision with root package name */
    private static final String f56847b0 = "widget_parent_control_fresh_config";

    /* renamed from: c0  reason: collision with root package name */
    private static final String f56848c0 = "current_night_mode";

    /* renamed from: d  reason: collision with root package name */
    public static AppDataStoreDAO f56849d = null;

    /* renamed from: d0  reason: collision with root package name */
    private static final String f56850d0 = "appIconUpdateTimestamp";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56851e = "mac_address";

    /* renamed from: e0  reason: collision with root package name */
    private static final String f56852e0 = "extra_tag_ueip_update_confirm";

    /* renamed from: f  reason: collision with root package name */
    private static final String f56853f = "UUID_KEY";

    /* renamed from: f0  reason: collision with root package name */
    private static final String f56854f0 = "last_post_push_key";

    /* renamed from: g  reason: collision with root package name */
    private static final String f56855g = "LAST_LOGIN_ACCOUNT_KEY";

    /* renamed from: g0  reason: collision with root package name */
    private static final String f56856g0 = "notification_test_key";

    /* renamed from: h  reason: collision with root package name */
    private static final String f56857h = "LAST_DEVICENETWORKTRAIT_MAP_KEY";

    /* renamed from: h0  reason: collision with root package name */
    private static final String f56858h0 = "first_time_notification";

    /* renamed from: i  reason: collision with root package name */
    private static final String f56859i = "ENABLE_GA";

    /* renamed from: i0  reason: collision with root package name */
    private static final String f56860i0 = "parent_control_homecare_upgrade_guide";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56861j = "user_region";

    /* renamed from: j0  reason: collision with root package name */
    private static final String f56862j0 = "norton_security_scan_time";

    /* renamed from: k  reason: collision with root package name */
    private static final String f56863k = "first_time_request_bluetooth_permission";

    /* renamed from: k0  reason: collision with root package name */
    private static final String f56864k0 = "norton_security_close_tip_time";

    /* renamed from: l  reason: collision with root package name */
    private static final String f56865l = "first_time_apply_location_permission";

    /* renamed from: l0  reason: collision with root package name */
    private static final String f56866l0 = "FIRST_ACCESS_NORTON_REALTIME_PROTECTION";

    /* renamed from: m  reason: collision with root package name */
    private static final String f56867m = "first_time_request_location_permission";

    /* renamed from: m0  reason: collision with root package name */
    private static final String f56868m0 = "first_access_norton360";

    /* renamed from: n  reason: collision with root package name */
    private static final String f56869n = "first_time_apply_camera_permission";

    /* renamed from: n0  reason: collision with root package name */
    private static final String f56870n0 = "app_accessibility_config_info";

    /* renamed from: o  reason: collision with root package name */
    private static final String f56871o = "first_time_apply_write_storage_permission";

    /* renamed from: p  reason: collision with root package name */
    private static final String f56872p = "user_experience_showed";

    /* renamed from: q  reason: collision with root package name */
    private static final String f56873q = "app_agreement_status";

    /* renamed from: r  reason: collision with root package name */
    private static final String f56874r = "user_rating_app_action";

    /* renamed from: s  reason: collision with root package name */
    private static final String f56875s = "shown_newest_app_upgrade_version";

    /* renamed from: t  reason: collision with root package name */
    private static final String f56876t = "shown_newest_app_upgrade_tip";

    /* renamed from: u  reason: collision with root package name */
    private static final String f56877u = "shown_newest_firmware_upgrade_tip";

    /* renamed from: v  reason: collision with root package name */
    private static final String f56878v = "is_homecare_device_detail_first_in";

    /* renamed from: w  reason: collision with root package name */
    private static final String f56879w = "login_account_isp_role";

    /* renamed from: x  reason: collision with root package name */
    private static final String f56880x = "last_connect_network_co_brand";

    /* renamed from: y  reason: collision with root package name */
    private static final String f56881y = "laboratory_seen";

    /* renamed from: z  reason: collision with root package name */
    private static final String f56882z = "laboratory_used";

    /* renamed from: b  reason: collision with root package name */
    private com.tplink.libtputility.security.a f56883b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<Context> f56884c;

    @Keep
    static class AccountCacheInfo {
        private String accountId;
        private final Map<String, Pair<String, Long>> appServerMap;
        private String appServerUrl;
        private String cloudPassword;
        private String cloudUserName;
        private String countryCode;
        private String email;
        private String nickname;
        private String phone;
        private String refreshToken;
        private String regTime;
        private int riskDetected;
        private int status;
        private String token;
        private String username;

        public AccountCacheInfo() {
            this.appServerMap = new HashMap();
        }

        public AccountCacheInfo(TCAccountBean tCAccountBean, com.tplink.libtputility.security.a aVar) {
            HashMap hashMap = new HashMap();
            this.appServerMap = hashMap;
            this.email = tCAccountBean.getEmail();
            this.username = tCAccountBean.getUserName();
            this.phone = tCAccountBean.getPhone();
            this.nickname = tCAccountBean.getNickName();
            this.regTime = tCAccountBean.getRegTime();
            this.status = tCAccountBean.getAccountStatus().getValue();
            this.accountId = tCAccountBean.getAccountId();
            this.countryCode = tCAccountBean.getCountryCode();
            this.appServerUrl = tCAccountBean.getAppServerUrl();
            this.riskDetected = tCAccountBean.getRiskDetected();
            hashMap.putAll(tCAccountBean.getAppServerMap());
            if (!b.i(tCAccountBean.getCloudUserName())) {
                try {
                    this.cloudUserName = xd.a.z(aVar.f(tCAccountBean.getCloudUserName().getBytes()));
                } catch (Exception unused) {
                    this.cloudUserName = null;
                }
            }
            if (!b.i(tCAccountBean.getPassword())) {
                try {
                    this.cloudPassword = xd.a.z(aVar.f(tCAccountBean.getPassword().getBytes()));
                } catch (Exception unused2) {
                    this.cloudPassword = null;
                }
            }
            if (!b.i(tCAccountBean.getToken())) {
                try {
                    this.token = xd.a.z(aVar.f(tCAccountBean.getToken().getBytes()));
                } catch (Exception unused3) {
                    this.token = null;
                }
            }
            if (!b.i(tCAccountBean.getRefreshToken())) {
                try {
                    this.refreshToken = xd.a.z(aVar.f(tCAccountBean.getRefreshToken().getBytes()));
                } catch (Exception unused4) {
                    this.refreshToken = null;
                }
            }
        }

        public String getAccountId() {
            return this.accountId;
        }

        public Map<String, Pair<String, Long>> getAppServerMap() {
            return this.appServerMap;
        }

        public String getAppServerUrl() {
            return this.appServerUrl;
        }

        public String getCloudPassword() {
            return this.cloudPassword;
        }

        public String getCloudUserName() {
            return this.cloudUserName;
        }

        public String getCountryCode() {
            return this.countryCode;
        }

        public String getEmail() {
            return this.email;
        }

        public String getNickname() {
            return this.nickname;
        }

        public String getPhone() {
            return this.phone;
        }

        public String getRefreshToken() {
            return this.refreshToken;
        }

        public String getRegTime() {
            return this.regTime;
        }

        public int getRiskDetected() {
            return this.riskDetected;
        }

        public int getStatus() {
            return this.status;
        }

        public String getToken() {
            return this.token;
        }

        public String getUsername() {
            return this.username;
        }

        public void setAccountId(String str) {
            this.accountId = str;
        }

        public void setAppServerMap(Map<String, Pair<String, Long>> map) {
            this.appServerMap.putAll(map);
        }

        public void setAppServerUrl(String str) {
            this.appServerUrl = str;
        }

        public void setCloudPassword(String str) {
            this.cloudPassword = str;
        }

        public void setCloudUserName(String str) {
            this.cloudUserName = str;
        }

        public void setCountryCode(String str) {
            this.countryCode = str;
        }

        public void setEmail(String str) {
            this.email = str;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public void setPhone(String str) {
            this.phone = str;
        }

        public void setRefreshToken(String str) {
            this.refreshToken = str;
        }

        public void setRegTime(String str) {
            this.regTime = str;
        }

        public void setRiskDetected(int i10) {
            this.riskDetected = i10;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public void setUsername(String str) {
            this.username = str;
        }

        public TCAccountBean toAccountBean(com.tplink.libtputility.security.a aVar) {
            TCAccountBean tCAccountBean = new TCAccountBean();
            tCAccountBean.setEmail(this.email);
            tCAccountBean.setUserName(this.username);
            tCAccountBean.setPhone(this.phone);
            tCAccountBean.setNickName(this.nickname);
            tCAccountBean.setRegTime(this.regTime);
            tCAccountBean.setAccountId(this.accountId);
            tCAccountBean.setCountryCode(this.countryCode);
            tCAccountBean.setAccountStatus(EnumAccountStatus.getStatusByInt(this.status));
            tCAccountBean.setAppServerUrl(this.appServerUrl);
            tCAccountBean.setRiskDetected(this.riskDetected);
            tCAccountBean.setAppServerMap(this.appServerMap);
            try {
                if (!b.i(this.cloudUserName)) {
                    tCAccountBean.setCloudUserName(new String(aVar.c(xd.a.v(this.cloudUserName))));
                }
                if (!b.i(this.cloudPassword)) {
                    tCAccountBean.setPassword(new String(aVar.c(xd.a.v(this.cloudPassword))));
                }
                if (!b.i(this.token)) {
                    tCAccountBean.setToken(new String(aVar.c(xd.a.v(this.token))));
                }
                if (!b.i(this.refreshToken)) {
                    tCAccountBean.setRefreshToken(new String(aVar.c(xd.a.v(this.refreshToken))));
                }
                return tCAccountBean;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    class a extends com.google.gson.reflect.a<Map<String, NetworkTrait>> {
        a() {
        }
    }

    public AppDataStoreDAO(Context context) {
        super(m.f56930c);
        try {
            this.f56883b = new com.tplink.libtputility.security.a(xd.a.q(PlainEncryptKeyDelegate.a(context).getBytes("utf-8")), (byte[]) null, "AES");
            this.f56884c = new WeakReference<>(context);
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            td.a.i(e10, "AppDataStoreDAO", new Object[0]);
        }
    }

    public static AppDataStoreDAO A() {
        return f56849d;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AppPostPushInfoBean C0(String str) throws Exception {
        return (AppPostPushInfoBean) rd.b.a().n(str, AppPostPushInfoBean.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D0(Context context, String str) throws Exception {
        String str2 = "";
        if (Build.VERSION.SDK_INT <= 28 && !str.equals(str2)) {
            return str;
        }
        String b10 = PlatformUtils.b(context);
        if (b10 != null) {
            str2 = b10;
        }
        String replaceAll = str2.toUpperCase().replaceAll(":", "-");
        if (replaceAll.isEmpty() || replaceAll.equals(str)) {
            return str;
        }
        this.f56916a.T(f56851e, replaceAll);
        return replaceAll;
    }

    public boolean A0() {
        return this.f56916a.j(V, false);
    }

    public void A1() {
        this.f56916a.I(F, Boolean.FALSE);
    }

    public int B(String str, int i10) {
        return this.f56916a.q(str, i10);
    }

    public boolean B0() {
        return this.f56916a.j(Y, false);
    }

    public void B1(int i10) {
        this.f56916a.P(f56875s, Integer.valueOf(i10));
    }

    public int C() {
        return this.f56916a.q(E, -1);
    }

    public void C1(boolean z10) {
        this.f56916a.I(f56876t, Boolean.valueOf(z10));
    }

    public TCAccountBean D() {
        AccountCacheInfo accountCacheInfo;
        String w10 = this.f56916a.w(f56855g, "");
        if (b.i(w10) || this.f56883b == null) {
            return null;
        }
        try {
            accountCacheInfo = (AccountCacheInfo) rd.b.a().n(w10, AccountCacheInfo.class);
        } catch (Exception unused) {
            td.a.e("AppDataStoreDAO", "getLastAccountInfo" + w10);
            accountCacheInfo = null;
        }
        if (accountCacheInfo == null) {
            return null;
        }
        return accountCacheInfo.toAccountBean(this.f56883b);
    }

    public void D1(boolean z10) {
        this.f56916a.I(f56877u, Boolean.valueOf(z10));
    }

    public z<Long> E(String str) {
        m mVar = this.f56916a;
        return mVar.v(str + "last_check_canary", -1);
    }

    public void E0(String str, Boolean bool) {
        this.f56916a.I(str, bool);
    }

    public void E1(String str) {
        this.f56916a.T("touch_id", str);
    }

    public Map<String, NetworkTrait> F() {
        String w10 = this.f56916a.w(f56857h, "");
        if (b.i(w10)) {
            return null;
        }
        return (Map) rd.b.a().o(w10, new a().getType());
    }

    public void F0(String str, int i10) {
        this.f56916a.P(str, Integer.valueOf(i10));
    }

    public void F1(int i10) {
        this.f56916a.P(f56852e0, Integer.valueOf(i10));
    }

    public z<String> G() {
        return this.f56916a.A(f56857h, "");
    }

    public void G0(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null && this.f56883b != null && !"test@tp-link.net".equals(tCAccountBean.getCloudUserName())) {
            this.f56916a.T(f56855g, rd.b.a().z(new AccountCacheInfo(tCAccountBean, this.f56883b)));
        }
    }

    public void G1() {
        this.f56916a.I(f56872p, Boolean.TRUE);
    }

    public z<AppPostPushInfoBean> H() {
        return this.f56916a.A(f56854f0, "").map(new b()).onErrorReturnItem(new AppPostPushInfoBean());
    }

    public void H0(AppPostPushInfoBean appPostPushInfoBean) {
        this.f56916a.T(f56854f0, rd.b.a().z(appPostPushInfoBean));
    }

    public void H1(String str) {
        this.f56916a.T(f56861j, str);
    }

    public z<String> I(Context context) {
        return this.f56916a.A(f56851e, "").map(new c(this, context)).onErrorReturnItem("");
    }

    public void I0(String str) {
        this.f56916a.T(f56853f, str);
    }

    public void I1(String str) {
        this.f56916a.T(f56847b0, str);
    }

    public int J() {
        return this.f56916a.q(f56879w, -1);
    }

    public io.reactivex.a J0(String str) {
        return this.f56916a.U(f56870n0, str).p0();
    }

    public void J1(boolean z10) {
        this.f56916a.I(X, Boolean.valueOf(z10));
    }

    public z<Long> K(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String str3 = str + "_" + str2;
        return this.f56916a.v(f56864k0 + str3, 0);
    }

    public void K0(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(R + str, str2);
    }

    public void K1(String str) {
        this.f56916a.T(W, str);
    }

    public z<Long> L(String str) {
        if (str == null) {
            str = "";
        }
        m mVar = this.f56916a;
        return mVar.v(f56862j0 + str, 0);
    }

    public void L0(String str, int i10) {
        m mVar = this.f56916a;
        mVar.P(T + str, Integer.valueOf(i10));
    }

    public void L1(boolean z10) {
        this.f56916a.I(V, Boolean.valueOf(z10));
    }

    public z<String> M() {
        return this.f56916a.A(f56856g0, "");
    }

    public void M0(int i10) {
        this.f56916a.P(P, Integer.valueOf(i10));
    }

    public void M1(boolean z10) {
        this.f56916a.I(Y, Boolean.valueOf(z10));
    }

    public z<String> N(String str) {
        m mVar = this.f56916a;
        return mVar.A(R + str, "");
    }

    public void N0(long j10) {
        this.f56916a.R(f56850d0, Long.valueOf(j10));
    }

    public void N1() {
        this.f56916a.I(f56871o, Boolean.FALSE);
    }

    public z<Integer> O(String str) {
        m mVar = this.f56916a;
        return mVar.s(T + str, -1);
    }

    public void O0(int i10) {
        this.f56916a.P(f56848c0, Integer.valueOf(i10));
    }

    public void O1(String str) {
        this.f56916a.T(f56874r, str);
    }

    public z<String> P(String str) {
        m mVar = this.f56916a;
        return mVar.A(S + str, "");
    }

    public void P0(String str) {
        this.f56916a.T(Q, str);
    }

    public z<Boolean> Q(String str) {
        return this.f56916a.l(str, true);
    }

    public void Q0() {
        this.f56916a.I(f56869n, Boolean.FALSE);
    }

    public int R() {
        return this.f56916a.q(f56875s, 0);
    }

    public void R0(String str) {
        this.f56916a.T(f56880x, str);
    }

    public z<String> S() {
        return this.f56916a.A("touch_id", "");
    }

    public void S0(String str) {
        this.f56916a.T(C, str);
    }

    public z<Integer> T() {
        return this.f56916a.s(f56852e0, -1);
    }

    public void T0(String str) {
        this.f56916a.T(D, str);
    }

    public String U() {
        return this.f56916a.w(f56853f, "");
    }

    public void U0(int i10) {
        this.f56916a.P(U, Integer.valueOf(i10));
    }

    public z<Boolean> V() {
        return this.f56916a.l(f56872p, false);
    }

    public void V0(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(S + str, str2);
    }

    public String W() {
        return this.f56916a.w(f56861j, "");
    }

    public void W0() {
        this.f56916a.I(Z, Boolean.FALSE);
    }

    public z<String> X() {
        return this.f56916a.A(f56847b0, "");
    }

    public void X0(boolean z10) {
        this.f56916a.I(f56859i, Boolean.valueOf(z10));
    }

    public String Y() {
        return this.f56916a.w(W, "");
    }

    public void Y0(boolean z10) {
        this.f56916a.I(B, Boolean.valueOf(z10));
    }

    public void Z(String str, String str2, Long l10) {
        if (str == null) {
            str = "";
        }
        String str3 = str + "_" + str2;
        this.f56916a.R(f56864k0 + str3, l10);
    }

    public void Z0() {
        this.f56916a.I(K, Boolean.FALSE);
    }

    public m a() {
        return this.f56916a;
    }

    public boolean a0() {
        return this.f56916a.j(f56873q, false);
    }

    public void a1() {
        this.f56916a.I(I, Boolean.FALSE);
    }

    public boolean b0() {
        return this.f56916a.j(Z, true);
    }

    public void b1() {
        this.f56916a.I(f56846a0, Boolean.FALSE);
    }

    public boolean c0() {
        return this.f56916a.j(B, true);
    }

    public void c1() {
        this.f56916a.I(O, Boolean.FALSE);
    }

    public z<String> d() {
        return this.f56916a.A(f56874r, "");
    }

    public boolean d0() {
        return this.f56916a.j(K, true);
    }

    public void d1() {
        this.f56916a.I(H, Boolean.FALSE);
    }

    public void e() {
        String w10 = this.f56916a.w(f56855g, "");
        if (!b.i(w10)) {
            AccountCacheInfo accountCacheInfo = (AccountCacheInfo) rd.b.a().n(w10, AccountCacheInfo.class);
            accountCacheInfo.setCloudPassword("");
            accountCacheInfo.setToken("");
            accountCacheInfo.setRefreshToken("");
            accountCacheInfo.setAppServerUrl("");
            accountCacheInfo.setRiskDetected(0);
            accountCacheInfo.getAppServerMap().clear();
            this.f56916a.T(f56855g, rd.b.a().z(accountCacheInfo));
        }
    }

    public boolean e0() {
        return this.f56916a.j(I, true);
    }

    public void e1() {
        this.f56916a.I(f56863k, Boolean.FALSE);
    }

    public void f(boolean z10) {
        this.f56916a.I(f56873q, Boolean.valueOf(z10));
    }

    public boolean f0() {
        return this.f56916a.j(f56846a0, true);
    }

    public void f1() {
        this.f56916a.I(f56865l, Boolean.FALSE);
    }

    public z<String> g() {
        return this.f56916a.A(f56870n0, "");
    }

    public boolean g0() {
        return this.f56916a.j(H, true);
    }

    public void g1() {
        this.f56916a.I(f56867m, Boolean.FALSE);
    }

    public AfcCountryBean h(List<String> list) {
        String w10 = this.f56916a.w(NbuAfcIntegratedRepository.f43863i, "");
        AfcCountryBean afcCountryBean = new AfcCountryBean(list, 0);
        if (b.i(w10)) {
            return afcCountryBean;
        }
        try {
            return (AfcCountryBean) rd.b.a().n(w10, AfcCountryBean.class);
        } catch (Exception unused) {
            return afcCountryBean;
        }
    }

    public boolean h0() {
        return this.f56916a.j(f56869n, true);
    }

    public void h1() {
        this.f56916a.I(f56858h0, Boolean.FALSE);
    }

    public j<Integer> i() {
        return this.f56916a.r(P, 0);
    }

    public boolean i0() {
        return this.f56916a.j(f56871o, true);
    }

    public void i1() {
        this.f56916a.I(L, Boolean.FALSE);
    }

    public z<Long> j() {
        return this.f56916a.v(f56850d0, 0);
    }

    public Boolean j0() {
        return Boolean.valueOf(this.f56916a.j(f56863k, true));
    }

    public void j1() {
        this.f56916a.I(f56868m0, Boolean.FALSE);
    }

    public z<Integer> k() {
        return this.f56916a.s(f56848c0, -1);
    }

    public z<Boolean> k0() {
        return this.f56916a.l(f56865l, true);
    }

    public void k1() {
        this.f56916a.I(f56866l0, Boolean.FALSE);
    }

    public String l() {
        return this.f56916a.w(Q, "");
    }

    public Boolean l0() {
        return Boolean.valueOf(this.f56916a.j(f56867m, true));
    }

    public void l1() {
        this.f56916a.I(M, Boolean.FALSE);
    }

    public boolean m(String str, boolean z10) {
        return this.f56916a.j(str, z10);
    }

    public z<Boolean> m0() {
        return this.f56916a.l(f56858h0, true);
    }

    public void m1(int i10) {
        this.f56916a.Q(f56860i0, Integer.valueOf(i10));
    }

    public z<String> n(String str) {
        m mVar = this.f56916a;
        return mVar.A(str + "is_canary_user", "");
    }

    public boolean n0() {
        return this.f56916a.j(L, true);
    }

    public void n1(boolean z10) {
        this.f56916a.I(f56878v, Boolean.valueOf(z10));
    }

    public z<String> o() {
        return this.f56916a.A(f56880x, "");
    }

    public boolean o0() {
        return this.f56916a.j(M, true);
    }

    public void o1(String str, String str2) {
        m mVar = this.f56916a;
        mVar.T(str + "is_canary_user", str2);
    }

    public WeakReference<Context> p() {
        return this.f56884c;
    }

    public boolean p0() {
        return this.f56916a.j(f56878v, true);
    }

    public void p1(int i10) {
        this.f56916a.P(E, Integer.valueOf(i10));
    }

    public String q() {
        return this.f56916a.w(C, "");
    }

    public boolean q0() {
        return this.f56916a.j(A, false);
    }

    public void q1() {
        this.f56916a.I(A, Boolean.TRUE);
    }

    public String r() {
        return this.f56916a.w(D, "");
    }

    public boolean r0() {
        return this.f56916a.j(f56881y, false);
    }

    public void r1() {
        this.f56916a.I(f56881y, Boolean.TRUE);
    }

    public int s() {
        return B(U, 0);
    }

    public boolean s0() {
        return this.f56916a.j(f56882z, false);
    }

    public void s1() {
        this.f56916a.I(f56882z, Boolean.TRUE);
    }

    public com.tplink.libtputility.security.a t() {
        return this.f56883b;
    }

    public z<Boolean> t0() {
        return this.f56916a.l(N, true);
    }

    public void t1(String str) {
        m mVar = this.f56916a;
        mVar.R(str + "last_check_canary", Long.valueOf(System.currentTimeMillis()));
    }

    public boolean u() {
        return this.f56916a.j(f56859i, true);
    }

    public boolean u0() {
        return this.f56916a.j(J, true);
    }

    public void u1(String str, Long l10) {
        if (str == null) {
            str = "";
        }
        m mVar = this.f56916a;
        mVar.R(f56862j0 + str, l10);
    }

    public z<Boolean> v() {
        return this.f56916a.l(f56859i, true);
    }

    public z<Boolean> v0() {
        return this.f56916a.l(F, true);
    }

    public void v1(int i10) {
        this.f56916a.P(f56879w, Integer.valueOf(i10));
    }

    public z<Boolean> w() {
        return this.f56916a.l(f56868m0, true);
    }

    public boolean w0() {
        return this.f56916a.j(f56876t, false);
    }

    public void w1(String str) {
        this.f56916a.T(f56856g0, str);
    }

    public z<Boolean> x() {
        return this.f56916a.l(f56866l0, true);
    }

    public boolean x0() {
        return this.f56916a.j(f56877u, false);
    }

    public void x1() {
        this.f56916a.I(N, Boolean.FALSE);
    }

    public z<Boolean> y() {
        return this.f56916a.l(O, true);
    }

    public boolean y0() {
        return this.f56916a.j(f56872p, false);
    }

    public void y1(String str, boolean z10) {
        this.f56916a.I(str, Boolean.valueOf(z10));
    }

    public z<Integer> z() {
        return this.f56916a.s(f56860i0, 0);
    }

    public boolean z0() {
        return this.f56916a.j(X, false);
    }

    public void z1() {
        this.f56916a.I(J, Boolean.FALSE);
    }
}
