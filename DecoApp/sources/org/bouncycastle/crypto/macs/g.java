package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.o;

public class g implements a0 {

    /* renamed from: f  reason: collision with root package name */
    private static final int f50528f = 8;

    /* renamed from: a  reason: collision with root package name */
    private f f50529a;

    /* renamed from: b  reason: collision with root package name */
    private int f50530b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50531c = null;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50532d = null;

    /* renamed from: e  reason: collision with root package name */
    private long f50533e;

    public g(int i10) {
        this.f50529a = new f(i10);
        this.f50530b = i10 / 8;
    }

    private void d() {
        int h10 = this.f50529a.h() - ((int) (this.f50533e % ((long) this.f50529a.h())));
        if (h10 < 13) {
            h10 += this.f50529a.h();
        }
        byte[] bArr = new byte[h10];
        bArr[0] = Byte.MIN_VALUE;
        o.F(this.f50533e * 8, bArr, h10 - 12);
        this.f50529a.update(bArr, 0, h10);
    }

    private byte[] e(byte[] bArr) {
        int length = (((bArr.length + this.f50529a.h()) - 1) / this.f50529a.h()) * this.f50529a.h();
        if (length - bArr.length < 13) {
            length += this.f50529a.h();
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[bArr.length] = Byte.MIN_VALUE;
        o.m(bArr.length * 8, bArr2, length - 12);
        return bArr2;
    }

    public void a(k kVar) throws IllegalArgumentException {
        this.f50531c = null;
        reset();
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            this.f50532d = new byte[a10.length];
            this.f50531c = e(a10);
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f50532d;
                if (i10 < bArr.length) {
                    bArr[i10] = (byte) (~a10[i10]);
                    i10++;
                } else {
                    f fVar = this.f50529a;
                    byte[] bArr2 = this.f50531c;
                    fVar.update(bArr2, 0, bArr2.length);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Bad parameter passed");
        }
    }

    public String b() {
        return "DSTU7564Mac";
    }

    public int c() {
        return this.f50530b;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        if (this.f50531c == null) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (bArr.length - i10 >= this.f50530b) {
            d();
            f fVar = this.f50529a;
            byte[] bArr2 = this.f50532d;
            fVar.update(bArr2, 0, bArr2.length);
            this.f50533e = 0;
            int doFinal = this.f50529a.doFinal(bArr, i10);
            reset();
            return doFinal;
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public void reset() {
        this.f50533e = 0;
        this.f50529a.reset();
        byte[] bArr = this.f50531c;
        if (bArr != null) {
            this.f50529a.update(bArr, 0, bArr.length);
        }
    }

    public void update(byte b10) throws IllegalStateException {
        this.f50529a.update(b10);
        this.f50533e++;
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        if (bArr.length - i10 < i11) {
            throw new DataLengthException("Input buffer too short");
        } else if (this.f50531c != null) {
            this.f50529a.update(bArr, i10, i11);
            this.f50533e += (long) i11;
        } else {
            throw new IllegalStateException(b() + " not initialised");
        }
    }
}
