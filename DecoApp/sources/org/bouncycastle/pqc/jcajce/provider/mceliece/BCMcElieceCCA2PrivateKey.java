package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.pqc.crypto.mceliece.g;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;
import yo.c;

public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private g params;

    public BCMcElieceCCA2PrivateKey(g gVar) {
        this.params = gVar;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCMcElieceCCA2PrivateKey)) {
            return false;
        }
        BCMcElieceCCA2PrivateKey bCMcElieceCCA2PrivateKey = (BCMcElieceCCA2PrivateKey) obj;
        return getN() == bCMcElieceCCA2PrivateKey.getN() && getK() == bCMcElieceCCA2PrivateKey.getK() && getField().equals(bCMcElieceCCA2PrivateKey.getField()) && getGoppaPoly().equals(bCMcElieceCCA2PrivateKey.getGoppaPoly()) && getP().equals(bCMcElieceCCA2PrivateKey.getP()) && getH().equals(bCMcElieceCCA2PrivateKey.getH());
    }

    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    public byte[] getEncoded() {
        try {
            return new u(new b(yo.g.f104519n), new c(getN(), getK(), getField(), getGoppaPoly(), getP(), l.a(this.params.f()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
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
    public org.bouncycastle.crypto.params.c getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.k();
    }

    public x getP() {
        return this.params.l();
    }

    public y[] getQInv() {
        return this.params.m();
    }

    public int getT() {
        return this.params.h().n();
    }

    public int hashCode() {
        return (((((((((this.params.j() * 37) + this.params.k()) * 37) + this.params.g().hashCode()) * 37) + this.params.h().hashCode()) * 37) + this.params.l().hashCode()) * 37) + this.params.i().hashCode();
    }
}
