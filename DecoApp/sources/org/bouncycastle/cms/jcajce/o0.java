package org.bouncycastle.cms.jcajce;

import fn.a;
import java.io.IOException;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.util.o;

class o0 implements l0 {
    o0() {
    }

    public byte[] a(b bVar, int i10, byte[] bArr) {
        try {
            return new a(bVar, bArr, o.k(i10)).G(j.f96487a);
        } catch (IOException e10) {
            throw new IllegalStateException("Unable to create KDF material: " + e10);
        }
    }
}
