package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x9.a;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import to.g;

public class JCEDHPrivateKey implements DHPrivateKey, g {
    static final long serialVersionUID = 311058815616901812L;
    private g attrCarrier = new m();
    private DHParameterSpec dhSpec;
    private u info;

    /* renamed from: x  reason: collision with root package name */
    BigInteger f99601x;

    protected JCEDHPrivateKey() {
    }

    JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f99601x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f99601x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    JCEDHPrivateKey(u uVar) throws IOException {
        DHParameterSpec dHParameterSpec;
        f0 a02 = f0.a0(uVar.S().Q());
        t Z = t.Z(uVar.Y());
        y J = uVar.S().J();
        this.info = uVar;
        this.f99601x = Z.c0();
        if (J.T(s.f96840q5)) {
            h K = h.K(a02);
            dHParameterSpec = K.L() != null ? new DHParameterSpec(K.Q(), K.J(), K.L().intValue()) : new DHParameterSpec(K.Q(), K.J());
        } else if (J.T(r.L9)) {
            a K2 = a.K(a02);
            dHParameterSpec = new DHParameterSpec(K2.T().c0(), K2.J().c0());
        } else {
            throw new IllegalArgumentException("unknown algorithm type: " + J);
        }
        this.dhSpec = dHParameterSpec;
    }

    JCEDHPrivateKey(org.bouncycastle.crypto.params.r rVar) {
        this.f99601x = rVar.g();
        this.dhSpec = new DHParameterSpec(rVar.f().f(), rVar.f().b(), rVar.f().d());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f99601x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public String getAlgorithm() {
        return "DH";
    }

    public org.bouncycastle.asn1.h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        try {
            u uVar = this.info;
            return uVar != null ? uVar.G(j.f96487a) : new u(new b(s.f96840q5, new h(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new t(getX())).G(j.f96487a);
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getX() {
        return this.f99601x;
    }

    public void setBagAttribute(y yVar, org.bouncycastle.asn1.h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }
}
