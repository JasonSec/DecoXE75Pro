package org.bouncycastle.pqc.jcajce.provider.xmss;

import bp.c;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.util.d;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.util.a;

public class BCXMSSPublicKey implements PublicKey, c {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient f0 keyParams;
    private transient y treeDigest;

    public BCXMSSPublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCXMSSPublicKey(y yVar, f0 f0Var) {
        this.treeDigest = yVar;
        this.keyParams = f0Var;
    }

    private void init(c1 c1Var) throws IOException {
        f0 f0Var = (f0) org.bouncycastle.pqc.crypto.util.c.b(c1Var);
        this.keyParams = f0Var;
        this.treeDigest = a.b(f0Var.f());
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
        if (obj instanceof BCXMSSPublicKey) {
            BCXMSSPublicKey bCXMSSPublicKey = (BCXMSSPublicKey) obj;
            try {
                return this.treeDigest.T(bCXMSSPublicKey.treeDigest) && a.g(this.keyParams.getEncoded(), bCXMSSPublicKey.keyParams.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final String getAlgorithm() {
        return "XMSS";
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

    public int getHeight() {
        return this.keyParams.g().b();
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return a.e(this.treeDigest);
    }

    public int hashCode() {
        try {
            return this.treeDigest.hashCode() + (a.s0(this.keyParams.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.treeDigest.hashCode();
        }
    }
}
