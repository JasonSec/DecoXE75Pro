package org.bouncycastle.pqc.crypto.newhope;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;

public class e implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f101619g;

    public void a(y yVar) {
        this.f101619g = yVar.a();
    }

    public c b() {
        byte[] bArr = new byte[k.f101640d];
        short[] sArr = new short[1024];
        k.f(this.f101619g, bArr, sArr);
        return new c((org.bouncycastle.crypto.params.c) new h(bArr), (org.bouncycastle.crypto.params.c) new g(sArr));
    }
}
