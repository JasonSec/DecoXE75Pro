package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.pqc.crypto.sphincs.j;
import org.bouncycastle.pqc.crypto.util.c;
import org.bouncycastle.pqc.crypto.util.d;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import org.bouncycastle.util.a;
import yo.g;
import yo.k;

public class BCSphincs256PublicKey implements PublicKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient j params;
    private transient y treeDigest;

    public BCSphincs256PublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCSphincs256PublicKey(y yVar, j jVar) {
        this.treeDigest = yVar;
        this.params = jVar;
    }

    private void init(c1 c1Var) throws IOException {
        this.treeDigest = k.J(c1Var.J().Q()).K().J();
        this.params = (j) c.b(c1Var);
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
        if (!(obj instanceof BCSphincs256PublicKey)) {
            return false;
        }
        BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) obj;
        return this.treeDigest.T(bCSphincs256PublicKey.treeDigest) && a.g(this.params.g(), bCSphincs256PublicKey.params.g());
    }

    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    public byte[] getEncoded() {
        try {
            return (this.params.f() != null ? d.a(this.params) : new c1(new b(g.f104523r, new k(new b(this.treeDigest))), this.params.g())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public byte[] getKeyData() {
        return this.params.g();
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.crypto.k getKeyParams() {
        return this.params;
    }

    /* access modifiers changed from: package-private */
    public y getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (a.s0(this.params.g()) * 37);
    }
}
