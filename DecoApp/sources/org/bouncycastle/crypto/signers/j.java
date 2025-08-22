package org.bouncycastle.crypto.signers;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;

public class j implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final b f67571g = new b();

    /* renamed from: h  reason: collision with root package name */
    private boolean f67572h;

    /* renamed from: i  reason: collision with root package name */
    private o0 f67573i;

    /* renamed from: j  reason: collision with root package name */
    private p0 f67574j;

    private static class b extends ByteArrayOutputStream {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public synchronized byte[] a(o0 o0Var) {
            byte[] bArr;
            bArr = new byte[64];
            o0Var.i(0, (byte[]) null, this.buf, 0, this.count, bArr, 0);
            reset();
            return bArr;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean c(p0 p0Var, byte[] bArr) {
            if (64 != bArr.length) {
                reset();
                return false;
            }
            boolean q02 = org.bouncycastle.math.ec.rfc8032.a.q0(bArr, 0, p0Var.getEncoded(), 0, this.buf, 0, this.count);
            reset();
            return q02;
        }

        public synchronized void reset() {
            org.bouncycastle.util.a.e0(this.buf, 0, this.count, (byte) 0);
            this.count = 0;
        }
    }

    public void a(boolean z10, k kVar) {
        this.f67572h = z10;
        if (z10) {
            this.f67573i = (o0) kVar;
            this.f67574j = null;
        } else {
            this.f67573i = null;
            this.f67574j = (p0) kVar;
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        p0 p0Var;
        if (!this.f67572h && (p0Var = this.f67574j) != null) {
            return this.f67571g.c(p0Var, bArr);
        }
        throw new IllegalStateException("Ed25519Signer not initialised for verification");
    }

    public byte[] c() {
        o0 o0Var;
        if (this.f67572h && (o0Var = this.f67573i) != null) {
            return this.f67571g.a(o0Var);
        }
        throw new IllegalStateException("Ed25519Signer not initialised for signature generation.");
    }

    public void reset() {
        this.f67571g.reset();
    }

    public void update(byte b10) {
        this.f67571g.write(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67571g.write(bArr, i10, i11);
    }
}
