package org.bouncycastle.crypto.agreement;

import org.bouncycastle.crypto.d0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.params.n2;

public final class m implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private m2 f34123a;

    public void a(k kVar) {
        this.f34123a = (m2) kVar;
    }

    public void b(k kVar, byte[] bArr, int i10) {
        this.f34123a.h((n2) kVar, bArr, i10);
    }

    public int c() {
        return 32;
    }
}
