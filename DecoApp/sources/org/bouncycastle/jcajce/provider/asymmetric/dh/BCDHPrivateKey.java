package org.bouncycastle.jcajce.provider.asymmetric.dh;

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
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.v;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jcajce.spec.c;
import org.bouncycastle.jcajce.spec.d;
import to.g;

public class BCDHPrivateKey implements DHPrivateKey, g {
    static final long serialVersionUID = 311058815616901812L;
    private transient m attrCarrier = new m();
    private transient r dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient u info;

    /* renamed from: x  reason: collision with root package name */
    private BigInteger f98804x;

    protected BCDHPrivateKey() {
    }

    BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f98804x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f98804x = dHPrivateKeySpec.getX();
        if (dHPrivateKeySpec instanceof d) {
            this.dhSpec = ((d) dHPrivateKeySpec).a();
        } else {
            this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
        }
    }

    public BCDHPrivateKey(u uVar) throws IOException {
        r rVar;
        f0 a02 = f0.a0(uVar.S().Q());
        y J = uVar.S().J();
        this.info = uVar;
        this.f98804x = ((t) uVar.Y()).c0();
        if (J.T(s.f96840q5)) {
            h K = h.K(a02);
            if (K.L() != null) {
                this.dhSpec = new DHParameterSpec(K.Q(), K.J(), K.L().intValue());
                rVar = new r(this.f98804x, new q(K.Q(), K.J(), (BigInteger) null, K.L().intValue()));
            } else {
                this.dhSpec = new DHParameterSpec(K.Q(), K.J());
                rVar = new r(this.f98804x, new q(K.Q(), K.J()));
            }
        } else if (J.T(org.bouncycastle.asn1.x9.r.L9)) {
            org.bouncycastle.asn1.x9.d K2 = org.bouncycastle.asn1.x9.d.K(a02);
            this.dhSpec = new c(K2.T(), K2.V(), K2.J(), K2.Q(), 0);
            rVar = new r(this.f98804x, new q(K2.T(), K2.J(), K2.V(), K2.Q(), (v) null));
        } else {
            throw new IllegalArgumentException("unknown algorithm type: " + J);
        }
        this.dhPrivateKey = rVar;
    }

    BCDHPrivateKey(r rVar) {
        this.f98804x = rVar.g();
        this.dhSpec = new c(rVar.f());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new m();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    /* access modifiers changed from: package-private */
    public r engineGetKeyParameters() {
        r rVar = this.dhPrivateKey;
        if (rVar != null) {
            return rVar;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof c ? new r(this.f98804x, ((c) dHParameterSpec).a()) : new r(this.f98804x, new q(dHParameterSpec.getP(), this.dhSpec.getG(), (BigInteger) null, this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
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
        u uVar;
        try {
            u uVar2 = this.info;
            if (uVar2 != null) {
                return uVar2.G(j.f96487a);
            }
            DHParameterSpec dHParameterSpec = this.dhSpec;
            if (!(dHParameterSpec instanceof c) || ((c) dHParameterSpec).d() == null) {
                uVar = new u(new b(s.f96840q5, new h(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).o()), new t(getX()));
            } else {
                q a10 = ((c) this.dhSpec).a();
                v h10 = a10.h();
                uVar = new u(new b(org.bouncycastle.asn1.x9.r.L9, new org.bouncycastle.asn1.x9.d(a10.f(), a10.b(), a10.g(), a10.c(), h10 != null ? new org.bouncycastle.asn1.x9.h(h10.b(), h10.a()) : null).o()), new t(getX()));
            }
            return uVar.G(j.f96487a);
        } catch (Exception unused) {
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
        return this.f98804x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public void setBagAttribute(y yVar, org.bouncycastle.asn1.h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public String toString() {
        return c.b("DH", this.f98804x, new q(this.dhSpec.getP(), this.dhSpec.getG()));
    }
}
