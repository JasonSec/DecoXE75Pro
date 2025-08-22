package com.google.zxing.client.result;

import java.util.regex.Pattern;

public final class b0 extends q {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f26881d = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: b  reason: collision with root package name */
    private final String f26882b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26883c;

    public b0(String str, String str2) {
        super(ParsedResultType.URI);
        this.f26882b = i(str);
        this.f26883c = str2;
    }

    private static boolean g(String str, int i10) {
        int i11 = i10 + 1;
        int indexOf = str.indexOf(47, i11);
        if (indexOf < 0) {
            indexOf = str.length();
        }
        return t.e(str, i11, indexOf - i11);
    }

    private static String i(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(58);
        return (indexOf < 0 || g(trim, indexOf)) ? "http://".concat(trim) : trim;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(30);
        q.c(this.f26883c, sb2);
        q.c(this.f26882b, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f26883c;
    }

    public String f() {
        return this.f26882b;
    }

    public boolean h() {
        return f26881d.matcher(this.f26882b).find();
    }
}
