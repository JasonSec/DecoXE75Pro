package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.lms.g;
import org.bouncycastle.pqc.crypto.lms.s;
import org.bouncycastle.pqc.crypto.lms.v;
import org.bouncycastle.pqc.crypto.util.c;
import org.bouncycastle.pqc.crypto.util.d;
import org.bouncycastle.pqc.jcajce.interfaces.LMSKey;
import org.bouncycastle.util.a;

public class BCLMSPublicKey implements PublicKey, LMSKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient s keyParams;

    public BCLMSPublicKey(c1 c1Var) throws IOException {
        init(c1Var);
    }

    public BCLMSPublicKey(s sVar) {
        this.keyParams = sVar;
    }

    private void init(c1 c1Var) throws IOException {
        this.keyParams = (s) c.b(c1Var);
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
        if (obj instanceof BCLMSPublicKey) {
            try {
                return a.g(this.keyParams.getEncoded(), ((BCLMSPublicKey) obj).keyParams.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final String getAlgorithm() {
        return "LMS";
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

    public int getLevels() {
        s sVar = this.keyParams;
        if (sVar instanceof v) {
            return 1;
        }
        return ((g) sVar).g();
    }

    public int hashCode() {
        try {
            return a.s0(this.keyParams.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}
