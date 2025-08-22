package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.g;

public final class f {

    /* renamed from: f  reason: collision with root package name */
    public static final int f27577f = 8;

    /* renamed from: a  reason: collision with root package name */
    private Mode f27578a;

    /* renamed from: b  reason: collision with root package name */
    private ErrorCorrectionLevel f27579b;

    /* renamed from: c  reason: collision with root package name */
    private g f27580c;

    /* renamed from: d  reason: collision with root package name */
    private int f27581d = -1;

    /* renamed from: e  reason: collision with root package name */
    private b f27582e;

    public static boolean f(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    public ErrorCorrectionLevel a() {
        return this.f27579b;
    }

    public int b() {
        return this.f27581d;
    }

    public b c() {
        return this.f27582e;
    }

    public Mode d() {
        return this.f27578a;
    }

    public g e() {
        return this.f27580c;
    }

    public void g(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f27579b = errorCorrectionLevel;
    }

    public void h(int i10) {
        this.f27581d = i10;
    }

    public void i(b bVar) {
        this.f27582e = bVar;
    }

    public void j(Mode mode) {
        this.f27578a = mode;
    }

    public void k(g gVar) {
        this.f27580c = gVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f27578a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f27579b);
        sb2.append("\n version: ");
        sb2.append(this.f27580c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f27581d);
        if (this.f27582e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f27582e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
