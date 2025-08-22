package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import ap.b;
import ap.c;
import ap.d;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import zo.f;

public class k implements f {

    /* renamed from: a  reason: collision with root package name */
    private b f101392a = new b();

    /* renamed from: b  reason: collision with root package name */
    private byte[] f101393b;

    /* renamed from: c  reason: collision with root package name */
    private s f101394c;

    /* renamed from: d  reason: collision with root package name */
    private int f101395d;

    /* renamed from: e  reason: collision with root package name */
    private int f101396e;

    /* renamed from: f  reason: collision with root package name */
    private s f101397f;

    /* renamed from: g  reason: collision with root package name */
    private d f101398g;

    /* renamed from: h  reason: collision with root package name */
    private a f101399h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f101400i;

    /* renamed from: j  reason: collision with root package name */
    private byte[][][] f101401j;

    /* renamed from: k  reason: collision with root package name */
    private byte[][] f101402k;

    /* renamed from: l  reason: collision with root package name */
    private f f101403l;

    /* renamed from: m  reason: collision with root package name */
    private a f101404m;

    /* renamed from: n  reason: collision with root package name */
    d f101405n;

    /* renamed from: o  reason: collision with root package name */
    private SecureRandom f101406o;

    public k(a aVar) {
        this.f101399h = aVar;
        s sVar = aVar.get();
        this.f101394c = sVar;
        this.f101397f = sVar;
        this.f101395d = sVar.e();
        this.f101404m = new a(this.f101394c);
    }

    private void e() {
        int i10;
        this.f101394c.reset();
        g gVar = (g) this.f101405n;
        if (gVar.q()) {
            throw new IllegalStateException("Private key already used");
        } else if (gVar.j(0) < gVar.n(0)) {
            f f10 = gVar.f();
            this.f101403l = f10;
            this.f101396e = f10.c();
            byte[] bArr = gVar.i()[this.f101396e - 1];
            int i11 = this.f101395d;
            byte[] bArr2 = new byte[i11];
            byte[] bArr3 = new byte[i11];
            System.arraycopy(bArr, 0, bArr3, 0, i11);
            this.f101398g = new d(this.f101404m.c(bArr3), this.f101399h.get(), this.f101403l.d()[this.f101396e - 1]);
            byte[][][] h10 = gVar.h();
            this.f101401j = new byte[this.f101396e][][];
            int i12 = 0;
            while (true) {
                i10 = this.f101396e;
                if (i12 >= i10) {
                    break;
                }
                byte[][][] bArr4 = this.f101401j;
                int length = h10[i12].length;
                int[] iArr = new int[2];
                iArr[1] = this.f101395d;
                iArr[0] = length;
                bArr4[i12] = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
                int i13 = 0;
                while (true) {
                    byte[][] bArr5 = h10[i12];
                    if (i13 >= bArr5.length) {
                        break;
                    }
                    System.arraycopy(bArr5[i13], 0, this.f101401j[i12][i13], 0, this.f101395d);
                    i13++;
                }
                i12++;
            }
            this.f101400i = new int[i10];
            System.arraycopy(gVar.k(), 0, this.f101400i, 0, this.f101396e);
            this.f101402k = new byte[(this.f101396e - 1)][];
            for (int i14 = 0; i14 < this.f101396e - 1; i14++) {
                byte[] o10 = gVar.o(i14);
                byte[][] bArr6 = this.f101402k;
                byte[] bArr7 = new byte[o10.length];
                bArr6[i14] = bArr7;
                System.arraycopy(o10, 0, bArr7, 0, o10.length);
            }
            gVar.s();
        } else {
            throw new IllegalStateException("No more signatures can be generated");
        }
    }

    private void f() {
        this.f101394c.reset();
        h hVar = (h) this.f101405n;
        this.f101393b = hVar.g();
        f f10 = hVar.f();
        this.f101403l = f10;
        this.f101396e = f10.c();
    }

