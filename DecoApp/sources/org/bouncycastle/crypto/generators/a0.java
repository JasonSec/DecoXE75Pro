package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.b0;
import org.bouncycastle.crypto.params.j1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.r;
import org.xbill.DNS.TTL;

public class a0 implements b0 {

    /* renamed from: i  reason: collision with root package name */
    private static final BigInteger f50328i = BigInteger.valueOf(TTL.MAX_VALUE);

    /* renamed from: j  reason: collision with root package name */
    private static final BigInteger f50329j = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.crypto.a0 f50330a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50331b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50332c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50333d;

    /* renamed from: e  reason: collision with root package name */
    private int f50334e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50335f;

    /* renamed from: g  reason: collision with root package name */
    private int f50336g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50337h;

    public a0(org.bouncycastle.crypto.a0 a0Var) {
        this.f50330a = a0Var;
        int c10 = a0Var.c();
        this.f50331b = c10;
        this.f50337h = new byte[c10];
    }

    private void d() {
        int i10 = (this.f50336g / this.f50331b) + 1;
        byte[] bArr = this.f50335f;
        int length = bArr.length;
        if (length != 1) {
            if (length != 2) {
                if (length != 3) {
                    if (length == 4) {
                        bArr[0] = (byte) (i10 >>> 24);
                    } else {
                        throw new IllegalStateException("Unsupported size of counter i");
                    }
                }
                bArr[bArr.length - 3] = (byte) (i10 >>> 16);
            }
            bArr[bArr.length - 2] = (byte) (i10 >>> 8);
        }
        bArr[bArr.length - 1] = (byte) i10;
        org.bouncycastle.crypto.a0 a0Var = this.f50330a;
        byte[] bArr2 = this.f50332c;
        a0Var.update(bArr2, 0, bArr2.length);
        org.bouncycastle.crypto.a0 a0Var2 = this.f50330a;
        byte[] bArr3 = this.f50335f;
        a0Var2.update(bArr3, 0, bArr3.length);
        org.bouncycastle.crypto.a0 a0Var3 = this.f50330a;
        byte[] bArr4 = this.f50333d;
        a0Var3.update(bArr4, 0, bArr4.length);
        this.f50330a.doFinal(this.f50337h, 0);
    }

    public void a(r rVar) {
        if (rVar instanceof j1) {
            j1 j1Var = (j1) rVar;
            this.f50330a.a(new n1(j1Var.d()));
            this.f50332c = j1Var.b();
            this.f50333d = j1Var.c();
            int e10 = j1Var.e();
            this.f50335f = new byte[(e10 / 8)];
            BigInteger multiply = f50329j.pow(e10).multiply(BigInteger.valueOf((long) this.f50331b));
            this.f50334e = multiply.compareTo(f50328i) == 1 ? Integer.MAX_VALUE : multiply.intValue();
            this.f50336g = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.f50336g;
        int i13 = i12 + i11;
        if (i13 < 0 || i13 >= this.f50334e) {
            throw new DataLengthException("Current KDFCTR may only be used for " + this.f50334e + " bytes");
        }
        if (i12 % this.f50331b == 0) {
            d();
        }
        int i14 = this.f50336g;
        int i15 = this.f50331b;
        int i16 = i14 % i15;
        int min = Math.min(i15 - (i14 % i15), i11);
        System.arraycopy(this.f50337h, i16, bArr, i10, min);
        this.f50336g += min;
        int i17 = i11 - min;
        while (true) {
            i10 += min;
            if (i17 <= 0) {
                return i11;
            }
            d();
            min = Math.min(this.f50331b, i17);
            System.arraycopy(this.f50337h, 0, bArr, i10, min);
            this.f50336g += min;
            i17 -= min;
        }
    }

    public org.bouncycastle.crypto.a0 getMac() {
        return this.f50330a;
    }
}
