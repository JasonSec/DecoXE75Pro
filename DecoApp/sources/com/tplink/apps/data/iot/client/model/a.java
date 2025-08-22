package com.tplink.apps.data.iot.client.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkPriorityBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean;
import com.tplink.apps.extensions.json.Base64TypeAdapter;

public class a {
    @SerializedName("online_time")
    private Integer A;
    @SerializedName("last_online_time")
    private Integer B;

    /* renamed from: a  reason: collision with root package name */
    private String f28339a;

    /* renamed from: b  reason: collision with root package name */
    private EnumIotModuleType f28340b;
    @JsonAdapter(Base64TypeAdapter.class)

    /* renamed from: c  reason: collision with root package name */
    private String f28341c;
    @JsonAdapter(Base64TypeAdapter.class)

    /* renamed from: d  reason: collision with root package name */
    private String f28342d;

    /* renamed from: e  reason: collision with root package name */
    private EnumIotInetStatus f28343e;

    /* renamed from: f  reason: collision with root package name */
    private EnumIotBindStatus f28344f;

    /* renamed from: g  reason: collision with root package name */
    private String f28345g;

    /* renamed from: h  reason: collision with root package name */
    private String f28346h;

    /* renamed from: i  reason: collision with root package name */
    private EnumIotCategoryType f28347i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f28348j;

    /* renamed from: k  reason: collision with root package name */
    private Integer f28349k;

    /* renamed from: l  reason: collision with root package name */
    private String f28350l;

    /* renamed from: m  reason: collision with root package name */
    private SimpleLinkedDeviceBean f28351m;
    @SerializedName("inner_status")

    /* renamed from: n  reason: collision with root package name */
    private String f28352n;
    @SerializedName("link_priority")

    /* renamed from: o  reason: collision with root package name */
    private SimpleLinkPriorityBean f28353o;

    /* renamed from: p  reason: collision with root package name */
    private Boolean f28354p;
    @SerializedName("enable_isolation")

    /* renamed from: q  reason: collision with root package name */
    private Boolean f28355q;

    /* renamed from: r  reason: collision with root package name */
    private IoTClientGroupBean f28356r;

    /* renamed from: s  reason: collision with root package name */
    private i f28357s;
    @SerializedName("interface")

    /* renamed from: t  reason: collision with root package name */
    private String f28358t;
    @SerializedName("speed_limit")

    /* renamed from: u  reason: collision with root package name */
    private SimpleSpeedLimitBean f28359u;
    @SerializedName("access_time")

    /* renamed from: v  reason: collision with root package name */
    private Long f28360v;
    @SerializedName("brand")

    /* renamed from: w  reason: collision with root package name */
    private String f28361w;
    @SerializedName("system_version")

    /* renamed from: x  reason: collision with root package name */
    private String f28362x;
    @SerializedName("model")

    /* renamed from: y  reason: collision with root package name */
    private String f28363y;
    @SerializedName("first_connected")

    /* renamed from: z  reason: collision with root package name */
    private Boolean f28364z;

    public String A() {
        return this.f28341c;
    }

    public Boolean B() {
        return this.f28364z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r0 = r3.f28357s;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean C() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f28339a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            if (r0 != 0) goto L_0x0038
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r0 = r3.f28340b
            if (r0 == 0) goto L_0x0038
            com.tplink.apps.data.iot.client.model.EnumIotCategoryType r0 = r3.f28347i
            if (r0 != 0) goto L_0x0012
            goto L_0x0038
        L_0x0012:
            java.lang.String r0 = r3.f28342d
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 1
            if (r0 == 0) goto L_0x0033
            com.google.gson.i r0 = r3.f28357s
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.J()
            if (r0 == 0) goto L_0x0033
        L_0x0025:
            com.tplink.apps.data.iot.client.model.network.SimpleLinkPriorityBean r0 = r3.f28353o
            if (r0 != 0) goto L_0x0033
            java.lang.Boolean r0 = r3.f28355q
            if (r0 != 0) goto L_0x0033
            com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean r0 = r3.f28359u
            if (r0 != 0) goto L_0x0033
            r0 = r2
            goto L_0x0034
        L_0x0033:
            r0 = r1
        L_0x0034:
            if (r0 == 0) goto L_0x0037
            return r1
        L_0x0037:
            return r2
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.iot.client.model.a.C():boolean");
    }

