package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.jce.spec.f;
import to.c;
import to.g;

public class BCECGOST3410PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, g, c {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410";
    private transient m attrCarrier = new m();

    /* renamed from: d  reason: collision with root package name */
    private transient BigInteger f98912d;
    private transient ECParameterSpec ecSpec;
    private transient h gostParams;
    private transient d publicKey;
    private boolean withCompression;

    protected BCECGOST3410PrivateKey() {
    }

    public BCECGOST3410PrivateKey(String str, l0 l0Var) {
        this.algorithm = str;
        this.f98912d = l0Var.g();
        this.ecSpec = null;
    }

    public BCECGOST3410PrivateKey(String str, l0 l0Var, BCECGOST3410PublicKey bCECGOST3410PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        this.f98912d = l0Var.g();
        if (eCParameterSpec == null) {
            g0 f10 = l0Var.f();
            eCParameterSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(f10.a(), f10.f()), org.bouncycastle.jcajce.provider.asymmetric.util.h.d(f10.b()), f10.e(), f10.c().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(String str, l0 l0Var, BCECGOST3410PublicKey bCECGOST3410PublicKey, e eVar) {
        this.algorithm = str;
        this.f98912d = l0Var.g();
        if (eVar == null) {
            g0 f10 = l0Var.f();
            this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(f10.a(), f10.f()), org.bouncycastle.jcajce.provider.asymmetric.util.h.d(f10.b()), f10.e(), f10.c().intValue());
        } else {
            this.ecSpec = new ECParameterSpec(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(eVar.a(), eVar.e()), org.bouncycastle.jcajce.provider.asymmetric.util.h.d(eVar.b()), eVar.d(), eVar.c().intValue());
        }
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey) {
        this.f98912d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f98912d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCECGOST3410PrivateKey(u uVar) throws IOException {
        populateFromPrivKeyInfo(uVar);
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey) {
        this.f98912d = bCECGOST3410PrivateKey.f98912d;
        this.ecSpec = bCECGOST3410PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410PrivateKey.publicKey;
        this.gostParams = bCECGOST3410PrivateKey.gostParams;
    }

    public BCECGOST3410PrivateKey(f fVar) {
        this.f98912d = fVar.b();
        this.ecSpec = fVar.a() != null ? org.bouncycastle.jcajce.provider.asymmetric.util.h.g(org.bouncycastle.jcajce.provider.asymmetric.util.h.a(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
    }

    private void extractBytes(byte[] bArr, int i10, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i11 = 0; i11 != 32; i11++) {
            bArr[i10 + i11] = byteArray[(byteArray.length - 1) - i11];
        }
    }

    private d getPublicKeyDetails(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        try {
            return c1.L(c0.V(bCECGOST3410PublicKey.getEncoded())).T();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0128  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u r11) throws java.io.IOException {
        /*
            r10 = this;
            org.bouncycastle.asn1.x509.b r0 = r11.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.c0 r1 = r0.o()
            boolean r2 = r1 instanceof org.bouncycastle.asn1.f0
            if (r2 == 0) goto L_0x0097
            org.bouncycastle.asn1.f0 r2 = org.bouncycastle.asn1.f0.a0(r1)
            int r2 = r2.size()
            r3 = 2
            if (r2 == r3) goto L_0x0026
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r1)
            int r1 = r1.size()
            r2 = 3
            if (r1 != r2) goto L_0x0097
        L_0x0026:
            org.bouncycastle.asn1.cryptopro.g r0 = org.bouncycastle.asn1.cryptopro.g.L(r0)
            r10.gostParams = r0
            org.bouncycastle.asn1.y r1 = r0.S()
            java.lang.String r1 = org.bouncycastle.asn1.cryptopro.b.h(r1)
            org.bouncycastle.jce.spec.c r1 = org.bouncycastle.jce.a.b(r1)
            org.bouncycastle.math.ec.e r2 = r1.a()
            byte[] r3 = r1.e()
            java.security.spec.EllipticCurve r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.jce.spec.d r2 = new org.bouncycastle.jce.spec.d
            org.bouncycastle.asn1.y r0 = r0.S()
            java.lang.String r5 = org.bouncycastle.asn1.cryptopro.b.h(r0)
            org.bouncycastle.math.ec.i r0 = r1.b()
            java.security.spec.ECPoint r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r8 = r1.d()
            java.math.BigInteger r9 = r1.c()
            r4 = r2
            r4.<init>((java.lang.String) r5, (java.security.spec.EllipticCurve) r6, (java.security.spec.ECPoint) r7, (java.math.BigInteger) r8, (java.math.BigInteger) r9)
            r10.ecSpec = r2
            org.bouncycastle.asn1.h r11 = r11.Y()
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x0076
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.b0()
            goto L_0x0125
        L_0x0076:
            org.bouncycastle.asn1.z r11 = org.bouncycastle.asn1.z.Z(r11)
            byte[] r11 = r11.b0()
            int r0 = r11.length
            byte[] r0 = new byte[r0]
            r1 = 0
        L_0x0082:
            int r2 = r11.length
            r3 = 1
            if (r1 == r2) goto L_0x0090
            int r2 = r11.length
            int r2 = r2 - r3
            int r2 = r2 - r1
            byte r2 = r11[r2]
            r0[r1] = r2
            int r1 = r1 + 1
            goto L_0x0082
        L_0x0090:
            java.math.BigInteger r11 = new java.math.BigInteger
            r11.<init>(r3, r0)
            goto L_0x0125
        L_0x0097:
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            if (r1 == 0) goto L_0x00dc
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.y.e0(r0)
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r0)
            if (r1 == 0) goto L_0x00d6
            java.lang.String r3 = org.bouncycastle.jcajce.provider.asymmetric.util.i.e(r0)
            org.bouncycastle.math.ec.e r0 = r1.K()
            byte[] r2 = r1.X()
            java.security.spec.EllipticCurve r4 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r0, r2)
            org.bouncycastle.jce.spec.d r0 = new org.bouncycastle.jce.spec.d
            org.bouncycastle.math.ec.i r2 = r1.S()
            java.security.spec.ECPoint r5 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r2)
            java.math.BigInteger r6 = r1.W()
            java.math.BigInteger r7 = r1.T()
            r2 = r0
            r2.<init>((java.lang.String) r3, (java.security.spec.EllipticCurve) r4, (java.security.spec.ECPoint) r5, (java.math.BigInteger) r6, (java.math.BigInteger) r7)
            goto L_0x00e3
        L_0x00d6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>()
            throw r11
        L_0x00dc:
            boolean r1 = r0.Q()
            if (r1 == 0) goto L_0x00e6
            r0 = 0
        L_0x00e3:
            r10.ecSpec = r0
            goto L_0x0115
        L_0x00e6:
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.x9.l.V(r0)
            org.bouncycastle.math.ec.e r1 = r0.K()
            byte[] r2 = r0.X()
            java.security.spec.EllipticCurve r1 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r1, r2)
            java.security.spec.ECParameterSpec r2 = new java.security.spec.ECParameterSpec
            org.bouncycastle.math.ec.i r3 = r0.S()
            java.security.spec.ECPoint r3 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r3)
            java.math.BigInteger r4 = r0.W()
            java.math.BigInteger r0 = r0.T()
            int r0 = r0.intValue()
            r2.<init>(r1, r3, r4, r0)
            r10.ecSpec = r2
        L_0x0115:
            org.bouncycastle.asn1.h r11 = r11.Y()
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x0128
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.c0()
        L_0x0125:
            r10.f98912d = r11
            goto L_0x0138
        L_0x0128:
            org.bouncycastle.asn1.sec.a r11 = org.bouncycastle.asn1.sec.a.J(r11)
            java.math.BigInteger r0 = r11.K()
            r10.f98912d = r0
            org.bouncycastle.asn1.d r11 = r11.T()
            r10.publicKey = r11
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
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
        return eCParameterSpec != null ? org.bouncycastle.jcajce.provider.asymmetric.util.h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        return getD().equals(bCECGOST3410PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410PrivateKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public BigInteger getD() {
        return this.f98912d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r9 = this;
            org.bouncycastle.asn1.h r0 = r9.gostParams
            java.lang.String r1 = "DER"
            r2 = 0
            if (r0 == 0) goto L_0x002c
            r0 = 32
            byte[] r0 = new byte[r0]
            r3 = 0
            java.math.BigInteger r4 = r9.getS()
            r9.extractBytes(r0, r3, r4)
            org.bouncycastle.asn1.pkcs.u r3 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x002b }
            org.bouncycastle.asn1.x509.b r4 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x002b }
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.cryptopro.a.f96035m     // Catch:{ IOException -> 0x002b }
            org.bouncycastle.asn1.h r6 = r9.gostParams     // Catch:{ IOException -> 0x002b }
            r4.<init>(r5, r6)     // Catch:{ IOException -> 0x002b }
            org.bouncycastle.asn1.f2 r5 = new org.bouncycastle.asn1.f2     // Catch:{ IOException -> 0x002b }
            r5.<init>((byte[]) r0)     // Catch:{ IOException -> 0x002b }
            r3.<init>(r4, r5)     // Catch:{ IOException -> 0x002b }
            byte[] r0 = r3.G(r1)     // Catch:{ IOException -> 0x002b }
            return r0
        L_0x002b:
            return r2
        L_0x002c:
            java.security.spec.ECParameterSpec r0 = r9.ecSpec
            boolean r3 = r0 instanceof org.bouncycastle.jce.spec.d
            if (r3 == 0) goto L_0x0051
            org.bouncycastle.jce.spec.d r0 = (org.bouncycastle.jce.spec.d) r0
            java.lang.String r0 = r0.c()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.k(r0)
            if (r0 != 0) goto L_0x004b
            org.bouncycastle.asn1.y r0 = new org.bouncycastle.asn1.y
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            org.bouncycastle.jce.spec.d r3 = (org.bouncycastle.jce.spec.d) r3
            java.lang.String r3 = r3.c()
            r0.<init>(r3)
        L_0x004b:
            org.bouncycastle.asn1.x9.j r3 = new org.bouncycastle.asn1.x9.j
            r3.<init>((org.bouncycastle.asn1.y) r0)
            goto L_0x00a4
        L_0x0051:
            if (r0 != 0) goto L_0x0065
            org.bouncycastle.asn1.x9.j r3 = new org.bouncycastle.asn1.x9.j
            org.bouncycastle.asn1.d2 r0 = org.bouncycastle.asn1.d2.f96091b
            r3.<init>((org.bouncycastle.asn1.u) r0)
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r4 = r9.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r2, r4)
            goto L_0x00b4
        L_0x0065:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            org.bouncycastle.math.ec.e r4 = org.bouncycastle.jcajce.provider.asymmetric.util.h.b(r0)
            org.bouncycastle.asn1.x9.l r0 = new org.bouncycastle.asn1.x9.l
            org.bouncycastle.asn1.x9.n r5 = new org.bouncycastle.asn1.x9.n
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            java.security.spec.ECPoint r3 = r3.getGenerator()
            org.bouncycastle.math.ec.i r3 = org.bouncycastle.jcajce.provider.asymmetric.util.h.f(r4, r3)
            boolean r6 = r9.withCompression
            r5.<init>((org.bouncycastle.math.ec.i) r3, (boolean) r6)
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            java.math.BigInteger r6 = r3.getOrder()
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            int r3 = r3.getCofactor()
            long r7 = (long) r3
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            java.security.spec.EllipticCurve r3 = r3.getCurve()
            byte[] r8 = r3.getSeed()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            org.bouncycastle.asn1.x9.j r3 = new org.bouncycastle.asn1.x9.j
            r3.<init>((org.bouncycastle.asn1.x9.l) r0)
        L_0x00a4:
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r4 = r9.ecSpec
            java.math.BigInteger r4 = r4.getOrder()
            java.math.BigInteger r5 = r9.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r4, r5)
        L_0x00b4:
            org.bouncycastle.asn1.d r4 = r9.publicKey
            if (r4 == 0) goto L_0x00c4
            org.bouncycastle.asn1.sec.a r4 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r5 = r9.getS()
            org.bouncycastle.asn1.d r6 = r9.publicKey
            r4.<init>(r0, r5, r6, r3)
            goto L_0x00cd
        L_0x00c4:
            org.bouncycastle.asn1.sec.a r4 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r5 = r9.getS()
            r4.<init>((int) r0, (java.math.BigInteger) r5, (org.bouncycastle.asn1.h) r3)
        L_0x00cd:
            org.bouncycastle.asn1.pkcs.u r0 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x00e6 }
            org.bouncycastle.asn1.x509.b r5 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x00e6 }
            org.bouncycastle.asn1.y r6 = org.bouncycastle.asn1.cryptopro.a.f96035m     // Catch:{ IOException -> 0x00e6 }
            org.bouncycastle.asn1.c0 r3 = r3.o()     // Catch:{ IOException -> 0x00e6 }
            r5.<init>(r6, r3)     // Catch:{ IOException -> 0x00e6 }
            org.bouncycastle.asn1.c0 r3 = r4.o()     // Catch:{ IOException -> 0x00e6 }
            r0.<init>(r5, r3)     // Catch:{ IOException -> 0x00e6 }
            byte[] r0 = r0.G(r1)     // Catch:{ IOException -> 0x00e6 }
            return r0
        L_0x00e6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public e getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return org.bouncycastle.jcajce.provider.asymmetric.util.h.h(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public BigInteger getS() {
        return this.f98912d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return i.o(this.algorithm, this.f98912d, engineGetSpec());
    }
}
