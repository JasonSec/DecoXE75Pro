package zo;

import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;

public class a implements e0 {

    /* renamed from: g  reason: collision with root package name */
    private final s f104584g;

    /* renamed from: h  reason: collision with root package name */
    private final f f104585h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f104586i;

    public a(f fVar, s sVar) {
        this.f104585h = fVar;
        this.f104584g = sVar;
    }

    public void a(boolean z10, k kVar) {
        this.f104586i = z10;
        c cVar = kVar instanceof w1 ? (c) ((w1) kVar).a() : (c) kVar;
        if (z10 && !cVar.e()) {
            throw new IllegalArgumentException("Signing Requires Private Key.");
        } else if (z10 || !cVar.e()) {
            reset();
            this.f104585h.a(z10, kVar);
        } else {
            throw new IllegalArgumentException("Verification Requires Public Key.");
        }
    }

    public boolean b(byte[] bArr) {
        if (!this.f104586i) {
            byte[] bArr2 = new byte[this.f104584g.e()];
            this.f104584g.doFinal(bArr2, 0);
            return this.f104585h.d(bArr2, bArr);
        }
        throw new IllegalStateException("DigestingMessageSigner not initialised for verification");
    }

    public byte[] c() {
        if (this.f104586i) {
            byte[] bArr = new byte[this.f104584g.e()];
            this.f104584g.doFinal(bArr, 0);
            return this.f104585h.b(bArr);
        }
        throw new IllegalStateException("DigestingMessageSigner not initialised for signature generation.");
    }

    public void reset() {
        this.f104584g.reset();
    }

    public void update(byte b10) {
        this.f104584g.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f104584g.update(bArr, i10, i11);
    }
}
