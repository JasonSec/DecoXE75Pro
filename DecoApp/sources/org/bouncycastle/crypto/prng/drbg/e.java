package org.bouncycastle.crypto.prng.drbg;

import java.util.Hashtable;
import org.apache.commons.codec.digest.f;
import org.apache.commons.net.nntp.h;
import org.bouncycastle.crypto.prng.d;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;
import org.bouncycastle.util.j;

public class e implements f {

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f51258h = {1};

    /* renamed from: i  reason: collision with root package name */
    private static final long f51259i = 140737488355328L;

    /* renamed from: j  reason: collision with root package name */
    private static final int f51260j = 262144;

    /* renamed from: k  reason: collision with root package name */
    private static final Hashtable f51261k;

    /* renamed from: a  reason: collision with root package name */
    private s f51262a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51263b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f51264c;

    /* renamed from: d  reason: collision with root package name */
    private long f51265d;

    /* renamed from: e  reason: collision with root package name */
    private d f51266e;

    /* renamed from: f  reason: collision with root package name */
    private int f51267f;

    /* renamed from: g  reason: collision with root package name */
    private int f51268g;

    static {
        Hashtable hashtable = new Hashtable();
        f51261k = hashtable;
        hashtable.put("SHA-1", j.g(h.E));
        hashtable.put("SHA-224", j.g(h.E));
        hashtable.put("SHA-256", j.g(h.E));
        hashtable.put("SHA-512/256", j.g(h.E));
        hashtable.put(f.f94473h, j.g(h.E));
        hashtable.put("SHA-384", j.g(888));
        hashtable.put("SHA-512", j.g(888));
    }

    public e(s sVar, int i10, d dVar, byte[] bArr, byte[] bArr2) {
        if (i10 > g.a(sVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (dVar.c() >= i10) {
            this.f51262a = sVar;
            this.f51266e = dVar;
            this.f51267f = i10;
            this.f51268g = ((Integer) f51261k.get(sVar.b())).intValue();
            byte[] c10 = g.c(this.f51262a, a.C(e(), bArr2, bArr), this.f51268g);
            this.f51263b = c10;
            byte[] bArr3 = new byte[(c10.length + 1)];
            System.arraycopy(c10, 0, bArr3, 1, c10.length);
            this.f51264c = g.c(this.f51262a, bArr3, this.f51268g);
            this.f51265d = 1;
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private void c(byte[] bArr, byte[] bArr2) {
        byte b10 = 0;
        for (int i10 = 1; i10 <= bArr2.length; i10++) {
            int i11 = (bArr[bArr.length - i10] & 255) + (bArr2[bArr2.length - i10] & 255) + b10;
            b10 = i11 > 255 ? (byte) 1 : 0;
            bArr[bArr.length - i10] = (byte) i11;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i12 = (bArr[bArr.length - length] & 255) + b10;
            b10 = i12 > 255 ? (byte) 1 : 0;
            bArr[bArr.length - length] = (byte) i12;
        }
    }

    private void d(byte[] bArr, byte[] bArr2) {
        this.f51262a.update(bArr, 0, bArr.length);
        this.f51262a.doFinal(bArr2, 0);
    }

    private byte[] e() {
        byte[] a10 = this.f51266e.a();
        if (a10.length >= (this.f51267f + 7) / 8) {
            return a10;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private byte[] f(byte[] bArr) {
        byte[] bArr2 = new byte[this.f51262a.e()];
        d(bArr, bArr2);
        return bArr2;
    }

    private byte[] g(byte[] bArr, int i10) {
        int i11 = i10 / 8;
        int e10 = i11 / this.f51262a.e();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i11];
        int e11 = this.f51262a.e();
        byte[] bArr4 = new byte[e11];
        for (int i12 = 0; i12 <= e10; i12++) {
            d(bArr2, bArr4);
            int i13 = i12 * e11;
            int i14 = i11 - i13;
            if (i14 > e11) {
                i14 = e11;
            }
            System.arraycopy(bArr4, 0, bArr3, i13, i14);
            c(bArr2, f51258h);
        }
        return bArr3;
    }

    public int a(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this.f51265d > f51259i) {
            return -1;
        } else {
            if (z10) {
                b(bArr2);
                bArr2 = null;
            }
            if (bArr2 != null) {
                byte[] bArr3 = this.f51263b;
                byte[] bArr4 = new byte[(bArr3.length + 1 + bArr2.length)];
                bArr4[0] = 2;
                System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
                System.arraycopy(bArr2, 0, bArr4, this.f51263b.length + 1, bArr2.length);
                c(this.f51263b, f(bArr4));
            }
            byte[] g10 = g(this.f51263b, length);
            byte[] bArr5 = this.f51263b;
            byte[] bArr6 = new byte[(bArr5.length + 1)];
            System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
            bArr6[0] = 3;
            c(this.f51263b, f(bArr6));
            c(this.f51263b, this.f51264c);
            long j10 = this.f51265d;
            c(this.f51263b, new byte[]{(byte) ((int) (j10 >> 24)), (byte) ((int) (j10 >> 16)), (byte) ((int) (j10 >> 8)), (byte) ((int) j10)});
            this.f51265d++;
            System.arraycopy(g10, 0, bArr, 0, bArr.length);
            return length;
        }
    }

    public void b(byte[] bArr) {
        byte[] c10 = g.c(this.f51262a, a.D(f51258h, this.f51263b, e(), bArr), this.f51268g);
        this.f51263b = c10;
        byte[] bArr2 = new byte[(c10.length + 1)];
        bArr2[0] = 0;
        System.arraycopy(c10, 0, bArr2, 1, c10.length);
        this.f51264c = g.c(this.f51262a, bArr2, this.f51268g);
        this.f51265d = 1;
    }

    public int getBlockSize() {
        return this.f51262a.e() * 8;
    }
}
