package com.google.zxing.client.result;

public final class d extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String[] f26886b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f26887c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26888d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f26889e;

    /* renamed from: f  reason: collision with root package name */
    private final String[] f26890f;

    /* renamed from: g  reason: collision with root package name */
    private final String[] f26891g;

    /* renamed from: h  reason: collision with root package name */
    private final String[] f26892h;

    /* renamed from: i  reason: collision with root package name */
    private final String f26893i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26894j;

    /* renamed from: k  reason: collision with root package name */
    private final String[] f26895k;

    /* renamed from: l  reason: collision with root package name */
    private final String[] f26896l;

    /* renamed from: m  reason: collision with root package name */
    private final String f26897m;

    /* renamed from: n  reason: collision with root package name */
    private final String f26898n;

    /* renamed from: o  reason: collision with root package name */
    private final String f26899o;

    /* renamed from: p  reason: collision with root package name */
    private final String[] f26900p;

    /* renamed from: q  reason: collision with root package name */
    private final String[] f26901q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK);
        String[] strArr11 = strArr3;
        String[] strArr12 = strArr4;
        String[] strArr13 = strArr5;
        String[] strArr14 = strArr6;
        String[] strArr15 = strArr7;
        String[] strArr16 = strArr8;
        if (strArr11 != null && strArr12 != null && strArr11.length != strArr12.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        } else if (strArr13 != null && strArr14 != null && strArr13.length != strArr14.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        } else if (strArr15 == null || strArr16 == null || strArr15.length == strArr16.length) {
            this.f26886b = strArr;
            this.f26887c = strArr2;
            this.f26888d = str;
            this.f26889e = strArr11;
            this.f26890f = strArr12;
            this.f26891g = strArr13;
            this.f26892h = strArr14;
            this.f26893i = str2;
            this.f26894j = str3;
            this.f26895k = strArr15;
            this.f26896l = strArr16;
            this.f26897m = str4;
            this.f26898n = str5;
            this.f26899o = str6;
            this.f26900p = strArr9;
            this.f26901q = strArr10;
        } else {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
    }

    public d(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, (String[]) null, (String) null, strArr2, strArr3, strArr4, strArr5, (String) null, (String) null, strArr6, strArr7, (String) null, (String) null, (String) null, (String[]) null, (String[]) null);
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.d(this.f26886b, sb2);
        q.d(this.f26887c, sb2);
        q.c(this.f26888d, sb2);
        q.c(this.f26899o, sb2);
        q.c(this.f26897m, sb2);
        q.d(this.f26895k, sb2);
        q.d(this.f26889e, sb2);
        q.d(this.f26891g, sb2);
        q.c(this.f26893i, sb2);
        q.d(this.f26900p, sb2);
        q.c(this.f26898n, sb2);
        q.d(this.f26901q, sb2);
        q.c(this.f26894j, sb2);
        return sb2.toString();
    }

    public String[] e() {
        return this.f26896l;
    }

    public String[] f() {
        return this.f26895k;
    }

    public String g() {
        return this.f26898n;
    }

    public String[] h() {
        return this.f26892h;
    }

    public String[] i() {
        return this.f26891g;
    }

    public String[] j() {
        return this.f26901q;
    }

    public String k() {
        return this.f26893i;
    }

    public String[] l() {
        return this.f26886b;
    }

    public String[] m() {
        return this.f26887c;
    }

    public String n() {
        return this.f26894j;
    }

    public String o() {
        return this.f26897m;
    }

    public String[] p() {
        return this.f26889e;
    }

    public String[] q() {
        return this.f26890f;
    }

    public String r() {
        return this.f26888d;
    }

    public String s() {
        return this.f26899o;
    }

    public String[] t() {
        return this.f26900p;
    }
}
