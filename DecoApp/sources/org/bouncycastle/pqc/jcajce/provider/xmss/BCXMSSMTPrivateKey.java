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
import org.bouncycastle.pqc.crypto.xmss.x;
import org.bouncycastle.pqc.jcajce.interfaces.XMSSMTPrivateKey;
import yo.m;

public class BCXMSSMTPrivateKey implements PrivateKey, XMSSMTPrivateKey {
    private static final long serialVersionUID = 7682140473044521395L;
    private transient h0 attributes;
    private transient x keyParams;
    private transient y treeDigest;

    public BCXMSSMTPrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCXMSSMTPrivateKey(y yVar, x xVar) {
        this.treeDigest = yVar;
        this.keyParams = xVar;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.treeDigest = m.K(uVar.S().Q()).Q().J();
        this.keyParams = (x) a.c(uVar);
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
        if (!(obj instanceof BCXMSSMTPrivateKey)) {
            return false;
        }
        BCXMSSMTPrivateKey bCXMSSMTPrivateKey = (BCXMSSMTPrivateKey) obj;
        return this.treeDigest.T(bCXMSSMTPrivateKey.treeDigest) && org.bouncycastle.util.a.g(this.keyParams.r(), bCXMSSMTPrivateKey.keyParams.r());
    }

    public XMSSMTPrivateKey extractKeyShard(int i10) {
        return new BCXMSSMTPrivateKey(this.treeDigest, this.keyParams.g(i10));
    }

    public String getAlgorithm() {
        return "XMSSMT";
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
        return this.keyParams.k().a();
    }

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            return this.keyParams.i();
        }
        throw new IllegalStateException("key exhausted");
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public int getLayers() {
        return this.keyParams.k().b();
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
