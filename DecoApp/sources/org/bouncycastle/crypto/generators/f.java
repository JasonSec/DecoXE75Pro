package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.params.k;
import org.bouncycastle.crypto.y;

public class f extends j {
    public byte[] a() {
        byte[] bArr = new byte[8];
        do {
            this.f34652a.nextBytes(bArr);
            k.c(bArr);
        } while (k.b(bArr, 0));
        return bArr;
    }

    public void b(y yVar) {
        super.b(yVar);
        int i10 = this.f34653b;
        if (i10 == 0 || i10 == 7) {
            this.f34653b = 8;
        } else if (i10 != 8) {
            throw new IllegalArgumentException("DES key must be 64 bits long.");
        }
    }
}
