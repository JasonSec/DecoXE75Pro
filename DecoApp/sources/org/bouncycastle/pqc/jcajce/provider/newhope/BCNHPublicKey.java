package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.newhope.h;
import org.bouncycastle.pqc.crypto.util.c;
import org.bouncycastle.pqc.crypto.util.d;
import org.bouncycastle.pqc.jcajce.interfaces.NHPublicKey;
import org.bouncycastle.util.a;

public class BCNHPublicKey implements NHPublicKey {
    private static final long serialVersionUID = 1;
    private transient h params;

    public BCNHPublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCNHPublicKey(h hVar) {
        this.params = hVar;
    }

    private void init(c1 c1Var) throws IOException {
        this.params = (h) c.b(c1Var);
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
        if (obj == null || !(obj instanceof BCNHPublicKey)) {
            return false;
        }
        return a.g(this.params.f(), ((BCNHPublicKey) obj).params.f());
    }

    public final String getAlgorithm() {
        return "NH";
    }

    public byte[] getEncoded() {
        try {
            return d.a(this.params).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.params;
    }

    public byte[] getPublicData() {
        return this.params.f();
    }

    public int hashCode() {
        return a.s0(this.params.f());
    }
}
