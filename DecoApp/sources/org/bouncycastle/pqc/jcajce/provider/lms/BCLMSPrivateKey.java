package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.crypto.k;
import org.bouncycastle.pqc.crypto.lms.f;
import org.bouncycastle.pqc.crypto.lms.s;
import org.bouncycastle.pqc.crypto.util.a;
import org.bouncycastle.pqc.crypto.util.b;
import org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey;

public class BCLMSPrivateKey implements PrivateKey, LMSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient h0 attributes;
    private transient s keyParams;

    public BCLMSPrivateKey(u uVar) throws IOException {
        init(uVar);
    }

    public BCLMSPrivateKey(s sVar) {
        this.keyParams = sVar;
    }

    private void init(u uVar) throws IOException {
        this.attributes = uVar.J();
        this.keyParams = (s) a.c(uVar);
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
        if (!(obj instanceof BCLMSPrivateKey)) {
            return false;
        }
        try {
            return org.bouncycastle.util.a.g(this.keyParams.getEncoded(), ((BCLMSPrivateKey) obj).keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    public LMSPrivateKey extractKeyShard(int i10) {
        s sVar = this.keyParams;
        return sVar instanceof org.bouncycastle.pqc.crypto.lms.u ? new BCLMSPrivateKey((s) ((org.bouncycastle.pqc.crypto.lms.u) sVar).g(i10)) : new BCLMSPrivateKey((s) ((f) sVar).f(i10));
    }

    public String getAlgorithm() {
        return "LMS";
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

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            s sVar = this.keyParams;
            return sVar instanceof org.bouncycastle.pqc.crypto.lms.u ? (long) ((org.bouncycastle.pqc.crypto.lms.u) sVar).l() : ((f) sVar).g();
        }
        throw new IllegalStateException("key exhausted");
    }

    /* access modifiers changed from: package-private */
    public k getKeyParams() {
        return this.keyParams;
    }

    public int getLevels() {
        s sVar = this.keyParams;
        if (sVar instanceof org.bouncycastle.pqc.crypto.lms.u) {
            return 1;
        }
        return ((f) sVar).l();
    }

    public long getUsagesRemaining() {
        s sVar = this.keyParams;
        return sVar instanceof org.bouncycastle.pqc.crypto.lms.u ? ((org.bouncycastle.pqc.crypto.lms.u) sVar).getUsagesRemaining() : ((f) sVar).getUsagesRemaining();
    }

    public int hashCode() {
        try {
            return org.bouncycastle.util.a.s0(this.keyParams.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }
}