    public void a(boolean z10, org.bouncycastle.crypto.k kVar) {
        if (z10) {
            if (kVar instanceof w1) {
                w1 w1Var = (w1) kVar;
                this.f101406o = w1Var.b();
                this.f101405n = (g) w1Var.a();
            } else {
                this.f101406o = n.f();
                this.f101405n = (g) kVar;
            }
            e();
            return;
        }
        this.f101405n = (h) kVar;
        f();
    }

    public byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[this.f101395d];
        byte[] d10 = this.f101398g.d(bArr);
        byte[] c10 = this.f101392a.c(this.f101401j[this.f101396e - 1]);
        byte[] e10 = this.f101392a.e(this.f101400i[this.f101396e - 1]);
        int length = e10.length + d10.length + c10.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(e10, 0, bArr3, 0, e10.length);
        System.arraycopy(d10, 0, bArr3, e10.length, d10.length);
        System.arraycopy(c10, 0, bArr3, e10.length + d10.length, c10.length);
        byte[] bArr4 = new byte[0];
        for (int i10 = (this.f101396e - 1) - 1; i10 >= 0; i10--) {
            byte[] c11 = this.f101392a.c(this.f101401j[i10]);
            byte[] e11 = this.f101392a.e(this.f101400i[i10]);
            int length2 = bArr4.length;
            byte[] bArr5 = new byte[length2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
            bArr4 = new byte[(e11.length + length2 + this.f101402k[i10].length + c11.length)];
            System.arraycopy(bArr5, 0, bArr4, 0, length2);
            System.arraycopy(e11, 0, bArr4, length2, e11.length);
            byte[] bArr6 = this.f101402k[i10];
            System.arraycopy(bArr6, 0, bArr4, e11.length + length2, bArr6.length);
            System.arraycopy(c11, 0, bArr4, length2 + e11.length + this.f101402k[i10].length, c11.length);
        }
        byte[] bArr7 = new byte[(bArr4.length + length)];
        System.arraycopy(bArr3, 0, bArr7, 0, length);
        System.arraycopy(bArr4, 0, bArr7, length, bArr4.length);
        return bArr7;
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        this.f101397f.reset();
        int i10 = 0;
        for (int i11 = this.f101396e - 1; i11 >= 0; i11--) {
            c cVar = new c(this.f101399h.get(), this.f101403l.d()[i11]);
            int c10 = cVar.c();
            int b10 = this.f101392a.b(bArr2, i10);
            int i12 = i10 + 4;
            byte[] bArr3 = new byte[c10];
            System.arraycopy(bArr2, i12, bArr3, 0, c10);
            i10 = i12 + c10;
            bArr = cVar.a(bArr, bArr3);
            if (bArr == null) {
                System.err.println("OTS Public Key is null in GMSSSignature.verify");
                return false;
            }
            int i13 = this.f101403l.a()[i11];
            int[] iArr = new int[2];
            iArr[1] = this.f101395d;
            iArr[0] = i13;
            byte[][] bArr4 = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
            for (byte[] arraycopy : bArr4) {
                System.arraycopy(bArr2, i10, arraycopy, 0, this.f101395d);
                i10 += this.f101395d;
            }
            byte[] bArr5 = new byte[this.f101395d];
            int length = (1 << bArr4.length) + b10;
            for (int i14 = 0; i14 < bArr4.length; i14++) {
                int i15 = this.f101395d;
                int i16 = i15 << 1;
                byte[] bArr6 = new byte[i16];
                if (length % 2 == 0) {
                    System.arraycopy(bArr, 0, bArr6, 0, i15);
                    byte[] bArr7 = bArr4[i14];
                    int i17 = this.f101395d;
                    System.arraycopy(bArr7, 0, bArr6, i17, i17);
                    length /= 2;
                } else {
                    System.arraycopy(bArr4[i14], 0, bArr6, 0, i15);
                    System.arraycopy(bArr, 0, bArr6, this.f101395d, bArr.length);
                    length = (length - 1) / 2;
                }
                this.f101394c.update(bArr6, 0, i16);
                bArr = new byte[this.f101394c.e()];
                this.f101394c.doFinal(bArr, 0);
            }
        }
        return org.bouncycastle.util.a.g(this.f101393b, bArr);
    }
}
