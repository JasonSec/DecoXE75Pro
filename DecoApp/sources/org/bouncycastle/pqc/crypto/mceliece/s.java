package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.h0;

class s {
    s() {
    }

    static org.bouncycastle.crypto.s a(String str) {
        if (str.equals("SHA-1")) {
            return new c0();
        }
        if (str.equals("SHA-224")) {
            return new d0();
        }
        if (str.equals("SHA-256")) {
            return new e0();
        }
        if (str.equals("SHA-384")) {
            return new f0();
        }
        if (str.equals("SHA-512")) {
            return new h0();
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }
}
