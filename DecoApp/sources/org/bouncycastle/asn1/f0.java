package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.bouncycastle.util.a;
import org.bouncycastle.util.k;

public abstract class f0 extends c0 implements k<h> {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96350b = new a(f0.class, 16);

    /* renamed from: a  reason: collision with root package name */
    h[] f96351a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return f0Var;
        }
    }

    class b implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        private int f96352j0 = 0;

        b() {
        }

        public boolean hasMoreElements() {
            return this.f96352j0 < f0.this.f96351a.length;
        }

        public Object nextElement() {
            int i10 = this.f96352j0;
            h[] hVarArr = f0.this.f96351a;
            if (i10 < hVarArr.length) {
                this.f96352j0 = i10 + 1;
                return hVarArr[i10];
            }
            throw new NoSuchElementException();
        }
    }

    class c implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private int f96354a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f96355b;

        c(int i10) {
            this.f96355b = i10;
        }

        public c0 k() {
            return f0.this;
        }

        public c0 o() {
            return f0.this;
        }

        public h readObject() throws IOException {
            int i10 = this.f96355b;
            int i11 = this.f96354a;
            if (i10 == i11) {
                return null;
            }
            h[] hVarArr = f0.this.f96351a;
            this.f96354a = i11 + 1;
            h hVar = hVarArr[i11];
            return hVar instanceof f0 ? ((f0) hVar).e0() : hVar instanceof h0 ? ((h0) hVar).e0() : hVar;
        }
    }

    protected f0() {
        this.f96351a = i.f96421d;
    }

    protected f0(h hVar) {
        if (hVar != null) {
            this.f96351a = new h[]{hVar};
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    protected f0(i iVar) {
        if (iVar != null) {
            this.f96351a = iVar.j();
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    protected f0(h[] hVarArr) {
        if (!org.bouncycastle.util.a.E0(hVarArr)) {
            this.f96351a = i.d(hVarArr);
            return;
        }
        throw new NullPointerException("'elements' cannot be null, or contain null");
    }

    f0(h[] hVarArr, boolean z10) {
        this.f96351a = z10 ? i.d(hVarArr) : hVarArr;
    }

    public static f0 a0(Object obj) {
        if (obj == null || (obj instanceof f0)) {
            return (f0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof f0) {
                return (f0) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (f0) f96350b.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static f0 b0(n0 n0Var, boolean z10) {
        return (f0) f96350b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) c0Var;
        int size = size();
        if (f0Var.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            c0 o10 = this.f96351a[i10].o();
            c0 o11 = f0Var.f96351a[i10].o();
            if (o10 != o11 && !o10.J(o11)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new j2(this.f96351a, false);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new z2(this.f96351a, false);
    }

    /* access modifiers changed from: package-private */
    public d[] Y() {
        int size = size();
        d[] dVarArr = new d[size];
        for (int i10 = 0; i10 < size; i10++) {
            dVarArr[i10] = d.b0(this.f96351a[i10]);
        }
        return dVarArr;
    }

    /* access modifiers changed from: package-private */
    public z[] Z() {
        int size = size();
        z[] zVarArr = new z[size];
        for (int i10 = 0; i10 < size; i10++) {
            zVarArr[i10] = z.Z(this.f96351a[i10]);
        }
        return zVarArr;
    }

    public h c0(int i10) {
        return this.f96351a[i10];
    }

    public Enumeration d0() {
        return new b();
    }

    public g0 e0() {
        return new c(size());
    }

    /* access modifiers changed from: package-private */
    public abstract d f0();

    /* access modifiers changed from: package-private */
    public abstract l g0();

    /* access modifiers changed from: package-private */
    public abstract z h0();

    public int hashCode() {
        int length = this.f96351a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ this.f96351a[length].o().hashCode();
        }
    }

    /* access modifiers changed from: package-private */
    public abstract h0 i0();

    public Iterator<h> iterator() {
        return new a.C0693a(this.f96351a);
    }

    public h[] j0() {
        return i.d(this.f96351a);
    }

    /* access modifiers changed from: package-private */
    public h[] k0() {
        return this.f96351a;
    }

    public int size() {
        return this.f96351a.length;
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.f96351a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }
}
