package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.math.BigInteger;
import java.security.AccessController;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.e;
import org.bouncycastle.math.ec.k;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.h;

public class i {

    static class a implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AlgorithmParameterSpec f99077a;

        a(AlgorithmParameterSpec algorithmParameterSpec) {
            this.f99077a = algorithmParameterSpec;
        }

        public Object run() {
            try {
                return this.f99077a.getClass().getMethod("getName", new Class[0]).invoke(this.f99077a, new Object[0]);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    static int[] a(int[] iArr) {
        int i10;
        int[] iArr2 = new int[3];
        if (iArr.length == 1) {
            iArr2[0] = iArr[0];
        } else if (iArr.length == 3) {
            int i11 = iArr[0];
            int i12 = iArr[1];
            if (i11 >= i12 || i11 >= (i10 = iArr[2])) {
                int i13 = iArr[2];
                if (i12 < i13) {
                    iArr2[0] = i12;
                    int i14 = iArr[0];
                    if (i14 < i13) {
                        iArr2[1] = i14;
                        iArr2[2] = i13;
                    } else {
                        iArr2[1] = i13;
                        iArr2[2] = i14;
                    }
                } else {
                    iArr2[0] = i13;
                    int i15 = iArr[0];
                    if (i15 < i12) {
                        iArr2[1] = i15;
                        iArr2[2] = iArr[1];
                    } else {
                        iArr2[1] = i12;
                        iArr2[2] = i15;
                    }
                }
            } else {
                iArr2[0] = i11;
                if (i12 < i10) {
                    iArr2[1] = i12;
                    iArr2[2] = i10;
                } else {
                    iArr2[1] = i10;
                    iArr2[2] = iArr[1];
                }
            }
        } else {
            throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
        }
        return iArr2;
    }

    public static String b(org.bouncycastle.math.ec.i iVar, e eVar) {
        org.bouncycastle.math.ec.e a10 = eVar.a();
        return a10 != null ? new h(org.bouncycastle.util.a.D(iVar.l(false), a10.o().e(), a10.q().e(), eVar.b().l(false))).toString() : new h(iVar.l(false)).toString();
    }

    public static c c(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) privateKey;
            e parameters = eCPrivateKey.getParameters();
            if (parameters == null) {
                parameters = BouncyCastleProvider.CONFIGURATION.c();
            }
            if (!(eCPrivateKey.getParameters() instanceof org.bouncycastle.jce.spec.c)) {
                return new l0(eCPrivateKey.getD(), new g0(parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()));
            }
            return new l0(eCPrivateKey.getD(), new k0(org.bouncycastle.asn1.x9.e.f(((org.bouncycastle.jce.spec.c) eCPrivateKey.getParameters()).f()), parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()));
        } else if (privateKey instanceof java.security.interfaces.ECPrivateKey) {
            java.security.interfaces.ECPrivateKey eCPrivateKey2 = (java.security.interfaces.ECPrivateKey) privateKey;
            e h10 = h.h(eCPrivateKey2.getParams());
            return new l0(eCPrivateKey2.getS(), new g0(h10.a(), h10.b(), h10.d(), h10.c(), h10.e()));
        } else {
            try {
                byte[] encoded = privateKey.getEncoded();
                if (encoded != null) {
                    PrivateKey privateKey2 = BouncyCastleProvider.getPrivateKey(u.K(encoded));
                    if (privateKey2 instanceof java.security.interfaces.ECPrivateKey) {
                        return c(privateKey2);
                    }
                    throw new InvalidKeyException("can't identify EC private key.");
                }
                throw new InvalidKeyException("no encoding for EC private key");
            } catch (Exception e10) {
                throw new InvalidKeyException("cannot identify EC private key: " + e10.toString());
            }
        }
    }

