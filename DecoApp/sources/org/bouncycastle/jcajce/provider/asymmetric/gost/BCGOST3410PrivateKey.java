package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.c1;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.spec.n;
import org.bouncycastle.jce.spec.o;
import org.bouncycastle.jce.spec.p;
import to.f;
import to.g;

public class BCGOST3410PrivateKey implements GOST3410PrivateKey, g {
    static final long serialVersionUID = 8581661527592305464L;
    private transient g attrCarrier = new m();
    private transient f gost3410Spec;

    /* renamed from: x  reason: collision with root package name */
    private BigInteger f98996x;

    protected BCGOST3410PrivateKey() {
    }

    BCGOST3410PrivateKey(u uVar) throws IOException {
        BigInteger bigInteger;
        org.bouncycastle.asn1.cryptopro.g L = org.bouncycastle.asn1.cryptopro.g.L(uVar.S().Q());
        h Y = uVar.Y();
        if (Y instanceof t) {
            bigInteger = t.Z(Y).b0();
        } else {
            byte[] b02 = z.Z(uVar.Y()).b0();
            byte[] bArr = new byte[b02.length];
            for (int i10 = 0; i10 != b02.length; i10++) {
                bArr[i10] = b02[(b02.length - 1) - i10];
            }
            bigInteger = new BigInteger(1, bArr);
        }
        this.f98996x = bigInteger;
        this.gost3410Spec = n.e(L);
    }

    BCGOST3410PrivateKey(c1 c1Var, n nVar) {
        this.f98996x = c1Var.g();
        this.gost3410Spec = nVar;
        if (nVar == null) {
            throw new IllegalArgumentException("spec is null");
        }
    }

    BCGOST3410PrivateKey(GOST3410PrivateKey gOST3410PrivateKey) {
        this.f98996x = gOST3410PrivateKey.getX();
        this.gost3410Spec = gOST3410PrivateKey.getParameters();
    }

    BCGOST3410PrivateKey(o oVar) {
        this.f98996x = oVar.d();
        this.gost3410Spec = new n(new p(oVar.b(), oVar.c(), oVar.a()));
    }

    private boolean compareObj(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new n(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        } else {
            this.gost3410Spec = new n(new p((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
            objectInputStream.readObject();
            objectInputStream.readObject();
        }
        this.attrCarrier = new m();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object obj;
        objectOutputStream.defaultWriteObject();
        if (this.gost3410Spec.c() != null) {
            obj = this.gost3410Spec.c();
        } else {
            objectOutputStream.writeObject((Object) null);
            objectOutputStream.writeObject(this.gost3410Spec.a().b());
            objectOutputStream.writeObject(this.gost3410Spec.a().c());
            obj = this.gost3410Spec.a().a();
        }
        objectOutputStream.writeObject(obj);
        objectOutputStream.writeObject(this.gost3410Spec.d());
        objectOutputStream.writeObject(this.gost3410Spec.b());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PrivateKey)) {
            return false;
        }
        GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) obj;
        return getX().equals(gOST3410PrivateKey.getX()) && getParameters().a().equals(gOST3410PrivateKey.getParameters().a()) && getParameters().d().equals(gOST3410PrivateKey.getParameters().d()) && compareObj(getParameters().b(), gOST3410PrivateKey.getParameters().b());
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        byte[] byteArray = getX().toByteArray();
        byte[] bArr = new byte[(byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length)];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = byteArray[(byteArray.length - 1) - i10];
        }
        try {
            return (this.gost3410Spec instanceof n ? new u(new b(a.f96034l, new org.bouncycastle.asn1.cryptopro.g(new y(this.gost3410Spec.c()), new y(this.gost3410Spec.d()))), new f2(bArr)) : new u(new b(a.f96034l), new f2(bArr))).G(j.f96487a);
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public f getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getX() {
        return this.f98996x;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.gost3410Spec.hashCode();
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public String toString() {
        try {
            return c.b("GOST3410", this.f98996x, ((c1) org.bouncycastle.jcajce.provider.asymmetric.util.j.a(this)).f());
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
