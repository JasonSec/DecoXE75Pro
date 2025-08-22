package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.h0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import to.c;
import vn.a;

public class BCECGOST3410_2012PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, c {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient m0 ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient g gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(String str, m0 m0Var) {
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PublicKey(String str, m0 m0Var, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        if (f10 instanceof h0) {
            h0 h0Var = (h0) f10;
            this.gostParams = new g(h0Var.m(), h0Var.k(), h0Var.l());
        }
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(h.a(f10.a(), f10.f()), f10);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410_2012PublicKey(String str, m0 m0Var, e eVar) {
        this.algorithm = "ECGOST3410-2012";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        this.ecSpec = eVar == null ? createSpec(h.a(f10.a(), f10.f()), f10) : h.g(h.a(eVar.a(), eVar.e()), eVar);
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new m0(h.e(params, eCPublicKey.getW()), h.m((qo.c) null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new m0(h.e(params, eCPublicKeySpec.getW()), h.m((qo.c) null, eCPublicKeySpec.getParams()));
    }

    BCECGOST3410_2012PublicKey(c1 c1Var) {
        this.algorithm = "ECGOST3410-2012";
        populateFromPubKeyInfo(c1Var);
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }

    public BCECGOST3410_2012PublicKey(org.bouncycastle.jce.spec.g gVar, qo.c cVar) {
        this.algorithm = "ECGOST3410-2012";
        if (gVar.a() != null) {
            EllipticCurve a10 = h.a(gVar.a().a(), gVar.a().e());
            this.ecPublicKey = new m0(gVar.b(), i.g(cVar, gVar.a()));
            this.ecSpec = h.g(a10, gVar.a());
            return;
        }
        this.ecPublicKey = new m0(cVar.c().a().h(gVar.b().f().v(), gVar.b().g().v()), h.m(cVar, (ECParameterSpec) null));
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, g0 g0Var) {
        return new ECParameterSpec(ellipticCurve, h.d(g0Var.b()), g0Var.e(), g0Var.c().intValue());
    }

    private void extractBytes(byte[] bArr, int i10, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }

    private void populateFromPubKeyInfo(c1 c1Var) {
        y J = c1Var.J().J();
        d T = c1Var.T();
        this.algorithm = "ECGOST3410-2012";
        try {
            byte[] b02 = ((z) c0.V(T.Z())).b0();
            int i10 = J.T(a.f98439h) ? 64 : 32;
            int i11 = i10 * 2;
            byte[] bArr = new byte[(i11 + 1)];
            bArr[0] = 4;
            for (int i12 = 1; i12 <= i10; i12++) {
                bArr[i12] = b02[i10 - i12];
                bArr[i12 + i10] = b02[i11 - i12];
            }
            g L = g.L(c1Var.J().Q());
            this.gostParams = L;
            org.bouncycastle.jce.spec.c b10 = org.bouncycastle.jce.a.b(b.h(L.S()));
            org.bouncycastle.math.ec.e a10 = b10.a();
            EllipticCurve a11 = h.a(a10, b10.e());
            this.ecPublicKey = new m0(a10.k(bArr), i.g((qo.c) null, b10));
            this.ecSpec = new org.bouncycastle.jce.spec.d(b.h(this.gostParams.S()), a11, h.d(b10.b()), b10.d(), b10.c());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(c1.L(c0.V((byte[]) objectInputStream.readObject())));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    /* access modifiers changed from: package-private */
    public m0 engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    /* access modifiers changed from: package-private */
    public e engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.ecPublicKey.g().e(bCECGOST3410_2012PublicKey.ecPublicKey.g()) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        int i10;
        y yVar;
        w wVar;
        BigInteger v10 = this.ecPublicKey.g().f().v();
        BigInteger v11 = this.ecPublicKey.g().g().v();
        boolean z10 = v10.bitLength() > 256;
        w gostParams2 = getGostParams();
        if (gostParams2 == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof org.bouncycastle.jce.spec.d) {
                y j10 = b.j(((org.bouncycastle.jce.spec.d) eCParameterSpec).c());
                if (z10) {
                    y yVar2 = a.f98435d;
                } else {
                    wVar = new g(j10, a.f98434c);
                }
            } else {
                org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
                wVar = new j(new l(b10, new n(h.f(b10, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            gostParams2 = wVar;
        }
        int i11 = 64;
        if (z10) {
            yVar = a.f98439h;
            i10 = 64;
            i11 = 128;
        } else {
            yVar = a.f98438g;
            i10 = 32;
        }
        byte[] bArr = new byte[i11];
        int i12 = i11 / 2;
        extractBytes(bArr, i12, 0, v10);
        extractBytes(bArr, i12, i10, v11);
        try {
            return org.bouncycastle.jcajce.provider.asymmetric.util.l.e(new c1(new org.bouncycastle.asn1.x509.b(yVar, gostParams2), (org.bouncycastle.asn1.h) new f2(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
    }

    public g getGostParams() {
        if (this.gostParams == null && (this.ecSpec instanceof org.bouncycastle.jce.spec.d)) {
            this.gostParams = this.ecPublicKey.g().f().v().bitLength() > 256 ? new g(b.j(((org.bouncycastle.jce.spec.d) this.ecSpec).c()), a.f98435d) : new g(b.j(((org.bouncycastle.jce.spec.d) this.ecSpec).c()), a.f98434c);
        }
        return this.gostParams;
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

    public org.bouncycastle.math.ec.i getQ() {
        return this.ecSpec == null ? this.ecPublicKey.g().k() : this.ecPublicKey.g();
    }

    public ECPoint getW() {
        return h.d(this.ecPublicKey.g());
    }

    public int hashCode() {
        return this.ecPublicKey.g().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return i.p(this.algorithm, this.ecPublicKey.g(), engineGetSpec());
    }
}
