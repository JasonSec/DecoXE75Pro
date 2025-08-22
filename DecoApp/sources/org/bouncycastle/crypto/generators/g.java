package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.params.k;
import org.bouncycastle.crypto.params.l;
import org.bouncycastle.crypto.y;

public class g extends f {

    /* renamed from: c  reason: collision with root package name */
    private static final int f50399c = 20;

    public byte[] a() {
        int i10 = this.f34653b;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (true) {
            this.f34652a.nextBytes(bArr);
            k.c(bArr);
            i11++;
            if (i11 >= 20 || (!l.g(bArr, 0, i10) && l.f(bArr, 0))) {
            }
        }
        if (!l.g(bArr, 0, i10) && l.f(bArr, 0)) {
            return bArr;
        }
        throw new IllegalStateException("Unable to generate DES-EDE key");
    }

    public void b(y yVar) {
        this.f34652a = yVar.a();
        int b10 = (yVar.b() + 7) / 8;
        this.f34653b = b10;
        if (b10 == 0 || b10 == 21) {
            this.f34653b = 24;
        } else if (b10 == 14) {
            this.f34653b = 16;
        } else if (b10 != 24 && b10 != 16) {
            throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
        }
    }
}
