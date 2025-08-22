package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.mceliece.r;
import org.bouncycastle.pqc.math.linearalgebra.e;
import yo.f;
import yo.g;

public class BCMcEliecePublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private r params;

    public BCMcEliecePublicKey(r rVar) {
        this.params = rVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePublicKey)) {
            return false;
        }
        BCMcEliecePublicKey bCMcEliecePublicKey = (BCMcEliecePublicKey) obj;
        return this.params.i() == bCMcEliecePublicKey.getN() && this.params.j() == bCMcEliecePublicKey.getT() && this.params.g().equals(bCMcEliecePublicKey.getG());
    }

    public String getAlgorithm() {
        return "McEliece";
    }

    public byte[] getEncoded() {
        try {
            return new c1(new b(g.f104518m), (h) new f(this.params.i(), this.params.j(), this.params.g())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public e getG() {
        return this.params.g();
    }

    public int getK() {
        return this.params.h();
    }

    /* access modifiers changed from: package-private */
    public c getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.i();
    }

    public int getT() {
        return this.params.j();
    }

    public int hashCode() {
        return ((this.params.i() + (this.params.j() * 37)) * 37) + this.params.g().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n" + " length of the code         : " + this.params.i() + "\n") + " error correction capability: " + this.params.j() + "\n") + " generator matrix           : " + this.params.g();
    }
}
