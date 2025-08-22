package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.oiw.a;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.w0;
import org.bouncycastle.jcajce.provider.asymmetric.util.l;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;
import org.bouncycastle.jce.spec.j;
import org.bouncycastle.jce.spec.k;
import to.g;

public class JCEElGamalPrivateKey implements ElGamalPrivateKey, DHPrivateKey, g {
    static final long serialVersionUID = 4819350091141529678L;
    private m attrCarrier = new m();
    j elSpec;

    /* renamed from: x  reason: collision with root package name */
    BigInteger f99605x;

    protected JCEElGamalPrivateKey() {
    }

    JCEElGamalPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f99605x = dHPrivateKey.getX();
        this.elSpec = new j(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
    }

    JCEElGamalPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f99605x = dHPrivateKeySpec.getX();
        this.elSpec = new j(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    JCEElGamalPrivateKey(u uVar) throws IOException {
        a K = a.K(uVar.S().Q());
        this.f99605x = t.Z(uVar.Y()).c0();
        this.elSpec = new j(K.L(), K.J());
    }

    JCEElGamalPrivateKey(w0 w0Var) {
        this.f99605x = w0Var.g();
        this.elSpec = new j(w0Var.f().c(), w0Var.f().a());
    }

    JCEElGamalPrivateKey(ElGamalPrivateKey elGamalPrivateKey) {
        this.f99605x = elGamalPrivateKey.getX();
        this.elSpec = elGamalPrivateKey.getParameters();
    }

    JCEElGamalPrivateKey(k kVar) {
        this.f99605x = kVar.b();
        this.elSpec = new j(kVar.a().b(), kVar.a().a());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f99605x = (BigInteger) objectInputStream.readObject();
        this.elSpec = new j((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.elSpec.b());
        objectOutputStream.writeObject(this.elSpec.a());
    }

    public String getAlgorithm() {
        return "ElGamal";
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        return l.b(new b(org.bouncycastle.asn1.oiw.b.f96703l, new a(this.elSpec.b(), this.elSpec.a())), new t(getX()));
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public j getParameters() {
        return this.elSpec;
    }

    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.b(), this.elSpec.a());
    }

    public BigInteger getX() {
        return this.f99605x;
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }
}
