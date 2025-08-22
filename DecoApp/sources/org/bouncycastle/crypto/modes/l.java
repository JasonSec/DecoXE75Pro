package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class l extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private int f50767b;

    /* renamed from: c  reason: collision with root package name */
    private int f50768c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50769d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50770e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50771f;

    /* renamed from: g  reason: collision with root package name */
    private f f50772g;

    /* renamed from: h  reason: collision with root package name */
    private int f50773h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50774i = false;

    public l(f fVar) {
        super(fVar);
        int blockSize = fVar.getBlockSize();
        this.f50768c = blockSize;
        this.f50772g = fVar;
        this.f50771f = new byte[blockSize];
    }

    private void h() {
        byte[] a10 = q.a(this.f50769d, this.f50767b - this.f50768c);
        System.arraycopy(a10, 0, this.f50769d, 0, a10.length);
        System.arraycopy(this.f50771f, 0, this.f50769d, a10.length, this.f50767b - a10.length);
    }

    private void i() {
        this.f50772g.d(q.b(this.f50769d, this.f50768c), 0, this.f50771f, 0);
    }

    private void j() {
        int i10 = this.f50767b;
        this.f50769d = new byte[i10];
        this.f50770e = new byte[i10];
    }

    private void k() {
        this.f50767b = this.f50768c * 2;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10.length >= this.f50768c) {
                this.f50767b = a10.length;
                j();
                byte[] p10 = a.p(a10);
                this.f50770e = p10;
                System.arraycopy(p10, 0, this.f50769d, 0, p10.length);
                if (v1Var.b() != null) {
                    fVar = this.f50772g;
                    kVar = v1Var.b();
                }
                this.f50774i = true;
            }
            throw new IllegalArgumentException("Parameter m must blockSize <= m");
        }
        k();
        j();
        byte[] bArr = this.f50770e;
        System.arraycopy(bArr, 0, this.f50769d, 0, bArr.length);
        if (kVar != null) {
            fVar = this.f50772g;
        }
        this.f50774i = true;
        fVar.a(true, kVar);
        this.f50774i = true;
    }

    public String b() {
        return this.f50772g.b() + "/OFB";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50768c, bArr2, i11);
        return this.f50768c;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        if (this.f50773h == 0) {
            i();
        }
        byte[] bArr = this.f50771f;
        int i10 = this.f50773h;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = i10 + 1;
        this.f50773h = i11;
        if (i11 == getBlockSize()) {
            this.f50773h = 0;
            h();
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50768c;
    }

    public void reset() {
        if (this.f50774i) {
            byte[] bArr = this.f50770e;
            System.arraycopy(bArr, 0, this.f50769d, 0, bArr.length);
            a.n(this.f50771f);
            this.f50773h = 0;
            this.f50772g.reset();
        }
    }
}
