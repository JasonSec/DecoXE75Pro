package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.params.q1;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.interfaces.MQVPublicKey;

public class KeyAgreementSpi extends org.bouncycastle.jcajce.provider.asymmetric.util.a {

    /* renamed from: o  reason: collision with root package name */
    private static final org.bouncycastle.asn1.x9.q f98869o = new org.bouncycastle.asn1.x9.q();

    /* renamed from: i  reason: collision with root package name */
    private String f98870i;

    /* renamed from: j  reason: collision with root package name */
    private org.bouncycastle.crypto.params.g0 f98871j;

    /* renamed from: k  reason: collision with root package name */
    private Object f98872k;

    /* renamed from: l  reason: collision with root package name */
    private org.bouncycastle.jcajce.spec.n f98873l;

    /* renamed from: m  reason: collision with root package name */
    private org.bouncycastle.jcajce.spec.f f98874m;

    /* renamed from: n  reason: collision with root package name */
    private byte[] f98875n;

    public static class a extends KeyAgreementSpi {
        public a() {
            super("ECCDHwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class a0 extends KeyAgreementSpi {
        public a0() {
            super("ECDHwithSHA512CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class b extends KeyAgreementSpi {
        public b() {
            super("ECCDHwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class b0 extends KeyAgreementSpi {
        public b0() {
            super("ECDHwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class c extends KeyAgreementSpi {
        public c() {
            super("ECCDHwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class c0 extends KeyAgreementSpi {
        public c0() {
            super("ECKAEGwithRIPEMD160KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(new org.bouncycastle.crypto.digests.z()));
        }
    }

    public static class d extends KeyAgreementSpi {
        public d() {
            super("ECCDHwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class d0 extends KeyAgreementSpi {
        public d0() {
            super("ECKAEGwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class e extends KeyAgreementSpi {
        public e() {
            super("ECCDHwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class e0 extends KeyAgreementSpi {
        public e0() {
            super("ECKAEGwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class f extends KeyAgreementSpi {
        public f() {
            super("ECDH", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) null);
        }
    }

    public static class f0 extends KeyAgreementSpi {
        public f0() {
            super("ECKAEGwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class g extends KeyAgreementSpi {
        public g() {
            super("ECDHC", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) null);
        }
    }

    public static class g0 extends KeyAgreementSpi {
        public g0() {
            super("ECKAEGwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class h extends KeyAgreementSpi {
        public h() {
            super("ECCDHU", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) null);
        }
    }

    public static class h0 extends KeyAgreementSpi {
        public h0() {
            super("ECKAEGwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class i extends KeyAgreementSpi {
        public i() {
            super("ECCDHUwithSHA1CKDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class i0 extends KeyAgreementSpi {
        public i0() {
            super("ECMQV", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) null);
        }
    }

    public static class j extends KeyAgreementSpi {
        public j() {
            super("ECCDHUwithSHA1KDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class j0 extends KeyAgreementSpi {
        public j0() {
            super("ECMQVwithSHA1CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class k extends KeyAgreementSpi {
        public k() {
            super("ECCDHUwithSHA224CKDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class k0 extends KeyAgreementSpi {
        public k0() {
            super("ECMQVwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class l extends KeyAgreementSpi {
        public l() {
            super("ECCDHUwithSHA224KDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class l0 extends KeyAgreementSpi {
        public l0() {
            super("ECMQVwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class m extends KeyAgreementSpi {
        public m() {
            super("ECCDHUwithSHA256CKDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class m0 extends KeyAgreementSpi {
        public m0() {
            super("ECMQVwithSHA224CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class n extends KeyAgreementSpi {
        public n() {
            super("ECCDHUwithSHA256KDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class n0 extends KeyAgreementSpi {
        public n0() {
            super("ECMQVwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class o extends KeyAgreementSpi {
        public o() {
            super("ECCDHUwithSHA384CKDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class o0 extends KeyAgreementSpi {
        public o0() {
            super("ECMQVwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class p extends KeyAgreementSpi {
        public p() {
            super("ECCDHUwithSHA384KDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class p0 extends KeyAgreementSpi {
        public p0() {
            super("ECMQVwithSHA256CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class q extends KeyAgreementSpi {
        public q() {
            super("ECCDHUwithSHA512CKDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class q0 extends KeyAgreementSpi {
        public q0() {
            super("ECMQVwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class r extends KeyAgreementSpi {
        public r() {
            super("ECCDHUwithSHA512KDF", new org.bouncycastle.crypto.agreement.h(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class r0 extends KeyAgreementSpi {
        public r0() {
            super("ECMQVwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class s extends KeyAgreementSpi {
        public s() {
            super("ECDHwithSHA1CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class s0 extends KeyAgreementSpi {
        public s0() {
            super("ECMQVwithSHA384CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class t extends KeyAgreementSpi {
        public t() {
            super("ECDHwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class t0 extends KeyAgreementSpi {
        public t0() {
            super("ECMQVwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class u extends KeyAgreementSpi {
        public u() {
            super("ECDHwithSHA1KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.c()));
        }
    }

    public static class u0 extends KeyAgreementSpi {
        public u0() {
            super("ECMQVwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class v extends KeyAgreementSpi {
        public v() {
            super("ECDHwithSHA224KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.d()));
        }
    }

    public static class v0 extends KeyAgreementSpi {
        public v0() {
            super("ECMQVwithSHA512CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class w extends KeyAgreementSpi {
        public w() {
            super("ECDHwithSHA256CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class w0 extends KeyAgreementSpi {
        public w0() {
            super("ECMQVwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class x extends KeyAgreementSpi {
        public x() {
            super("ECDHwithSHA256KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class x0 extends KeyAgreementSpi {
        public x0() {
            super("ECMQVwithSHA512KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.i(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class y extends KeyAgreementSpi {
        public y() {
            super("ECDHwithSHA384CKDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.f(), (org.bouncycastle.crypto.q) new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class z extends KeyAgreementSpi {
        public z() {
            super("ECDHwithSHA384KDF", (org.bouncycastle.crypto.e) new org.bouncycastle.crypto.agreement.e(), (org.bouncycastle.crypto.q) new org.bouncycastle.crypto.generators.z(org.bouncycastle.crypto.util.f.f()));
        }
    }

    protected KeyAgreementSpi(String str, org.bouncycastle.crypto.agreement.h hVar, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98870i = str;
        this.f98872k = hVar;
    }

    protected KeyAgreementSpi(String str, org.bouncycastle.crypto.e eVar, org.bouncycastle.crypto.q qVar) {
        super(str, qVar);
        this.f98870i = str;
        this.f98872k = eVar;
    }

    private static String g(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: org.bouncycastle.crypto.params.m0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: org.bouncycastle.crypto.params.m0} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r4v12 */
    /* JADX WARNING: type inference failed for: r4v13 */
    /* JADX WARNING: type inference failed for: r4v14 */
    /* JADX WARNING: type inference failed for: r4v15 */
    /* JADX WARNING: type inference failed for: r4v16 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h(java.security.Key r6, java.security.spec.AlgorithmParameterSpec r7) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f98872k
            boolean r1 = r0 instanceof org.bouncycastle.crypto.agreement.i
            java.lang.String r2 = " for initialisation"
            java.lang.String r3 = " key agreement requires "
            r4 = 0
            if (r1 == 0) goto L_0x00a5
            r5.f98873l = r4
            boolean r0 = r6 instanceof org.bouncycastle.jce.interfaces.MQVPrivateKey
            if (r0 != 0) goto L_0x0039
            boolean r1 = r7 instanceof org.bouncycastle.jcajce.spec.n
            if (r1 == 0) goto L_0x0016
            goto L_0x0039
        L_0x0016:
            java.security.InvalidAlgorithmParameterException r6 = new java.security.InvalidAlgorithmParameterException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = r5.f98870i
            r7.append(r0)
            r7.append(r3)
            java.lang.Class<org.bouncycastle.jcajce.spec.n> r0 = org.bouncycastle.jcajce.spec.n.class
            java.lang.String r0 = g(r0)
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x0039:
            if (r0 == 0) goto L_0x0063
            org.bouncycastle.jce.interfaces.MQVPrivateKey r6 = (org.bouncycastle.jce.interfaces.MQVPrivateKey) r6
            java.security.PrivateKey r7 = r6.getStaticPrivateKey()
            org.bouncycastle.crypto.params.c r7 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r7)
            org.bouncycastle.crypto.params.l0 r7 = (org.bouncycastle.crypto.params.l0) r7
            java.security.PrivateKey r0 = r6.getEphemeralPrivateKey()
            org.bouncycastle.crypto.params.c r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r0)
            org.bouncycastle.crypto.params.l0 r0 = (org.bouncycastle.crypto.params.l0) r0
            java.security.PublicKey r1 = r6.getEphemeralPublicKey()
            if (r1 == 0) goto L_0x0091
            java.security.PublicKey r6 = r6.getEphemeralPublicKey()
            org.bouncycastle.crypto.params.c r6 = org.bouncycastle.jcajce.provider.asymmetric.ec.b.a(r6)
            r4 = r6
            org.bouncycastle.crypto.params.m0 r4 = (org.bouncycastle.crypto.params.m0) r4
            goto L_0x0091
        L_0x0063:
            org.bouncycastle.jcajce.spec.n r7 = (org.bouncycastle.jcajce.spec.n) r7
            java.security.PrivateKey r6 = (java.security.PrivateKey) r6
            org.bouncycastle.crypto.params.c r6 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r6)
            org.bouncycastle.crypto.params.l0 r6 = (org.bouncycastle.crypto.params.l0) r6
            java.security.PrivateKey r0 = r7.a()
            org.bouncycastle.crypto.params.c r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r0)
            org.bouncycastle.crypto.params.l0 r0 = (org.bouncycastle.crypto.params.l0) r0
            java.security.PublicKey r1 = r7.b()
            if (r1 == 0) goto L_0x0088
            java.security.PublicKey r1 = r7.b()
            org.bouncycastle.crypto.params.c r1 = org.bouncycastle.jcajce.provider.asymmetric.ec.b.a(r1)
            r4 = r1
            org.bouncycastle.crypto.params.m0 r4 = (org.bouncycastle.crypto.params.m0) r4
        L_0x0088:
            r5.f98873l = r7
            byte[] r7 = r7.d()
            r5.f99070c = r7
            r7 = r6
        L_0x0091:
            org.bouncycastle.crypto.params.p1 r6 = new org.bouncycastle.crypto.params.p1
            r6.<init>(r7, r0, r4)
            org.bouncycastle.crypto.params.g0 r7 = r7.f()
            r5.f98871j = r7
            java.lang.Object r7 = r5.f98872k
            org.bouncycastle.crypto.agreement.i r7 = (org.bouncycastle.crypto.agreement.i) r7
            r7.a(r6)
            goto L_0x0145
        L_0x00a5:
            boolean r1 = r7 instanceof org.bouncycastle.jcajce.spec.f
            if (r1 == 0) goto L_0x010f
            boolean r0 = r0 instanceof org.bouncycastle.crypto.agreement.h
            if (r0 == 0) goto L_0x00ed
            org.bouncycastle.jcajce.spec.f r7 = (org.bouncycastle.jcajce.spec.f) r7
            java.security.PrivateKey r6 = (java.security.PrivateKey) r6
            org.bouncycastle.crypto.params.c r6 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r6)
            org.bouncycastle.crypto.params.l0 r6 = (org.bouncycastle.crypto.params.l0) r6
            java.security.PrivateKey r0 = r7.a()
            org.bouncycastle.crypto.params.c r0 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r0)
            org.bouncycastle.crypto.params.l0 r0 = (org.bouncycastle.crypto.params.l0) r0
            java.security.PublicKey r1 = r7.b()
            if (r1 == 0) goto L_0x00d2
            java.security.PublicKey r1 = r7.b()
            org.bouncycastle.crypto.params.c r1 = org.bouncycastle.jcajce.provider.asymmetric.ec.b.a(r1)
            r4 = r1
            org.bouncycastle.crypto.params.m0 r4 = (org.bouncycastle.crypto.params.m0) r4
        L_0x00d2:
            r5.f98874m = r7
            byte[] r7 = r7.d()
            r5.f99070c = r7
            org.bouncycastle.crypto.params.e0 r7 = new org.bouncycastle.crypto.params.e0
            r7.<init>(r6, r0, r4)
            org.bouncycastle.crypto.params.g0 r6 = r6.f()
            r5.f98871j = r6
            java.lang.Object r6 = r5.f98872k
            org.bouncycastle.crypto.agreement.h r6 = (org.bouncycastle.crypto.agreement.h) r6
            r6.c(r7)
            goto L_0x0145
        L_0x00ed:
            java.security.InvalidAlgorithmParameterException r6 = new java.security.InvalidAlgorithmParameterException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = r5.f98870i
            r7.append(r0)
            java.lang.String r0 = " key agreement cannot be used with "
            r7.append(r0)
            java.lang.Class<org.bouncycastle.jcajce.spec.f> r0 = org.bouncycastle.jcajce.spec.f.class
            java.lang.String r0 = g(r0)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x010f:
            boolean r0 = r6 instanceof java.security.PrivateKey
            if (r0 == 0) goto L_0x0146
            org.bouncycastle.crypto.q r0 = r5.f99069b
            if (r0 != 0) goto L_0x0124
            boolean r0 = r7 instanceof org.bouncycastle.jcajce.spec.w
            if (r0 != 0) goto L_0x011c
            goto L_0x0124
        L_0x011c:
            java.security.InvalidAlgorithmParameterException r6 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r7 = "no KDF specified for UserKeyingMaterialSpec"
            r6.<init>(r7)
            throw r6
        L_0x0124:
            java.security.PrivateKey r6 = (java.security.PrivateKey) r6
            org.bouncycastle.crypto.params.c r6 = org.bouncycastle.jcajce.provider.asymmetric.util.i.c(r6)
            org.bouncycastle.crypto.params.l0 r6 = (org.bouncycastle.crypto.params.l0) r6
            org.bouncycastle.crypto.params.g0 r0 = r6.f()
            r5.f98871j = r0
            boolean r0 = r7 instanceof org.bouncycastle.jcajce.spec.w
            if (r0 == 0) goto L_0x013c
            org.bouncycastle.jcajce.spec.w r7 = (org.bouncycastle.jcajce.spec.w) r7
            byte[] r4 = r7.a()
        L_0x013c:
            r5.f99070c = r4
            java.lang.Object r7 = r5.f98872k
            org.bouncycastle.crypto.e r7 = (org.bouncycastle.crypto.e) r7
            r7.a(r6)
        L_0x0145:
            return
        L_0x0146:
            java.security.InvalidKeyException r6 = new java.security.InvalidKeyException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = r5.f98870i
            r7.append(r0)
            r7.append(r3)
            java.lang.Class<org.bouncycastle.jce.interfaces.ECPrivateKey> r0 = org.bouncycastle.jce.interfaces.ECPrivateKey.class
            java.lang.String r0 = g(r0)
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi.h(java.security.Key, java.security.spec.AlgorithmParameterSpec):void");
    }

    /* access modifiers changed from: protected */
    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f98875n);
    }

    /* access modifiers changed from: protected */
    public Key engineDoPhase(Key key, boolean z10) throws InvalidKeyException, IllegalStateException {
        org.bouncycastle.crypto.k kVar;
        if (this.f98871j == null) {
            throw new IllegalStateException(this.f98870i + " not initialised.");
        } else if (z10) {
            Object obj = this.f98872k;
            if (obj instanceof org.bouncycastle.crypto.agreement.i) {
                if (!(key instanceof MQVPublicKey)) {
                    kVar = new q1((org.bouncycastle.crypto.params.m0) b.a((PublicKey) key), (org.bouncycastle.crypto.params.m0) b.a(this.f98873l.c()));
                } else {
                    MQVPublicKey mQVPublicKey = (MQVPublicKey) key;
                    kVar = new q1((org.bouncycastle.crypto.params.m0) b.a(mQVPublicKey.getStaticKey()), (org.bouncycastle.crypto.params.m0) b.a(mQVPublicKey.getEphemeralKey()));
                }
            } else if (obj instanceof org.bouncycastle.crypto.agreement.h) {
                kVar = new org.bouncycastle.crypto.params.f0((org.bouncycastle.crypto.params.m0) b.a((PublicKey) key), (org.bouncycastle.crypto.params.m0) b.a(this.f98874m.c()));
            } else if (key instanceof PublicKey) {
                kVar = b.a((PublicKey) key);
            } else {
                throw new InvalidKeyException(this.f98870i + " key agreement requires " + g(ECPublicKey.class) + " for doPhase");
            }
            try {
                Object obj2 = this.f98872k;
                if (obj2 instanceof org.bouncycastle.crypto.e) {
                    this.f98875n = f(((org.bouncycastle.crypto.e) obj2).c(kVar));
                    return null;
                }
                this.f98875n = ((org.bouncycastle.crypto.agreement.h) obj2).a(kVar);
                return null;
            } catch (Exception e10) {
                throw new InvalidKeyException("calculation failed: " + e10.getMessage()) {
                    public Throwable getCause() {
                        return e10;
                    }
                };
            }
        } else {
            throw new IllegalStateException(this.f98870i + " can only be between two parties.");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            h(key, (AlgorithmParameterSpec) null);
        } catch (InvalidAlgorithmParameterException e10) {
            throw new InvalidKeyException(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec == null || (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.n) || (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.w) || (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.f)) {
            h(key, algorithmParameterSpec);
            return;
        }
        throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
    }

    /* access modifiers changed from: protected */
    public byte[] f(BigInteger bigInteger) {
        org.bouncycastle.asn1.x9.q qVar = f98869o;
        return qVar.c(bigInteger, qVar.a(this.f98871j.a()));
    }
}
