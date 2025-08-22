package org.bouncycastle.pqc.jcajce.provider.qtesla;

import bp.a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.qtesla.f;
import org.bouncycastle.pqc.crypto.qtesla.g;
import org.bouncycastle.pqc.crypto.util.c;
import org.bouncycastle.pqc.crypto.util.d;

public class BCqTESLAPublicKey implements PublicKey, a {
    private static final long serialVersionUID = 1;
    private transient f keyParams;

    public BCqTESLAPublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCqTESLAPublicKey(f fVar) {
        this.keyParams = fVar;
    }

    private void init(c1 c1Var) throws IOException {
        this.keyParams = (f) c.b(c1Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(c1.L((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCqTESLAPublicKey)) {
            return false;
        }
        BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey) obj;
        return this.keyParams.g() == bCqTESLAPublicKey.keyParams.g() && org.bouncycastle.util.a.g(this.keyParams.f(), bCqTESLAPublicKey.keyParams.f());
    }

    public final String getAlgorithm() {
        return g.a(this.keyParams.g());
    }

    public byte[] getEncoded() {
        try {
            return d.a(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public cp.g getParams() {
        return new cp.g(getAlgorithm());
    }

    public int hashCode() {
        return this.keyParams.g() + (org.bouncycastle.util.a.s0(this.keyParams.f()) * 37);
    }
}
