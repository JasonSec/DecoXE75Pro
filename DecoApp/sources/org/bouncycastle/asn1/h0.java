package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.bouncycastle.util.a;
import org.bouncycastle.util.k;

public abstract class h0 extends c0 implements k<h> {

    /* renamed from: c  reason: collision with root package name */
    static final t0 f96413c = new a(h0.class, 17);

    /* renamed from: a  reason: collision with root package name */
    protected final h[] f96414a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f96415b;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return f0Var.i0();
        }
    }

    class b implements Enumeration {

        /* renamed from: j0  reason: collision with root package name */
        private int f96416j0 = 0;

        b() {
        }

        public boolean hasMoreElements() {
            return this.f96416j0 < h0.this.f96414a.length;
        }

        public Object nextElement() {
            int i10 = this.f96416j0;
            h[] hVarArr = h0.this.f96414a;
            if (i10 < hVarArr.length) {
                this.f96416j0 = i10 + 1;
                return hVarArr[i10];
            }
            throw new NoSuchElementException();
        }
    }

    class c implements i0 {

        /* renamed from: a  reason: collision with root package name */
        private int f96418a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f96419b;

        c(int i10) {
            this.f96419b = i10;
        }

        public c0 k() {
            return h0.this;
        }

        public c0 o() {
            return h0.this;
        }

        public h readObject() throws IOException {
            int i10 = this.f96419b;
            int i11 = this.f96418a;
            if (i10 == i11) {
                return null;
            }
            h[] hVarArr = h0.this.f96414a;
            this.f96418a = i11 + 1;
            h hVar = hVarArr[i11];
            return hVar instanceof f0 ? ((f0) hVar).e0() : hVar instanceof h0 ? ((h0) hVar).e0() : hVar;
        }
    }

    protected h0() {
        this.f96414a = i.f96421d;
        this.f96415b = true;
    }

    protected h0(h hVar) {
        if (hVar != null) {
            this.f96414a = new h[]{hVar};
            this.f96415b = true;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    protected h0(i iVar, boolean z10) {
        h[] hVarArr;
        if (iVar != null) {
            if (!z10 || iVar.i() < 2) {
                hVarArr = iVar.j();
            } else {
                hVarArr = iVar.e();
                f0(hVarArr);
            }
            this.f96414a = hVarArr;
            this.f96415b = z10 || hVarArr.length < 2;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    h0(boolean z10, h[] hVarArr) {
        this.f96414a = hVarArr;
        this.f96415b = z10 || hVarArr.length < 2;
    }

    protected h0(h[] hVarArr, boolean z10) {
        if (!org.bouncycastle.util.a.E0(hVarArr)) {
            h[] d10 = i.d(hVarArr);
            if (z10 && d10.length >= 2) {
                f0(d10);
            }
            this.f96414a = d10;
            this.f96415b = z10 || d10.length < 2;
            return;
        }
        throw new NullPointerException("'elements' cannot be null, or contain null");
    }

    private static byte[] Y(h hVar) {
        try {
            return hVar.o().G(j.f96487a);
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static h0 Z(Object obj) {
        if (obj == null || (obj instanceof h0)) {
            return (h0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof h0) {
                return (h0) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (h0) f96413c.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static h0 a0(n0 n0Var, boolean z10) {
        return (h0) f96413c.f(n0Var, z10);
    }

    private static boolean d0(byte[] bArr, byte[] bArr2) {
        byte b10 = bArr[0] & -33;
        byte b11 = bArr2[0] & -33;
        if (b10 != b11) {
            return b10 < b11;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i10 = 1; i10 < min; i10++) {
            byte b12 = bArr[i10];
            byte b13 = bArr2[i10];
            if (b12 != b13) {
                return (b12 & 255) < (b13 & 255);
            }
        }
        return (bArr[min] & 255) <= (bArr2[min] & 255);
    }

    private static void f0(h[] hVarArr) {
        int length = hVarArr.length;
        if (length >= 2) {
            h hVar = hVarArr[0];
            h hVar2 = hVarArr[1];
            byte[] Y = Y(hVar);
            byte[] Y2 = Y(hVar2);
            if (d0(Y2, Y)) {
                h hVar3 = hVar2;
                hVar2 = hVar;
                hVar = hVar3;
                byte[] bArr = Y2;
                Y2 = Y;
                Y = bArr;
            }
            for (int i10 = 2; i10 < length; i10++) {
                h hVar4 = hVarArr[i10];
                byte[] Y3 = Y(hVar4);
                if (d0(Y2, Y3)) {
                    hVarArr[i10 - 2] = hVar;
                    hVar = hVar2;
                    Y = Y2;
                    hVar2 = hVar4;
                    Y2 = Y3;
                } else if (d0(Y, Y3)) {
                    hVarArr[i10 - 2] = hVar;
                    hVar = hVar4;
                    Y = Y3;
                } else {
                    int i11 = i10 - 1;
                    while (true) {
                        i11--;
                        if (i11 <= 0) {
                            break;
                        }
                        h hVar5 = hVarArr[i11 - 1];
                        if (d0(Y(hVar5), Y3)) {
                            break;
                        }
                        hVarArr[i11] = hVar5;
                    }
                    hVarArr[i11] = hVar4;
                }
            }
            hVarArr[length - 2] = hVar;
            hVarArr[length - 1] = hVar2;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) c0Var;
        int size = size();
        if (h0Var.size() != size) {
            return false;
        }
        l2 l2Var = (l2) W();
        l2 l2Var2 = (l2) h0Var.W();
        for (int i10 = 0; i10 < size; i10++) {
            c0 o10 = l2Var.f96414a[i10].o();
            c0 o11 = l2Var2.f96414a[i10].o();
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
        h[] hVarArr;
        if (this.f96415b) {
            hVarArr = this.f96414a;
        } else {
            hVarArr = (h[]) this.f96414a.clone();
            f0(hVarArr);
        }
        return new l2(true, hVarArr);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new b3(this.f96415b, this.f96414a);
    }

    public h b0(int i10) {
        return this.f96414a[i10];
    }

    public Enumeration c0() {
        return new b();
    }

    public i0 e0() {
        return new c(size());
    }

    public h[] g0() {
        return i.d(this.f96414a);
    }

    public int hashCode() {
        int length = this.f96414a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 += this.f96414a[length].o().hashCode();
        }
    }

    public Iterator<h> iterator() {
        return new a.C0693a(g0());
    }

    public int size() {
        return this.f96414a.length;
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
            stringBuffer.append(this.f96414a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }
}
