package org.bouncycastle.crypto.agreement;

import org.bouncycastle.crypto.d0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.p2;
import org.bouncycastle.crypto.params.q2;

public final class n implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private p2 f34124a;

    public void a(k kVar) {
        this.f34124a = (p2) kVar;
    }

    public void b(k kVar, byte[] bArr, int i10) {
        this.f34124a.h((q2) kVar, bArr, i10);
    }

    public int c() {
        return 56;
    }
}
