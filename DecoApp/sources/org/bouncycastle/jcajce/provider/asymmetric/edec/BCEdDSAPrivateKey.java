package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import jn.a;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.util.m;
import org.bouncycastle.jcajce.interfaces.EdDSAPrivateKey;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.jcajce.spec.h;
import org.bouncycastle.util.p;

public class BCEdDSAPrivateKey implements EdDSAPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    transient c eddsaPrivateKey;
    private final boolean hasPublicKey;

    BCEdDSAPrivateKey(u uVar) throws IOException {
        this.hasPublicKey = uVar.X();
        this.attributes = uVar.J() != null ? uVar.J().getEncoded() : null;
        populateFromPrivateKeyInfo(uVar);
    }

    BCEdDSAPrivateKey(c cVar) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.eddsaPrivateKey = cVar;
    }

    private void populateFromPrivateKeyInfo(u uVar) throws IOException {
        byte[] b02 = z.Z(uVar.Y()).b0();
        this.eddsaPrivateKey = a.f92163e.T(uVar.S().J()) ? new r0(b02) : new o0(b02);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(u.K((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* access modifiers changed from: package-private */
    public c engineGetKeyParameters() {
        return this.eddsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateKey)) {
            return false;
        }
        return org.bouncycastle.util.a.g(((PrivateKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.eddsaPrivateKey instanceof r0 ? h.f99461c : h.f99460b;
    }

    public byte[] getEncoded() {
        try {
            h0 Z = h0.Z(this.attributes);
            u b10 = m.b(this.eddsaPrivateKey, Z);
            return (!this.hasPublicKey || p.d("org.bouncycastle.pkcs8.v1_info_only")) ? new u(b10.S(), b10.Y(), Z).getEncoded() : b10.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public EdDSAPublicKey getPublicKey() {
        c cVar = this.eddsaPrivateKey;
        return cVar instanceof r0 ? new BCEdDSAPublicKey((c) ((r0) cVar).g()) : new BCEdDSAPublicKey((c) ((o0) cVar).g());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(getEncoded());
    }

    public String toString() {
        c cVar = this.eddsaPrivateKey;
        return e.c("Private Key", getAlgorithm(), cVar instanceof r0 ? ((r0) cVar).g() : ((o0) cVar).g());
    }
}
