package com.google.zxing.datamatrix.encoder;

import com.google.zxing.c;
import java.nio.charset.StandardCharsets;

final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f27094a;

    /* renamed from: b  reason: collision with root package name */
    private SymbolShapeHint f27095b;

    /* renamed from: c  reason: collision with root package name */
    private c f27096c;

    /* renamed from: d  reason: collision with root package name */
    private c f27097d;

    /* renamed from: e  reason: collision with root package name */
    private final StringBuilder f27098e;

    /* renamed from: f  reason: collision with root package name */
    int f27099f;

    /* renamed from: g  reason: collision with root package name */
    private int f27100g;

    /* renamed from: h  reason: collision with root package name */
    private k f27101h;

    /* renamed from: i  reason: collision with root package name */
    private int f27102i;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        int i10 = 0;
        while (i10 < length) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 != '?' || str.charAt(i10) == '?') {
                sb2.append(c10);
                i10++;
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.f27094a = sb2.toString();
        this.f27095b = SymbolShapeHint.FORCE_NONE;
        this.f27098e = new StringBuilder(str.length());
        this.f27100g = -1;
    }

    private int i() {
        return this.f27094a.length() - this.f27102i;
    }

    public int a() {
        return this.f27098e.length();
    }

    public StringBuilder b() {
        return this.f27098e;
    }

    public char c() {
        return this.f27094a.charAt(this.f27099f);
    }

    public char d() {
        return this.f27094a.charAt(this.f27099f);
    }

    public String e() {
        return this.f27094a;
    }

    public int f() {
        return this.f27100g;
    }

    public int g() {
        return i() - this.f27099f;
    }

    public k h() {
        return this.f27101h;
    }

    public boolean j() {
        return this.f27099f < i();
    }

    public void k() {
        this.f27100g = -1;
    }

    public void l() {
        this.f27101h = null;
    }

    public void m(c cVar, c cVar2) {
        this.f27096c = cVar;
        this.f27097d = cVar2;
    }

    public void n(int i10) {
        this.f27102i = i10;
    }

    public void o(SymbolShapeHint symbolShapeHint) {
        this.f27095b = symbolShapeHint;
    }

    public void p(int i10) {
        this.f27100g = i10;
    }

    public void q() {
        r(a());
    }

    public void r(int i10) {
        k kVar = this.f27101h;
        if (kVar == null || i10 > kVar.b()) {
            this.f27101h = k.o(i10, this.f27095b, this.f27096c, this.f27097d, true);
        }
    }

    public void s(char c10) {
        this.f27098e.append(c10);
    }

    public void t(String str) {
        this.f27098e.append(str);
    }
}
