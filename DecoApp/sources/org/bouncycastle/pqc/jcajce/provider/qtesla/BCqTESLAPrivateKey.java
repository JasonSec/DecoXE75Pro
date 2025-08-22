package org.bouncycastle.pqc.jcajce.provider.qtesla;

import bp.a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.qtesla.e;
import org.bouncycastle.pqc.crypto.qtesla.g;
import org.bouncycastle.pqc.crypto.util.b;

public class BCqTESLAPrivateKey implements PrivateKey, a {
    private static final long serialVersionUID = 1;
    private transient h0 attributes;
    private transient e keyParams;

    public BCqTESLAPrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCqTESLAPrivateKey(e eVar) {
        this.keyParams = eVar;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.keyParams = (e) org.bouncycastle.pqc.crypto.util.a.c(uVar);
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
        if (!(obj instanceof BCqTESLAPrivateKey)) {
            return false;
        }
        BCqTESLAPrivateKey bCqTESLAPrivateKey = (BCqTESLAPrivateKey) obj;
        return this.keyParams.g() == bCqTESLAPrivateKey.keyParams.g() && org.bouncycastle.util.a.g(this.keyParams.f(), bCqTESLAPrivateKey.keyParams.f());
    }

    public final String getAlgorithm() {
        return g.a(this.keyParams.g());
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
