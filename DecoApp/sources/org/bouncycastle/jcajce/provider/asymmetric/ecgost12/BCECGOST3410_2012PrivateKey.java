package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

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
import org.bouncycastle.asn1.x509.c1;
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

public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, g, c {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410-2012";
    private transient m attrCarrier = new m();

    /* renamed from: d  reason: collision with root package name */
    private transient BigInteger f98927d;
    private transient ECParameterSpec ecSpec;
    private transient org.bouncycastle.asn1.cryptopro.g gostParams;
    private transient d publicKey;
    private boolean withCompression;

    protected BCECGOST3410_2012PrivateKey() {
    }

    public BCECGOST3410_2012PrivateKey(String str, l0 l0Var) {
        this.algorithm = str;
        this.f98927d = l0Var.g();
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PrivateKey(String str, l0 l0Var, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, ECParameterSpec eCParameterSpec) {
        g0 f10 = l0Var.f();
        this.algorithm = str;
        this.f98927d = l0Var.g();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(String str, l0 l0Var, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, e eVar) {
        g0 f10 = l0Var.f();
        this.algorithm = str;
        this.f98927d = l0Var.g();
        this.ecSpec = eVar == null ? new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue()) : new ECParameterSpec(h.a(eVar.a(), eVar.e()), h.d(eVar.b()), eVar.d(), eVar.c().intValue());
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKey eCPrivateKey) {
        this.f98927d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f98927d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCECGOST3410_2012PrivateKey(u uVar) throws IOException {
        populateFromPrivKeyInfo(uVar);
    }

    public BCECGOST3410_2012PrivateKey(BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey) {
        this.f98927d = bCECGOST3410_2012PrivateKey.f98927d;
        this.ecSpec = bCECGOST3410_2012PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410_2012PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410_2012PrivateKey.publicKey;
        this.gostParams = bCECGOST3410_2012PrivateKey.gostParams;
    }

    public BCECGOST3410_2012PrivateKey(f fVar) {
        this.f98927d = fVar.b();
        this.ecSpec = fVar.a() != null ? h.g(h.a(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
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

    private d getPublicKeyDetails(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        return c1.L(bCECGOST3410_2012PublicKey.getEncoded()).T();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u r11) throws java.io.IOException {
        /*
            r10 = this;
            org.bouncycastle.asn1.x509.b r0 = r11.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.c0 r0 = r0.o()
            boolean r1 = r0 instanceof org.bouncycastle.asn1.f0
            if (r1 == 0) goto L_0x00bc
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r0)
            int r1 = r1.size()
            r2 = 2
            if (r1 == r2) goto L_0x0026
            org.bouncycastle.asn1.f0 r0 = org.bouncycastle.asn1.f0.a0(r0)
            int r0 = r0.size()
            r1 = 3
            if (r0 != r1) goto L_0x00bc
        L_0x0026:
            org.bouncycastle.asn1.x509.b r0 = r11.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.cryptopro.g r0 = org.bouncycastle.asn1.cryptopro.g.L(r0)
            r10.gostParams = r0
            org.bouncycastle.asn1.y r0 = r0.S()
            java.lang.String r0 = org.bouncycastle.asn1.cryptopro.b.h(r0)
            org.bouncycastle.jce.spec.c r0 = org.bouncycastle.jce.a.b(r0)
            org.bouncycastle.math.ec.e r1 = r0.a()
            byte[] r2 = r0.e()
            java.security.spec.EllipticCurve r5 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r1, r2)
            org.bouncycastle.jce.spec.d r1 = new org.bouncycastle.jce.spec.d
            org.bouncycastle.asn1.cryptopro.g r2 = r10.gostParams
            org.bouncycastle.asn1.y r2 = r2.S()
            java.lang.String r4 = org.bouncycastle.asn1.cryptopro.b.h(r2)
            org.bouncycastle.math.ec.i r2 = r0.b()
            java.security.spec.ECPoint r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r2)
            java.math.BigInteger r7 = r0.d()
            java.math.BigInteger r8 = r0.c()
            r3 = r1
            r3.<init>((java.lang.String) r4, (java.security.spec.EllipticCurve) r5, (java.security.spec.ECPoint) r6, (java.math.BigInteger) r7, (java.math.BigInteger) r8)
            r10.ecSpec = r1
            org.bouncycastle.asn1.z r0 = r11.Q()
            byte[] r1 = r0.b0()
            int r1 = r1.length
            r2 = 32
            r3 = 1
            if (r1 == r2) goto L_0x00ad
            byte[] r1 = r0.b0()
            int r1 = r1.length
            r2 = 64
            if (r1 != r2) goto L_0x0086
            goto L_0x00ad
        L_0x0086:
            org.bouncycastle.asn1.h r11 = r11.Y()
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x0098
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.b0()
            goto L_0x0177
        L_0x0098:
            org.bouncycastle.asn1.z r11 = org.bouncycastle.asn1.z.Z(r11)
            byte[] r11 = r11.b0()
            java.math.BigInteger r0 = new java.math.BigInteger
            byte[] r11 = org.bouncycastle.util.a.L0(r11)
            r0.<init>(r3, r11)
            r10.f98927d = r0
            goto L_0x018a
        L_0x00ad:
            java.math.BigInteger r11 = new java.math.BigInteger
            byte[] r0 = r0.b0()
            byte[] r0 = org.bouncycastle.util.a.L0(r0)
            r11.<init>(r3, r0)
            goto L_0x0177
        L_0x00bc:
            org.bouncycastle.asn1.x509.b r0 = r11.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            if (r1 == 0) goto L_0x012e
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.y.e0(r0)
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r0)
            if (r1 != 0) goto L_0x0107
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.asn1.cryptopro.b.g(r0)
            org.bouncycastle.math.ec.e r2 = r1.K()
            byte[] r3 = r1.X()
            java.security.spec.EllipticCurve r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.jce.spec.d r2 = new org.bouncycastle.jce.spec.d
            java.lang.String r5 = org.bouncycastle.asn1.cryptopro.b.h(r0)
            org.bouncycastle.math.ec.i r0 = r1.S()
            java.security.spec.ECPoint r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r8 = r1.W()
            java.math.BigInteger r9 = r1.T()
            r4 = r2
            r4.<init>((java.lang.String) r5, (java.security.spec.EllipticCurve) r6, (java.security.spec.ECPoint) r7, (java.math.BigInteger) r8, (java.math.BigInteger) r9)
            goto L_0x0165
        L_0x0107:
            org.bouncycastle.math.ec.e r2 = r1.K()
            byte[] r3 = r1.X()
            java.security.spec.EllipticCurve r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.jce.spec.d r2 = new org.bouncycastle.jce.spec.d
            java.lang.String r5 = org.bouncycastle.jcajce.provider.asymmetric.util.i.e(r0)
            org.bouncycastle.math.ec.i r0 = r1.S()
            java.security.spec.ECPoint r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r8 = r1.W()
            java.math.BigInteger r9 = r1.T()
            r4 = r2
            r4.<init>((java.lang.String) r5, (java.security.spec.EllipticCurve) r6, (java.security.spec.ECPoint) r7, (java.math.BigInteger) r8, (java.math.BigInteger) r9)
            goto L_0x0165
        L_0x012e:
            boolean r1 = r0.Q()
            if (r1 == 0) goto L_0x0138
            r0 = 0
            r10.ecSpec = r0
            goto L_0x0167
        L_0x0138:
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
        L_0x0165:
            r10.ecSpec = r2
        L_0x0167:
            org.bouncycastle.asn1.h r11 = r11.Y()
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x017a
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.c0()
        L_0x0177:
            r10.f98927d = r11
            goto L_0x018a
        L_0x017a:
            org.bouncycastle.asn1.sec.a r11 = org.bouncycastle.asn1.sec.a.J(r11)
            java.math.BigInteger r0 = r11.K()
            r10.f98927d = r0
            org.bouncycastle.asn1.d r11 = r11.T()
            r10.publicKey = r11
        L_0x018a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PrivateKey.populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u):void");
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
        return eCParameterSpec != null ? h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        return getD().equals(bCECGOST3410_2012PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410_2012PrivateKey.engineGetSpec());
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
        return this.f98927d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r12 = this;
            java.math.BigInteger r0 = r12.f98927d
            int r0 = r0.bitLength()
            r1 = 256(0x100, float:3.59E-43)
            r2 = 0
            if (r0 <= r1) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = r2
        L_0x000e:
            if (r0 == 0) goto L_0x0013
            org.bouncycastle.asn1.y r1 = vn.a.f98439h
            goto L_0x0015
        L_0x0013:
            org.bouncycastle.asn1.y r1 = vn.a.f98438g
        L_0x0015:
            if (r0 == 0) goto L_0x001a
            r0 = 64
            goto L_0x001c
        L_0x001a:
            r0 = 32
        L_0x001c:
            org.bouncycastle.asn1.cryptopro.g r3 = r12.gostParams
            java.lang.String r4 = "DER"
            r5 = 0
            if (r3 == 0) goto L_0x0043
            byte[] r3 = new byte[r0]
            java.math.BigInteger r6 = r12.getS()
            r12.extractBytes(r3, r0, r2, r6)
            org.bouncycastle.asn1.pkcs.u r0 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x0042 }
            org.bouncycastle.asn1.x509.b r2 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x0042 }
            org.bouncycastle.asn1.cryptopro.g r6 = r12.gostParams     // Catch:{ IOException -> 0x0042 }
            r2.<init>(r1, r6)     // Catch:{ IOException -> 0x0042 }
            org.bouncycastle.asn1.f2 r1 = new org.bouncycastle.asn1.f2     // Catch:{ IOException -> 0x0042 }
            r1.<init>((byte[]) r3)     // Catch:{ IOException -> 0x0042 }
            r0.<init>(r2, r1)     // Catch:{ IOException -> 0x0042 }
            byte[] r0 = r0.G(r4)     // Catch:{ IOException -> 0x0042 }
            return r0
        L_0x0042:
            return r5
        L_0x0043:
            java.security.spec.ECParameterSpec r0 = r12.ecSpec
            boolean r2 = r0 instanceof org.bouncycastle.jce.spec.d
            if (r2 == 0) goto L_0x0068
            org.bouncycastle.jce.spec.d r0 = (org.bouncycastle.jce.spec.d) r0
            java.lang.String r0 = r0.c()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.k(r0)
            if (r0 != 0) goto L_0x0062
            org.bouncycastle.asn1.y r0 = new org.bouncycastle.asn1.y
            java.security.spec.ECParameterSpec r2 = r12.ecSpec
            org.bouncycastle.jce.spec.d r2 = (org.bouncycastle.jce.spec.d) r2
            java.lang.String r2 = r2.c()
            r0.<init>(r2)
        L_0x0062:
            org.bouncycastle.asn1.x9.j r2 = new org.bouncycastle.asn1.x9.j
            r2.<init>((org.bouncycastle.asn1.y) r0)
            goto L_0x00bb
        L_0x0068:
            if (r0 != 0) goto L_0x007c
            org.bouncycastle.asn1.x9.j r2 = new org.bouncycastle.asn1.x9.j
            org.bouncycastle.asn1.d2 r0 = org.bouncycastle.asn1.d2.f96091b
            r2.<init>((org.bouncycastle.asn1.u) r0)
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r3 = r12.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r5, r3)
            goto L_0x00cb
        L_0x007c:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            org.bouncycastle.math.ec.e r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.b(r0)
            org.bouncycastle.asn1.x9.l r0 = new org.bouncycastle.asn1.x9.l
            org.bouncycastle.asn1.x9.n r8 = new org.bouncycastle.asn1.x9.n
            java.security.spec.ECParameterSpec r2 = r12.ecSpec
            java.security.spec.ECPoint r2 = r2.getGenerator()
            org.bouncycastle.math.ec.i r2 = org.bouncycastle.jcajce.provider.asymmetric.util.h.f(r7, r2)
            boolean r3 = r12.withCompression
            r8.<init>((org.bouncycastle.math.ec.i) r2, (boolean) r3)
            java.security.spec.ECParameterSpec r2 = r12.ecSpec
            java.math.BigInteger r9 = r2.getOrder()
            java.security.spec.ECParameterSpec r2 = r12.ecSpec
            int r2 = r2.getCofactor()
            long r2 = (long) r2
            java.math.BigInteger r10 = java.math.BigInteger.valueOf(r2)
            java.security.spec.ECParameterSpec r2 = r12.ecSpec
            java.security.spec.EllipticCurve r2 = r2.getCurve()
            byte[] r11 = r2.getSeed()
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11)
            org.bouncycastle.asn1.x9.j r2 = new org.bouncycastle.asn1.x9.j
            r2.<init>((org.bouncycastle.asn1.x9.l) r0)
        L_0x00bb:
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r3 = r12.ecSpec
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r6 = r12.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r3, r6)
        L_0x00cb:
            org.bouncycastle.asn1.d r3 = r12.publicKey
            if (r3 == 0) goto L_0x00db
            org.bouncycastle.asn1.sec.a r3 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r6 = r12.getS()
            org.bouncycastle.asn1.d r7 = r12.publicKey
            r3.<init>(r0, r6, r7, r2)
            goto L_0x00e4
        L_0x00db:
            org.bouncycastle.asn1.sec.a r3 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r6 = r12.getS()
            r3.<init>((int) r0, (java.math.BigInteger) r6, (org.bouncycastle.asn1.h) r2)
        L_0x00e4:
            org.bouncycastle.asn1.pkcs.u r0 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x00fb }
            org.bouncycastle.asn1.x509.b r6 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x00fb }
            org.bouncycastle.asn1.c0 r2 = r2.o()     // Catch:{ IOException -> 0x00fb }
            r6.<init>(r1, r2)     // Catch:{ IOException -> 0x00fb }
            org.bouncycastle.asn1.c0 r1 = r3.o()     // Catch:{ IOException -> 0x00fb }
            r0.<init>(r6, r1)     // Catch:{ IOException -> 0x00fb }
            byte[] r0 = r0.G(r4)     // Catch:{ IOException -> 0x00fb }
            return r0
        L_0x00fb:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PrivateKey.getEncoded():byte[]");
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
        return this.f98927d;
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
        return i.o(this.algorithm, this.f98927d, engineGetSpec());
    }
}
