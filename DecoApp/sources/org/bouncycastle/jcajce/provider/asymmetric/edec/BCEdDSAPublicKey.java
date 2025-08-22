package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import jn.a;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.jcajce.spec.h;

public class BCEdDSAPublicKey implements EdDSAPublicKey {
    static final long serialVersionUID = 1;
    transient c eddsaPublicKey;

    BCEdDSAPublicKey(c1 c1Var) {
        populateFromPubKeyInfo(c1Var);
    }

    BCEdDSAPublicKey(c cVar) {
        this.eddsaPublicKey = cVar;
    }

    BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        c p0Var;
        int length = bArr.length;
        if (e.b(bArr, bArr2)) {
            if (bArr2.length - length == 57) {
                p0Var = new s0(bArr2, length);
            } else if (bArr2.length - length == 32) {
                p0Var = new p0(bArr2, length);
            } else {
                throw new InvalidKeySpecException("raw key data not recognised");
            }
            this.eddsaPublicKey = p0Var;
            return;
        }
        throw new InvalidKeySpecException("raw key data not recognised");
    }

    private void populateFromPubKeyInfo(c1 c1Var) {
        byte[] d02 = c1Var.T().d0();
        this.eddsaPublicKey = a.f92163e.T(c1Var.J().J()) ? new s0(d02) : new p0(d02);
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
        return this.eddsaPublicKey;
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
        return this.eddsaPublicKey instanceof s0 ? h.f99461c : h.f99460b;
    }

    public byte[] getEncoded() {
        if (this.eddsaPublicKey instanceof s0) {
            byte[] bArr = b.f98953f;
            byte[] bArr2 = new byte[(bArr.length + 57)];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            ((s0) this.eddsaPublicKey).f(bArr2, bArr.length);
            return bArr2;
        }
        byte[] bArr3 = b.f98954g;
        byte[] bArr4 = new byte[(bArr3.length + 32)];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        ((p0) this.eddsaPublicKey).f(bArr4, bArr3.length);
        return bArr4;
    }

    public String getFormat() {
        return "X.509";
    }

    public byte[] getPointEncoding() {
        c cVar = this.eddsaPublicKey;
        return cVar instanceof s0 ? ((s0) cVar).getEncoded() : ((p0) cVar).getEncoded();
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(getEncoded());
    }

    public String toString() {
        return e.c("Public Key", getAlgorithm(), this.eddsaPublicKey);
    }
}
