package org.bouncycastle.jcajce.provider.asymmetric.util;

import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;
import org.bouncycastle.jce.spec.r;

public class k {
    public static r a(h hVar, byte[] bArr) {
        if (hVar == null) {
            return new r((byte[]) null, (byte[]) null, 128);
        }
        f d10 = hVar.d();
        return (d10.b().equals("DES") || d10.b().equals("RC2") || d10.b().equals("RC5-32") || d10.b().equals("RC5-64")) ? new r((byte[]) null, (byte[]) null, 64, 64, bArr) : d10.b().equals("SKIPJACK") ? new r((byte[]) null, (byte[]) null, 80, 80, bArr) : d10.b().equals("GOST28147") ? new r((byte[]) null, (byte[]) null, 256, 256, bArr) : new r((byte[]) null, (byte[]) null, 128, 128, bArr);
    }
}
