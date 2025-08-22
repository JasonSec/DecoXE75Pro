package com.google.zxing.datamatrix.encoder;

import com.google.zxing.c;
import org.bouncycastle.asn1.p1;
import org.xbill.DNS.WKSRecord;
import yf.e;

public class k {

    /* renamed from: i  reason: collision with root package name */
    static final k[] f27128i;

    /* renamed from: j  reason: collision with root package name */
    private static k[] f27129j;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27130a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27131b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27132c;

    /* renamed from: d  reason: collision with root package name */
    public final int f27133d;

    /* renamed from: e  reason: collision with root package name */
    public final int f27134e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27135f;

    /* renamed from: g  reason: collision with root package name */
    private final int f27136g;

    /* renamed from: h  reason: collision with root package name */
    private final int f27137h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, 114, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, 112, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, 114, 48), new k(false, 576, p1.f96724s4, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, WKSRecord.Service.PROFILE, 56), new k(false, e.f68385j0, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f27128i = kVarArr;
        f27129j = kVarArr;
    }

    public k(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f27130a = z10;
        this.f27131b = i10;
        this.f27132c = i11;
        this.f27133d = i12;
        this.f27134e = i13;
        this.f27135f = i14;
        this.f27136g = i15;
        this.f27137h = i16;
    }

    private int f() {
        int i10 = this.f27135f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (!(i10 == 2 || i10 == 4)) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    private int l() {
        int i10 = this.f27135f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k m(int i10) {
        return p(i10, SymbolShapeHint.FORCE_NONE, true);
    }

    public static k n(int i10, SymbolShapeHint symbolShapeHint) {
        return p(i10, symbolShapeHint, true);
    }

    public static k o(int i10, SymbolShapeHint symbolShapeHint, c cVar, c cVar2, boolean z10) {
        for (k kVar : f27129j) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f27130a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f27130a) && ((cVar == null || (kVar.k() >= cVar.b() && kVar.j() >= cVar.a())) && ((cVar2 == null || (kVar.k() <= cVar2.b() && kVar.j() <= cVar2.a())) && i10 <= kVar.f27131b)))) {
                return kVar;
            }
        }
        if (!z10) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
    }

    private static k p(int i10, SymbolShapeHint symbolShapeHint, boolean z10) {
        return o(i10, symbolShapeHint, (c) null, (c) null, z10);
    }

    public static k q(int i10, boolean z10, boolean z11) {
        return p(i10, z10 ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z11);
    }

    public static void r(k[] kVarArr) {
        f27129j = kVarArr;
    }

    public int a() {
        return this.f27131b + this.f27132c;
    }

    public final int b() {
        return this.f27131b;
    }

    public int c(int i10) {
        return this.f27136g;
    }

    public final int d() {
        return this.f27132c;
    }

    public final int e(int i10) {
        return this.f27137h;
    }

    public int g() {
        return this.f27131b / this.f27136g;
    }

    public final int h() {
        return l() * this.f27134e;
    }

    public final int i() {
        return f() * this.f27133d;
    }

    public final int j() {
        return h() + (l() << 1);
    }

    public final int k() {
        return i() + (f() << 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f27130a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f27133d);
        sb2.append('x');
        sb2.append(this.f27134e);
        sb2.append(", symbol size ");
        sb2.append(k());
        sb2.append('x');
        sb2.append(j());
        sb2.append(", symbol data size ");
        sb2.append(i());
        sb2.append('x');
        sb2.append(h());
        sb2.append(", codewords ");
        sb2.append(this.f27131b);
        sb2.append('+');
        sb2.append(this.f27132c);
        return sb2.toString();
    }
}