    public static c d(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            e parameters = eCPublicKey.getParameters();
            return new m0(eCPublicKey.getQ(), new g0(parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()));
        } else if (publicKey instanceof java.security.interfaces.ECPublicKey) {
            java.security.interfaces.ECPublicKey eCPublicKey2 = (java.security.interfaces.ECPublicKey) publicKey;
            e h10 = h.h(eCPublicKey2.getParams());
            return new m0(h.e(eCPublicKey2.getParams(), eCPublicKey2.getW()), new g0(h10.a(), h10.b(), h10.d(), h10.c(), h10.e()));
        } else {
            try {
                byte[] encoded = publicKey.getEncoded();
                if (encoded != null) {
                    PublicKey publicKey2 = BouncyCastleProvider.getPublicKey(c1.L(encoded));
                    if (publicKey2 instanceof java.security.interfaces.ECPublicKey) {
                        return d(publicKey2);
                    }
                    throw new InvalidKeyException("cannot identify EC public key.");
                }
                throw new InvalidKeyException("no encoding for EC public key");
            } catch (Exception e10) {
                throw new InvalidKeyException("cannot identify EC public key: " + e10.toString());
            }
        }
    }

    public static String e(y yVar) {
        return org.bouncycastle.asn1.x9.e.d(yVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: org.bouncycastle.asn1.x9.l} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.crypto.params.g0 f(qo.c r6, org.bouncycastle.asn1.x9.j r7) {
        /*
            boolean r0 = r7.S()
            if (r0 == 0) goto L_0x0025
            org.bouncycastle.asn1.c0 r7 = r7.L()
            org.bouncycastle.asn1.y r7 = org.bouncycastle.asn1.y.e0(r7)
            org.bouncycastle.asn1.x9.l r0 = j(r7)
            if (r0 != 0) goto L_0x001f
            java.util.Map r6 = r6.a()
            java.lang.Object r6 = r6.get(r7)
            r0 = r6
            org.bouncycastle.asn1.x9.l r0 = (org.bouncycastle.asn1.x9.l) r0
        L_0x001f:
            org.bouncycastle.crypto.params.k0 r6 = new org.bouncycastle.crypto.params.k0
            r6.<init>((org.bouncycastle.asn1.y) r7, (org.bouncycastle.asn1.x9.l) r0)
            goto L_0x006d
        L_0x0025:
            boolean r0 = r7.Q()
            if (r0 == 0) goto L_0x004a
            org.bouncycastle.jce.spec.e r6 = r6.c()
            org.bouncycastle.crypto.params.g0 r7 = new org.bouncycastle.crypto.params.g0
            org.bouncycastle.math.ec.e r1 = r6.a()
            org.bouncycastle.math.ec.i r2 = r6.b()
            java.math.BigInteger r3 = r6.d()
            java.math.BigInteger r4 = r6.c()
            byte[] r5 = r6.e()
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x006c
        L_0x004a:
            org.bouncycastle.asn1.c0 r6 = r7.L()
            org.bouncycastle.asn1.x9.l r6 = org.bouncycastle.asn1.x9.l.V(r6)
            org.bouncycastle.crypto.params.g0 r7 = new org.bouncycastle.crypto.params.g0
            org.bouncycastle.math.ec.e r1 = r6.K()
            org.bouncycastle.math.ec.i r2 = r6.S()
            java.math.BigInteger r3 = r6.W()
            java.math.BigInteger r4 = r6.T()
            byte[] r5 = r6.X()
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
        L_0x006c:
            r6 = r7
        L_0x006d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.i.f(qo.c, org.bouncycastle.asn1.x9.j):org.bouncycastle.crypto.params.g0");
    }

    public static g0 g(qo.c cVar, e eVar) {
        if (eVar instanceof org.bouncycastle.jce.spec.c) {
            org.bouncycastle.jce.spec.c cVar2 = (org.bouncycastle.jce.spec.c) eVar;
            return new k0(k(cVar2.f()), cVar2.a(), cVar2.b(), cVar2.d(), cVar2.c(), cVar2.e());
        } else if (eVar != null) {
            return new g0(eVar.a(), eVar.b(), eVar.d(), eVar.c(), eVar.e());
        } else {
            e c10 = cVar.c();
            return new g0(c10.a(), c10.b(), c10.d(), c10.c(), c10.e());
        }
    }

    public static String h(AlgorithmParameterSpec algorithmParameterSpec) {
        return (String) AccessController.doPrivileged(new a(algorithmParameterSpec));
    }

    public static l i(String str) {
        l j10 = org.bouncycastle.crypto.ec.a.j(str);
        return j10 == null ? org.bouncycastle.asn1.x9.e.b(str) : j10;
    }

    public static l j(y yVar) {
        l k10 = org.bouncycastle.crypto.ec.a.k(yVar);
        return k10 == null ? org.bouncycastle.asn1.x9.e.c(yVar) : k10;
    }

    public static y k(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(indexOf + 1);
        }
        y m10 = m(str);
        return m10 != null ? m10 : org.bouncycastle.asn1.x9.e.f(str);
    }

    public static y l(e eVar) {
        Enumeration e10 = org.bouncycastle.asn1.x9.e.e();
        while (e10.hasMoreElements()) {
            String str = (String) e10.nextElement();
            l b10 = org.bouncycastle.asn1.x9.e.b(str);
            if (b10.W().equals(eVar.d()) && b10.T().equals(eVar.c()) && b10.K().m(eVar.a()) && b10.S().e(eVar.b())) {
                return org.bouncycastle.asn1.x9.e.f(str);
            }
        }
        return null;
    }

    private static y m(String str) {
        char charAt = str.charAt(0);
        if (charAt < '0' || charAt > '2') {
            return null;
        }
        try {
            return new y(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static int n(qo.c cVar, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        e c10 = cVar.c();
        return c10 == null ? bigInteger2.bitLength() : c10.d().bitLength();
    }

    public static String o(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        org.bouncycastle.math.ec.i B = new k().a(eVar.b(), bigInteger).B();
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(b(B, eVar));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("            X: ");
        stringBuffer.append(B.f().v().toString(16));
        stringBuffer.append(e10);
        stringBuffer.append("            Y: ");
        stringBuffer.append(B.g().v().toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }

    public static String p(String str, org.bouncycastle.math.ec.i iVar, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String e10 = Strings.e();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(b(iVar, eVar));
        stringBuffer.append("]");
        stringBuffer.append(e10);
        stringBuffer.append("            X: ");
        stringBuffer.append(iVar.f().v().toString(16));
        stringBuffer.append(e10);
        stringBuffer.append("            Y: ");
        stringBuffer.append(iVar.g().v().toString(16));
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }
}
