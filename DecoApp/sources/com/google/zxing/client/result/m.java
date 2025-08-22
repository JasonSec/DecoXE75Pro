package com.google.zxing.client.result;

import io.netty.util.internal.StringUtil;

public final class m extends q {

    /* renamed from: b  reason: collision with root package name */
    private final double f26969b;

    /* renamed from: c  reason: collision with root package name */
    private final double f26970c;

    /* renamed from: d  reason: collision with root package name */
    private final double f26971d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26972e;

    m(double d10, double d11, double d12, String str) {
        super(ParsedResultType.GEO);
        this.f26969b = d10;
        this.f26970c = d11;
        this.f26971d = d12;
        this.f26972e = str;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.f26969b);
        sb2.append(", ");
        sb2.append(this.f26970c);
        if (this.f26971d > 0.0d) {
            sb2.append(", ");
            sb2.append(this.f26971d);
            sb2.append('m');
        }
        if (this.f26972e != null) {
            sb2.append(" (");
            sb2.append(this.f26972e);
            sb2.append(')');
        }
        return sb2.toString();
    }

    public double e() {
        return this.f26971d;
    }

    public String f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("geo:");
        sb2.append(this.f26969b);
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f26970c);
        if (this.f26971d > 0.0d) {
            sb2.append(StringUtil.COMMA);
            sb2.append(this.f26971d);
        }
        if (this.f26972e != null) {
            sb2.append('?');
            sb2.append(this.f26972e);
        }
        return sb2.toString();
    }

    public double g() {
        return this.f26969b;
    }

    public double h() {
        return this.f26970c;
    }

    public String i() {
        return this.f26972e;
    }
}
