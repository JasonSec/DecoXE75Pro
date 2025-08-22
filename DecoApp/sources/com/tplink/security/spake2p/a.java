package com.tplink.security.spake2p;

import com.tplink.security.spake2p.cipher.k;
import com.tplink.security.spake2p.cipher.l;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;

public abstract class a {

    /* renamed from: g  reason: collision with root package name */
    private static final int f57444g = 8;

    /* renamed from: a  reason: collision with root package name */
    private final l f57445a;

    /* renamed from: b  reason: collision with root package name */
    private final String f57446b;

    /* renamed from: c  reason: collision with root package name */
    private final String f57447c;

    /* renamed from: d  reason: collision with root package name */
    private final e f57448d;

    /* renamed from: e  reason: collision with root package name */
    private i f57449e;

    /* renamed from: f  reason: collision with root package name */
    private i f57450f;

    public a(l lVar, String str, String str2, String str3, byte[] bArr, int i10) {
        this.f57445a = lVar;
        this.f57446b = str;
        this.f57447c = str2;
        this.f57448d = p(str3, bArr, i10);
    }

    private byte[][] a(k kVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return new byte[][]{kVar.d(bArr3, bArr2), kVar.d(bArr4, bArr)};
    }

    private byte[][] b(k kVar, byte[] bArr) {
        byte[] b10 = kVar.b(bArr);
        byte[] c10 = kVar.c(b10, "ConfirmationKeys", true);
        int length = c10.length / 2;
        byte[] bArr2 = new byte[length];
        byte[] bArr3 = new byte[length];
        System.arraycopy(c10, 0, bArr2, 0, length);
        System.arraycopy(c10, length, bArr3, 0, length);
        return new byte[][]{bArr2, bArr3, kVar.c(b10, "SharedKey", false)};
    }

    private byte[] d(e eVar, i iVar, i iVar2, i iVar3, i iVar4) {
        byte[] bArr = new byte[8];
        byte[] g10 = g(this.f57445a.getContext(), bArr);
        byte[] g11 = g(this.f57446b.getBytes(), bArr);
        byte[] g12 = g(this.f57447c.getBytes(), bArr);
        byte[] g13 = g(eVar.d().l(false), bArr);
        byte[] g14 = g(eVar.e().l(false), bArr);
        byte[] g15 = g(iVar.l(false), bArr);
        byte[] g16 = g(iVar2.l(false), bArr);
        byte[] g17 = g(iVar3.l(false), bArr);
        byte[] g18 = g(iVar4.l(false), bArr);
        boolean z10 = b.k(eVar.g()) % 2 == 0;
        BigInteger g19 = eVar.g();
        byte[] g20 = g(z10 ? b.c(g19) : g19.toByteArray(), bArr);
        byte[] bArr2 = new byte[(g10.length + g11.length + g12.length + g13.length + g14.length + g15.length + g16.length + g17.length + g18.length + g20.length)];
        f(g20, bArr2, f(g18, bArr2, f(g17, bArr2, f(g16, bArr2, f(g15, bArr2, f(g14, bArr2, f(g13, bArr2, f(g12, bArr2, f(g11, bArr2, f(g10, bArr2, 0))))))))));
        return bArr2;
    }

    private int f(byte[] bArr, byte[] bArr2, int i10) {
        System.arraycopy(bArr, 0, bArr2, i10, bArr.length);
        return i10 + bArr.length;
    }

    private byte[] g(byte[] bArr, byte[] bArr2) {
        o((long) bArr.length, bArr2);
        byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length + bArr.length);
        System.arraycopy(bArr, 0, copyOf, bArr2.length, bArr.length);
        return copyOf;
    }

    private b n(byte[] bArr, i iVar, i iVar2) {
        byte[][] b10 = b(this.f57448d.b(), bArr);
        byte[][] a10 = a(this.f57448d.b(), iVar.l(false), iVar2.l(false), b10[0], b10[1]);
        return new b(a10[0], a10[1], b10[2]);
    }

    private void o(long j10, byte[] bArr) {
        bArr[0] = (byte) ((int) (j10 & 255));
        bArr[1] = (byte) ((int) ((j10 >> 8) & 255));
        bArr[2] = (byte) ((int) ((j10 >> 16) & 255));
        bArr[3] = (byte) ((int) ((j10 >> 24) & 255));
        bArr[4] = (byte) ((int) ((j10 >> 32) & 255));
        bArr[5] = (byte) ((int) ((j10 >> 40) & 255));
        bArr[6] = (byte) ((int) ((j10 >> 48) & 255));
        bArr[7] = (byte) ((int) ((j10 >> 56) & 255));
    }

    /* access modifiers changed from: protected */
    public abstract i c(e eVar);

    /* access modifiers changed from: protected */
    public abstract i[] e(e eVar, i iVar);

    public b h(i iVar) {
        this.f57450f = iVar;
        i l10 = l();
        i m10 = m();
        i[] e10 = e(this.f57448d, iVar);
        return n(d(this.f57448d, l10, m10, e10[0], e10[1]), l10, m10);
    }

    public b i(byte[] bArr) {
        return h(this.f57448d.c().K().k(bArr));
    }

    public i j() {
        i iVar = this.f57450f;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException("peerShare must not be null");
    }

    public i k() {
        if (this.f57449e == null) {
            this.f57449e = c(this.f57448d);
        }
        return this.f57449e;
    }

    /* access modifiers changed from: protected */
    public abstract i l();

    /* access modifiers changed from: protected */
    public abstract i m();

    /* access modifiers changed from: protected */
    public e p(String str, byte[] bArr, int i10) {
        return new e(this.f57445a, str, bArr, i10);
    }
}
