package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.m0;
import org.bouncycastle.util.a;

public class c implements m0 {

    /* renamed from: i  reason: collision with root package name */
    public static final int f34246i = 65535;

    /* renamed from: j  reason: collision with root package name */
    private static final int f34247j = 32;

    /* renamed from: k  reason: collision with root package name */
    private static final long f34248k = 4294967296L;

    /* renamed from: a  reason: collision with root package name */
    private int f34249a;

    /* renamed from: b  reason: collision with root package name */
    private b f34250b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f34251c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f34252d;

    /* renamed from: e  reason: collision with root package name */
    private int f34253e;

    /* renamed from: f  reason: collision with root package name */
    private int f34254f;

    /* renamed from: g  reason: collision with root package name */
    private long f34255g;

    /* renamed from: h  reason: collision with root package name */
    private long f34256h;

    public c() {
        this(65535);
    }

    public c(int i10) {
        this(i10, (byte[]) null, (byte[]) null, (byte[]) null);
    }

    public c(int i10, byte[] bArr) {
        this(i10, bArr, (byte[]) null, (byte[]) null);
    }

    public c(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f34251c = null;
        this.f34252d = new byte[32];
        this.f34253e = 32;
        this.f34254f = 0;
        this.f34255g = 0;
        if (i10 < 1 || i10 > 65535) {
            throw new IllegalArgumentException("BLAKE2xs digest length must be between 1 and 2^16-1");
        }
        this.f34249a = i10;
        this.f34256h = a();
        this.f34250b = new b(32, bArr, bArr2, bArr3, this.f34256h);
    }

    public c(c cVar) {
        this.f34251c = null;
        this.f34252d = new byte[32];
        this.f34253e = 32;
        this.f34254f = 0;
        this.f34255g = 0;
        this.f34249a = cVar.f34249a;
        this.f34250b = new b(cVar.f34250b);
        this.f34251c = a.p(cVar.f34251c);
        this.f34252d = a.p(cVar.f34252d);
        this.f34253e = cVar.f34253e;
        this.f34254f = cVar.f34254f;
        this.f34255g = cVar.f34255g;
        this.f34256h = cVar.f34256h;
    }

    private long a() {
        return ((long) this.f34249a) * f34248k;
    }

    private int c() {
        int i10 = this.f34249a;
        if (i10 == 65535) {
            return 32;
        }
        return Math.min(32, i10 - this.f34254f);
    }

    public String b() {
        return "BLAKE2xs";
    }

    public long d() {
        return 137438953472L;
    }

    public int doFinal(byte[] bArr, int i10) {
        return g(bArr, i10, bArr.length);
    }

    public int e() {
        return this.f34249a;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (this.f34251c == null) {
            byte[] bArr2 = new byte[this.f34250b.e()];
            this.f34251c = bArr2;
            this.f34250b.doFinal(bArr2, 0);
        }
        int i12 = this.f34249a;
        if (i12 != 65535) {
            if (this.f34254f + i11 > i12) {
                throw new IllegalArgumentException("Output length is above the digest length");
            }
        } else if ((this.f34255g << 5) >= d()) {
            throw new IllegalArgumentException("Maximum length is 2^32 blocks of 32 bytes");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            if (this.f34253e >= 32) {
                b bVar = new b(c(), 32, this.f34256h);
                byte[] bArr3 = this.f34251c;
                bVar.update(bArr3, 0, bArr3.length);
                a.d0(this.f34252d, (byte) 0);
                bVar.doFinal(this.f34252d, 0);
                this.f34253e = 0;
                this.f34256h++;
                this.f34255g++;
            }
            byte[] bArr4 = this.f34252d;
            int i14 = this.f34253e;
            bArr[i13] = bArr4[i14];
            this.f34253e = i14 + 1;
            this.f34254f++;
        }
        return i11;
    }

    public int g(byte[] bArr, int i10, int i11) {
        int f10 = f(bArr, i10, i11);
        reset();
        return f10;
    }

    public int h() {
        return this.f34250b.h();
    }

    public void reset() {
        this.f34250b.reset();
        this.f34251c = null;
        this.f34253e = 32;
        this.f34254f = 0;
        this.f34255g = 0;
        this.f34256h = a();
    }

    public void update(byte b10) {
        this.f34250b.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f34250b.update(bArr, i10, i11);
    }
}
