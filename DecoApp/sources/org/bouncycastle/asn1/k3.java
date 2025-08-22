package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

class k3 extends f0 {

    /* renamed from: c  reason: collision with root package name */
    private byte[] f96502c;

    k3(byte[] bArr) throws IOException {
        if (bArr != null) {
            this.f96502c = bArr;
            return;
        }
        throw new NullPointerException("'encoded' cannot be null");
    }

    private synchronized void l0() {
        if (this.f96502c != null) {
            s sVar = new s(this.f96502c, true);
            try {
                i z10 = sVar.z();
                sVar.close();
                this.f96351a = z10.j();
                this.f96502c = null;
            } catch (IOException e10) {
                throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
            }
        }
    }

    private synchronized byte[] m0() {
        return this.f96502c;
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        byte[] m02 = m0();
        if (m02 != null) {
            b0Var.r(z10, 48, m02);
        } else {
            super.X().K(b0Var, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        byte[] m02 = m0();
        return m02 != null ? b0.i(z10, m02.length) : super.X().Q(z10);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        l0();
        return super.W();
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        l0();
        return super.X();
    }

    public h c0(int i10) {
        l0();
        return super.c0(i10);
    }

    public Enumeration d0() {
        byte[] m02 = m0();
        return m02 != null ? new j3(m02) : super.d0();
    }

    /* access modifiers changed from: package-private */
    public d f0() {
        return ((f0) X()).f0();
    }

    /* access modifiers changed from: package-private */
    public l g0() {
        return ((f0) X()).g0();
    }

    /* access modifiers changed from: package-private */
    public z h0() {
        return ((f0) X()).h0();
    }

    public int hashCode() {
        l0();
        return super.hashCode();
    }

    /* access modifiers changed from: package-private */
    public h0 i0() {
        return ((f0) X()).i0();
    }

    public Iterator<h> iterator() {
        l0();
        return super.iterator();
    }

    public h[] j0() {
        l0();
        return super.j0();
    }

    /* access modifiers changed from: package-private */
    public h[] k0() {
        l0();
        return super.k0();
    }

    public int size() {
        l0();
        return super.size();
    }
}
