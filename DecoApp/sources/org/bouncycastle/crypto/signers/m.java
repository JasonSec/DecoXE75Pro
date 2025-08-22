package org.bouncycastle.crypto.signers;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.params.s0;

public class m implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final b f67585g = new b();

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f67586h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67587i;

    /* renamed from: j  reason: collision with root package name */
    private r0 f67588j;

    /* renamed from: k  reason: collision with root package name */
    private s0 f67589k;

    private static class b extends ByteArrayOutputStream {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public synchronized byte[] a(r0 r0Var, byte[] bArr) {
            byte[] bArr2;
            bArr2 = new byte[114];
            r0Var.i(0, bArr, this.buf, 0, this.count, bArr2, 0);
            reset();
            return bArr2;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean c(s0 s0Var, byte[] bArr, byte[] bArr2) {
            if (114 != bArr2.length) {
                reset();
                return false;
            }
            boolean g02 = org.bouncycastle.math.ec.rfc8032.b.g0(bArr2, 0, s0Var.getEncoded(), 0, bArr, this.buf, 0, this.count);
            reset();
            return g02;
        }

        public synchronized void reset() {
            org.bouncycastle.util.a.e0(this.buf, 0, this.count, (byte) 0);
            this.count = 0;
        }
    }

    public m(byte[] bArr) {
        this.f67586h = org.bouncycastle.util.a.p(bArr);
    }

    public void a(boolean z10, k kVar) {
        this.f67587i = z10;
        if (z10) {
            this.f67588j = (r0) kVar;
            this.f67589k = null;
        } else {
            this.f67588j = null;
            this.f67589k = (s0) kVar;
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        s0 s0Var;
        if (!this.f67587i && (s0Var = this.f67589k) != null) {
            return this.f67585g.c(s0Var, this.f67586h, bArr);
        }
        throw new IllegalStateException("Ed448Signer not initialised for verification");
    }

    public byte[] c() {
        r0 r0Var;
        if (this.f67587i && (r0Var = this.f67588j) != null) {
            return this.f67585g.a(r0Var, this.f67586h);
        }
        throw new IllegalStateException("Ed448Signer not initialised for signature generation.");
    }

    public void reset() {
        this.f67585g.reset();
    }

    public void update(byte b10) {
        this.f67585g.write(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67585g.write(bArr, i10, i11);
    }
}
