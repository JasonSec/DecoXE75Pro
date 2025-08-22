package org.bouncycastle.pqc.jcajce.provider.rainbow;

import cp.j;
import java.security.PublicKey;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.pqc.crypto.rainbow.e;
import org.bouncycastle.pqc.crypto.rainbow.g;
import org.bouncycastle.pqc.crypto.rainbow.util.c;
import org.bouncycastle.pqc.jcajce.provider.util.d;
import org.bouncycastle.util.a;

public class BCRainbowPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;
    private e rainbowParams;

    public BCRainbowPublicKey(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = i10;
        this.coeffquadratic = sArr;
        this.coeffsingular = sArr2;
        this.coeffscalar = sArr3;
    }

    public BCRainbowPublicKey(j jVar) {
        this(jVar.d(), jVar.a(), jVar.c(), jVar.b());
    }

    public BCRainbowPublicKey(g gVar) {
        this(gVar.f(), gVar.g(), gVar.i(), gVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPublicKey)) {
            return false;
        }
        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) obj;
        return this.docLength == bCRainbowPublicKey.getDocLength() && c.j(this.coeffquadratic, bCRainbowPublicKey.getCoeffQuadratic()) && c.j(this.coeffsingular, bCRainbowPublicKey.getCoeffSingular()) && c.i(this.coeffscalar, bCRainbowPublicKey.getCoeffScalar());
    }

    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[][] getCoeffQuadratic() {
        return this.coeffquadratic;
    }

    public short[] getCoeffScalar() {
        return a.w(this.coeffscalar);
    }

    public short[][] getCoeffSingular() {
        short[][] sArr = new short[this.coeffsingular.length][];
        int i10 = 0;
        while (true) {
            short[][] sArr2 = this.coeffsingular;
            if (i10 == sArr2.length) {
                return sArr;
            }
            sArr[i10] = a.w(sArr2[i10]);
            i10++;
        }
    }

    public int getDocLength() {
        return this.docLength;
    }

    public byte[] getEncoded() {
        return d.c(new b(yo.g.f104506a, d2.f96091b), new yo.j(this.docLength, this.coeffquadratic, this.coeffsingular, this.coeffscalar));
    }

    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.docLength * 37) + a.C0(this.coeffquadratic)) * 37) + a.C0(this.coeffsingular)) * 37) + a.A0(this.coeffscalar);
    }
}
