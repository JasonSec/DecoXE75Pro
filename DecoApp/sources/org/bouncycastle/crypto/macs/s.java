package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.o;

public class s implements a0 {

    /* renamed from: a  reason: collision with root package name */
    protected final int f50617a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f50618b;

    /* renamed from: c  reason: collision with root package name */
    protected long f50619c;

    /* renamed from: d  reason: collision with root package name */
    protected long f50620d;

    /* renamed from: e  reason: collision with root package name */
    protected long f50621e;

    /* renamed from: f  reason: collision with root package name */
    protected long f50622f;

    /* renamed from: g  reason: collision with root package name */
    protected long f50623g;

    /* renamed from: h  reason: collision with root package name */
    protected long f50624h;

    /* renamed from: i  reason: collision with root package name */
    protected long f50625i;

    /* renamed from: j  reason: collision with root package name */
    protected int f50626j;

    /* renamed from: k  reason: collision with root package name */
    protected int f50627k;

    public s() {
        this.f50625i = 0;
        this.f50626j = 0;
        this.f50627k = 0;
        this.f50617a = 2;
        this.f50618b = 4;
    }

    public s(int i10, int i11) {
        this.f50625i = 0;
        this.f50626j = 0;
        this.f50627k = 0;
        this.f50617a = i10;
        this.f50618b = i11;
    }

    protected static long g(long j10, int i10) {
        return (j10 >>> (-i10)) | (j10 << i10);
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            if (a10.length == 16) {
                this.f50619c = o.v(a10, 0);
                this.f50620d = o.v(a10, 8);
                reset();
                return;
            }
            throw new IllegalArgumentException("'params' must be a 128-bit key");
        }
        throw new IllegalArgumentException("'params' must be an instance of KeyParameter");
    }

    public String b() {
        return "SipHash-" + this.f50617a + "-" + this.f50618b;
    }

    public int c() {
        return 8;
    }

    /* access modifiers changed from: protected */
    public void d(int i10) {
        long j10 = this.f50621e;
        long j11 = this.f50622f;
        long j12 = this.f50623g;
        long j13 = this.f50624h;
        for (int i11 = 0; i11 < i10; i11++) {
            long j14 = j10 + j11;
            long j15 = j12 + j13;
            long g10 = g(j11, 13) ^ j14;
            long g11 = g(j13, 16) ^ j15;
            long j16 = j15 + g10;
            j10 = g(j14, 32) + g11;
            j11 = g(g10, 17) ^ j16;
            j13 = g(g11, 21) ^ j10;
            j12 = g(j16, 32);
        }
        this.f50621e = j10;
        this.f50622f = j11;
        this.f50623g = j12;
        this.f50624h = j13;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        o.F(e(), bArr, i10);
        return 8;
    }

    public long e() throws DataLengthException, IllegalStateException {
        long j10 = this.f50625i;
        int i10 = this.f50626j;
        this.f50625i = ((j10 >>> ((7 - i10) << 3)) >>> 8) | ((((long) ((this.f50627k << 3) + i10)) & 255) << 56);
        f();
        this.f50623g ^= 255;
        d(this.f50618b);
        long j11 = ((this.f50621e ^ this.f50622f) ^ this.f50623g) ^ this.f50624h;
        reset();
        return j11;
    }

    /* access modifiers changed from: protected */
    public void f() {
        this.f50627k++;
        this.f50624h ^= this.f50625i;
        d(this.f50617a);
        this.f50621e ^= this.f50625i;
    }

    public void reset() {
        long j10 = this.f50619c;
        this.f50621e = 8317987319222330741L ^ j10;
        long j11 = this.f50620d;
        this.f50622f = 7237128888997146477L ^ j11;
        this.f50623g = j10 ^ 7816392313619706465L;
        this.f50624h = 8387220255154660723L ^ j11;
        this.f50625i = 0;
        this.f50626j = 0;
        this.f50627k = 0;
    }

    public void update(byte b10) throws IllegalStateException {
        this.f50625i = (this.f50625i >>> 8) | ((((long) b10) & 255) << 56);
        int i10 = this.f50626j + 1;
        this.f50626j = i10;
        if (i10 == 8) {
            f();
            this.f50626j = 0;
        }
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        byte[] bArr2 = bArr;
        int i12 = i11;
        int i13 = i12 & -8;
        int i14 = this.f50626j;
        int i15 = 0;
        if (i14 == 0) {
            while (i15 < i13) {
                this.f50625i = o.v(bArr2, i10 + i15);
                f();
                i15 += 8;
            }
            while (i15 < i12) {
                this.f50625i = (this.f50625i >>> 8) | ((((long) bArr2[i10 + i15]) & 255) << 56);
                i15++;
            }
            this.f50626j = i12 - i13;
            return;
        }
        int i16 = i14 << 3;
        int i17 = 0;
        while (i17 < i13) {
            long v10 = o.v(bArr2, i10 + i17);
            this.f50625i = (this.f50625i >>> (-i16)) | (v10 << i16);
            f();
            this.f50625i = v10;
            i17 += 8;
        }
        while (i17 < i12) {
            this.f50625i = (this.f50625i >>> 8) | ((((long) bArr2[i10 + i17]) & 255) << 56);
            int i18 = this.f50626j + 1;
            this.f50626j = i18;
            if (i18 == 8) {
                f();
                this.f50626j = 0;
            }
            i17++;
        }
    }
}
