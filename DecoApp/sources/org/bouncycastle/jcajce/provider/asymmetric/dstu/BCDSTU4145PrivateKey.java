package org.bouncycastle.jcajce.provider.asymmetric.dstu;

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

public class BCDSTU4145PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, g, c {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "DSTU4145";
    private transient m attrCarrier = new m();

    /* renamed from: d  reason: collision with root package name */
    private transient BigInteger f98857d;
    private transient ECParameterSpec ecSpec;
    private transient d publicKey;
    private boolean withCompression;

    protected BCDSTU4145PrivateKey() {
    }

    public BCDSTU4145PrivateKey(String str, l0 l0Var) {
        this.algorithm = str;
        this.f98857d = l0Var.g();
        this.ecSpec = null;
    }

    public BCDSTU4145PrivateKey(String str, l0 l0Var, BCDSTU4145PublicKey bCDSTU4145PublicKey, ECParameterSpec eCParameterSpec) {
        g0 f10 = l0Var.f();
        this.algorithm = str;
        this.f98857d = l0Var.g();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(String str, l0 l0Var, BCDSTU4145PublicKey bCDSTU4145PublicKey, e eVar) {
        g0 f10 = l0Var.f();
        this.algorithm = str;
        this.f98857d = l0Var.g();
        this.ecSpec = eVar == null ? new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue()) : new ECParameterSpec(h.a(eVar.a(), eVar.e()), h.d(eVar.b()), eVar.d(), eVar.c().intValue());
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey) {
        this.f98857d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f98857d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCDSTU4145PrivateKey(u uVar) throws IOException {
        populateFromPrivKeyInfo(uVar);
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey) {
        this.f98857d = bCDSTU4145PrivateKey.f98857d;
        this.ecSpec = bCDSTU4145PrivateKey.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey.publicKey;
    }

    public BCDSTU4145PrivateKey(f fVar) {
        this.f98857d = fVar.b();
        this.ecSpec = fVar.a() != null ? h.g(h.a(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
    }

    private d getPublicKeyDetails(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        try {
            return c1.L(c0.V(bCDSTU4145PublicKey.getEncoded())).T();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: org.bouncycastle.jce.spec.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: org.bouncycastle.jce.spec.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: org.bouncycastle.jce.spec.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: org.bouncycastle.jce.spec.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x018b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u r13) throws java.io.IOException {
        /*
            r12 = this;
            org.bouncycastle.asn1.x509.b r0 = r13.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            if (r1 == 0) goto L_0x0072
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.y.e0(r0)
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r0)
            if (r1 != 0) goto L_0x004b
            org.bouncycastle.crypto.params.g0 r1 = org.bouncycastle.asn1.ua.c.a(r0)
            org.bouncycastle.math.ec.e r2 = r1.a()
            byte[] r3 = r1.f()
            java.security.spec.EllipticCurve r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.jce.spec.d r2 = new org.bouncycastle.jce.spec.d
            java.lang.String r5 = r0.d0()
            org.bouncycastle.math.ec.i r0 = r1.b()
            java.security.spec.ECPoint r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r8 = r1.e()
            java.math.BigInteger r9 = r1.c()
            r4 = r2
            r4.<init>((java.lang.String) r5, (java.security.spec.EllipticCurve) r6, (java.security.spec.ECPoint) r7, (java.math.BigInteger) r8, (java.math.BigInteger) r9)
            goto L_0x00bb
        L_0x004b:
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
            goto L_0x00bb
        L_0x0072:
            boolean r1 = r0.Q()
            if (r1 == 0) goto L_0x007d
            r0 = 0
            r12.ecSpec = r0
            goto L_0x0178
        L_0x007d:
            org.bouncycastle.asn1.c0 r1 = r0.L()
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r1)
            r2 = 0
            org.bouncycastle.asn1.h r2 = r1.c0(r2)
            boolean r2 = r2 instanceof org.bouncycastle.asn1.t
            if (r2 == 0) goto L_0x00bf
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
        L_0x00bb:
            r12.ecSpec = r2
            goto L_0x0178
        L_0x00bf:
            org.bouncycastle.asn1.ua.d r0 = org.bouncycastle.asn1.ua.d.Q(r1)
            boolean r1 = r0.T()
            if (r1 == 0) goto L_0x00f0
            org.bouncycastle.asn1.y r0 = r0.S()
            org.bouncycastle.crypto.params.g0 r1 = org.bouncycastle.asn1.ua.c.a(r0)
            org.bouncycastle.jce.spec.c r9 = new org.bouncycastle.jce.spec.c
            java.lang.String r3 = r0.d0()
            org.bouncycastle.math.ec.e r4 = r1.a()
            org.bouncycastle.math.ec.i r5 = r1.b()
            java.math.BigInteger r6 = r1.e()
            java.math.BigInteger r7 = r1.c()
            byte[] r8 = r1.f()
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto L_0x0151
        L_0x00f0:
            org.bouncycastle.asn1.ua.b r0 = r0.L()
            byte[] r1 = r0.K()
            org.bouncycastle.asn1.x509.b r2 = r13.S()
            org.bouncycastle.asn1.y r2 = r2.J()
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.ua.g.f97098b
            boolean r2 = r2.T(r3)
            if (r2 == 0) goto L_0x010b
            r12.reverseBytes(r1)
        L_0x010b:
            org.bouncycastle.asn1.ua.a r2 = r0.L()
            org.bouncycastle.math.ec.e$e r11 = new org.bouncycastle.math.ec.e$e
            int r5 = r2.S()
            int r6 = r2.K()
            int r7 = r2.L()
            int r8 = r2.Q()
            java.math.BigInteger r9 = r0.J()
            java.math.BigInteger r10 = new java.math.BigInteger
            r2 = 1
            r10.<init>(r2, r1)
            r4 = r11
            r4.<init>((int) r5, (int) r6, (int) r7, (int) r8, (java.math.BigInteger) r9, (java.math.BigInteger) r10)
            byte[] r1 = r0.Q()
            org.bouncycastle.asn1.x509.b r2 = r13.S()
            org.bouncycastle.asn1.y r2 = r2.J()
            boolean r2 = r2.T(r3)
            if (r2 == 0) goto L_0x0144
            r12.reverseBytes(r1)
        L_0x0144:
            org.bouncycastle.jce.spec.e r9 = new org.bouncycastle.jce.spec.e
            org.bouncycastle.math.ec.i r1 = org.bouncycastle.asn1.ua.e.a(r11, r1)
            java.math.BigInteger r0 = r0.T()
            r9.<init>(r11, r1, r0)
        L_0x0151:
            org.bouncycastle.math.ec.e r0 = r9.a()
            byte[] r1 = r9.e()
            java.security.spec.EllipticCurve r0 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r0, r1)
            java.security.spec.ECParameterSpec r1 = new java.security.spec.ECParameterSpec
            org.bouncycastle.math.ec.i r2 = r9.b()
            java.security.spec.ECPoint r2 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r2)
            java.math.BigInteger r3 = r9.d()
            java.math.BigInteger r4 = r9.c()
            int r4 = r4.intValue()
            r1.<init>(r0, r2, r3, r4)
            r12.ecSpec = r1
        L_0x0178:
            org.bouncycastle.asn1.h r13 = r13.Y()
            boolean r0 = r13 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x018b
            org.bouncycastle.asn1.t r13 = org.bouncycastle.asn1.t.Z(r13)
            java.math.BigInteger r13 = r13.c0()
            r12.f98857d = r13
            goto L_0x019b
        L_0x018b:
            org.bouncycastle.asn1.sec.a r13 = org.bouncycastle.asn1.sec.a.J(r13)
            java.math.BigInteger r0 = r13.K()
            r12.f98857d = r0
            org.bouncycastle.asn1.d r13 = r13.T()
            r12.publicKey = r13
        L_0x019b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(u.K(c0.V((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new m();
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
    public e engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        return getD().equals(bCDSTU4145PrivateKey.getD()) && engineGetSpec().equals(bCDSTU4145PrivateKey.engineGetSpec());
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
        return this.f98857d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ac A[Catch:{ IOException -> 0x00dc }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00c1 A[Catch:{ IOException -> 0x00dc }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] getEncoded() {
        /*
            r9 = this;
            java.security.spec.ECParameterSpec r0 = r9.ecSpec
            boolean r1 = r0 instanceof org.bouncycastle.jce.spec.d
            r2 = 0
            if (r1 == 0) goto L_0x0026
            org.bouncycastle.jce.spec.d r0 = (org.bouncycastle.jce.spec.d) r0
            java.lang.String r0 = r0.c()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.k(r0)
            if (r0 != 0) goto L_0x0020
            org.bouncycastle.asn1.y r0 = new org.bouncycastle.asn1.y
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            org.bouncycastle.jce.spec.d r1 = (org.bouncycastle.jce.spec.d) r1
            java.lang.String r1 = r1.c()
            r0.<init>(r1)
        L_0x0020:
            org.bouncycastle.asn1.x9.j r1 = new org.bouncycastle.asn1.x9.j
            r1.<init>((org.bouncycastle.asn1.y) r0)
            goto L_0x0079
        L_0x0026:
            if (r0 != 0) goto L_0x003a
            org.bouncycastle.asn1.x9.j r1 = new org.bouncycastle.asn1.x9.j
            org.bouncycastle.asn1.d2 r0 = org.bouncycastle.asn1.d2.f96091b
            r1.<init>((org.bouncycastle.asn1.u) r0)
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.math.BigInteger r3 = r9.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r2, r3)
            goto L_0x0089
        L_0x003a:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            org.bouncycastle.math.ec.e r4 = org.bouncycastle.jcajce.provider.asymmetric.util.h.b(r0)
            org.bouncycastle.asn1.x9.l r0 = new org.bouncycastle.asn1.x9.l
            org.bouncycastle.asn1.x9.n r5 = new org.bouncycastle.asn1.x9.n
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.security.spec.ECPoint r1 = r1.getGenerator()
            org.bouncycastle.math.ec.i r1 = org.bouncycastle.jcajce.provider.asymmetric.util.h.f(r4, r1)
            boolean r3 = r9.withCompression
            r5.<init>((org.bouncycastle.math.ec.i) r1, (boolean) r3)
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.math.BigInteger r6 = r1.getOrder()
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            int r1 = r1.getCofactor()
            long r7 = (long) r1
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.security.spec.ECParameterSpec r1 = r9.ecSpec
            java.security.spec.EllipticCurve r1 = r1.getCurve()
            byte[] r8 = r1.getSeed()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            org.bouncycastle.asn1.x9.j r1 = new org.bouncycastle.asn1.x9.j
            r1.<init>((org.bouncycastle.asn1.x9.l) r0)
        L_0x0079:
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            java.security.spec.ECParameterSpec r3 = r9.ecSpec
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r4 = r9.getS()
            int r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.n(r0, r3, r4)
        L_0x0089:
            org.bouncycastle.asn1.d r3 = r9.publicKey
            if (r3 == 0) goto L_0x0099
            org.bouncycastle.asn1.sec.a r3 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r4 = r9.getS()
            org.bouncycastle.asn1.d r5 = r9.publicKey
            r3.<init>(r0, r4, r5, r1)
            goto L_0x00a2
        L_0x0099:
            org.bouncycastle.asn1.sec.a r3 = new org.bouncycastle.asn1.sec.a
            java.math.BigInteger r4 = r9.getS()
            r3.<init>((int) r0, (java.math.BigInteger) r4, (org.bouncycastle.asn1.h) r1)
        L_0x00a2:
            java.lang.String r0 = r9.algorithm     // Catch:{ IOException -> 0x00dc }
            java.lang.String r4 = "DSTU4145"
            boolean r0 = r0.equals(r4)     // Catch:{ IOException -> 0x00dc }
            if (r0 == 0) goto L_0x00c1
            org.bouncycastle.asn1.pkcs.u r0 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.x509.b r4 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.ua.g.f97099c     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.c0 r1 = r1.o()     // Catch:{ IOException -> 0x00dc }
            r4.<init>(r5, r1)     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.c0 r1 = r3.o()     // Catch:{ IOException -> 0x00dc }
            r0.<init>(r4, r1)     // Catch:{ IOException -> 0x00dc }
            goto L_0x00d5
        L_0x00c1:
            org.bouncycastle.asn1.pkcs.u r0 = new org.bouncycastle.asn1.pkcs.u     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.x509.b r4 = new org.bouncycastle.asn1.x509.b     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.x9.r.U8     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.c0 r1 = r1.o()     // Catch:{ IOException -> 0x00dc }
            r4.<init>(r5, r1)     // Catch:{ IOException -> 0x00dc }
            org.bouncycastle.asn1.c0 r1 = r3.o()     // Catch:{ IOException -> 0x00dc }
            r0.<init>(r4, r1)     // Catch:{ IOException -> 0x00dc }
        L_0x00d5:
            java.lang.String r1 = "DER"
            byte[] r0 = r0.G(r1)     // Catch:{ IOException -> 0x00dc }
            return r0
        L_0x00dc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.getEncoded():byte[]");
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
        return this.f98857d;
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
        return i.o(this.algorithm, this.f98857d, engineGetSpec());
    }
}
