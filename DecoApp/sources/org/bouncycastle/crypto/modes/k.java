package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class k extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private final int f50759b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50760c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50761d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50762e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50763f;

    /* renamed from: g  reason: collision with root package name */
    private final f f50764g;

    /* renamed from: h  reason: collision with root package name */
    private int f50765h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f50766i;

    public k(f fVar) {
        this(fVar, fVar.getBlockSize() * 8);
    }

    public k(f fVar, int i10) {
        super(fVar);
        this.f50765h = 0;
        if (i10 < 0 || i10 > fVar.getBlockSize() * 8) {
            throw new IllegalArgumentException("Parameter bitBlockSize must be in range 0 < bitBlockSize <= " + (fVar.getBlockSize() * 8));
        }
        this.f50764g = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50763f = blockSize;
        this.f50759b = i10 / 8;
        this.f50760c = new byte[blockSize];
    }

    private byte[] h() {
        byte[] bArr = this.f50760c;
        byte[] bArr2 = new byte[bArr.length];
        this.f50764g.d(bArr, 0, bArr2, 0);
        return q.b(bArr2, this.f50759b);
    }

    private void i() {
        byte[] bArr = this.f50760c;
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + 1);
    }

    private void j() {
        int i10 = this.f50763f;
        this.f50761d = new byte[(i10 / 2)];
        this.f50760c = new byte[i10];
        this.f50762e = new byte[this.f50759b];
    }

    public void a(boolean z10, org.bouncycastle.crypto.k kVar) throws IllegalArgumentException {
        f fVar;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            j();
            byte[] p10 = a.p(v1Var.a());
            this.f50761d = p10;
            if (p10.length == this.f50763f / 2) {
                System.arraycopy(p10, 0, this.f50760c, 0, p10.length);
                for (int length = this.f50761d.length; length < this.f50763f; length++) {
                    this.f50760c[length] = 0;
                }
                if (v1Var.b() != null) {
                    fVar = this.f50764g;
                    kVar = v1Var.b();
                }
                this.f50766i = true;
            }
            throw new IllegalArgumentException("Parameter IV length must be == blockSize/2");
        }
        j();
        if (kVar != null) {
            fVar = this.f50764g;
        }
        this.f50766i = true;
        fVar.a(true, kVar);
        this.f50766i = true;
    }

    public String b() {
        return this.f50764g.b() + "/GCTR";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50759b, bArr2, i11);
        return this.f50759b;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        if (this.f50765h == 0) {
            this.f50762e = h();
        }
        byte[] bArr = this.f50762e;
        int i10 = this.f50765h;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = i10 + 1;
        this.f50765h = i11;
        if (i11 == this.f50759b) {
            this.f50765h = 0;
            i();
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50759b;
    }

    public void reset() {
        if (this.f50766i) {
            byte[] bArr = this.f50761d;
            System.arraycopy(bArr, 0, this.f50760c, 0, bArr.length);
            for (int length = this.f50761d.length; length < this.f50763f; length++) {
                this.f50760c[length] = 0;
            }
            this.f50765h = 0;
            this.f50764g.reset();
        }
    }
}
