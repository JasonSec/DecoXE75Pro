package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.s;
import org.bouncycastle.util.Strings;

class a {

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f101781d = Strings.i("expand 32-byte to 64-byte state!");

    /* renamed from: a  reason: collision with root package name */
    private final s f101782a;

    /* renamed from: b  reason: collision with root package name */
    private final s f101783b;

    /* renamed from: c  reason: collision with root package name */
    private final c f101784c;

    a(s sVar) {
        this(sVar, (s) null);
    }

    a(s sVar, s sVar2) {
        this.f101784c = new c();
        this.f101782a = sVar;
        this.f101783b = sVar2;
    }

    /* access modifiers changed from: package-private */
    public s a() {
        return this.f101783b;
    }

    /* access modifiers changed from: package-private */
    public int b(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = new byte[64];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr3[i12] = bArr2[i11 + i12];
            bArr3[i12 + 32] = f101781d[i12];
        }
        this.f101784c.a(bArr3, bArr3);
        for (int i13 = 0; i13 < 32; i13++) {
            bArr3[i13] = (byte) (bArr3[i13] ^ bArr2[(i11 + i13) + 32]);
        }
        this.f101784c.a(bArr3, bArr3);
        for (int i14 = 0; i14 < 32; i14++) {
            bArr[i10 + i14] = bArr3[i14];
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int c(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        byte[] bArr4 = new byte[64];
        for (int i13 = 0; i13 < 64; i13++) {
            bArr4[i13] = (byte) (bArr2[i11 + i13] ^ bArr3[i12 + i13]);
        }
        return b(bArr, i10, bArr4, 0);
    }

    /* access modifiers changed from: package-private */
    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] bArr3 = new byte[64];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr3[i12] = bArr2[i11 + i12];
            bArr3[i12 + 32] = f101781d[i12];
        }
        this.f101784c.a(bArr3, bArr3);
        for (int i13 = 0; i13 < 32; i13++) {
            bArr[i10 + i13] = bArr3[i13];
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int e(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        byte[] bArr4 = new byte[32];
        for (int i13 = 0; i13 < 32; i13++) {
            bArr4[i13] = (byte) (bArr2[i11 + i13] ^ bArr3[i12 + i13]);
        }
        return d(bArr, i10, bArr4, 0);
    }

    /* access modifiers changed from: package-private */
    public int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        this.f101782a.update(bArr2, 0, i11);
        this.f101782a.doFinal(bArr, i10);
        return 0;
    }
}
