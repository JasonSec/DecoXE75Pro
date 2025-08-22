package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.b0;
import org.bouncycastle.crypto.params.l1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.r;
import org.xbill.DNS.TTL;

public class c0 implements b0 {

    /* renamed from: j  reason: collision with root package name */
    private static final BigInteger f50371j = BigInteger.valueOf(TTL.MAX_VALUE);

    /* renamed from: k  reason: collision with root package name */
    private static final BigInteger f50372k = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private final a0 f50373a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50374b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50375c;

    /* renamed from: d  reason: collision with root package name */
    private int f50376d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50377e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50378f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f50379g;

    /* renamed from: h  reason: collision with root package name */
    private int f50380h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50381i;

    public c0(a0 a0Var) {
        this.f50373a = a0Var;
        int c10 = a0Var.c();
        this.f50374b = c10;
        this.f50381i = new byte[c10];
    }

    private void d() {
        if (this.f50380h == 0) {
            a0 a0Var = this.f50373a;
            byte[] bArr = this.f50378f;
            a0Var.update(bArr, 0, bArr.length);
        } else {
            a0 a0Var2 = this.f50373a;
            byte[] bArr2 = this.f50381i;
            a0Var2.update(bArr2, 0, bArr2.length);
        }
        if (this.f50379g) {
            int i10 = (this.f50380h / this.f50374b) + 1;
            byte[] bArr3 = this.f50377e;
            int length = bArr3.length;
            if (length != 1) {
                if (length != 2) {
                    if (length != 3) {
                        if (length == 4) {
                            bArr3[0] = (byte) (i10 >>> 24);
                        } else {
                            throw new IllegalStateException("Unsupported size of counter i");
                        }
                    }
                    bArr3[bArr3.length - 3] = (byte) (i10 >>> 16);
                }
                bArr3[bArr3.length - 2] = (byte) (i10 >>> 8);
            }
            bArr3[bArr3.length - 1] = (byte) i10;
            this.f50373a.update(bArr3, 0, bArr3.length);
        }
        a0 a0Var3 = this.f50373a;
        byte[] bArr4 = this.f50375c;
        a0Var3.update(bArr4, 0, bArr4.length);
        this.f50373a.doFinal(this.f50381i, 0);
    }

    public void a(r rVar) {
        if (rVar instanceof l1) {
            l1 l1Var = (l1) rVar;
            this.f50373a.a(new n1(l1Var.e()));
            this.f50375c = l1Var.c();
            int f10 = l1Var.f();
            this.f50377e = new byte[(f10 / 8)];
            int i10 = Integer.MAX_VALUE;
            if (l1Var.g()) {
                BigInteger multiply = f50372k.pow(f10).multiply(BigInteger.valueOf((long) this.f50374b));
                if (multiply.compareTo(f50371j) != 1) {
                    i10 = multiply.intValue();
                }
            }
            this.f50376d = i10;
            this.f50378f = l1Var.d();
            this.f50379g = l1Var.g();
            this.f50380h = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.f50380h;
        int i13 = i12 + i11;
        if (i13 < 0 || i13 >= this.f50376d) {
            throw new DataLengthException("Current KDFCTR may only be used for " + this.f50376d + " bytes");
        }
        if (i12 % this.f50374b == 0) {
            d();
        }
        int i14 = this.f50380h;
        int i15 = this.f50374b;
        int i16 = i14 % i15;
        int min = Math.min(i15 - (i14 % i15), i11);
        System.arraycopy(this.f50381i, i16, bArr, i10, min);
        this.f50380h += min;
        int i17 = i11 - min;
        while (true) {
            i10 += min;
            if (i17 <= 0) {
                return i11;
            }
            d();
            min = Math.min(this.f50374b, i17);
            System.arraycopy(this.f50381i, 0, bArr, i10, min);
            this.f50380h += min;
            i17 -= min;
        }
    }

    public a0 getMac() {
        return this.f50373a;
    }
}
