package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.d1;
import org.bouncycastle.jcajce.provider.asymmetric.util.j;
import org.bouncycastle.jcajce.provider.asymmetric.util.l;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.n;
import org.bouncycastle.jce.spec.p;
import org.bouncycastle.jce.spec.q;
import to.f;

public class BCGOST3410PublicKey implements GOST3410PublicKey {
    static final long serialVersionUID = -6251023343619275990L;
    private transient f gost3410Spec;

    /* renamed from: y  reason: collision with root package name */
    private BigInteger f98997y;

    BCGOST3410PublicKey(BigInteger bigInteger, n nVar) {
        this.f98997y = bigInteger;
        this.gost3410Spec = nVar;
    }

    BCGOST3410PublicKey(c1 c1Var) {
        g L = g.L(c1Var.J().Q());
        try {
            byte[] b02 = ((f2) c1Var.V()).b0();
            byte[] bArr = new byte[b02.length];
            for (int i10 = 0; i10 != b02.length; i10++) {
                bArr[i10] = b02[(b02.length - 1) - i10];
            }
            this.f98997y = new BigInteger(1, bArr);
            this.gost3410Spec = n.e(L);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    BCGOST3410PublicKey(d1 d1Var, n nVar) {
        this.f98997y = d1Var.g();
        this.gost3410Spec = nVar;
    }

    BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey) {
        this.f98997y = gOST3410PublicKey.getY();
        this.gost3410Spec = gOST3410PublicKey.getParameters();
    }

    BCGOST3410PublicKey(q qVar) {
        this.f98997y = qVar.d();
        this.gost3410Spec = new n(new p(qVar.b(), qVar.c(), qVar.a()));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new n(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new n(new p((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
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
        if (!(obj instanceof BCGOST3410PublicKey)) {
            return false;
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
        return this.f98997y.equals(bCGOST3410PublicKey.f98997y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec);
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public byte[] getEncoded() {
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[(byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length)];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = byteArray[(byteArray.length - 1) - i10];
        }
        try {
            f fVar = this.gost3410Spec;
            return l.e(fVar instanceof n ? fVar.b() != null ? new c1(new b(a.f96034l, new g(new y(this.gost3410Spec.c()), new y(this.gost3410Spec.d()), new y(this.gost3410Spec.b()))), (h) new f2(bArr)) : new c1(new b(a.f96034l, new g(new y(this.gost3410Spec.c()), new y(this.gost3410Spec.d()))), (h) new f2(bArr)) : new c1(new b(a.f96034l), (h) new f2(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public f getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getY() {
        return this.f98997y;
    }

    public int hashCode() {
        return this.f98997y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            return c.c("GOST3410", this.f98997y, ((d1) j.b(this)).f());
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
