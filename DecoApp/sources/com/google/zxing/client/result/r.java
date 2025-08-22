package com.google.zxing.client.result;

public final class r extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f26976b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26977c;

    r(String str) {
        this(str, str);
    }

    r(String str, String str2) {
        super(ParsedResultType.PRODUCT);
        this.f26976b = str;
        this.f26977c = str2;
    }

    public String a() {
        return this.f26976b;
    }

    public String e() {
        return this.f26977c;
    }

    public String f() {
        return this.f26976b;
    }
}
