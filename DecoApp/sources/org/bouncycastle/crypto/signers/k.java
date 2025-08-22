package org.bouncycastle.crypto.signers;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;

public class k implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final b f67575g = new b();

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f67576h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67577i;

    /* renamed from: j  reason: collision with root package name */
    private o0 f67578j;

    /* renamed from: k  reason: collision with root package name */
    private p0 f67579k;

    private static class b extends ByteArrayOutputStream {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public synchronized byte[] a(o0 o0Var, byte[] bArr) {
            byte[] bArr2;
            bArr2 = new byte[64];
            o0Var.i(1, bArr, this.buf, 0, this.count, bArr2, 0);
            reset();
            return bArr2;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean c(p0 p0Var, byte[] bArr, byte[] bArr2) {
            if (64 != bArr2.length) {
                reset();
                return false;
            }
            boolean r02 = org.bouncycastle.math.ec.rfc8032.a.r0(bArr2, 0, p0Var.getEncoded(), 0, bArr, this.buf, 0, this.count);
            reset();
            return r02;
        }

        public synchronized void reset() {
            org.bouncycastle.util.a.e0(this.buf, 0, this.count, (byte) 0);
            this.count = 0;
        }
    }

    public k(byte[] bArr) {
        this.f67576h = org.bouncycastle.util.a.p(bArr);
    }

    public void a(boolean z10, org.bouncycastle.crypto.k kVar) {
        this.f67577i = z10;
        if (z10) {
            this.f67578j = (o0) kVar;
            this.f67579k = null;
        } else {
            this.f67578j = null;
            this.f67579k = (p0) kVar;
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        p0 p0Var;
        if (!this.f67577i && (p0Var = this.f67579k) != null) {
            return this.f67575g.c(p0Var, this.f67576h, bArr);
        }
        throw new IllegalStateException("Ed25519ctxSigner not initialised for verification");
    }

    public byte[] c() {
        o0 o0Var;
        if (this.f67577i && (o0Var = this.f67578j) != null) {
            return this.f67575g.a(o0Var, this.f67576h);
        }
        throw new IllegalStateException("Ed25519ctxSigner not initialised for signature generation.");
    }

    public void reset() {
        this.f67575g.reset();
    }

    public void update(byte b10) {
        this.f67575g.write(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67575g.write(bArr, i10, i11);
    }
}
