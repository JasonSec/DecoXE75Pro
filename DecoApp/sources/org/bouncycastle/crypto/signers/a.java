package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.o;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;

public class a implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final o f67536g;

    /* renamed from: h  reason: collision with root package name */
    private final s f67537h;

    /* renamed from: i  reason: collision with root package name */
    private final b f67538i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f67539j;

    public a(o oVar, s sVar) {
        this.f67536g = oVar;
        this.f67537h = sVar;
        this.f67538i = z.f67686a;
    }

    public a(p pVar, s sVar, b bVar) {
        this.f67536g = pVar;
        this.f67537h = sVar;
        this.f67538i = bVar;
    }

    public void a(boolean z10, k kVar) {
        this.f67539j = z10;
        c cVar = kVar instanceof w1 ? (c) ((w1) kVar).a() : (c) kVar;
        if (z10 && !cVar.e()) {
            throw new IllegalArgumentException("Signing Requires Private Key.");
        } else if (z10 || !cVar.e()) {
            reset();
            this.f67536g.a(z10, kVar);
        } else {
            throw new IllegalArgumentException("Verification Requires Public Key.");
        }
    }

    public boolean b(byte[] bArr) {
        if (!this.f67539j) {
            byte[] bArr2 = new byte[this.f67537h.e()];
            this.f67537h.doFinal(bArr2, 0);
            try {
                BigInteger[] a10 = this.f67538i.a(g(), bArr);
                return this.f67536g.c(bArr2, a10[0], a10[1]);
            } catch (Exception unused) {
                return false;
            }
        } else {
            throw new IllegalStateException("DSADigestSigner not initialised for verification");
        }
    }

    public byte[] c() {
        if (this.f67539j) {
            byte[] bArr = new byte[this.f67537h.e()];
            this.f67537h.doFinal(bArr, 0);
            BigInteger[] b10 = this.f67536g.b(bArr);
            try {
                return this.f67538i.b(g(), b10[0], b10[1]);
            } catch (Exception unused) {
                throw new IllegalStateException("unable to encode signature");
            }
        } else {
            throw new IllegalStateException("DSADigestSigner not initialised for signature generation.");
        }
    }

    /* access modifiers changed from: protected */
    public BigInteger g() {
        o oVar = this.f67536g;
        if (oVar instanceof p) {
            return ((p) oVar).getOrder();
        }
        return null;
    }

    public void reset() {
        this.f67537h.reset();
    }

    public void update(byte b10) {
        this.f67537h.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67537h.update(bArr, i10, i11);
    }
}
