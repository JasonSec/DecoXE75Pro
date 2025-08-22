package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.b;

final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f27508a;

    /* renamed from: b  reason: collision with root package name */
    private g f27509b;

    /* renamed from: c  reason: collision with root package name */
    private e f27510c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f27511d;

    a(b bVar) throws FormatException {
        int i10 = bVar.i();
        if (i10 < 21 || (i10 & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f27508a = bVar;
    }

    private int a(int i10, int i11, int i12) {
        return this.f27511d ? this.f27508a.f(i11, i10) : this.f27508a.f(i10, i11) ? (i12 << 1) | 1 : i12 << 1;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        int i10 = 0;
        while (i10 < this.f27508a.n()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f27508a.i(); i12++) {
                if (this.f27508a.f(i10, i12) != this.f27508a.f(i12, i10)) {
                    this.f27508a.e(i12, i10);
                    this.f27508a.e(i10, i12);
                }
            }
            i10 = i11;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] c() throws FormatException {
        e d10 = d();
        g e10 = e();
        DataMask dataMask = DataMask.values()[d10.c()];
        int i10 = this.f27508a.i();
        dataMask.c(this.f27508a, i10);
        b a10 = e10.a();
        byte[] bArr = new byte[e10.h()];
        int i11 = i10 - 1;
        boolean z10 = true;
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 > 0) {
            if (i12 == 6) {
                i12--;
            }
            for (int i16 = 0; i16 < i10; i16++) {
                int i17 = z10 ? i11 - i16 : i16;
                for (int i18 = 0; i18 < 2; i18++) {
                    int i19 = i12 - i18;
                    if (!a10.f(i19, i17)) {
                        i14++;
                        i15 <<= 1;
                        if (this.f27508a.f(i19, i17)) {
                            i15 |= 1;
                        }
                        if (i14 == 8) {
                            bArr[i13] = (byte) i15;
                            i13++;
                            i14 = 0;
                            i15 = 0;
                        }
                    }
                }
            }
            z10 = !z10;
            i12 -= 2;
        }
        if (i13 == e10.h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* access modifiers changed from: package-private */
    public e d() throws FormatException {
        e eVar = this.f27510c;
        if (eVar != null) {
            return eVar;
        }
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            i11 = a(i12, 8, i11);
        }
        int a10 = a(8, 7, a(8, 8, a(7, 8, i11)));
        for (int i13 = 5; i13 >= 0; i13--) {
            a10 = a(8, i13, a10);
        }
        int i14 = this.f27508a.i();
        int i15 = i14 - 7;
        for (int i16 = i14 - 1; i16 >= i15; i16--) {
            i10 = a(8, i16, i10);
        }
        for (int i17 = i14 - 8; i17 < i14; i17++) {
            i10 = a(i17, 8, i10);
        }
        e a11 = e.a(a10, i10);
        this.f27510c = a11;
        if (a11 != null) {
            return a11;
        }
        throw FormatException.getFormatInstance();
    }

    /* access modifiers changed from: package-private */
    public g e() throws FormatException {
        g gVar = this.f27509b;
        if (gVar != null) {
            return gVar;
        }
        int i10 = this.f27508a.i();
        int i11 = (i10 - 17) / 4;
        if (i11 <= 6) {
            return g.i(i11);
        }
        int i12 = i10 - 11;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = i10 - 9; i16 >= i12; i16--) {
                i14 = a(i16, i15, i14);
            }
        }
        g c10 = g.c(i14);
        if (c10 == null || c10.e() != i10) {
            for (int i17 = 5; i17 >= 0; i17--) {
                for (int i18 = i10 - 9; i18 >= i12; i18--) {
                    i13 = a(i17, i18, i13);
                }
            }
            g c11 = g.c(i13);
            if (c11 == null || c11.e() != i10) {
                throw FormatException.getFormatInstance();
            }
            this.f27509b = c11;
            return c11;
        }
        this.f27509b = c10;
        return c10;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        if (this.f27510c != null) {
            DataMask.values()[this.f27510c.c()].c(this.f27508a, this.f27508a.i());
        }
    }

    /* access modifiers changed from: package-private */
    public void g(boolean z10) {
        this.f27509b = null;
        this.f27510c = null;
        this.f27511d = z10;
    }
}
