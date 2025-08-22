package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.provider.asymmetric.util.l;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.jce.spec.g;
import org.bouncycastle.util.p;
import to.c;

public class BCECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, c {
    static final long serialVersionUID = 2422789860422731812L;
    private String algorithm;
    private transient qo.c configuration;
    private transient m0 ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec, qo.c cVar) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new m0(h.e(params, eCPublicKeySpec.getW()), h.m(cVar, eCPublicKeySpec.getParams()));
        this.configuration = cVar;
    }

    BCECPublicKey(String str, c1 c1Var, qo.c cVar) {
        this.algorithm = str;
        this.configuration = cVar;
        populateFromPubKeyInfo(c1Var);
    }

    public BCECPublicKey(String str, m0 m0Var, ECParameterSpec eCParameterSpec, qo.c cVar) {
        this.algorithm = "EC";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(h.a(f10.a(), f10.f()), f10);
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.configuration = cVar;
    }

    public BCECPublicKey(String str, m0 m0Var, e eVar, qo.c cVar) {
        this.algorithm = "EC";
        g0 f10 = m0Var.f();
        this.algorithm = str;
        this.ecSpec = eVar == null ? createSpec(h.a(f10.a(), f10.f()), f10) : h.g(h.a(eVar.a(), eVar.e()), eVar);
        this.ecPublicKey = m0Var;
        this.configuration = cVar;
    }

    public BCECPublicKey(String str, m0 m0Var, qo.c cVar) {
        this.algorithm = str;
        this.ecPublicKey = m0Var;
        this.ecSpec = null;
        this.configuration = cVar;
    }

    public BCECPublicKey(String str, BCECPublicKey bCECPublicKey) {
        this.algorithm = str;
        this.ecPublicKey = bCECPublicKey.ecPublicKey;
        this.ecSpec = bCECPublicKey.ecSpec;
        this.withCompression = bCECPublicKey.withCompression;
        this.configuration = bCECPublicKey.configuration;
    }

    public BCECPublicKey(String str, g gVar, qo.c cVar) {
        this.algorithm = str;
        if (gVar.a() != null) {
            EllipticCurve a10 = h.a(gVar.a().a(), gVar.a().e());
            this.ecPublicKey = new m0(gVar.b(), i.g(cVar, gVar.a()));
            this.ecSpec = h.g(a10, gVar.a());
        } else {
            this.ecPublicKey = new m0(cVar.c().a().h(gVar.b().f().v(), gVar.b().g().v()), h.m(cVar, (ECParameterSpec) null));
            this.ecSpec = null;
        }
        this.configuration = cVar;
    }

    public BCECPublicKey(ECPublicKey eCPublicKey, qo.c cVar) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new m0(h.e(params, eCPublicKey.getW()), h.m(cVar, eCPublicKey.getParams()));
        this.configuration = cVar;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, g0 g0Var) {
        return new ECParameterSpec(ellipticCurve, h.d(g0Var.b()), g0Var.e(), g0Var.c().intValue());
    }

    /* JADX WARNING: type inference failed for: r7v6, types: [org.bouncycastle.asn1.c0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1 r7) {
        /*
            r6 = this;
            org.bouncycastle.asn1.x509.b r0 = r7.J()
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x9.j r0 = org.bouncycastle.asn1.x9.j.J(r0)
            qo.c r1 = r6.configuration
            org.bouncycastle.math.ec.e r1 = org.bouncycastle.jcajce.provider.asymmetric.util.h.l(r1, r0)
            java.security.spec.ECParameterSpec r2 = org.bouncycastle.jcajce.provider.asymmetric.util.h.i(r0, r1)
            r6.ecSpec = r2
            org.bouncycastle.asn1.d r7 = r7.T()
            byte[] r7 = r7.Z()
            org.bouncycastle.asn1.f2 r2 = new org.bouncycastle.asn1.f2
            r2.<init>((byte[]) r7)
            r3 = 0
            byte r3 = r7[r3]
            r4 = 4
            if (r3 != r4) goto L_0x0057
            r3 = 1
            byte r3 = r7[r3]
            int r4 = r7.length
            r5 = 2
            int r4 = r4 - r5
            if (r3 != r4) goto L_0x0057
            byte r3 = r7[r5]
            r4 = 3
            if (r3 == r5) goto L_0x003a
            if (r3 != r4) goto L_0x0057
        L_0x003a:
            org.bouncycastle.asn1.x9.q r3 = new org.bouncycastle.asn1.x9.q
            r3.<init>()
            int r3 = r3.a(r1)
            int r5 = r7.length
            int r5 = r5 - r4
            if (r3 < r5) goto L_0x0057
            org.bouncycastle.asn1.c0 r7 = org.bouncycastle.asn1.c0.V(r7)     // Catch:{ IOException -> 0x004f }
            r2 = r7
            org.bouncycastle.asn1.z r2 = (org.bouncycastle.asn1.z) r2     // Catch:{ IOException -> 0x004f }
            goto L_0x0057
        L_0x004f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "error recovering public key"
            r7.<init>(r0)
            throw r7
        L_0x0057:
            org.bouncycastle.asn1.x9.n r7 = new org.bouncycastle.asn1.x9.n
            r7.<init>((org.bouncycastle.math.ec.e) r1, (org.bouncycastle.asn1.z) r2)
            org.bouncycastle.crypto.params.m0 r1 = new org.bouncycastle.crypto.params.m0
            org.bouncycastle.math.ec.i r7 = r7.J()
            qo.c r2 = r6.configuration
            org.bouncycastle.crypto.params.g0 r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.f(r2, r0)
            r1.<init>(r7, r0)
            r6.ecPublicKey = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.c1):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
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
        return eCParameterSpec != null ? h.h(eCParameterSpec) : this.configuration.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPublicKey)) {
            return false;
        }
        BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
        return this.ecPublicKey.g().e(bCECPublicKey.ecPublicKey.g()) && engineGetSpec().equals(bCECPublicKey.engineGetSpec());
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        boolean z10 = this.withCompression || p.d("org.bouncycastle.ec.enable_pc");
        return l.d(new b(r.U8, b.c(this.ecSpec, z10)), this.ecPublicKey.g().l(z10));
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
        return i.p("EC", this.ecPublicKey.g(), engineGetSpec());
    }
}
