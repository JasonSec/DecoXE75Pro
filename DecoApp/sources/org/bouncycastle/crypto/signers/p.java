package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;

public class p implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final b f67597g;

    /* renamed from: h  reason: collision with root package name */
    private final s f67598h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f67599i;

    public p(b bVar, s sVar) {
        this.f67597g = bVar;
        this.f67598h = sVar;
    }

    public void a(boolean z10, k kVar) {
        this.f67599i = z10;
        c cVar = kVar instanceof w1 ? (c) ((w1) kVar).a() : (c) kVar;
        if (z10 && !cVar.e()) {
            throw new IllegalArgumentException("signing requires private key");
        } else if (z10 || !cVar.e()) {
            reset();
            this.f67597g.a(z10, kVar);
        } else {
            throw new IllegalArgumentException("verification requires public key");
        }
    }

    public boolean b(byte[] bArr) {
        if (!this.f67599i) {
            int e10 = this.f67598h.e();
            byte[] bArr2 = new byte[e10];
            this.f67598h.doFinal(bArr2, 0);
            try {
                byte[] d10 = this.f67597g.d(bArr, 0, bArr.length);
                if (d10.length < e10) {
                    byte[] bArr3 = new byte[e10];
                    System.arraycopy(d10, 0, bArr3, e10 - d10.length, d10.length);
                    d10 = bArr3;
                }
                return a.I(d10, bArr2);
            } catch (Exception unused) {
                return false;
            }
        } else {
            throw new IllegalStateException("GenericSigner not initialised for verification");
        }
    }

    public byte[] c() throws CryptoException, DataLengthException {
        if (this.f67599i) {
            int e10 = this.f67598h.e();
            byte[] bArr = new byte[e10];
            this.f67598h.doFinal(bArr, 0);
            return this.f67597g.d(bArr, 0, e10);
        }
        throw new IllegalStateException("GenericSigner not initialised for signature generation.");
    }

    public void reset() {
        this.f67598h.reset();
    }

    public void update(byte b10) {
        this.f67598h.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67598h.update(bArr, i10, i11);
    }
}
