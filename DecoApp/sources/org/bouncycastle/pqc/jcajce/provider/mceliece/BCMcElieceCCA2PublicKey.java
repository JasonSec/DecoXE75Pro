package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.mceliece.h;
import org.bouncycastle.pqc.math.linearalgebra.e;
import yo.d;
import yo.g;

public class BCMcElieceCCA2PublicKey implements k, PublicKey {
    private static final long serialVersionUID = 1;
    private h params;

    public BCMcElieceCCA2PublicKey(h hVar) {
        this.params = hVar;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCMcElieceCCA2PublicKey)) {
            return false;
        }
        BCMcElieceCCA2PublicKey bCMcElieceCCA2PublicKey = (BCMcElieceCCA2PublicKey) obj;
        return this.params.i() == bCMcElieceCCA2PublicKey.getN() && this.params.j() == bCMcElieceCCA2PublicKey.getT() && this.params.g().equals(bCMcElieceCCA2PublicKey.getG());
    }

    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    public byte[] getEncoded() {
        try {
            return new c1(new b(g.f104519n), (org.bouncycastle.asn1.h) new d(this.params.i(), this.params.j(), this.params.g(), l.a(this.params.f()))).getEncoded();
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
        return (("McEliecePublicKey:\n" + " length of the code         : " + this.params.i() + "\n") + " error correction capability: " + this.params.j() + "\n") + " generator matrix           : " + this.params.g().toString();
    }
}
