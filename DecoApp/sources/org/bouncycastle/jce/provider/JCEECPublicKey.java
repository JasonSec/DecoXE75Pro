package org.bouncycastle.jce.provider;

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
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jce.spec.d;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.Strings;
import to.c;

public class JCEECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, c {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private g gostParams;

    /* renamed from: q  reason: collision with root package name */
    private i f99604q;
    private boolean withCompression;

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.f99604q = h.e(params, eCPublicKeySpec.getW());
    }

    public JCEECPublicKey(String str, m0 m0Var) {
        this.algorithm = str;
        this.f99604q = m0Var.g();
        this.ecSpec = null;
    }

    public JCEECPublicKey(String str, m0 m0Var, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.f99604q = m0Var.g();
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(h.a(f10.a(), f10.f()), f10);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public JCEECPublicKey(String str, m0 m0Var, e eVar) {
        this.algorithm = "EC";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.f99604q = m0Var.g();
        this.ecSpec = eVar == null ? createSpec(h.a(f10.a(), f10.f()), f10) : h.g(h.a(eVar.a(), eVar.e()), eVar);
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.f99604q = jCEECPublicKey.f99604q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(String str, org.bouncycastle.jce.spec.g gVar) {
        ECParameterSpec eCParameterSpec;
        this.algorithm = str;
        this.f99604q = gVar.b();
        if (gVar.a() != null) {
            eCParameterSpec = h.g(h.a(gVar.a().a(), gVar.a().e()), gVar.a());
        } else {
            if (this.f99604q.i() == null) {
                this.f99604q = BouncyCastleProvider.CONFIGURATION.c().a().h(this.f99604q.f().v(), this.f99604q.g().v());
            }
            eCParameterSpec = null;
        }
        this.ecSpec = eCParameterSpec;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.f99604q = h.e(params, eCPublicKey.getW());
    }

    JCEECPublicKey(c1 c1Var) {
        this.algorithm = "EC";
        populateFromPubKeyInfo(c1Var);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, g0 g0Var) {
        return new ECParameterSpec(ellipticCurve, h.d(g0Var.b()), g0Var.e(), g0Var.c().intValue());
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.security.spec.ECParameterSpec} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: org.bouncycastle.jce.spec.d} */
    /* JADX WARNING: type inference failed for: r15v6, types: [org.bouncycastle.asn1.c0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1 r15) {
        /*
            r14 = this;
            org.bouncycastle.asn1.x509.b r0 = r15.J()
            org.bouncycastle.asn1.y r1 = r0.J()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.cryptopro.a.f96035m
            boolean r1 = r1.T(r2)
            java.lang.String r2 = "error recovering public key"
            r3 = 4
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x0098
            org.bouncycastle.asn1.d r15 = r15.T()
            java.lang.String r1 = "ECGOST3410"
            r14.algorithm = r1
            byte[] r15 = r15.Z()     // Catch:{ IOException -> 0x0092 }
            org.bouncycastle.asn1.c0 r15 = org.bouncycastle.asn1.c0.V(r15)     // Catch:{ IOException -> 0x0092 }
            org.bouncycastle.asn1.z r15 = (org.bouncycastle.asn1.z) r15     // Catch:{ IOException -> 0x0092 }
            byte[] r15 = r15.b0()
            r1 = 65
            byte[] r1 = new byte[r1]
            r1[r4] = r3
        L_0x0031:
            r2 = 32
            if (r5 > r2) goto L_0x0046
            int r2 = 32 - r5
            byte r2 = r15[r2]
            r1[r5] = r2
            int r2 = r5 + 32
            int r3 = 64 - r5
            byte r3 = r15[r3]
            r1[r2] = r3
            int r5 = r5 + 1
            goto L_0x0031
        L_0x0046:
            org.bouncycastle.asn1.h r15 = r0.Q()
            org.bouncycastle.asn1.cryptopro.g r15 = org.bouncycastle.asn1.cryptopro.g.L(r15)
            r14.gostParams = r15
            org.bouncycastle.asn1.y r15 = r15.S()
            java.lang.String r15 = org.bouncycastle.asn1.cryptopro.b.h(r15)
            org.bouncycastle.jce.spec.c r15 = org.bouncycastle.jce.a.b(r15)
            org.bouncycastle.math.ec.e r0 = r15.a()
            byte[] r2 = r15.e()
            java.security.spec.EllipticCurve r5 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r0, r2)
            org.bouncycastle.math.ec.i r0 = r0.k(r1)
            r14.f99604q = r0
            org.bouncycastle.jce.spec.d r0 = new org.bouncycastle.jce.spec.d
            org.bouncycastle.asn1.cryptopro.g r1 = r14.gostParams
            org.bouncycastle.asn1.y r1 = r1.S()
            java.lang.String r4 = org.bouncycastle.asn1.cryptopro.b.h(r1)
            org.bouncycastle.math.ec.i r1 = r15.b()
            java.security.spec.ECPoint r6 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r1)
            java.math.BigInteger r7 = r15.d()
            java.math.BigInteger r8 = r15.c()
            r3 = r0
            r3.<init>((java.lang.String) r4, (java.security.spec.EllipticCurve) r5, (java.security.spec.ECPoint) r6, (java.math.BigInteger) r7, (java.math.BigInteger) r8)
            r14.ecSpec = r0
            goto L_0x0160
        L_0x0092:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r2)
            throw r15
        L_0x0098:
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            boolean r1 = r0.S()
            if (r1 == 0) goto L_0x00d9
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.y r0 = (org.bouncycastle.asn1.y) r0
            org.bouncycastle.asn1.x9.l r1 = org.bouncycastle.jcajce.provider.asymmetric.util.i.j(r0)
            org.bouncycastle.math.ec.e r6 = r1.K()
            byte[] r7 = r1.X()
            java.security.spec.EllipticCurve r10 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r6, r7)
            org.bouncycastle.jce.spec.d r7 = new org.bouncycastle.jce.spec.d
            java.lang.String r9 = org.bouncycastle.jcajce.provider.asymmetric.util.i.e(r0)
            org.bouncycastle.math.ec.i r0 = r1.S()
            java.security.spec.ECPoint r11 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r0)
            java.math.BigInteger r12 = r1.W()
            java.math.BigInteger r13 = r1.T()
            r8 = r7
            r8.<init>((java.lang.String) r9, (java.security.spec.EllipticCurve) r10, (java.security.spec.ECPoint) r11, (java.math.BigInteger) r12, (java.math.BigInteger) r13)
        L_0x00d6:
            r14.ecSpec = r7
            goto L_0x011b
        L_0x00d9:
            boolean r1 = r0.Q()
            if (r1 == 0) goto L_0x00ed
            r0 = 0
            r14.ecSpec = r0
            qo.c r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION
            org.bouncycastle.jce.spec.e r0 = r0.c()
            org.bouncycastle.math.ec.e r6 = r0.a()
            goto L_0x011b
        L_0x00ed:
            org.bouncycastle.asn1.c0 r0 = r0.L()
            org.bouncycastle.asn1.x9.l r0 = org.bouncycastle.asn1.x9.l.V(r0)
            org.bouncycastle.math.ec.e r6 = r0.K()
            byte[] r1 = r0.X()
            java.security.spec.EllipticCurve r1 = org.bouncycastle.jcajce.provider.asymmetric.util.h.a(r6, r1)
            java.security.spec.ECParameterSpec r7 = new java.security.spec.ECParameterSpec
            org.bouncycastle.math.ec.i r8 = r0.S()
            java.security.spec.ECPoint r8 = org.bouncycastle.jcajce.provider.asymmetric.util.h.d(r8)
            java.math.BigInteger r9 = r0.W()
            java.math.BigInteger r0 = r0.T()
            int r0 = r0.intValue()
            r7.<init>(r1, r8, r9, r0)
            goto L_0x00d6
        L_0x011b:
            org.bouncycastle.asn1.d r15 = r15.T()
            byte[] r15 = r15.Z()
            org.bouncycastle.asn1.f2 r0 = new org.bouncycastle.asn1.f2
            r0.<init>((byte[]) r15)
            byte r1 = r15[r4]
            if (r1 != r3) goto L_0x0155
            byte r1 = r15[r5]
            int r3 = r15.length
            r4 = 2
            int r3 = r3 - r4
            if (r1 != r3) goto L_0x0155
            byte r1 = r15[r4]
            r3 = 3
            if (r1 == r4) goto L_0x013a
            if (r1 != r3) goto L_0x0155
        L_0x013a:
            org.bouncycastle.asn1.x9.q r1 = new org.bouncycastle.asn1.x9.q
            r1.<init>()
            int r1 = r1.a(r6)
            int r4 = r15.length
            int r4 = r4 - r3
            if (r1 < r4) goto L_0x0155
            org.bouncycastle.asn1.c0 r15 = org.bouncycastle.asn1.c0.V(r15)     // Catch:{ IOException -> 0x014f }
            r0 = r15
            org.bouncycastle.asn1.z r0 = (org.bouncycastle.asn1.z) r0     // Catch:{ IOException -> 0x014f }
            goto L_0x0155
        L_0x014f:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r2)
            throw r15
        L_0x0155:
            org.bouncycastle.asn1.x9.n r15 = new org.bouncycastle.asn1.x9.n
            r15.<init>((org.bouncycastle.math.ec.e) r6, (org.bouncycastle.asn1.z) r0)
            org.bouncycastle.math.ec.i r15 = r15.J()
            r14.f99604q = r15
        L_0x0160:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(c1.L(c0.V((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public i engineGetQ() {
        return this.f99604q;
    }

    /* access modifiers changed from: package-private */
    public e engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? h.h(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        return engineGetQ().e(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        c1 c1Var;
        j jVar;
        w wVar;
        if (this.algorithm.equals("ECGOST3410")) {
            w wVar2 = this.gostParams;
            if (wVar2 == null) {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof d) {
                    wVar = new g(b.j(((d) eCParameterSpec).c()), a.f96038p);
                } else {
                    org.bouncycastle.math.ec.e b10 = h.b(eCParameterSpec.getCurve());
                    wVar = new j(new l(b10, new n(h.f(b10, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                wVar2 = wVar;
            }
            BigInteger v10 = this.f99604q.f().v();
            BigInteger v11 = this.f99604q.g().v();
            byte[] bArr = new byte[64];
            extractBytes(bArr, 0, v10);
            extractBytes(bArr, 32, v11);
            try {
                c1Var = new c1(new org.bouncycastle.asn1.x509.b(a.f96035m, wVar2), (org.bouncycastle.asn1.h) new f2(bArr));
            } catch (IOException unused) {
                return null;
            }
        } else {
            ECParameterSpec eCParameterSpec2 = this.ecSpec;
            if (eCParameterSpec2 instanceof d) {
                y k10 = org.bouncycastle.jcajce.provider.asymmetric.util.i.k(((d) eCParameterSpec2).c());
                if (k10 == null) {
                    k10 = new y(((d) this.ecSpec).c());
                }
                jVar = new j(k10);
            } else if (eCParameterSpec2 == null) {
                jVar = new j((u) d2.f96091b);
            } else {
                org.bouncycastle.math.ec.e b11 = h.b(eCParameterSpec2.getCurve());
                jVar = new j(new l(b11, new n(h.f(b11, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf((long) this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            c1Var = new c1(new org.bouncycastle.asn1.x509.b(r.U8, jVar), getQ().l(this.withCompression));
        }
        return org.bouncycastle.jcajce.provider.asymmetric.util.l.e(c1Var);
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

    public i getQ() {
        return this.ecSpec == null ? this.f99604q.k() : this.f99604q;
    }

    public ECPoint getW() {
        return h.d(this.f99604q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append("EC Public Key");
        stringBuffer.append(e10);
        stringBuffer.append("            X: ");
        stringBuffer.append(this.f99604q.f().v().toString(16));
        stringBuffer.append(e10);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.f99604q.g().v().toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
