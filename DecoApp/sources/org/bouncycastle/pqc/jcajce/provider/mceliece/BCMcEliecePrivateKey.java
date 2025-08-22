package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.mceliece.q;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;

public class BCMcEliecePrivateKey implements k, PrivateKey {
    private static final long serialVersionUID = 1;
    private q params;

    public BCMcEliecePrivateKey(q qVar) {
        this.params = qVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        BCMcEliecePrivateKey bCMcEliecePrivateKey = (BCMcEliecePrivateKey) obj;
        return getN() == bCMcEliecePrivateKey.getN() && getK() == bCMcEliecePrivateKey.getK() && getField().equals(bCMcEliecePrivateKey.getField()) && getGoppaPoly().equals(bCMcEliecePrivateKey.getGoppaPoly()) && getSInv().equals(bCMcEliecePrivateKey.getSInv()) && getP1().equals(bCMcEliecePrivateKey.getP1()) && getP2().equals(bCMcEliecePrivateKey.getP2());
    }

    public String getAlgorithm() {
        return "McEliece";
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r9 = this;
            yo.e r8 = new yo.e
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            int r1 = r0.k()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            int r2 = r0.j()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            org.bouncycastle.pqc.math.linearalgebra.h r3 = r0.g()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            org.bouncycastle.pqc.math.linearalgebra.y r4 = r0.h()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            org.bouncycastle.pqc.math.linearalgebra.x r5 = r0.l()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            org.bouncycastle.pqc.math.linearalgebra.x r6 = r0.m()
            org.bouncycastle.pqc.crypto.mceliece.q r0 = r9.params
            org.bouncycastle.pqc.math.linearalgebra.e r7 = r0.o()
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = 0
            org.bouncycastle.asn1.x509.b r1 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x0041 }
            org.bouncycastle.asn1.y r2 = yo.g.f104518m     // Catch:{ IOException -> 0x0041 }
            r1.<init>((org.bouncycastle.asn1.y) r2)     // Catch:{ IOException -> 0x0041 }
            org.bouncycastle.asn1.pkcs.u r2 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x0041 }
            r2.<init>(r1, r8)     // Catch:{ IOException -> 0x0041 }
            byte[] r0 = r2.getEncoded()     // Catch:{  }
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePrivateKey.getEncoded():byte[]");
    }

    public h getField() {
        return this.params.g();
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public y getGoppaPoly() {
        return this.params.h();
    }

    public e getH() {
        return this.params.i();
    }

    public int getK() {
        return this.params.j();
    }

    /* access modifiers changed from: package-private */
    public c getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.k();
    }

    public x getP1() {
        return this.params.l();
    }

    public x getP2() {
        return this.params.m();
    }

    public y[] getQInv() {
        return this.params.n();
    }

    public e getSInv() {
        return this.params.o();
    }

    public int hashCode() {
        return (((((((((((this.params.j() * 37) + this.params.k()) * 37) + this.params.g().hashCode()) * 37) + this.params.h().hashCode()) * 37) + this.params.l().hashCode()) * 37) + this.params.m().hashCode()) * 37) + this.params.o().hashCode();
    }
}
