package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class i implements f {

    /* renamed from: a  reason: collision with root package name */
    private int f50741a;

    /* renamed from: b  reason: collision with root package name */
    private int f50742b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50743c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50744d;

    /* renamed from: e  reason: collision with root package name */
    private f f50745e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50746f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f50747g;

    public i(f fVar) {
        this.f50742b = fVar.getBlockSize();
        this.f50745e = fVar;
    }

    private int c(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] b10 = q.b(this.f50743c, this.f50742b);
        byte[] c10 = q.c(bArr, this.f50742b, i10);
        byte[] bArr3 = new byte[c10.length];
        this.f50745e.d(c10, 0, bArr3, 0);
        byte[] d10 = q.d(bArr3, b10);
        System.arraycopy(d10, 0, bArr2, i11, d10.length);
        if (bArr2.length > i11 + d10.length) {
            f(c10);
        }
        return d10.length;
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[] d10 = q.d(q.c(bArr, this.f50742b, i10), q.b(this.f50743c, this.f50742b));
        int length = d10.length;
        byte[] bArr3 = new byte[length];
        this.f50745e.d(d10, 0, bArr3, 0);
        System.arraycopy(bArr3, 0, bArr2, i11, length);
        if (bArr2.length > i11 + d10.length) {
            f(bArr3);
        }
        return length;
    }

    private void f(byte[] bArr) {
        byte[] a10 = q.a(this.f50743c, this.f50741a - this.f50742b);
        System.arraycopy(a10, 0, this.f50743c, 0, a10.length);
        System.arraycopy(bArr, 0, this.f50743c, a10.length, this.f50741a - a10.length);
    }

    private void g() {
        int i10 = this.f50741a;
        this.f50743c = new byte[i10];
        this.f50744d = new byte[i10];
    }

    private void h() {
        this.f50741a = this.f50742b;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f50747g = z10;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10.length >= this.f50742b) {
                this.f50741a = a10.length;
                g();
                byte[] p10 = a.p(a10);
                this.f50744d = p10;
                System.arraycopy(p10, 0, this.f50743c, 0, p10.length);
                if (v1Var.b() != null) {
                    fVar = this.f50745e;
                    kVar = v1Var.b();
                }
                this.f50746f = true;
            }
            throw new IllegalArgumentException("Parameter m must blockSize <= m");
        }
        h();
        g();
        byte[] bArr = this.f50744d;
        System.arraycopy(bArr, 0, this.f50743c, 0, bArr.length);
        if (kVar != null) {
            fVar = this.f50745e;
        }
        this.f50746f = true;
        fVar.a(z10, kVar);
        this.f50746f = true;
    }

    public String b() {
        return this.f50745e.b() + "/CBC";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        return this.f50747g ? e(bArr, i10, bArr2, i11) : c(bArr, i10, bArr2, i11);
    }

    public int getBlockSize() {
        return this.f50742b;
    }

    public void reset() {
        if (this.f50746f) {
            byte[] bArr = this.f50744d;
            System.arraycopy(bArr, 0, this.f50743c, 0, bArr.length);
            this.f50745e.reset();
        }
    }
}
