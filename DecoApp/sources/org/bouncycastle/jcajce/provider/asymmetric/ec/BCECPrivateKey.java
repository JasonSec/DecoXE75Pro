package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.sec.a;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.jce.spec.f;
import to.c;
import to.g;

public class BCECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, g, c {
    static final long serialVersionUID = 994553197664784084L;
    private String algorithm = "EC";
    private transient m attrCarrier = new m();
    private transient qo.c configuration;

    /* renamed from: d  reason: collision with root package name */
    private transient BigInteger f98868d;
    private transient ECParameterSpec ecSpec;
    private transient d publicKey;
    private boolean withCompression;

    protected BCECPrivateKey() {
    }

    public BCECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec, qo.c cVar) {
        this.algorithm = str;
        this.f98868d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
        this.configuration = cVar;
    }

    BCECPrivateKey(String str, u uVar, qo.c cVar) throws IOException {
        this.algorithm = str;
        this.configuration = cVar;
        populateFromPrivKeyInfo(uVar);
    }

    public BCECPrivateKey(String str, l0 l0Var, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, qo.c cVar) {
        this.algorithm = str;
        this.f98868d = l0Var.g();
        this.configuration = cVar;
        if (eCParameterSpec == null) {
            g0 f10 = l0Var.f();
            eCParameterSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.publicKey = getPublicKeyDetails(bCECPublicKey);
    }

    public BCECPrivateKey(String str, l0 l0Var, BCECPublicKey bCECPublicKey, e eVar, qo.c cVar) {
        this.algorithm = str;
        this.f98868d = l0Var.g();
        this.configuration = cVar;
        if (eVar == null) {
            g0 f10 = l0Var.f();
            this.ecSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        } else {
            this.ecSpec = h.g(h.a(eVar.a(), eVar.e()), eVar);
        }
        try {
            this.publicKey = getPublicKeyDetails(bCECPublicKey);
        } catch (Exception unused) {
            this.publicKey = null;
        }
    }

    public BCECPrivateKey(String str, l0 l0Var, qo.c cVar) {
        this.algorithm = str;
        this.f98868d = l0Var.g();
        this.ecSpec = null;
        this.configuration = cVar;
    }

    public BCECPrivateKey(String str, BCECPrivateKey bCECPrivateKey) {
        this.algorithm = str;
        this.f98868d = bCECPrivateKey.f98868d;
        this.ecSpec = bCECPrivateKey.ecSpec;
        this.withCompression = bCECPrivateKey.withCompression;
        this.attrCarrier = bCECPrivateKey.attrCarrier;
        this.publicKey = bCECPrivateKey.publicKey;
        this.configuration = bCECPrivateKey.configuration;
    }

    public BCECPrivateKey(String str, f fVar, qo.c cVar) {
        this.algorithm = str;
        this.f98868d = fVar.b();
        this.ecSpec = fVar.a() != null ? h.g(h.a(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
        this.configuration = cVar;
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey, qo.c cVar) {
        this.f98868d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
        this.configuration = cVar;
    }

    private d getPublicKeyDetails(BCECPublicKey bCECPublicKey) {
        try {
            return c1.L(c0.V(bCECPublicKey.getEncoded())).T();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(u uVar) throws IOException {
        j J = j.J(uVar.S().Q());
        this.ecSpec = h.i(J, h.l(this.configuration, J));
        org.bouncycastle.asn1.h Y = uVar.Y();
        if (Y instanceof t) {
            this.f98868d = t.Z(Y).c0();
            return;
        }
        a J2 = a.J(Y);
        this.f98868d = J2.K();
        this.publicKey = J2.T();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPrivKeyInfo(u.K(c0.V((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new m();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* access modifiers changed from: package-private */
    public e engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? h.h(eCParameterSpec) : this.configuration.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPrivateKey)) {
            return false;
        }
        BCECPrivateKey bCECPrivateKey = (BCECPrivateKey) obj;
        return getD().equals(bCECPrivateKey.getD()) && engineGetSpec().equals(bCECPrivateKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public org.bouncycastle.asn1.h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public BigInteger getD() {
        return this.f98868d;
    }

    public byte[] getEncoded() {
        j c10 = b.c(this.ecSpec, this.withCompression);
        ECParameterSpec eCParameterSpec = this.ecSpec;
        int n10 = eCParameterSpec == null ? i.n(this.configuration, (BigInteger) null, getS()) : i.n(this.configuration, eCParameterSpec.getOrder(), getS());
        try {
            return new u(new b(r.U8, c10), this.publicKey != null ? new a(n10, getS(), this.publicKey, c10) : new a(n10, getS(), (org.bouncycastle.asn1.h) c10)).G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public e getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return h.h(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public BigInteger getS() {
        return this.f98868d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setBagAttribute(y yVar, org.bouncycastle.asn1.h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return i.o("EC", this.f98868d, engineGetSpec());
    }
}
