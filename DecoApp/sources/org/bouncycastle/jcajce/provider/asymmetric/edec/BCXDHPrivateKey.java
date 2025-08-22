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
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.params.p2;
import org.bouncycastle.crypto.util.m;
import org.bouncycastle.jcajce.interfaces.XDHPrivateKey;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.jcajce.spec.x;
import org.bouncycastle.util.p;

public class BCXDHPrivateKey implements XDHPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private final boolean hasPublicKey;
    transient c xdhPrivateKey;

    BCXDHPrivateKey(u uVar) throws IOException {
        this.hasPublicKey = uVar.X();
        this.attributes = uVar.J() != null ? uVar.J().getEncoded() : null;
        populateFromPrivateKeyInfo(uVar);
    }

    BCXDHPrivateKey(c cVar) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = cVar;
    }

    private void populateFromPrivateKeyInfo(u uVar) throws IOException {
        byte[] b02 = uVar.Q().b0();
        if (!(b02.length == 32 || b02.length == 56)) {
            b02 = z.Z(uVar.Y()).b0();
        }
        this.xdhPrivateKey = a.f92161c.T(uVar.S().J()) ? new p2(b02) : new m2(b02);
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
        return this.xdhPrivateKey;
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
        return this.xdhPrivateKey instanceof p2 ? x.f99519c : x.f99518b;
    }

    public byte[] getEncoded() {
        try {
            h0 Z = h0.Z(this.attributes);
            u b10 = m.b(this.xdhPrivateKey, Z);
            return (!this.hasPublicKey || p.d("org.bouncycastle.pkcs8.v1_info_only")) ? new u(b10.S(), b10.Y(), Z).getEncoded() : b10.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public XDHPublicKey getPublicKey() {
        c cVar = this.xdhPrivateKey;
        return cVar instanceof p2 ? new BCXDHPublicKey((c) ((p2) cVar).g()) : new BCXDHPublicKey((c) ((m2) cVar).g());
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(getEncoded());
    }

    public String toString() {
        c cVar = this.xdhPrivateKey;
        return e.c("Private Key", getAlgorithm(), cVar instanceof p2 ? ((p2) cVar).g() : ((m2) cVar).g());
    }
}
