package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.d;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class a implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private final d f50501a;

    public a(d dVar) {
        this.f50501a = dVar;
    }

    public void a(k kVar) {
        k e10 = kVar instanceof n1 ? org.bouncycastle.crypto.params.d.e(((n1) kVar).a()) : kVar;
        if (e10 instanceof org.bouncycastle.crypto.params.d) {
            org.bouncycastle.crypto.params.d dVar = (org.bouncycastle.crypto.params.d) e10;
            if (dVar.d() != null) {
                this.f50501a.n(dVar);
                return;
            }
            throw new IllegalArgumentException("Blake3Mac requires a key parameter.");
        }
        throw new IllegalArgumentException("Invalid parameter passed to Blake3Mac init - " + kVar.getClass().getName());
    }

    public String b() {
        return this.f50501a.b() + "Mac";
    }

    public int c() {
        return this.f50501a.e();
    }

    public int doFinal(byte[] bArr, int i10) {
        return this.f50501a.doFinal(bArr, i10);
    }

    public void reset() {
        this.f50501a.reset();
    }

    public void update(byte b10) {
        this.f50501a.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f50501a.update(bArr, i10, i11);
    }
}
