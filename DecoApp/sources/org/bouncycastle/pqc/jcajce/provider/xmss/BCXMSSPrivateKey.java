package org.bouncycastle.pqc.jcajce.provider.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.util.a;
import org.bouncycastle.pqc.crypto.util.b;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.jcajce.interfaces.XMSSPrivateKey;
import yo.l;

public class BCXMSSPrivateKey implements PrivateKey, XMSSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient h0 attributes;
    private transient e0 keyParams;
    private transient y treeDigest;

    public BCXMSSPrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCXMSSPrivateKey(y yVar, e0 e0Var) {
        this.treeDigest = yVar;
        this.keyParams = e0Var;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.treeDigest = l.K(uVar.S().Q()).L().J();
        this.keyParams = (e0) a.c(uVar);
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
        if (!(obj instanceof BCXMSSPrivateKey)) {
            return false;
        }
        BCXMSSPrivateKey bCXMSSPrivateKey = (BCXMSSPrivateKey) obj;
        return this.treeDigest.T(bCXMSSPrivateKey.treeDigest) && org.bouncycastle.util.a.g(this.keyParams.r(), bCXMSSPrivateKey.keyParams.r());
    }

    public XMSSPrivateKey extractKeyShard(int i10) {
        return new BCXMSSPrivateKey(this.treeDigest, this.keyParams.g(i10));
    }

    public String getAlgorithm() {
        return "XMSS";
    }

    public byte[] getEncoded() {
        try {
            return b.b(this.keyParams, this.attributes).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public int getHeight() {
        return this.keyParams.k().b();
    }

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return (long) this.keyParams.i();
        }
        throw new IllegalStateException("key exhausted");
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return a.e(this.treeDigest);
    }

    /* access modifiers changed from: package-private */
    public y getTreeDigestOID() {
        return this.treeDigest;
    }

    public long getUsagesRemaining() {
        return this.keyParams.getUsagesRemaining();
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (org.bouncycastle.util.a.s0(this.keyParams.r()) * 37);
    }
}
