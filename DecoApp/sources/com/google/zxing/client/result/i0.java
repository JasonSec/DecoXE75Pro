package com.google.zxing.client.result;

public final class i0 extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f26943b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26944c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26945d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f26946e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26947f;

    /* renamed from: g  reason: collision with root package name */
    private final String f26948g;

    /* renamed from: h  reason: collision with root package name */
    private final String f26949h;

    /* renamed from: i  reason: collision with root package name */
    private final String f26950i;

    public i0(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    public i0(String str, String str2, String str3, boolean z10) {
        this(str, str2, str3, z10, (String) null, (String) null, (String) null, (String) null);
    }

    public i0(String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7) {
        super(ParsedResultType.WIFI);
        this.f26943b = str2;
        this.f26944c = str;
        this.f26945d = str3;
        this.f26946e = z10;
        this.f26947f = str4;
        this.f26948g = str5;
        this.f26949h = str6;
        this.f26950i = str7;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(80);
        q.c(this.f26943b, sb2);
        q.c(this.f26944c, sb2);
        q.c(this.f26945d, sb2);
        q.c(Boolean.toString(this.f26946e), sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f26948g;
    }

    public String f() {
        return this.f26949h;
    }

    public String g() {
        return this.f26947f;
    }

    public String h() {
        return this.f26944c;
    }

    public String i() {
        return this.f26945d;
    }

    public String j() {
        return this.f26950i;
    }

    public String k() {
        return this.f26943b;
    }

    public boolean l() {
        return this.f26946e;
    }
}
