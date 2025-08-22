package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class h<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f5450e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f5451a;

    /* renamed from: b  reason: collision with root package name */
    private long[] f5452b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f5453c;

    /* renamed from: d  reason: collision with root package name */
    private int f5454d;

    public h() {
        this(10);
    }

    public h(int i10) {
        this.f5451a = false;
        if (i10 == 0) {
            this.f5452b = g.f5448b;
            this.f5453c = g.f5449c;
            return;
        }
        int f10 = g.f(i10);
        this.f5452b = new long[f10];
        this.f5453c = new Object[f10];
    }

    private void h() {
        int i10 = this.f5454d;
        long[] jArr = this.f5452b;
        Object[] objArr = this.f5453c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f5450e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f5451a = false;
        this.f5454d = i11;
    }

    public void a(long j10, E e10) {
        int i10 = this.f5454d;
        if (i10 == 0 || j10 > this.f5452b[i10 - 1]) {
            if (this.f5451a && i10 >= this.f5452b.length) {
                h();
            }
            int i11 = this.f5454d;
            if (i11 >= this.f5452b.length) {
                int f10 = g.f(i11 + 1);
                long[] jArr = new long[f10];
                Object[] objArr = new Object[f10];
                long[] jArr2 = this.f5452b;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f5453c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f5452b = jArr;
                this.f5453c = objArr;
            }
            this.f5452b[i11] = j10;
            this.f5453c[i11] = e10;
            this.f5454d = i11 + 1;
            return;
        }
        p(j10, e10);
    }

    public void b() {
        int i10 = this.f5454d;
        Object[] objArr = this.f5453c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f5454d = 0;
        this.f5451a = false;
    }

    /* renamed from: d */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f5452b = (long[]) this.f5452b.clone();
            hVar.f5453c = (Object[]) this.f5453c.clone();
            return hVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(long j10) {
        return k(j10) >= 0;
    }

    public boolean f(E e10) {
        return l(e10) >= 0;
    }

    @Deprecated
    public void g(long j10) {
        s(j10);
    }

    @Nullable
    public E i(long j10) {
        return j(j10, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = r2.f5453c[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public E j(long r3, E r5) {
        /*
            r2 = this;
            long[] r0 = r2.f5452b
            int r1 = r2.f5454d
            int r3 = androidx.collection.g.b(r0, r1, r3)
            if (r3 < 0) goto L_0x0014
            java.lang.Object[] r4 = r2.f5453c
            r3 = r4[r3]
            java.lang.Object r4 = f5450e
            if (r3 != r4) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            return r3
        L_0x0014:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.h.j(long, java.lang.Object):java.lang.Object");
    }

    public int k(long j10) {
        if (this.f5451a) {
            h();
        }
        return g.b(this.f5452b, this.f5454d, j10);
    }

    public int l(E e10) {
        if (this.f5451a) {
            h();
        }
        for (int i10 = 0; i10 < this.f5454d; i10++) {
            if (this.f5453c[i10] == e10) {
                return i10;
            }
        }
        return -1;
    }

    public boolean n() {
        return y() == 0;
    }

    public long o(int i10) {
        if (this.f5451a) {
            h();
        }
        return this.f5452b[i10];
    }

    public void p(long j10, E e10) {
        int b10 = g.b(this.f5452b, this.f5454d, j10);
        if (b10 >= 0) {
            this.f5453c[b10] = e10;
            return;
        }
        int i10 = ~b10;
        int i11 = this.f5454d;
        if (i10 < i11) {
            Object[] objArr = this.f5453c;
            if (objArr[i10] == f5450e) {
                this.f5452b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (this.f5451a && i11 >= this.f5452b.length) {
            h();
            i10 = ~g.b(this.f5452b, this.f5454d, j10);
        }
        int i12 = this.f5454d;
        if (i12 >= this.f5452b.length) {
            int f10 = g.f(i12 + 1);
            long[] jArr = new long[f10];
            Object[] objArr2 = new Object[f10];
            long[] jArr2 = this.f5452b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f5453c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f5452b = jArr;
            this.f5453c = objArr2;
        }
        int i13 = this.f5454d;
        if (i13 - i10 != 0) {
            long[] jArr3 = this.f5452b;
            int i14 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i14, i13 - i10);
            Object[] objArr4 = this.f5453c;
            System.arraycopy(objArr4, i10, objArr4, i14, this.f5454d - i10);
        }
        this.f5452b[i10] = j10;
        this.f5453c[i10] = e10;
        this.f5454d++;
    }

    public void q(@NonNull h<? extends E> hVar) {
        int y10 = hVar.y();
        for (int i10 = 0; i10 < y10; i10++) {
            p(hVar.o(i10), hVar.z(i10));
        }
    }

    @Nullable
    public E r(long j10, E e10) {
        E i10 = i(j10);
        if (i10 == null) {
            p(j10, e10);
        }
        return i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.f5453c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.f5452b
            int r1 = r2.f5454d
            int r3 = androidx.collection.g.b(r0, r1, r3)
            if (r3 < 0) goto L_0x0017
            java.lang.Object[] r4 = r2.f5453c
            r0 = r4[r3]
            java.lang.Object r1 = f5450e
            if (r0 == r1) goto L_0x0017
            r4[r3] = r1
            r3 = 1
            r2.f5451a = r3
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.h.s(long):void");
    }

    public boolean t(long j10, Object obj) {
        int k10 = k(j10);
        if (k10 < 0) {
            return false;
        }
        Object z10 = z(k10);
        if (obj != z10 && (obj == null || !obj.equals(z10))) {
            return false;
        }
        u(k10);
        return true;
    }

    public String toString() {
        if (y() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f5454d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f5454d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(o(i10));
            sb2.append('=');
            Object z10 = z(i10);
            if (z10 != this) {
                sb2.append(z10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public void u(int i10) {
        Object[] objArr = this.f5453c;
        Object obj = objArr[i10];
        Object obj2 = f5450e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f5451a = true;
        }
    }

    @Nullable
    public E v(long j10, E e10) {
        int k10 = k(j10);
        if (k10 < 0) {
            return null;
        }
        E[] eArr = this.f5453c;
        E e11 = eArr[k10];
        eArr[k10] = e10;
        return e11;
    }

    public boolean w(long j10, E e10, E e11) {
        int k10 = k(j10);
        if (k10 < 0) {
            return false;
        }
        E e12 = this.f5453c[k10];
        if (e12 != e10 && (e10 == null || !e10.equals(e12))) {
            return false;
        }
        this.f5453c[k10] = e11;
        return true;
    }

    public void x(int i10, E e10) {
        if (this.f5451a) {
            h();
        }
        this.f5453c[i10] = e10;
    }

    public int y() {
        if (this.f5451a) {
            h();
        }
        return this.f5454d;
    }

    public E z(int i10) {
        if (this.f5451a) {
            h();
        }
        return this.f5453c[i10];
    }
}
