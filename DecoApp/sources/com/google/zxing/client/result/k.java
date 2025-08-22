package com.google.zxing.client.result;

import java.util.Map;

public final class k extends q {

    /* renamed from: q  reason: collision with root package name */
    public static final String f26952q = "KG";

    /* renamed from: r  reason: collision with root package name */
    public static final String f26953r = "LB";

    /* renamed from: b  reason: collision with root package name */
    private final String f26954b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26955c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26956d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26957e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26958f;

    /* renamed from: g  reason: collision with root package name */
    private final String f26959g;

    /* renamed from: h  reason: collision with root package name */
    private final String f26960h;

    /* renamed from: i  reason: collision with root package name */
    private final String f26961i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26962j;

    /* renamed from: k  reason: collision with root package name */
    private final String f26963k;

    /* renamed from: l  reason: collision with root package name */
    private final String f26964l;

    /* renamed from: m  reason: collision with root package name */
    private final String f26965m;

    /* renamed from: n  reason: collision with root package name */
    private final String f26966n;

    /* renamed from: o  reason: collision with root package name */
    private final String f26967o;

    /* renamed from: p  reason: collision with root package name */
    private final Map<String, String> f26968p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.f26954b = str;
        this.f26955c = str2;
        this.f26956d = str3;
        this.f26957e = str4;
        this.f26958f = str5;
        this.f26959g = str6;
        this.f26960h = str7;
        this.f26961i = str8;
        this.f26962j = str9;
        this.f26963k = str10;
        this.f26964l = str11;
        this.f26965m = str12;
        this.f26966n = str13;
        this.f26967o = str14;
        this.f26968p = map;
    }

    private static boolean e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static int u(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String a() {
        return String.valueOf(this.f26954b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return e(this.f26955c, kVar.f26955c) && e(this.f26956d, kVar.f26956d) && e(this.f26957e, kVar.f26957e) && e(this.f26958f, kVar.f26958f) && e(this.f26960h, kVar.f26960h) && e(this.f26961i, kVar.f26961i) && e(this.f26962j, kVar.f26962j) && e(this.f26963k, kVar.f26963k) && e(this.f26964l, kVar.f26964l) && e(this.f26965m, kVar.f26965m) && e(this.f26966n, kVar.f26966n) && e(this.f26967o, kVar.f26967o) && e(this.f26968p, kVar.f26968p);
    }

    public String f() {
        return this.f26960h;
    }

    public String g() {
        return this.f26961i;
    }

    public String h() {
        return this.f26957e;
    }

    public int hashCode() {
        return ((((((((((((u(this.f26955c) ^ 0) ^ u(this.f26956d)) ^ u(this.f26957e)) ^ u(this.f26958f)) ^ u(this.f26960h)) ^ u(this.f26961i)) ^ u(this.f26962j)) ^ u(this.f26963k)) ^ u(this.f26964l)) ^ u(this.f26965m)) ^ u(this.f26966n)) ^ u(this.f26967o)) ^ u(this.f26968p);
    }

    public String i() {
        return this.f26959g;
    }

    public String j() {
        return this.f26965m;
    }

    public String k() {
        return this.f26967o;
    }

    public String l() {
        return this.f26966n;
    }

    public String m() {
        return this.f26955c;
    }

    public String n() {
        return this.f26958f;
    }

    public String o() {
        return this.f26954b;
    }

    public String p() {
        return this.f26956d;
    }

    public Map<String, String> q() {
        return this.f26968p;
    }

    public String r() {
        return this.f26962j;
    }

    public String s() {
        return this.f26964l;
    }

    public String t() {
        return this.f26963k;
    }
}
