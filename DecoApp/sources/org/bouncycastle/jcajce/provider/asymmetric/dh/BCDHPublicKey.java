package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.pkcs.h;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.d;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.params.v;
import org.bouncycastle.jcajce.provider.asymmetric.util.l;
import org.bouncycastle.jcajce.spec.c;
import org.bouncycastle.jcajce.spec.e;

public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient s dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient c1 info;

    /* renamed from: y  reason: collision with root package name */
    private BigInteger f98805y;

    BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f98805y = bigInteger;
        this.dhSpec = dHParameterSpec;
        this.dhPublicKey = dHParameterSpec instanceof c ? new s(bigInteger, ((c) dHParameterSpec).a()) : new s(bigInteger, new q(dHParameterSpec.getP(), dHParameterSpec.getG()));
    }

    BCDHPublicKey(DHPublicKey dHPublicKey) {
        this.f98805y = dHPublicKey.getY();
        DHParameterSpec params = dHPublicKey.getParams();
        this.dhSpec = params;
        if (params instanceof c) {
            this.dhPublicKey = new s(this.f98805y, ((c) params).a());
        } else {
            this.dhPublicKey = new s(this.f98805y, new q(this.dhSpec.getP(), this.dhSpec.getG()));
        }
    }

    BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f98805y = dHPublicKeySpec.getY();
        this.dhSpec = dHPublicKeySpec instanceof e ? ((e) dHPublicKeySpec).a() : new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (dHParameterSpec instanceof c) {
            this.dhPublicKey = new s(this.f98805y, ((c) dHParameterSpec).a());
        } else {
            this.dhPublicKey = new s(this.f98805y, new q(dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
        }
    }

    public BCDHPublicKey(c1 c1Var) {
        s sVar;
        this.info = c1Var;
        try {
            this.f98805y = ((t) c1Var.V()).c0();
            f0 a02 = f0.a0(c1Var.J().Q());
            y J = c1Var.J().J();
            if (J.T(org.bouncycastle.asn1.pkcs.s.f96840q5) || isPKCSParam(a02)) {
                h K = h.K(a02);
                if (K.L() != null) {
                    this.dhSpec = new DHParameterSpec(K.Q(), K.J(), K.L().intValue());
                    sVar = new s(this.f98805y, new q(this.dhSpec.getP(), this.dhSpec.getG(), (BigInteger) null, this.dhSpec.getL()));
                } else {
                    this.dhSpec = new DHParameterSpec(K.Q(), K.J());
                    sVar = new s(this.f98805y, new q(this.dhSpec.getP(), this.dhSpec.getG()));
                }
                this.dhPublicKey = sVar;
            } else if (J.T(r.L9)) {
                d K2 = d.K(a02);
                org.bouncycastle.asn1.x9.h W = K2.W();
                if (W != null) {
                    this.dhPublicKey = new s(this.f98805y, new q(K2.T(), K2.J(), K2.V(), K2.Q(), new v(W.Q(), W.L().intValue())));
                } else {
                    this.dhPublicKey = new s(this.f98805y, new q(K2.T(), K2.J(), K2.V(), K2.Q(), (v) null));
                }
                this.dhSpec = new c(this.dhPublicKey.f());
            } else {
                throw new IllegalArgumentException("unknown algorithm type: " + J);
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    BCDHPublicKey(s sVar) {
        this.f98805y = sVar.g();
        this.dhSpec = new c(sVar.f());
        this.dhPublicKey = sVar;
    }

    private boolean isPKCSParam(f0 f0Var) {
        if (f0Var.size() == 2) {
            return true;
        }
        if (f0Var.size() > 3) {
            return false;
        }
        return t.Z(f0Var.c0(2)).c0().compareTo(BigInteger.valueOf((long) t.Z(f0Var.c0(0)).c0().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public s engineGetKeyParameters() {
        return this.dhPublicKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    public String getAlgorithm() {
        return "DH";
    }

    public byte[] getEncoded() {
        c1 c1Var = this.info;
        if (c1Var != null) {
            return l.e(c1Var);
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (!(dHParameterSpec instanceof c) || ((c) dHParameterSpec).d() == null) {
            return l.c(new b(org.bouncycastle.asn1.pkcs.s.f96840q5, new h(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).o()), new t(this.f98805y));
        }
        q a10 = ((c) this.dhSpec).a();
        v h10 = a10.h();
        return l.c(new b(r.L9, new d(a10.f(), a10.b(), a10.g(), a10.c(), h10 != null ? new org.bouncycastle.asn1.x9.h(h10.b(), h10.a()) : null).o()), new t(this.f98805y));
    }

    public String getFormat() {
        return "X.509";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getY() {
        return this.f98805y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        return c.c("DH", this.f98805y, new q(this.dhSpec.getP(), this.dhSpec.getG()));
    }
}
