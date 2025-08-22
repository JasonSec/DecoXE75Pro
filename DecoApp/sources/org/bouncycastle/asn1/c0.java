package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public abstract class c0 extends w {
    c0() {
    }

    public static c0 V(byte[] bArr) throws IOException {
        s sVar = new s(bArr);
        try {
            c0 r10 = sVar.r();
            if (sVar.available() == 0) {
                return r10;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public void E(OutputStream outputStream, String str) throws IOException {
        b0 c10 = b0.c(outputStream, str);
        c10.z(this, true);
        c10.e();
    }

    /* access modifiers changed from: package-private */
    public abstract boolean J(c0 c0Var);

    /* access modifiers changed from: package-private */
    public abstract void K(b0 b0Var, boolean z10) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract boolean L();

    /* access modifiers changed from: package-private */
    public abstract int Q(boolean z10) throws IOException;

    public final boolean S(h hVar) {
        return this == hVar || (hVar != null && J(hVar.o()));
    }

    public final boolean T(c0 c0Var) {
        return this == c0Var || J(c0Var);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && J(((h) obj).o());
    }

    public abstract int hashCode();

    public final c0 o() {
        return this;
    }

    public void w(OutputStream outputStream) throws IOException {
        b0 b10 = b0.b(outputStream);
        b10.z(this, true);
        b10.e();
    }
}
