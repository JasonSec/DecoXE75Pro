package org.bouncycastle.cert.crmf.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.util.a;
import org.bouncycastle.crypto.util.c;

class d {
    d() {
    }

    static Object a(boolean z10, k kVar, b bVar) throws CRMFException {
        try {
            return c.c(z10, kVar, bVar);
        } catch (IllegalArgumentException e10) {
            throw new CRMFException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public j b(y yVar, SecureRandom secureRandom) throws CRMFException {
        try {
            return org.bouncycastle.crypto.util.d.b(yVar, secureRandom);
        } catch (IllegalArgumentException e10) {
            throw new CRMFException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public b c(y yVar, n1 n1Var, SecureRandom secureRandom) throws CRMFException {
        try {
            return a.a(yVar, n1Var.a().length * 8, secureRandom);
        } catch (IllegalArgumentException e10) {
            throw new CRMFException(e10.getMessage(), e10);
        }
    }
}
