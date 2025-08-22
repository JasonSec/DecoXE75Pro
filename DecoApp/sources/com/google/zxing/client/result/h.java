package com.google.zxing.client.result;

import androidx.core.net.b;

public final class h extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String[] f26935b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f26936c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f26937d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26938e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26939f;

    h(String str) {
        this(new String[]{str}, (String[]) null, (String[]) null, (String) null, (String) null);
    }

    h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.f26935b = strArr;
        this.f26936c = strArr2;
        this.f26937d = strArr3;
        this.f26938e = str;
        this.f26939f = str2;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(30);
        q.d(this.f26935b, sb2);
        q.d(this.f26936c, sb2);
        q.d(this.f26937d, sb2);
        q.c(this.f26938e, sb2);
        q.c(this.f26939f, sb2);
        return sb2.toString();
    }

    public String[] e() {
        return this.f26937d;
    }

    public String f() {
        return this.f26939f;
    }

    public String[] g() {
        return this.f26936c;
    }

    @Deprecated
    public String h() {
        String[] strArr = this.f26935b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    public String i() {
        return b.f9145b;
    }

    public String j() {
        return this.f26938e;
    }

    public String[] k() {
        return this.f26935b;
    }
}
