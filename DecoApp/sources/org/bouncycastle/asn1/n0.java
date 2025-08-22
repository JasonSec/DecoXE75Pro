package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.bouncycastle.util.a;

public abstract class n0 extends c0 implements o0 {

    /* renamed from: e  reason: collision with root package name */
    private static final int f96563e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f96564f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f96565g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f96566h = 4;

    /* renamed from: a  reason: collision with root package name */
    final int f96567a;

    /* renamed from: b  reason: collision with root package name */
    final int f96568b;

    /* renamed from: c  reason: collision with root package name */
    final int f96569c;

    /* renamed from: d  reason: collision with root package name */
    final h f96570d;

    n0(int i10, int i11, int i12, h hVar) {
        if (hVar == null) {
            throw new NullPointerException("'obj' cannot be null");
        } else if (i11 == 0 || (i11 & 192) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        } else {
            this.f96567a = hVar instanceof g ? 1 : i10;
            this.f96568b = i11;
            this.f96569c = i12;
            this.f96570d = hVar;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    protected n0(boolean z10, int i10, int i11, h hVar) {
        this(z10 ? 1 : 2, i10, i11, hVar);
    }

    protected n0(boolean z10, int i10, h hVar) {
        this(z10, 128, i10, hVar);
    }

    private static n0 Y(c0 c0Var) {
        if (c0Var instanceof n0) {
            return (n0) c0Var;
        }
        throw new IllegalStateException("unexpected object: " + c0Var.getClass().getName());
    }

    static c0 Z(int i10, int i11, i iVar) {
        d3 d3Var;
        boolean z10 = true;
        if (iVar.i() != 1) {
            z10 = false;
        }
        if (z10) {
            h g10 = iVar.g(0);
        } else {
            d3Var = new d3(4, i10, i11, (h) x2.a(iVar));
        }
        return i10 != 64 ? d3Var : new t2(d3Var);
    }

    static c0 a0(int i10, int i11, i iVar) {
        n1 n1Var;
        boolean z10 = true;
        if (iVar.i() != 1) {
            z10 = false;
        }
        if (z10) {
            h g10 = iVar.g(0);
        } else {
            n1Var = new n1(4, i10, i11, (h) c1.a(iVar));
        }
        return i10 != 64 ? n1Var : new y0(n1Var);
    }

    static c0 b0(int i10, int i11, byte[] bArr) {
        d3 d3Var = new d3(4, i10, i11, (h) new f2(bArr));
        return i10 != 64 ? d3Var : new t2(d3Var);
    }

    public static n0 k0(Object obj) {
        if (obj == null || (obj instanceof n0)) {
            return (n0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof n0) {
                return (n0) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return Y(c0.V((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    public static n0 l0(n0 n0Var, boolean z10) {
        if (128 != n0Var.u()) {
            throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
        } else if (z10) {
            return n0Var.i0();
        } else {
            throw new IllegalArgumentException("this method not valid for implicitly tagged tagged objects");
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (c0Var instanceof a) {
            return c0Var.T(this);
        }
        if (!(c0Var instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) c0Var;
        if (this.f96569c != n0Var.f96569c || this.f96568b != n0Var.f96568b) {
            return false;
        }
        if (this.f96567a != n0Var.f96567a && o0() != n0Var.o0()) {
            return false;
        }
        c0 o10 = this.f96570d.o();
        c0 o11 = n0Var.f96570d.o();
        if (o10 == o11) {
            return true;
        }
        if (o0()) {
            return o10.J(o11);
        }
        try {
            return a.g(getEncoded(), n0Var.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new n2(this.f96567a, this.f96568b, this.f96569c, this.f96570d);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new d3(this.f96567a, this.f96568b, this.f96569c, this.f96570d);
    }

    public boolean c(int i10, int i11) {
        return this.f96568b == i10 && this.f96569c == i11;
    }

    /* access modifiers changed from: package-private */
    public abstract String c0();

    public h d() throws IOException {
        return h0();
    }

    public w d0() {
        h hVar = this.f96570d;
        return hVar instanceof w ? (w) hVar : hVar.o();
    }

    public c0 e0(boolean z10, int i10) {
        t0 a10 = u0.a(i10);
        if (a10 != null) {
            return f0(z10, a10);
        }
        throw new IllegalArgumentException("unsupported UNIVERSAL tag number: " + i10);
    }

    public h f(int i10, boolean z10) throws IOException {
        if (128 == u()) {
            return m(z10, i10);
        }
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    /* access modifiers changed from: package-private */
    public c0 f0(boolean z10, t0 t0Var) {
        if (z10) {
            if (o0()) {
                return t0Var.b(this.f96570d.o());
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        } else if (1 != this.f96567a) {
            c0 o10 = this.f96570d.o();
            int i10 = this.f96567a;
            return i10 != 3 ? i10 != 4 ? t0Var.b(o10) : o10 instanceof f0 ? t0Var.d((f0) o10) : t0Var.e((f2) o10) : t0Var.d(q0(o10));
        } else {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] g0() {
        try {
            byte[] G = this.f96570d.o().G(c0());
            if (o0()) {
                return G;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(G);
            s.x(byteArrayInputStream, byteArrayInputStream.read());
            int q10 = s.q(byteArrayInputStream, byteArrayInputStream.available(), false);
            int available = byteArrayInputStream.available();
            int i10 = q10 < 0 ? available - 2 : available;
            if (i10 >= 0) {
                byte[] bArr = new byte[i10];
                System.arraycopy(G, G.length - available, bArr, 0, i10);
                return bArr;
            }
            throw new ASN1ParsingException("failed to get contents");
        } catch (IOException e10) {
            throw new ASN1ParsingException("failed to get contents", e10);
        }
    }

    public w h0() {
        if (o0()) {
            h hVar = this.f96570d;
            return hVar instanceof w ? (w) hVar : hVar.o();
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public int hashCode() {
        return (((this.f96568b * 7919) ^ this.f96569c) ^ (o0() ? 15 : 240)) ^ this.f96570d.o().hashCode();
    }

    public n0 i0() {
        if (o0()) {
            return Y(this.f96570d.o());
        }
        throw new IllegalStateException("object implicit - explicit expected.");
    }

    public n0 j0(int i10, int i11) {
        if (i10 == 0 || (i10 & 192) != i10) {
            throw new IllegalArgumentException("invalid base tag class: " + i10);
        }
        int i12 = this.f96567a;
        if (i12 != 1) {
            return i12 != 2 ? r0(i10, i11) : v0.a(Y(this.f96570d.o()), i10, i11);
        }
        throw new IllegalStateException("object explicit - implicit expected.");
    }

    public final c0 k() {
        return this;
    }

    public h m(boolean z10, int i10) throws IOException {
        c0 e02 = e0(z10, i10);
        return i10 != 3 ? i10 != 4 ? i10 != 16 ? i10 != 17 ? e02 : ((h0) e02).e0() : ((f0) e02).e0() : ((z) e02).c0() : ((d) e02).g0();
    }

    public c0 m0() {
        if (128 == u()) {
            return this.f96570d.o();
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public int n() {
        return this.f96569c;
    }

    /* access modifiers changed from: package-private */
    public boolean n0() {
        return L();
    }

    public boolean o0() {
        int i10 = this.f96567a;
        return i10 == 1 || i10 == 3;
    }

    public o0 p(int i10, int i11) throws IOException {
        return j0(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public boolean p0() {
        int i10 = this.f96567a;
        return i10 == 3 || i10 == 4;
    }

    /* access modifiers changed from: package-private */
    public abstract f0 q0(c0 c0Var);

    /* access modifiers changed from: package-private */
    public abstract n0 r0(int i10, int i11);

    public o0 t() throws IOException {
        return i0();
    }

    public String toString() {
        return v0.k(this.f96568b, this.f96569c) + this.f96570d;
    }

    public int u() {
        return this.f96568b;
    }

    public boolean v(int i10) {
        return this.f96568b == 128 && this.f96569c == i10;
    }
}
