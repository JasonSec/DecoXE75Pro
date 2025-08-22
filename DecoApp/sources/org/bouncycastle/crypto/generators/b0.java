package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.params.k1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.r;
import org.xbill.DNS.TTL;

public class b0 implements org.bouncycastle.crypto.b0 {

    /* renamed from: j  reason: collision with root package name */
    private static final BigInteger f50356j = BigInteger.valueOf(TTL.MAX_VALUE);

    /* renamed from: k  reason: collision with root package name */
    private static final BigInteger f50357k = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private final a0 f50358a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50359b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50360c;

    /* renamed from: d  reason: collision with root package name */
    private int f50361d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50362e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50363f;

    /* renamed from: g  reason: collision with root package name */
    private int f50364g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50365h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50366i;

    public b0(a0 a0Var) {
        this.f50358a = a0Var;
        int c10 = a0Var.c();
        this.f50359b = c10;
        this.f50365h = new byte[c10];
        this.f50366i = new byte[c10];
    }

    private void d() {
        if (this.f50364g == 0) {
            a0 a0Var = this.f50358a;
            byte[] bArr = this.f50360c;
            a0Var.update(bArr, 0, bArr.length);
            this.f50358a.doFinal(this.f50365h, 0);
        } else {
            a0 a0Var2 = this.f50358a;
            byte[] bArr2 = this.f50365h;
            a0Var2.update(bArr2, 0, bArr2.length);
            this.f50358a.doFinal(this.f50365h, 0);
        }
        a0 a0Var3 = this.f50358a;
        byte[] bArr3 = this.f50365h;
        a0Var3.update(bArr3, 0, bArr3.length);
        if (this.f50363f) {
            int i10 = (this.f50364g / this.f50359b) + 1;
            byte[] bArr4 = this.f50362e;
            int length = bArr4.length;
            if (length != 1) {
                if (length != 2) {
                    if (length != 3) {
                        if (length == 4) {
                            bArr4[0] = (byte) (i10 >>> 24);
                        } else {
                            throw new IllegalStateException("Unsupported size of counter i");
                        }
                    }
                    bArr4[bArr4.length - 3] = (byte) (i10 >>> 16);
                }
                bArr4[bArr4.length - 2] = (byte) (i10 >>> 8);
            }
            bArr4[bArr4.length - 1] = (byte) i10;
            this.f50358a.update(bArr4, 0, bArr4.length);
        }
        a0 a0Var4 = this.f50358a;
        byte[] bArr5 = this.f50360c;
        a0Var4.update(bArr5, 0, bArr5.length);
        this.f50358a.doFinal(this.f50366i, 0);
    }

    public void a(r rVar) {
        if (rVar instanceof k1) {
            k1 k1Var = (k1) rVar;
            this.f50358a.a(new n1(k1Var.d()));
            this.f50360c = k1Var.c();
            int e10 = k1Var.e();
            this.f50362e = new byte[(e10 / 8)];
            int i10 = Integer.MAX_VALUE;
            if (k1Var.f()) {
                BigInteger multiply = f50357k.pow(e10).multiply(BigInteger.valueOf((long) this.f50359b));
                if (multiply.compareTo(f50356j) != 1) {
                    i10 = multiply.intValue();
                }
            }
            this.f50361d = i10;
            this.f50363f = k1Var.f();
            this.f50364g = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.f50364g;
        int i13 = i12 + i11;
        if (i13 < 0 || i13 >= this.f50361d) {
            throw new DataLengthException("Current KDFCTR may only be used for " + this.f50361d + " bytes");
        }
        if (i12 % this.f50359b == 0) {
            d();
        }
        int i14 = this.f50364g;
        int i15 = this.f50359b;
        int i16 = i14 % i15;
        int min = Math.min(i15 - (i14 % i15), i11);
        System.arraycopy(this.f50366i, i16, bArr, i10, min);
        this.f50364g += min;
        int i17 = i11 - min;
        while (true) {
            i10 += min;
            if (i17 <= 0) {
                return i11;
            }
            d();
            min = Math.min(this.f50359b, i17);
            System.arraycopy(this.f50366i, 0, bArr, i10, min);
            this.f50364g += min;
            i17 -= min;
        }
    }

    public a0 getMac() {
        return this.f50358a;
    }
}
