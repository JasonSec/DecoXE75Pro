package com.google.zxing.client.result;

public final class g0 extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f26926b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26927c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26928d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26929e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26930f;

    /* renamed from: g  reason: collision with root package name */
    private final String f26931g;

    /* renamed from: h  reason: collision with root package name */
    private final int f26932h;

    /* renamed from: i  reason: collision with root package name */
    private final char f26933i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26934j;

    public g0(String str, String str2, String str3, String str4, String str5, String str6, int i10, char c10, String str7) {
        super(ParsedResultType.VIN);
        this.f26926b = str;
        this.f26927c = str2;
        this.f26928d = str3;
        this.f26929e = str4;
        this.f26930f = str5;
        this.f26931g = str6;
        this.f26932h = i10;
        this.f26933i = c10;
        this.f26934j = str7;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.f26927c);
        sb2.append(' ');
        sb2.append(this.f26928d);
        sb2.append(' ');
        sb2.append(this.f26929e);
        sb2.append(10);
        String str = this.f26930f;
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(this.f26932h);
        sb2.append(' ');
        sb2.append(this.f26933i);
        sb2.append(' ');
        sb2.append(this.f26934j);
        sb2.append(10);
        return sb2.toString();
    }

    public String e() {
        return this.f26930f;
    }

    public int f() {
        return this.f26932h;
    }

    public char g() {
        return this.f26933i;
    }

    public String h() {
        return this.f26934j;
    }

    public String i() {
        return this.f26926b;
    }

    public String j() {
        return this.f26931g;
    }

    public String k() {
        return this.f26928d;
    }

    public String l() {
        return this.f26929e;
    }

    public String m() {
        return this.f26927c;
    }
}
