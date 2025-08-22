package org.bouncycastle.pqc.jcajce.provider.newhope;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.newhope.g;
import org.bouncycastle.pqc.crypto.util.a;
import org.bouncycastle.pqc.crypto.util.b;
import org.bouncycastle.pqc.jcajce.interfaces.NHPrivateKey;

public class BCNHPrivateKey implements NHPrivateKey {
    private static final long serialVersionUID = 1;
    private transient h0 attributes;
    private transient g params;

    public BCNHPrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCNHPrivateKey(g gVar) {
        this.params = gVar;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.params = (g) a.c(uVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(u.K((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCNHPrivateKey)) {
            return false;
        }
        return org.bouncycastle.util.a.l(this.params.f(), ((BCNHPrivateKey) obj).params.f());
    }

    public final String getAlgorithm() {
        return "NH";
    }

    public byte[] getEncoded() {
        try {
            return b.b(this.params, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.params;
    }

    public short[] getSecretData() {
        return this.params.f();
    }

    public int hashCode() {
        return org.bouncycastle.util.a.A0(this.params.f());
    }
}
