package org.bouncycastle.pqc.jcajce.provider.xmss;

import bp.d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.util.c;
import org.bouncycastle.pqc.crypto.xmss.y;
import org.bouncycastle.util.a;

public class BCXMSSMTPublicKey implements PublicKey, d {
    private static final long serialVersionUID = 3230324130542413475L;
    private transient y keyParams;
    private transient org.bouncycastle.asn1.y treeDigest;

    public BCXMSSMTPublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCXMSSMTPublicKey(org.bouncycastle.asn1.y yVar, y yVar2) {
        this.treeDigest = yVar;
        this.keyParams = yVar2;
    }

    private void init(c1 c1Var) throws IOException {
        y yVar = (y) c.b(c1Var);
        this.keyParams = yVar;
        this.treeDigest = a.b(yVar.f());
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
        if (!(obj instanceof BCXMSSMTPublicKey)) {
            return false;
        }
        BCXMSSMTPublicKey bCXMSSMTPublicKey = (BCXMSSMTPublicKey) obj;
        return this.treeDigest.T(bCXMSSMTPublicKey.treeDigest) && a.g(this.keyParams.r(), bCXMSSMTPublicKey.keyParams.r());
    }

    public final String getAlgorithm() {
        return "XMSSMT";
    }

    public byte[] getEncoded() {
        try {
            return org.bouncycastle.pqc.crypto.util.d.a(this.keyParams).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.g().a();
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public int getLayers() {
        return this.keyParams.g().b();
    }

    public String getTreeDigest() {
        return a.e(this.treeDigest);
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (a.s0(this.keyParams.r()) * 37);
    }
}
