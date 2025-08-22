package org.bouncycastle.pqc.jcajce.provider.gmss;

import java.security.PublicKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.gmss.f;
import org.bouncycastle.pqc.crypto.gmss.h;
import org.bouncycastle.pqc.jcajce.provider.util.d;
import yo.g;

public class BCGMSSPublicKey implements k, PublicKey {
    private static final long serialVersionUID = 1;
    private f gmssParameterSet;
    private f gmssParams;
    private byte[] publicKeyBytes;

    public BCGMSSPublicKey(h hVar) {
        this(hVar.g(), hVar.f());
    }

    public BCGMSSPublicKey(byte[] bArr, f fVar) {
        this.gmssParameterSet = fVar;
        this.publicKeyBytes = bArr;
    }

    public String getAlgorithm() {
        return "GMSS";
    }

    public byte[] getEncoded() {
        return d.c(new b(g.f104512g, new yo.h(this.gmssParameterSet.c(), this.gmssParameterSet.a(), this.gmssParameterSet.d(), this.gmssParameterSet.b()).o()), new yo.b(this.publicKeyBytes));
    }

    public String getFormat() {
        return "X.509";
    }

    public f getParameterSet() {
        return this.gmssParameterSet;
    }

    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public String toString() {
        String str = "GMSS public key : " + new String(org.bouncycastle.util.encoders.h.h(this.publicKeyBytes)) + "\nHeight of Trees: \n";
        for (int i10 = 0; i10 < this.gmssParameterSet.a().length; i10++) {
            str = str + "Layer " + i10 + " : " + this.gmssParameterSet.a()[i10] + " WinternitzParameter: " + this.gmssParameterSet.d()[i10] + " K: " + this.gmssParameterSet.b()[i10] + "\n";
        }
        return str;
    }
}
