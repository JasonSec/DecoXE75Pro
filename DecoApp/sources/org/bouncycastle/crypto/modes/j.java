package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class j extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private final int f50748b;

    /* renamed from: c  reason: collision with root package name */
    private int f50749c;

    /* renamed from: d  reason: collision with root package name */
    private int f50750d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50751e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50752f;

    /* renamed from: g  reason: collision with root package name */
    private f f50753g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f50754h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50755i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f50756j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50757k;

    /* renamed from: l  reason: collision with root package name */
    private int f50758l;

    public j(f fVar) {
        this(fVar, fVar.getBlockSize() * 8);
    }

    public j(f fVar, int i10) {
        super(fVar);
        this.f50755i = false;
        if (i10 < 0 || i10 > fVar.getBlockSize() * 8) {
            throw new IllegalArgumentException("Parameter bitBlockSize must be in range 0 < bitBlockSize <= " + (fVar.getBlockSize() * 8));
        }
        this.f50750d = fVar.getBlockSize();
        this.f50753g = fVar;
        this.f50748b = i10 / 8;
        this.f50757k = new byte[getBlockSize()];
    }

    private void j() {
        int i10 = this.f50749c;
        this.f50751e = new byte[i10];
        this.f50752f = new byte[i10];
    }

    private void k() {
        this.f50749c = this.f50750d * 2;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f50754h = z10;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10.length >= this.f50750d) {
                this.f50749c = a10.length;
                j();
                byte[] p10 = a.p(a10);
                this.f50752f = p10;
                System.arraycopy(p10, 0, this.f50751e, 0, p10.length);
                if (v1Var.b() != null) {
                    fVar = this.f50753g;
                    kVar = v1Var.b();
                }
                this.f50755i = true;
            }
            throw new IllegalArgumentException("Parameter m must blockSize <= m");
        }
        k();
        j();
        byte[] bArr = this.f50752f;
        System.arraycopy(bArr, 0, this.f50751e, 0, bArr.length);
        if (kVar != null) {
            fVar = this.f50753g;
        }
        this.f50755i = true;
        fVar.a(true, kVar);
        this.f50755i = true;
    }

    public String b() {
        return this.f50753g.b() + "/CFB" + (this.f50750d * 8);
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, getBlockSize(), bArr2, i11);
        return getBlockSize();
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        if (this.f50758l == 0) {
            this.f50756j = h();
        }
        byte[] bArr = this.f50756j;
        int i10 = this.f50758l;
        byte b11 = (byte) (bArr[i10] ^ b10);
        byte[] bArr2 = this.f50757k;
        int i11 = i10 + 1;
        this.f50758l = i11;
        if (this.f50754h) {
            b10 = b11;
        }
        bArr2[i10] = b10;
        if (i11 == getBlockSize()) {
            this.f50758l = 0;
            i(this.f50757k);
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50748b;
    }

    /* access modifiers changed from: package-private */
    public byte[] h() {
        byte[] b10 = q.b(this.f50751e, this.f50750d);
        byte[] bArr = new byte[b10.length];
        this.f50753g.d(b10, 0, bArr, 0);
        return q.b(bArr, this.f50748b);
    }

    /* access modifiers changed from: package-private */
    public void i(byte[] bArr) {
        byte[] a10 = q.a(this.f50751e, this.f50749c - this.f50748b);
        System.arraycopy(a10, 0, this.f50751e, 0, a10.length);
        System.arraycopy(bArr, 0, this.f50751e, a10.length, this.f50749c - a10.length);
    }

    public void reset() {
        this.f50758l = 0;
        a.n(this.f50757k);
        a.n(this.f50756j);
        if (this.f50755i) {
            byte[] bArr = this.f50752f;
            System.arraycopy(bArr, 0, this.f50751e, 0, bArr.length);
            this.f50753g.reset();
        }
    }
}
