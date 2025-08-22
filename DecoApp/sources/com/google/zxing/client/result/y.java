package com.google.zxing.client.result;

public final class y extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f26987b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26988c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26989d;

    public y(String str, String str2, String str3) {
        super(ParsedResultType.TEL);
        this.f26987b = str;
        this.f26988c = str2;
        this.f26989d = str3;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(20);
        q.c(this.f26987b, sb2);
        q.c(this.f26989d, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f26987b;
    }

    public String f() {
        return this.f26988c;
    }

    public String g() {
        return this.f26989d;
    }
}
