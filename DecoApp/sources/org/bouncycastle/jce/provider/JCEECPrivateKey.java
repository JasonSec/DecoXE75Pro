package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.sec.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.jce.spec.f;
import org.bouncycastle.util.Strings;
import to.c;
import to.g;

public class JCEECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, g, c {
    private String algorithm = "EC";
    private m attrCarrier = new m();

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f99603d;
    private ECParameterSpec ecSpec;
    private d publicKey;
    private boolean withCompression;

    protected JCEECPrivateKey() {
    }

    public JCEECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec) {
        this.algorithm = str;
        this.f99603d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    public JCEECPrivateKey(String str, l0 l0Var) {
        this.algorithm = str;
        this.f99603d = l0Var.g();
        this.ecSpec = null;
    }

    public JCEECPrivateKey(String str, l0 l0Var, JCEECPublicKey jCEECPublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        this.f99603d = l0Var.g();
        if (eCParameterSpec == null) {
            g0 f10 = l0Var.f();
            eCParameterSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.publicKey = getPublicKeyDetails(jCEECPublicKey);
    }

    public JCEECPrivateKey(String str, l0 l0Var, JCEECPublicKey jCEECPublicKey, e eVar) {
        this.algorithm = str;
        this.f99603d = l0Var.g();
        if (eVar == null) {
            g0 f10 = l0Var.f();
            this.ecSpec = new ECParameterSpec(h.a(f10.a(), f10.f()), h.d(f10.b()), f10.e(), f10.c().intValue());
        } else {
            this.ecSpec = new ECParameterSpec(h.a(eVar.a(), eVar.e()), h.d(eVar.b()), eVar.d(), eVar.c().intValue());
        }
        this.publicKey = getPublicKeyDetails(jCEECPublicKey);
    }

    public JCEECPrivateKey(String str, JCEECPrivateKey jCEECPrivateKey) {
        this.algorithm = str;
        this.f99603d = jCEECPrivateKey.f99603d;
        this.ecSpec = jCEECPrivateKey.ecSpec;
        this.withCompression = jCEECPrivateKey.withCompression;
        this.attrCarrier = jCEECPrivateKey.attrCarrier;
        this.publicKey = jCEECPrivateKey.publicKey;
    }

    public JCEECPrivateKey(String str, f fVar) {
        this.algorithm = str;
        this.f99603d = fVar.b();
        this.ecSpec = fVar.a() != null ? h.g(h.a(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
    }

    public JCEECPrivateKey(ECPrivateKey eCPrivateKey) {
        this.f99603d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    JCEECPrivateKey(u uVar) throws IOException {
        populateFromPrivKeyInfo(uVar);
    }

    private d getPublicKeyDetails(JCEECPublicKey jCEECPublicKey) {
        try {
            return c1.L(c0.V(jCEECPublicKey.getEncoded())).T();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u r11) throws java.io.IOException {
        /*
            r10 = this;
            org.bouncycastle.asn1.x509.b r0 = r11.S()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            if (r1 == 0) goto L_0x0072
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.y.e0(r0)
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r0)
            if (r1 != 0) goto L_0x004b
            org.bouncycastle.crypto.params.g0 r1 = org.bouncycastle.asn1.cryptopro.b.f(r0)
            org.bouncycastle.math.ec.e r2 = r1.a()
            byte[] r3 = r1.f()
            java.security.spec.EllipticCurve r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r2, r3)
            org.bouncycastle.jce.spec.d r2 = new org.bouncycastle.jce.spec.d
            java.lang.String r5 = org.bouncycastle.asn1.cryptopro.b.h(r0)
            org.bouncycastle.math.ec.i r0 = r1.b()
            java.security.spec.ECPoint r7 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r8 = r1.e()
            java.math.BigInteger r9 = r1.c()
            r4 = r2
            r4.<init>((java.lang.String) r5, (java.security.spec.EllipticCurve) r6, (java.security.spec.ECPoint) r7, (java.math.BigInteger) r8, (java.math.BigInteger) r9)
            goto L_0x00a9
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
            goto L_0x00a9
        L_0x0072:
            boolean r1 = r0.Q()
            if (r1 == 0) goto L_0x007c
            r0 = 0
            r10.ecSpec = r0
            goto L_0x00ab
        L_0x007c:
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
        L_0x00a9:
            r10.ecSpec = r2
        L_0x00ab:
            org.bouncycastle.asn1.h r11 = r11.Y()
            boolean r0 = r11 instanceof org.bouncycastle.asn1.t
            if (r0 == 0) goto L_0x00be
            org.bouncycastle.asn1.t r11 = org.bouncycastle.asn1.t.Z(r11)
            java.math.BigInteger r11 = r11.c0()
            r10.f99603d = r11
            goto L_0x00d1
        L_0x00be:
            org.bouncycastle.asn1.sec.b r0 = new org.bouncycastle.asn1.sec.b
            org.bouncycastle.asn1.f0 r11 = (org.bouncycastle.asn1.f0) r11
            r0.<init>((org.bouncycastle.asn1.f0) r11)
            java.math.BigInteger r11 = r0.J()
            r10.f99603d = r11
            org.bouncycastle.asn1.d r11 = r0.Q()
            r10.publicKey = r11
        L_0x00d1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPrivateKey.populateFromPrivKeyInfo(org.bouncycastle.asn1.pkcs.u):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPrivKeyInfo(u.K(c0.V((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
        m mVar = new m();
        this.attrCarrier = mVar;
        mVar.c(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
        this.attrCarrier.e(objectOutputStream);
    }

    /* access modifiers changed from: package-private */
    public e engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPrivateKey)) {
            return false;
        }
        JCEECPrivateKey jCEECPrivateKey = (JCEECPrivateKey) obj;
        return getD().equals(jCEECPrivateKey.getD()) && engineGetSpec().equals(jCEECPrivateKey.engineGetSpec());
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
        return this.f99603d;
    }

    public byte[] getEncoded() {
        j jVar;
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec instanceof org.bouncycastle.jce.spec.d) {
            y k10 = i.k(((org.bouncycastle.jce.spec.d) eCParameterSpec).c());
            if (k10 == null) {
                k10 = new y(((org.bouncycastle.jce.spec.d) this.ecSpec).c());
            }
            jVar = new j(k10);
        } else if (eCParameterSpec == null) {
            jVar = new j((org.bouncycastle.asn1.u) d2.f96091b);
        } else {
            org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
            jVar = new j(new l(b10, new n(h.f(b10, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
        }
        b bVar = this.publicKey != null ? new b(getS(), this.publicKey, jVar) : new b(getS(), jVar);
        try {
            return (this.algorithm.equals("ECGOST3410") ? new u(new org.bouncycastle.asn1.x509.b(a.f96035m, jVar.o()), bVar.o()) : new u(new org.bouncycastle.asn1.x509.b(r.U8, jVar.o()), bVar.o())).G(org.bouncycastle.asn1.j.f96487a);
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
        return this.f99603d;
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
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("EC Private Key");
        stringBuffer.append(e10);
        stringBuffer.append("             S: ");
        stringBuffer.append(this.f99603d.toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
