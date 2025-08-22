package org.bouncycastle.jcajce.provider.asymmetric.dstu;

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
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.ua.d;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.jce.spec.g;
import to.c;

public class BCDSTU4145PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, c {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient d dstuParams;
    private transient m0 ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(String str, m0 m0Var) {
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        this.ecSpec = null;
    }

    public BCDSTU4145PublicKey(String str, m0 m0Var, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(h.a(f10.a(), f10.f()), f10);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCDSTU4145PublicKey(String str, m0 m0Var, e eVar) {
        this.algorithm = "DSTU4145";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecSpec = eVar == null ? createSpec(h.a(f10.a(), f10.f()), f10) : h.g(h.a(eVar.a(), eVar.e()), eVar);
        this.ecPublicKey = m0Var;
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "DSTU4145";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new m0(h.e(params, eCPublicKeySpec.getW()), h.m((qo.c) null, this.ecSpec));
    }

    BCDSTU4145PublicKey(c1 c1Var) {
        this.algorithm = "DSTU4145";
        populateFromPubKeyInfo(c1Var);
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.algorithm = "DSTU4145";
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }

    public BCDSTU4145PublicKey(g gVar, qo.c cVar) {
        this.algorithm = "DSTU4145";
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v21, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v22, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1 r15) {
        /*
            r14 = this;
            org.bouncycastle.asn1.d r0 = r15.T()
            java.lang.String r1 = "DSTU4145"
            r14.algorithm = r1
            byte[] r0 = r0.Z()     // Catch:{ IOException -> 0x015c }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.asn1.c0.V(r0)     // Catch:{ IOException -> 0x015c }
            org.bouncycastle.asn1.z r0 = (org.bouncycastle.asn1.z) r0     // Catch:{ IOException -> 0x015c }
            byte[] r0 = r0.b0()
            org.bouncycastle.asn1.x509.b r1 = r15.J()
            org.bouncycastle.asn1.y r1 = r1.J()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.ua.g.f97098b
            boolean r1 = r1.T(r2)
            if (r1 == 0) goto L_0x0029
            r14.reverseBytes(r0)
        L_0x0029:
            org.bouncycastle.asn1.x509.b r1 = r15.J()
            org.bouncycastle.asn1.h r1 = r1.Q()
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r1)
            r3 = 0
            org.bouncycastle.asn1.h r3 = r1.c0(r3)
            boolean r3 = r3 instanceof org.bouncycastle.asn1.t
            r4 = 0
            if (r3 == 0) goto L_0x005f
            org.bouncycastle.asn1.x9.l r15 = org.bouncycastle.asn1.x9.l.V(r1)
            org.bouncycastle.jce.spec.e r1 = new org.bouncycastle.jce.spec.e
            org.bouncycastle.math.ec.e r6 = r15.K()
            org.bouncycastle.math.ec.i r7 = r15.S()
            java.math.BigInteger r8 = r15.W()
            java.math.BigInteger r9 = r15.T()
            byte[] r10 = r15.X()
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            goto L_0x00f9
        L_0x005f:
            org.bouncycastle.asn1.ua.d r1 = org.bouncycastle.asn1.ua.d.Q(r1)
            r14.dstuParams = r1
            boolean r1 = r1.T()
            if (r1 == 0) goto L_0x0096
            org.bouncycastle.asn1.ua.d r15 = r14.dstuParams
            org.bouncycastle.asn1.y r15 = r15.S()
            org.bouncycastle.crypto.params.g0 r1 = org.bouncycastle.asn1.ua.c.a(r15)
            org.bouncycastle.jce.spec.c r2 = new org.bouncycastle.jce.spec.c
            java.lang.String r6 = r15.d0()
            org.bouncycastle.math.ec.e r7 = r1.a()
            org.bouncycastle.math.ec.i r8 = r1.b()
            java.math.BigInteger r9 = r1.e()
            java.math.BigInteger r10 = r1.c()
            byte[] r11 = r1.f()
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1 = r2
        L_0x0094:
            r15 = r4
            goto L_0x00f9
        L_0x0096:
            org.bouncycastle.asn1.ua.d r1 = r14.dstuParams
            org.bouncycastle.asn1.ua.b r1 = r1.L()
            byte[] r3 = r1.K()
            org.bouncycastle.asn1.x509.b r5 = r15.J()
            org.bouncycastle.asn1.y r5 = r5.J()
            boolean r5 = r5.T(r2)
            if (r5 == 0) goto L_0x00b1
            r14.reverseBytes(r3)
        L_0x00b1:
            org.bouncycastle.asn1.ua.a r5 = r1.L()
            org.bouncycastle.math.ec.e$e r13 = new org.bouncycastle.math.ec.e$e
            int r7 = r5.S()
            int r8 = r5.K()
            int r9 = r5.L()
            int r10 = r5.Q()
            java.math.BigInteger r11 = r1.J()
            java.math.BigInteger r12 = new java.math.BigInteger
            r5 = 1
            r12.<init>(r5, r3)
            r6 = r13
            r6.<init>((int) r7, (int) r8, (int) r9, (int) r10, (java.math.BigInteger) r11, (java.math.BigInteger) r12)
            byte[] r3 = r1.Q()
            org.bouncycastle.asn1.x509.b r15 = r15.J()
            org.bouncycastle.asn1.y r15 = r15.J()
            boolean r15 = r15.T(r2)
            if (r15 == 0) goto L_0x00ea
            r14.reverseBytes(r3)
        L_0x00ea:
            org.bouncycastle.jce.spec.e r15 = new org.bouncycastle.jce.spec.e
            org.bouncycastle.math.ec.i r2 = org.bouncycastle.asn1.ua.e.a(r13, r3)
            java.math.BigInteger r1 = r1.T()
            r15.<init>(r13, r2, r1)
            r1 = r15
            goto L_0x0094
        L_0x00f9:
            org.bouncycastle.math.ec.e r2 = r1.a()
            byte[] r3 = r1.e()
            java.security.spec.EllipticCurve r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.asn1.ua.d r3 = r14.dstuParams
            if (r3 == 0) goto L_0x0144
            org.bouncycastle.math.ec.i r15 = r1.b()
            java.security.spec.ECPoint r8 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r15)
            org.bouncycastle.asn1.ua.d r15 = r14.dstuParams
            boolean r15 = r15.T()
            if (r15 == 0) goto L_0x0132
            org.bouncycastle.asn1.ua.d r15 = r14.dstuParams
            org.bouncycastle.asn1.y r15 = r15.S()
            java.lang.String r6 = r15.d0()
            org.bouncycastle.jce.spec.d r15 = new org.bouncycastle.jce.spec.d
            java.math.BigInteger r9 = r1.d()
            java.math.BigInteger r10 = r1.c()
            r5 = r15
            r5.<init>((java.lang.String) r6, (java.security.spec.EllipticCurve) r7, (java.security.spec.ECPoint) r8, (java.math.BigInteger) r9, (java.math.BigInteger) r10)
            goto L_0x0148
        L_0x0132:
            java.security.spec.ECParameterSpec r15 = new java.security.spec.ECParameterSpec
            java.math.BigInteger r3 = r1.d()
            java.math.BigInteger r1 = r1.c()
            int r1 = r1.intValue()
            r15.<init>(r7, r8, r3, r1)
            goto L_0x0148
        L_0x0144:
            java.security.spec.ECParameterSpec r15 = org.bouncycastle.jcajce.provider.asymmetric.util.h.j(r15)
        L_0x0148:
            r14.ecSpec = r15
            org.bouncycastle.crypto.params.m0 r15 = new org.bouncycastle.crypto.params.m0
            org.bouncycastle.math.ec.i r0 = org.bouncycastle.asn1.ua.e.a(r2, r0)
            java.security.spec.ECParameterSpec r1 = r14.ecSpec
            org.bouncycastle.crypto.params.g0 r1 = org.bouncycastle.jcajce.provider.asymmetric.util.h.m(r4, r1)
            r15.<init>(r0, r1)
            r14.ecPublicKey = r15
            return
        L_0x015c:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error recovering public key"
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(c1.L(c0.V((byte[]) objectInputStream.readObject())));
    }

    private void reverseBytes(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[(bArr.length - 1) - i10];
            bArr[(bArr.length - 1) - i10] = b10;
        }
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
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.ecPublicKey.g().e(bCDSTU4145PublicKey.ecPublicKey.g()) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        w wVar = this.dstuParams;
        if (wVar == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof org.bouncycastle.jce.spec.d) {
                wVar = new d(new y(((org.bouncycastle.jce.spec.d) this.ecSpec).c()));
            } else {
                org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
                wVar = new j(new l(b10, new n(h.f(b10, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        try {
            return org.bouncycastle.jcajce.provider.asymmetric.util.l.e(new c1(new b(org.bouncycastle.asn1.ua.g.f97099c, wVar), (org.bouncycastle.asn1.h) new f2(org.bouncycastle.asn1.ua.e.b(this.ecPublicKey.g()))));
        } catch (IOException unused) {
            return null;
        }
    }

    public String getFormat() {
        return "X.509";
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
        org.bouncycastle.math.ec.i g10 = this.ecPublicKey.g();
        return this.ecSpec == null ? g10.k() : g10;
    }

    public byte[] getSbox() {
        d dVar = this.dstuParams;
        return dVar != null ? dVar.J() : d.K();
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
