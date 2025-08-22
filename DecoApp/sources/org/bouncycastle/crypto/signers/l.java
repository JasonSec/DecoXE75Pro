package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.rfc8032.a;

public class l implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final s f67580g = a.i();

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f67581h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67582i;

    /* renamed from: j  reason: collision with root package name */
    private o0 f67583j;

    /* renamed from: k  reason: collision with root package name */
    private p0 f67584k;

    public l(byte[] bArr) {
        this.f67581h = org.bouncycastle.util.a.p(bArr);
    }

    public void a(boolean z10, k kVar) {
        this.f67582i = z10;
        if (z10) {
            this.f67583j = (o0) kVar;
            this.f67584k = null;
        } else {
            this.f67583j = null;
            this.f67584k = (p0) kVar;
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        p0 p0Var;
        if (this.f67582i || (p0Var = this.f67584k) == null) {
            throw new IllegalStateException("Ed25519phSigner not initialised for verification");
        } else if (64 != bArr.length) {
            this.f67580g.reset();
            return false;
        } else {
            return a.s0(bArr, 0, p0Var.getEncoded(), 0, this.f67581h, this.f67580g);
        }
    }

    public byte[] c() {
        if (!this.f67582i || this.f67583j == null) {
            throw new IllegalStateException("Ed25519phSigner not initialised for signature generation.");
        }
        byte[] bArr = new byte[64];
        if (64 == this.f67580g.doFinal(bArr, 0)) {
            byte[] bArr2 = new byte[64];
            this.f67583j.i(2, this.f67581h, bArr, 0, 64, bArr2, 0);
            return bArr2;
        }
        throw new IllegalStateException("Prehash digest failed");
    }

    public void reset() {
        this.f67580g.reset();
    }

    public void update(byte b10) {
        this.f67580g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67580g.update(bArr, i10, i11);
    }
}
