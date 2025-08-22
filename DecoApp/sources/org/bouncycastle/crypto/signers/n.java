package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.math.ec.rfc8032.b;
import org.bouncycastle.util.a;

public class n implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final m0 f67590g = b.h();

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f67591h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67592i;

    /* renamed from: j  reason: collision with root package name */
    private r0 f67593j;

    /* renamed from: k  reason: collision with root package name */
    private s0 f67594k;

    public n(byte[] bArr) {
        this.f67591h = a.p(bArr);
    }

    public void a(boolean z10, k kVar) {
        this.f67592i = z10;
        if (z10) {
            this.f67593j = (r0) kVar;
            this.f67594k = null;
        } else {
            this.f67593j = null;
            this.f67594k = (s0) kVar;
        }
        reset();
    }

    public boolean b(byte[] bArr) {
        s0 s0Var;
        if (this.f67592i || (s0Var = this.f67594k) == null) {
            throw new IllegalStateException("Ed448phSigner not initialised for verification");
        } else if (114 != bArr.length) {
            this.f67590g.reset();
            return false;
        } else {
            return b.h0(bArr, 0, s0Var.getEncoded(), 0, this.f67591h, this.f67590g);
        }
    }

    public byte[] c() {
        if (!this.f67592i || this.f67593j == null) {
            throw new IllegalStateException("Ed448phSigner not initialised for signature generation.");
        }
        byte[] bArr = new byte[64];
        if (64 == this.f67590g.g(bArr, 0, 64)) {
            byte[] bArr2 = new byte[114];
            this.f67593j.i(1, this.f67591h, bArr, 0, 64, bArr2, 0);
            return bArr2;
        }
        throw new IllegalStateException("Prehash digest failed");
    }

    public void reset() {
        this.f67590g.reset();
    }

    public void update(byte b10) {
        this.f67590g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67590g.update(bArr, i10, i11);
    }
}
