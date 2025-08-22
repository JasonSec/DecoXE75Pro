package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class a extends c0 implements b {

    /* renamed from: a  reason: collision with root package name */
    final n0 f95474a;

    a(n0 n0Var) {
        Y(n0Var.u());
        this.f95474a = n0Var;
    }

    private static int Y(int i10) {
        if (64 == i10) {
            return i10;
        }
        throw new IllegalArgumentException();
    }

    public static a c0(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return c0(c0.V((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to construct object from byte[]: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        n0 n0Var;
        if (c0Var instanceof a) {
            n0Var = ((a) c0Var).f95474a;
        } else if (!(c0Var instanceof n0)) {
            return false;
        } else {
            n0Var = (n0) c0Var;
        }
        return this.f95474a.T(n0Var);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        this.f95474a.K(b0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return this.f95474a.L();
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return this.f95474a.Q(z10);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new s1((n0) this.f95474a.W());
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new t2((n0) this.f95474a.X());
    }

    public int Z() {
        return this.f95474a.n();
    }

    public byte[] a0() {
        return this.f95474a.g0();
    }

    public c0 b0() throws IOException {
        return this.f95474a.d0().o();
    }

    public boolean c(int i10, int i11) {
        return this.f95474a.c(i10, i11);
    }

    public h d() throws IOException {
        return this.f95474a.d();
    }

    public c0 d0() throws IOException {
        return b0();
    }

    public c0 e0(int i10) throws IOException {
        return this.f95474a.e0(false, i10);
    }

    public h f(int i10, boolean z10) throws IOException {
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public n0 f0() {
        return this.f95474a;
    }

    public boolean g0(int i10) {
        return this.f95474a.c(64, i10);
    }

    public boolean h0() {
        return this.f95474a.n0();
    }

    public int hashCode() {
        return this.f95474a.hashCode();
    }

    public final c0 k() {
        return this;
    }

    public h m(boolean z10, int i10) throws IOException {
        return this.f95474a.m(z10, i10);
    }

    public int n() {
        return this.f95474a.n();
    }

    public o0 p(int i10, int i11) throws IOException {
        return this.f95474a.p(i10, i11);
    }

    public h readObject() throws IOException {
        return d();
    }

    public o0 t() throws IOException {
        return this.f95474a.t();
    }

    public int u() {
        return 64;
    }

    public boolean v(int i10) {
        return false;
    }
}
