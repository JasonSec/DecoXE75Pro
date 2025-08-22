package org.bouncycastle.math.ec;

import java.math.BigInteger;

public abstract class b implements h {
    public i a(i iVar, BigInteger bigInteger) {
        int signum = bigInteger.signum();
        if (signum == 0 || iVar.v()) {
            return iVar.i().w();
        }
        i c10 = c(iVar, bigInteger.abs());
        if (signum <= 0) {
            c10 = c10.A();
        }
        return b(c10);
    }

    /* access modifiers changed from: protected */
    public i b(i iVar) {
        return c.b(iVar);
    }

    /* access modifiers changed from: protected */
    public abstract i c(i iVar, BigInteger bigInteger);
}