    public void D(Long l10) {
        this.f28360v = l10;
    }

    public void E(String str) {
        this.f28350l = str;
    }

    public void F(EnumIotBindStatus enumIotBindStatus) {
        this.f28344f = enumIotBindStatus;
    }

    public void G(String str) {
        this.f28361w = str;
    }

    public void H(String str) {
        this.f28346h = str;
    }

    public void I(EnumIotCategoryType enumIotCategoryType) {
        this.f28347i = enumIotCategoryType;
    }

    public void J(Boolean bool) {
        this.f28354p = bool;
    }

    public void K(i iVar) {
        this.f28357s = iVar;
    }

    public void L(Boolean bool) {
        this.f28355q = bool;
    }

    public void M(Boolean bool) {
        this.f28364z = bool;
    }

    public void N(IoTClientGroupBean ioTClientGroupBean) {
        this.f28356r = ioTClientGroupBean;
    }

    public void O(EnumIotInetStatus enumIotInetStatus) {
        this.f28343e = enumIotInetStatus;
    }

    public void P(String str) {
        this.f28352n = str;
    }

    public void Q(String str) {
        this.f28358t = str;
    }

    public void R(String str) {
        this.f28339a = str;
    }

    public void S(Integer num) {
        this.B = num;
    }

    public void T(SimpleLinkPriorityBean simpleLinkPriorityBean) {
        this.f28353o = simpleLinkPriorityBean;
    }

    public void U(SimpleLinkedDeviceBean simpleLinkedDeviceBean) {
        this.f28351m = simpleLinkedDeviceBean;
    }

    public void V(String str) {
        this.f28363y = str;
    }

    public void W(EnumIotModuleType enumIotModuleType) {
        this.f28340b = enumIotModuleType;
    }

    public void X(String str) {
        this.f28342d = str;
    }

    public void Y(Integer num) {
        this.A = num;
    }

    public void Z(String str) {
        this.f28345g = str;
    }

    public Long a() {
        return this.f28360v;
    }

    public void a0(SimpleSpeedLimitBean simpleSpeedLimitBean) {
        this.f28359u = simpleSpeedLimitBean;
    }

    public String b() {
        return this.f28350l;
    }

    public void b0(Integer num) {
        this.f28348j = num;
    }

    public EnumIotBindStatus c() {
        return this.f28344f;
    }

    public void c0(String str) {
        this.f28362x = str;
    }

    public String d() {
        return this.f28361w;
    }

    public void d0(Integer num) {
        this.f28349k = num;
    }

    public String e() {
        return this.f28346h;
    }

    public void e0(String str) {
        this.f28341c = str;
    }

    public EnumIotCategoryType f() {
        return this.f28347i;
    }

    public Boolean g() {
        return this.f28354p;
    }

    public i h() {
        return this.f28357s;
    }

    public Boolean i() {
        return this.f28355q;
    }

    public IoTClientGroupBean j() {
        return this.f28356r;
    }

    public EnumIotInetStatus k() {
        return this.f28343e;
    }

    public String l() {
        return this.f28352n;
    }

    public String m() {
        return this.f28358t;
    }

    public String n() {
        return this.f28339a;
    }

    public Integer o() {
        return this.B;
    }

    public SimpleLinkPriorityBean p() {
        return this.f28353o;
    }

    public SimpleLinkedDeviceBean q() {
        return this.f28351m;
    }

    public String r() {
        return this.f28363y;
    }

    public EnumIotModuleType s() {
        return this.f28340b;
    }

    public String t() {
        return this.f28342d;
    }

    public Integer u() {
        return this.A;
    }

    public String v() {
        return this.f28345g;
    }

    public SimpleSpeedLimitBean w() {
        return this.f28359u;
    }

    public Integer x() {
        return this.f28348j;
    }

    public String y() {
        return this.f28362x;
    }

    public Integer z() {
        return this.f28349k;
    }
}
