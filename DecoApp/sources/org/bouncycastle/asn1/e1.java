package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

public class e1 extends z {

    /* renamed from: f  reason: collision with root package name */
    private static final int f96097f = 1000;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final int f96098d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final z[] f96099e;

    class a implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        int f96100j0 = 0;

        a() {
        }

        public boolean hasMoreElements() {
            return this.f96100j0 < e1.this.f97803a.length;
        }

        public Object nextElement() {
            int i10 = this.f96100j0;
            e1 e1Var = e1.this;
            byte[] bArr = e1Var.f97803a;
            if (i10 < bArr.length) {
                int min = Math.min(bArr.length - i10, e1Var.f96098d);
                byte[] bArr2 = new byte[min];
                System.arraycopy(e1.this.f97803a, this.f96100j0, bArr2, 0, min);
                this.f96100j0 += min;
                return new f2(bArr2);
            }
            throw new NoSuchElementException();
        }
    }

    class b implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        int f96102j0 = 0;

        b() {
        }

        public boolean hasMoreElements() {
            return this.f96102j0 < e1.this.f96099e.length;
        }

        public Object nextElement() {
            if (this.f96102j0 < e1.this.f96099e.length) {
                z[] e02 = e1.this.f96099e;
                int i10 = this.f96102j0;
                this.f96102j0 = i10 + 1;
                return e02[i10];
            }
            throw new NoSuchElementException();
        }
    }

    public e1(byte[] bArr) {
        this(bArr, 1000);
    }

    public e1(byte[] bArr, int i10) {
        this(bArr, (z[]) null, i10);
    }

    private e1(byte[] bArr, z[] zVarArr, int i10) {
        super(bArr);
        this.f96099e = zVarArr;
        this.f96098d = i10;
    }

    public e1(z[] zVarArr) {
        this(zVarArr, 1000);
    }

    public e1(z[] zVarArr, int i10) {
        this(f0(zVarArr), zVarArr, i10);
    }

    static byte[] f0(z[] zVarArr) {
        if (r0 == 0) {
            return z.f97802c;
        }
        if (r0 == 1) {
            return zVarArr[0].f97803a;
        }
        int i10 = 0;
        for (z zVar : zVarArr) {
            i10 += zVar.f97803a.length;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (z zVar2 : zVarArr) {
            byte[] bArr2 = zVar2.f97803a;
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        if (!L()) {
            byte[] bArr = this.f97803a;
            f2.d0(b0Var, z10, bArr, 0, bArr.length);
            return;
        }
        b0Var.v(z10, 36);
        b0Var.k(128);
        z[] zVarArr = this.f96099e;
        if (zVarArr == null) {
            int i10 = 0;
            while (true) {
                byte[] bArr2 = this.f97803a;
                if (i10 >= bArr2.length) {
                    break;
                }
                int min = Math.min(bArr2.length - i10, this.f96098d);
                f2.d0(b0Var, true, this.f97803a, i10, min);
                i10 += min;
            }
        } else {
            b0Var.A(zVarArr);
        }
        b0Var.k(0);
        b0Var.k(0);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return this.f96099e != null || this.f97803a.length > this.f96098d;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        if (!L()) {
            return f2.e0(z10, this.f97803a.length);
        }
        int i10 = z10 ? 4 : 3;
        if (this.f96099e != null) {
            int i11 = 0;
            while (true) {
                z[] zVarArr = this.f96099e;
                if (i11 >= zVarArr.length) {
                    return i10;
                }
                i10 += zVarArr[i11].Q(true);
                i11++;
            }
        } else {
            int length = this.f97803a.length;
            int i12 = this.f96098d;
            int i13 = length / i12;
            int e02 = i10 + (f2.e0(true, i12) * i13);
            int length2 = this.f97803a.length - (i13 * this.f96098d);
            return length2 > 0 ? e02 + f2.e0(true, length2) : e02;
        }
    }

    public Enumeration g0() {
        return this.f96099e == null ? new a() : new b();
    }
}
