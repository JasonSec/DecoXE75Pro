package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class m<E> implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f5486e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f5487a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f5488b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f5489c;

    /* renamed from: d  reason: collision with root package name */
    private int f5490d;

    public m() {
        this(10);
    }

    public m(int i10) {
        this.f5487a = false;
        if (i10 == 0) {
            this.f5488b = g.f5447a;
            this.f5489c = g.f5449c;
            return;
        }
        int e10 = g.e(i10);
        this.f5488b = new int[e10];
        this.f5489c = new Object[e10];
    }

    private void h() {
        int i10 = this.f5490d;
        int[] iArr = this.f5488b;
        Object[] objArr = this.f5489c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f5486e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f5487a = false;
        this.f5490d = i11;
    }

    public E A(int i10) {
        if (this.f5487a) {
            h();
        }
        return this.f5489c[i10];
    }

    public void a(int i10, E e10) {
        int i11 = this.f5490d;
        if (i11 == 0 || i10 > this.f5488b[i11 - 1]) {
            if (this.f5487a && i11 >= this.f5488b.length) {
                h();
            }
            int i12 = this.f5490d;
            if (i12 >= this.f5488b.length) {
                int e11 = g.e(i12 + 1);
                int[] iArr = new int[e11];
                Object[] objArr = new Object[e11];
                int[] iArr2 = this.f5488b;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f5489c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f5488b = iArr;
                this.f5489c = objArr;
            }
            this.f5488b[i12] = i10;
            this.f5489c[i12] = e10;
            this.f5490d = i12 + 1;
            return;
        }
        p(i10, e10);
    }

    public void b() {
        int i10 = this.f5490d;
        Object[] objArr = this.f5489c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f5490d = 0;
        this.f5487a = false;
    }

    /* renamed from: d */
    public m<E> clone() {
        try {
            m<E> mVar = (m) super.clone();
            mVar.f5488b = (int[]) this.f5488b.clone();
            mVar.f5489c = (Object[]) this.f5489c.clone();
            return mVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean e(int i10) {
        return k(i10) >= 0;
    }

    public boolean f(E e10) {
        return l(e10) >= 0;
    }

    @Deprecated
    public void g(int i10) {
        s(i10);
    }

    @Nullable
    public E i(int i10) {
        return j(i10, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = r2.f5489c[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public E j(int r3, E r4) {
        /*
            r2 = this;
            int[] r0 = r2.f5488b
            int r1 = r2.f5490d
            int r3 = androidx.collection.g.a(r0, r1, r3)
            if (r3 < 0) goto L_0x0014
            java.lang.Object[] r0 = r2.f5489c
            r3 = r0[r3]
            java.lang.Object r0 = f5486e
            if (r3 != r0) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            return r3
        L_0x0014:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.m.j(int, java.lang.Object):java.lang.Object");
    }

    public int k(int i10) {
        if (this.f5487a) {
            h();
        }
        return g.a(this.f5488b, this.f5490d, i10);
    }

    public int l(E e10) {
        if (this.f5487a) {
            h();
        }
        for (int i10 = 0; i10 < this.f5490d; i10++) {
            if (this.f5489c[i10] == e10) {
                return i10;
            }
        }
        return -1;
    }

    public boolean n() {
        return z() == 0;
    }

    public int o(int i10) {
        if (this.f5487a) {
            h();
        }
        return this.f5488b[i10];
    }

    public void p(int i10, E e10) {
        int a10 = g.a(this.f5488b, this.f5490d, i10);
        if (a10 >= 0) {
            this.f5489c[a10] = e10;
            return;
        }
        int i11 = ~a10;
        int i12 = this.f5490d;
        if (i11 < i12) {
            Object[] objArr = this.f5489c;
            if (objArr[i11] == f5486e) {
                this.f5488b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f5487a && i12 >= this.f5488b.length) {
            h();
            i11 = ~g.a(this.f5488b, this.f5490d, i10);
        }
        int i13 = this.f5490d;
        if (i13 >= this.f5488b.length) {
            int e11 = g.e(i13 + 1);
            int[] iArr = new int[e11];
            Object[] objArr2 = new Object[e11];
            int[] iArr2 = this.f5488b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f5489c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f5488b = iArr;
            this.f5489c = objArr2;
        }
        int i14 = this.f5490d;
        if (i14 - i11 != 0) {
            int[] iArr3 = this.f5488b;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr4 = this.f5489c;
            System.arraycopy(objArr4, i11, objArr4, i15, this.f5490d - i11);
        }
        this.f5488b[i11] = i10;
        this.f5489c[i11] = e10;
        this.f5490d++;
    }

    public void q(@NonNull m<? extends E> mVar) {
        int z10 = mVar.z();
        for (int i10 = 0; i10 < z10; i10++) {
            p(mVar.o(i10), mVar.A(i10));
        }
    }

    @Nullable
    public E r(int i10, E e10) {
        E i11 = i(i10);
        if (i11 == null) {
            p(i10, e10);
        }
        return i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r3.f5489c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(int r4) {
        /*
            r3 = this;
            int[] r0 = r3.f5488b
            int r1 = r3.f5490d
            int r4 = androidx.collection.g.a(r0, r1, r4)
            if (r4 < 0) goto L_0x0017
            java.lang.Object[] r0 = r3.f5489c
            r1 = r0[r4]
            java.lang.Object r2 = f5486e
            if (r1 == r2) goto L_0x0017
            r0[r4] = r2
            r4 = 1
            r3.f5487a = r4
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.m.s(int):void");
    }

    public boolean t(int i10, Object obj) {
        int k10 = k(i10);
        if (k10 < 0) {
            return false;
        }
        Object A = A(k10);
        if (obj != A && (obj == null || !obj.equals(A))) {
            return false;
        }
        u(k10);
        return true;
    }

    public String toString() {
        if (z() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f5490d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f5490d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(o(i10));
            sb2.append('=');
            Object A = A(i10);
            if (A != this) {
                sb2.append(A);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public void u(int i10) {
        Object[] objArr = this.f5489c;
        Object obj = objArr[i10];
        Object obj2 = f5486e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f5487a = true;
        }
    }

    public void v(int i10, int i11) {
        int min = Math.min(this.f5490d, i11 + i10);
        while (i10 < min) {
            u(i10);
            i10++;
        }
    }

    @Nullable
    public E w(int i10, E e10) {
        int k10 = k(i10);
        if (k10 < 0) {
            return null;
        }
        E[] eArr = this.f5489c;
        E e11 = eArr[k10];
        eArr[k10] = e10;
        return e11;
    }

    public boolean x(int i10, E e10, E e11) {
        int k10 = k(i10);
        if (k10 < 0) {
            return false;
        }
        E e12 = this.f5489c[k10];
        if (e12 != e10 && (e10 == null || !e10.equals(e12))) {
            return false;
        }
        this.f5489c[k10] = e11;
        return true;
    }

    public void y(int i10, E e10) {
        if (this.f5487a) {
            h();
        }
        this.f5489c[i10] = e10;
    }

    public int z() {
        if (this.f5487a) {
            h();
        }
        return this.f5490d;
    }
}
