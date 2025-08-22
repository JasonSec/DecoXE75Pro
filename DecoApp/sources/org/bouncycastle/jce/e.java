package org.bouncycastle.jce;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.w1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class e extends org.bouncycastle.asn1.pkcs.e {

    /* renamed from: d  reason: collision with root package name */
    private static Hashtable f99527d = new Hashtable();

    /* renamed from: e  reason: collision with root package name */
    private static Hashtable f99528e = new Hashtable();

    /* renamed from: f  reason: collision with root package name */
    private static Hashtable f99529f = new Hashtable();

    /* renamed from: g  reason: collision with root package name */
    private static Hashtable f99530g = new Hashtable();

    /* renamed from: h  reason: collision with root package name */
    private static Set f99531h = new HashSet();

    static {
        f99527d.put("MD2WITHRSAENCRYPTION", new y("1.2.840.113549.1.1.2"));
        f99527d.put("MD2WITHRSA", new y("1.2.840.113549.1.1.2"));
        f99527d.put("MD5WITHRSAENCRYPTION", new y("1.2.840.113549.1.1.4"));
        f99527d.put("MD5WITHRSA", new y("1.2.840.113549.1.1.4"));
        f99527d.put("RSAWITHMD5", new y("1.2.840.113549.1.1.4"));
        f99527d.put("SHA1WITHRSAENCRYPTION", new y("1.2.840.113549.1.1.5"));
        f99527d.put("SHA1WITHRSA", new y("1.2.840.113549.1.1.5"));
        Hashtable hashtable = f99527d;
        y yVar = s.f96828m5;
        hashtable.put("SHA224WITHRSAENCRYPTION", yVar);
        f99527d.put("SHA224WITHRSA", yVar);
        Hashtable hashtable2 = f99527d;
        y yVar2 = s.f96819j5;
        hashtable2.put("SHA256WITHRSAENCRYPTION", yVar2);
        f99527d.put("SHA256WITHRSA", yVar2);
        Hashtable hashtable3 = f99527d;
        y yVar3 = s.f96822k5;
        hashtable3.put("SHA384WITHRSAENCRYPTION", yVar3);
        f99527d.put("SHA384WITHRSA", yVar3);
        Hashtable hashtable4 = f99527d;
        y yVar4 = s.f96825l5;
        hashtable4.put("SHA512WITHRSAENCRYPTION", yVar4);
        f99527d.put("SHA512WITHRSA", yVar4);
        Hashtable hashtable5 = f99527d;
        y yVar5 = s.f96816i5;
        hashtable5.put("SHA1WITHRSAANDMGF1", yVar5);
        f99527d.put("SHA224WITHRSAANDMGF1", yVar5);
        f99527d.put("SHA256WITHRSAANDMGF1", yVar5);
        f99527d.put("SHA384WITHRSAANDMGF1", yVar5);
        f99527d.put("SHA512WITHRSAANDMGF1", yVar5);
        f99527d.put("RSAWITHSHA1", new y("1.2.840.113549.1.1.5"));
        Hashtable hashtable6 = f99527d;
        y yVar6 = b.f97013g;
        hashtable6.put("RIPEMD128WITHRSAENCRYPTION", yVar6);
        f99527d.put("RIPEMD128WITHRSA", yVar6);
        Hashtable hashtable7 = f99527d;
        y yVar7 = b.f97012f;
        hashtable7.put("RIPEMD160WITHRSAENCRYPTION", yVar7);
        f99527d.put("RIPEMD160WITHRSA", yVar7);
        Hashtable hashtable8 = f99527d;
        y yVar8 = b.f97014h;
        hashtable8.put("RIPEMD256WITHRSAENCRYPTION", yVar8);
        f99527d.put("RIPEMD256WITHRSA", yVar8);
        f99527d.put("SHA1WITHDSA", new y("1.2.840.10040.4.3"));
        f99527d.put("DSAWITHSHA1", new y("1.2.840.10040.4.3"));
        Hashtable hashtable9 = f99527d;
        y yVar9 = d.X;
        hashtable9.put("SHA224WITHDSA", yVar9);
        Hashtable hashtable10 = f99527d;
        y yVar10 = yVar9;
        y yVar11 = d.Y;
        hashtable10.put("SHA256WITHDSA", yVar11);
        y yVar12 = yVar11;
        f99527d.put("SHA384WITHDSA", d.Z);
        f99527d.put("SHA512WITHDSA", d.f96583a0);
        Hashtable hashtable11 = f99527d;
        y yVar13 = r.S8;
        hashtable11.put("SHA1WITHECDSA", yVar13);
        Hashtable hashtable12 = f99527d;
        y yVar14 = r.W8;
        hashtable12.put("SHA224WITHECDSA", yVar14);
        Hashtable hashtable13 = f99527d;
        y yVar15 = yVar14;
        y yVar16 = r.X8;
        hashtable13.put("SHA256WITHECDSA", yVar16);
        Hashtable hashtable14 = f99527d;
        y yVar17 = yVar16;
        y yVar18 = r.Y8;
        hashtable14.put("SHA384WITHECDSA", yVar18);
        Hashtable hashtable15 = f99527d;
        y yVar19 = r.Z8;
        y yVar20 = yVar18;
        hashtable15.put("SHA512WITHECDSA", yVar19);
        f99527d.put("ECDSAWITHSHA1", yVar13);
        Hashtable hashtable16 = f99527d;
        y yVar21 = a.f96036n;
        y yVar22 = yVar19;
        hashtable16.put("GOST3411WITHGOST3410", yVar21);
        f99527d.put("GOST3410WITHGOST3411", yVar21);
        Hashtable hashtable17 = f99527d;
        y yVar23 = a.f96037o;
        y yVar24 = yVar13;
        hashtable17.put("GOST3411WITHECGOST3410", yVar23);
        f99527d.put("GOST3411WITHECGOST3410-2001", yVar23);
        f99527d.put("GOST3411WITHGOST3410-2001", yVar23);
        f99530g.put(new y("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        f99530g.put(yVar, "SHA224WITHRSA");
        f99530g.put(yVar2, "SHA256WITHRSA");
        f99530g.put(yVar3, "SHA384WITHRSA");
        f99530g.put(yVar4, "SHA512WITHRSA");
        f99530g.put(yVar21, "GOST3411WITHGOST3410");
        f99530g.put(yVar23, "GOST3411WITHECGOST3410");
        f99530g.put(new y("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        f99530g.put(new y("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        Object obj = "SHA1WITHDSA";
        f99530g.put(new y("1.2.840.10040.4.3"), obj);
        y yVar25 = yVar24;
        f99530g.put(yVar25, "SHA1WITHECDSA");
        y yVar26 = yVar15;
        f99530g.put(yVar26, "SHA224WITHECDSA");
        y yVar27 = yVar17;
        f99530g.put(yVar27, "SHA256WITHECDSA");
        y yVar28 = yVar20;
        f99530g.put(yVar28, "SHA384WITHECDSA");
        y yVar29 = yVar22;
        f99530g.put(yVar29, "SHA512WITHECDSA");
        f99530g.put(org.bouncycastle.asn1.oiw.b.f96702k, "SHA1WITHRSA");
        Hashtable hashtable18 = f99530g;
        y yVar30 = org.bouncycastle.asn1.oiw.b.f96701j;
        hashtable18.put(yVar30, obj);
        y yVar31 = yVar10;
        f99530g.put(yVar31, "SHA224WITHDSA");
        y yVar32 = yVar12;
        f99530g.put(yVar32, "SHA256WITHDSA");
        f99529f.put(s.Z4, "RSA");
        f99529f.put(r.E9, "DSA");
        f99531h.add(yVar25);
        f99531h.add(yVar26);
        f99531h.add(yVar27);
        f99531h.add(yVar28);
        f99531h.add(yVar29);
        f99531h.add(r.F9);
        f99531h.add(yVar30);
        f99531h.add(yVar31);
        f99531h.add(yVar32);
        f99531h.add(yVar21);
        f99531h.add(yVar23);
        y yVar33 = org.bouncycastle.asn1.oiw.b.f96700i;
        d2 d2Var = d2.f96091b;
        Object obj2 = "SHA1WITHRSAANDMGF1";
        f99528e.put(obj2, T(new org.bouncycastle.asn1.x509.b(yVar33, d2Var), 20));
        Object obj3 = "SHA224WITHRSAANDMGF1";
        f99528e.put(obj3, T(new org.bouncycastle.asn1.x509.b(d.f96592f, d2Var), 28));
        Object obj4 = "SHA256WITHRSAANDMGF1";
        f99528e.put(obj4, T(new org.bouncycastle.asn1.x509.b(d.f96586c, d2Var), 32));
        Object obj5 = "SHA384WITHRSAANDMGF1";
        f99528e.put(obj5, T(new org.bouncycastle.asn1.x509.b(d.f96588d, d2Var), 48));
        org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(d.f96590e, d2Var);
        f99528e.put("SHA512WITHRSAANDMGF1", T(bVar, 64));
    }

    public e(String str, X500Principal x500Principal, PublicKey publicKey, h0 h0Var, PrivateKey privateKey) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, S(x500Principal), publicKey, h0Var, privateKey, BouncyCastleProvider.PROVIDER_NAME);
    }

    public e(String str, X500Principal x500Principal, PublicKey publicKey, h0 h0Var, PrivateKey privateKey, String str2) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, S(x500Principal), publicKey, h0Var, privateKey, str2);
    }

    public e(String str, w1 w1Var, PublicKey publicKey, h0 h0Var, PrivateKey privateKey) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, w1Var, publicKey, h0Var, privateKey, BouncyCastleProvider.PROVIDER_NAME);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(java.lang.String r5, org.bouncycastle.asn1.x509.w1 r6, java.security.PublicKey r7, org.bouncycastle.asn1.h0 r8, java.security.PrivateKey r9, java.lang.String r10) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.InvalidKeyException, java.security.SignatureException {
        /*
            r4 = this;
            r4.<init>()
            java.lang.String r0 = org.bouncycastle.util.Strings.o(r5)
            java.util.Hashtable r1 = f99527d
            java.lang.Object r1 = r1.get(r0)
            org.bouncycastle.asn1.y r1 = (org.bouncycastle.asn1.y) r1
            if (r1 != 0) goto L_0x001f
            org.bouncycastle.asn1.y r1 = new org.bouncycastle.asn1.y     // Catch:{ Exception -> 0x0017 }
            r1.<init>(r0)     // Catch:{ Exception -> 0x0017 }
            goto L_0x001f
        L_0x0017:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Unknown signature type requested"
            r5.<init>(r6)
            throw r5
        L_0x001f:
            if (r6 == 0) goto L_0x00b5
            if (r7 == 0) goto L_0x00ad
            java.util.Set r2 = f99531h
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L_0x0033
            org.bouncycastle.asn1.x509.b r0 = new org.bouncycastle.asn1.x509.b
            r0.<init>((org.bouncycastle.asn1.y) r1)
        L_0x0030:
            r4.f96758b = r0
            goto L_0x0053
        L_0x0033:
            java.util.Hashtable r2 = f99528e
            boolean r2 = r2.containsKey(r0)
            if (r2 == 0) goto L_0x004b
            org.bouncycastle.asn1.x509.b r2 = new org.bouncycastle.asn1.x509.b
            java.util.Hashtable r3 = f99528e
            java.lang.Object r0 = r3.get(r0)
            org.bouncycastle.asn1.h r0 = (org.bouncycastle.asn1.h) r0
            r2.<init>(r1, r0)
            r4.f96758b = r2
            goto L_0x0053
        L_0x004b:
            org.bouncycastle.asn1.x509.b r0 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.d2 r2 = org.bouncycastle.asn1.d2.f96091b
            r0.<init>(r1, r2)
            goto L_0x0030
        L_0x0053:
            byte[] r7 = r7.getEncoded()     // Catch:{ IOException -> 0x00a5 }
            org.bouncycastle.asn1.c0 r7 = org.bouncycastle.asn1.c0.V(r7)     // Catch:{ IOException -> 0x00a5 }
            org.bouncycastle.asn1.f0 r7 = (org.bouncycastle.asn1.f0) r7     // Catch:{ IOException -> 0x00a5 }
            org.bouncycastle.asn1.pkcs.f r0 = new org.bouncycastle.asn1.pkcs.f     // Catch:{ IOException -> 0x00a5 }
            org.bouncycastle.asn1.x509.c1 r7 = org.bouncycastle.asn1.x509.c1.L(r7)     // Catch:{ IOException -> 0x00a5 }
            r0.<init>((org.bouncycastle.asn1.x509.w1) r6, (org.bouncycastle.asn1.x509.c1) r7, (org.bouncycastle.asn1.h0) r8)     // Catch:{ IOException -> 0x00a5 }
            r4.f96757a = r0     // Catch:{ IOException -> 0x00a5 }
            if (r10 != 0) goto L_0x006f
            java.security.Signature r5 = java.security.Signature.getInstance(r5)
            goto L_0x0073
        L_0x006f:
            java.security.Signature r5 = java.security.Signature.getInstance(r5, r10)
        L_0x0073:
            r5.initSign(r9)
            org.bouncycastle.asn1.pkcs.f r6 = r4.f96757a     // Catch:{ Exception -> 0x008d }
            java.lang.String r7 = "DER"
            byte[] r6 = r6.G(r7)     // Catch:{ Exception -> 0x008d }
            r5.update(r6)     // Catch:{ Exception -> 0x008d }
            org.bouncycastle.asn1.u1 r6 = new org.bouncycastle.asn1.u1
            byte[] r5 = r5.sign()
            r6.<init>((byte[]) r5)
            r4.f96759c = r6
            return
        L_0x008d:
            r5 = move-exception
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "exception encoding TBS cert request - "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            throw r6
        L_0x00a5:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "can't encode public key"
            r5.<init>(r6)
            throw r5
        L_0x00ad:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "public key must not be null"
            r5.<init>(r6)
            throw r5
        L_0x00b5:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "subject must not be null"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.e.<init>(java.lang.String, org.bouncycastle.asn1.x509.w1, java.security.PublicKey, org.bouncycastle.asn1.h0, java.security.PrivateKey, java.lang.String):void");
    }

    public e(f0 f0Var) {
        super(f0Var);
    }

    public e(byte[] bArr) {
        super(a0(bArr));
    }

    private static w1 S(X500Principal x500Principal) {
        try {
            return new j(x500Principal.getEncoded());
        } catch (IOException unused) {
            throw new IllegalArgumentException("can't convert name");
        }
    }

    private static a0 T(org.bouncycastle.asn1.x509.b bVar, int i10) {
        return new a0(bVar, new org.bouncycastle.asn1.x509.b(s.f96810g5, bVar), new t((long) i10), new t(1));
    }

    private static String V(y yVar) {
        return s.I5.T(yVar) ? "MD5" : org.bouncycastle.asn1.oiw.b.f96700i.T(yVar) ? "SHA1" : d.f96592f.T(yVar) ? "SHA224" : d.f96586c.T(yVar) ? "SHA256" : d.f96588d.T(yVar) ? "SHA384" : d.f96590e.T(yVar) ? "SHA512" : b.f97009c.T(yVar) ? "RIPEMD128" : b.f97008b.T(yVar) ? "RIPEMD160" : b.f97010d.T(yVar) ? "RIPEMD256" : a.f96024b.T(yVar) ? "GOST3411" : yVar.d0();
    }

    static String Y(org.bouncycastle.asn1.x509.b bVar) {
        h Q = bVar.Q();
        if (Q == null || d2.f96091b.S(Q) || !bVar.J().T(s.f96816i5)) {
            return bVar.J().d0();
        }
        a0 K = a0.K(Q);
        return V(K.J().J()) + "withRSAandMGF1";
    }

    private void Z(Signature signature, h hVar) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (hVar != null && !d2.f96091b.S(hVar)) {
            AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(hVar.o().G(j.f96487a));
                if (signature.getAlgorithm().endsWith("MGF1")) {
                    try {
                        signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                    } catch (GeneralSecurityException e10) {
                        throw new SignatureException("Exception extracting parameters: " + e10.getMessage());
                    }
                }
            } catch (IOException e11) {
                throw new SignatureException("IOException decoding parameters: " + e11.getMessage());
            }
        }
    }

    private static f0 a0(byte[] bArr) {
        try {
            return (f0) new org.bouncycastle.asn1.s(bArr).r();
        } catch (Exception unused) {
            throw new IllegalArgumentException("badly encoded request");
        }
    }

    public PublicKey W() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        return X(BouncyCastleProvider.PROVIDER_NAME);
    }

    public PublicKey X(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        X509EncodedKeySpec x509EncodedKeySpec;
        org.bouncycastle.asn1.x509.b J;
        c1 Q = this.f96757a.Q();
        try {
            x509EncodedKeySpec = new X509EncodedKeySpec(new u1((h) Q).d0());
            J = Q.J();
            return str == null ? KeyFactory.getInstance(J.J().d0()).generatePublic(x509EncodedKeySpec) : KeyFactory.getInstance(J.J().d0(), str).generatePublic(x509EncodedKeySpec);
        } catch (NoSuchAlgorithmException e10) {
            if (f99529f.get(J.J()) != null) {
                String str2 = (String) f99529f.get(J.J());
                return str == null ? KeyFactory.getInstance(str2).generatePublic(x509EncodedKeySpec) : KeyFactory.getInstance(str2, str).generatePublic(x509EncodedKeySpec);
            }
            throw e10;
        } catch (InvalidKeySpecException unused) {
            throw new InvalidKeyException("error decoding public key");
        } catch (IOException unused2) {
            throw new InvalidKeyException("error decoding public key");
        }
    }

    public boolean b0() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        return c0(BouncyCastleProvider.PROVIDER_NAME);
    }

    public boolean c0(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        return d0(X(str), str);
    }

    public boolean d0(PublicKey publicKey, String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        Signature signature;
        if (str == null) {
            try {
                signature = Signature.getInstance(Y(this.f96758b));
            } catch (NoSuchAlgorithmException e10) {
                if (f99530g.get(this.f96758b.J()) != null) {
                    String str2 = (String) f99530g.get(this.f96758b.J());
                    signature = str == null ? Signature.getInstance(str2) : Signature.getInstance(str2, str);
                } else {
                    throw e10;
                }
            }
        } else {
            signature = Signature.getInstance(Y(this.f96758b), str);
        }
        Z(signature, this.f96758b.Q());
        signature.initVerify(publicKey);
        try {
            signature.update(this.f96757a.G(j.f96487a));
            return signature.verify(this.f96759c.d0());
        } catch (Exception e11) {
            throw new SignatureException("exception encoding TBS cert request - " + e11);
        }
    }

    public byte[] getEncoded() {
        try {
            return G(j.f96487a);
        } catch (IOException e10) {
            throw new RuntimeException(e10.toString());
        }
    }
}
