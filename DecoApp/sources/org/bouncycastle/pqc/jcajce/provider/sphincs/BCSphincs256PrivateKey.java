package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.pqc.crypto.sphincs.i;
import org.bouncycastle.pqc.crypto.util.a;
import org.bouncycastle.pqc.crypto.util.b;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import yo.g;
import yo.k;

public class BCSphincs256PrivateKey implements PrivateKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient h0 attributes;
    private transient i params;
    private transient y treeDigest;

    public BCSphincs256PrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCSphincs256PrivateKey(y yVar, i iVar) {
        this.treeDigest = yVar;
        this.params = iVar;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.treeDigest = k.J(uVar.S().Q()).K().J();
        this.params = (i) a.c(uVar);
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
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCSphincs256PrivateKey)) {
            return false;
        }
        BCSphincs256PrivateKey bCSphincs256PrivateKey = (BCSphincs256PrivateKey) obj;
        return this.treeDigest.T(bCSphincs256PrivateKey.treeDigest) && org.bouncycastle.util.a.g(this.params.g(), bCSphincs256PrivateKey.params.g());
    }

    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    public byte[] getEncoded() {
        try {
            return (this.params.f() != null ? b.b(this.params, this.attributes) : new u(new org.bouncycastle.asn1.x509.b(g.f104523r, new k(new org.bouncycastle.asn1.x509.b(this.treeDigest))), new f2(this.params.g()), this.attributes)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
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
        return this.treeDigest.hashCode() + (org.bouncycastle.util.a.s0(this.params.g()) * 37);
    }
}
