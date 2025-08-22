package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import jn.a;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.params.q2;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.jcajce.spec.x;

public class BCXDHPublicKey implements XDHPublicKey {
    static final long serialVersionUID = 1;
    transient c xdhPublicKey;

    BCXDHPublicKey(c1 c1Var) {
        populateFromPubKeyInfo(c1Var);
    }

    BCXDHPublicKey(c cVar) {
        this.xdhPublicKey = cVar;
    }

    BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        c n2Var;
        int length = bArr.length;
        if (e.b(bArr, bArr2)) {
            if (bArr2.length - length == 56) {
                n2Var = new q2(bArr2, length);
            } else if (bArr2.length - length == 32) {
                n2Var = new n2(bArr2, length);
            } else {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            this.xdhPublicKey = n2Var;
            return;
        }
        throw new InvalidKeySpecException("raw key data not recognised");
    }

    private void populateFromPubKeyInfo(c1 c1Var) {
        byte[] d02 = c1Var.T().d0();
        this.xdhPublicKey = a.f92161c.T(c1Var.J().J()) ? new q2(d02) : new n2(d02);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(c1.L((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* access modifiers changed from: package-private */
    public c engineGetKeyParameters() {
        return this.xdhPublicKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PublicKey)) {
            return false;
        }
        return org.bouncycastle.util.a.g(((PublicKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.xdhPublicKey instanceof q2 ? x.f99519c : x.f99518b;
    }

    public byte[] getEncoded() {
        if (this.xdhPublicKey instanceof q2) {
            byte[] bArr = b.f98951d;
            byte[] bArr2 = new byte[(bArr.length + 56)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((q2) this.xdhPublicKey).f(bArr2, bArr.length);
            return bArr2;
        }
        byte[] bArr3 = b.f98952e;
        byte[] bArr4 = new byte[(bArr3.length + 32)];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((n2) this.xdhPublicKey).f(bArr4, bArr3.length);
        return bArr4;
    }

    public String getFormat() {
        return "X.509";
    }

    public BigInteger getU() {
        byte[] uEncoding = getUEncoding();
        org.bouncycastle.util.a.N0(uEncoding);
        return new BigInteger(1, uEncoding);
    }

    public byte[] getUEncoding() {
        c cVar = this.xdhPublicKey;
        return cVar instanceof q2 ? ((q2) cVar).getEncoded() : ((n2) cVar).getEncoded();
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(getEncoded());
    }

    public String toString() {
        return e.c("Public Key", getAlgorithm(), this.xdhPublicKey);
    }
}
