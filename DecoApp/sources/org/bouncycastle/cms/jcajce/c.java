package org.bouncycastle.cms.jcajce;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseStatus;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.a0;
import org.bouncycastle.cms.q1;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.h0;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.jcajce.i;
import org.bouncycastle.operator.k;

public class c {

    /* renamed from: b  reason: collision with root package name */
    protected static final f0 f21939b = k.f101138a;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f21940c;

    /* renamed from: d  reason: collision with root package name */
    protected static final Map f21941d;

    /* renamed from: e  reason: collision with root package name */
    protected static final Map f21942e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Map f21943f;

    /* renamed from: g  reason: collision with root package name */
    private static final Map f21944g;

    /* renamed from: h  reason: collision with root package name */
    private static final short[] f21945h = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, BinaryMemcacheResponseStatus.ENOMEM, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};

    /* renamed from: i  reason: collision with root package name */
    private static final short[] f21946i = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, BinaryMemcacheResponseStatus.ENOMEM, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};

    /* renamed from: a  reason: collision with root package name */
    private d f21947a;

    class a implements C0249c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f21948a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f21949b;

        a(org.bouncycastle.asn1.x509.b bVar, Key key) {
            this.f21948a = bVar;
            this.f21949b = key;
        }

        public Object a() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
            Cipher f10 = c.this.f(this.f21948a.J());
            h Q = this.f21948a.Q();
            String d02 = this.f21948a.J().d0();
            if (Q != null && !(Q instanceof u)) {
                try {
                    AlgorithmParameters c10 = c.this.c(this.f21948a.J());
                    a.k(c10, Q);
                    f10.init(2, this.f21949b, c10);
                } catch (NoSuchAlgorithmException e10) {
                    if (d02.equals(org.bouncycastle.cms.c.f21798a.d0()) || d02.equals(a0.f21708d) || d02.equals(a0.f21710f) || d02.equals(a0.f21712h) || d02.equals(a0.f21713i) || d02.equals(a0.f21714j)) {
                        f10.init(2, this.f21949b, new IvParameterSpec(z.Z(Q).b0()));
                    } else {
                        throw e10;
                    }
                }
            } else if (d02.equals(org.bouncycastle.cms.c.f21798a.d0()) || d02.equals(a0.f21708d) || d02.equals(a0.f21710f) || d02.equals(a0.f21711g)) {
                f10.init(2, this.f21949b, new IvParameterSpec(new byte[8]));
            } else {
                f10.init(2, this.f21949b);
            }
            return f10;
        }
    }

    class b implements C0249c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f21951a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f21952b;

        b(org.bouncycastle.asn1.x509.b bVar, Key key) {
            this.f21951a = bVar;
            this.f21952b = key;
        }

        public Object a() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
            Mac m10 = c.this.m(this.f21951a.J());
            h Q = this.f21951a.Q();
            this.f21951a.J().d0();
            if (Q == null || (Q instanceof u)) {
                m10.init(this.f21952b);
            } else {
                try {
                    AlgorithmParameters c10 = c.this.c(this.f21951a.J());
                    a.k(c10, Q);
                    m10.init(this.f21952b, c10.getParameterSpec(AlgorithmParameterSpec.class));
                } catch (NoSuchAlgorithmException e10) {
                    throw e10;
                }
            }
            return m10;
        }
    }

    /* renamed from: org.bouncycastle.cms.jcajce.c$c  reason: collision with other inner class name */
    interface C0249c {
        Object a() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    static {
        HashSet hashSet = new HashSet();
        f21940c = hashSet;
        HashMap hashMap = new HashMap();
        f21941d = hashMap;
        HashMap hashMap2 = new HashMap();
        f21942e = hashMap2;
        HashMap hashMap3 = new HashMap();
        f21943f = hashMap3;
        HashMap hashMap4 = new HashMap();
        f21944g = hashMap4;
        y yVar = org.bouncycastle.cms.c.f21798a;
        hashMap.put(yVar, "DES");
        y yVar2 = org.bouncycastle.cms.c.f21800b;
        hashMap.put(yVar2, "DESEDE");
        y yVar3 = org.bouncycastle.cms.c.f21808f;
        hashMap.put(yVar3, "AES");
        y yVar4 = org.bouncycastle.cms.c.f21810g;
        hashMap.put(yVar4, "AES");
        y yVar5 = org.bouncycastle.cms.c.f21812h;
        hashMap.put(yVar5, "AES");
        y yVar6 = org.bouncycastle.cms.c.f21802c;
        hashMap.put(yVar6, "RC2");
        y yVar7 = org.bouncycastle.cms.c.f21806e;
        hashMap.put(yVar7, "CAST5");
        y yVar8 = org.bouncycastle.cms.c.f21823o;
        hashMap.put(yVar8, "Camellia");
        y yVar9 = org.bouncycastle.cms.c.f21824p;
        hashMap.put(yVar9, "Camellia");
        y yVar10 = org.bouncycastle.cms.c.f21825q;
        hashMap.put(yVar10, "Camellia");
        y yVar11 = org.bouncycastle.cms.c.f21827s;
        HashSet hashSet2 = hashSet;
        hashMap.put(yVar11, "SEED");
        y yVar12 = s.D5;
        hashMap.put(yVar12, "RC4");
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96028f, "GOST28147");
        hashMap2.put(yVar, "DES/CBC/PKCS5Padding");
        hashMap2.put(yVar6, "RC2/CBC/PKCS5Padding");
        hashMap2.put(yVar2, "DESEDE/CBC/PKCS5Padding");
        hashMap2.put(yVar3, "AES/CBC/PKCS5Padding");
        hashMap2.put(yVar4, "AES/CBC/PKCS5Padding");
        hashMap2.put(yVar5, "AES/CBC/PKCS5Padding");
        hashMap2.put(s.Z4, "RSA/ECB/PKCS1Padding");
        hashMap2.put(yVar7, "CAST5/CBC/PKCS5Padding");
        hashMap2.put(yVar8, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(yVar9, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(yVar10, "Camellia/CBC/PKCS5Padding");
        hashMap2.put(yVar11, "SEED/CBC/PKCS5Padding");
        hashMap2.put(yVar12, "RC4");
        HashMap hashMap5 = hashMap3;
        hashMap5.put(yVar2, "DESEDEMac");
        hashMap5.put(yVar3, "AESMac");
        hashMap5.put(yVar4, "AESMac");
        hashMap5.put(yVar5, "AESMac");
        hashMap5.put(yVar6, "RC2Mac");
        HashMap hashMap6 = hashMap4;
        hashMap6.put(q1.a.f22165c.a(), "PBKDF2WITHHMACSHA1");
        hashMap6.put(q1.a.f22166d.a(), "PBKDF2WITHHMACSHA224");
        hashMap6.put(q1.a.f22167e.a(), "PBKDF2WITHHMACSHA256");
        hashMap6.put(q1.a.f22168f.a(), "PBKDF2WITHHMACSHA384");
        hashMap6.put(q1.a.f22169g.a(), "PBKDF2WITHHMACSHA512");
        HashSet hashSet3 = hashSet2;
        hashSet3.add(d.C);
        hashSet3.add(d.K);
        hashSet3.add(d.S);
        hashSet3.add(d.D);
        hashSet3.add(d.L);
        hashSet3.add(d.T);
    }

    c(d dVar) {
        this.f21947a = dVar;
    }

    static Object q(C0249c cVar) throws CMSException {
        try {
            return cVar.a();
        } catch (NoSuchAlgorithmException e10) {
            throw new CMSException("can't find algorithm.", e10);
        } catch (InvalidKeyException e11) {
            throw new CMSException("key invalid in message.", e11);
        } catch (NoSuchProviderException e12) {
            throw new CMSException("can't find provider.", e12);
        } catch (NoSuchPaddingException e13) {
            throw new CMSException("required padding not supported.", e13);
        } catch (InvalidAlgorithmParameterException e14) {
            throw new CMSException("algorithm parameters invalid.", e14);
        } catch (InvalidParameterSpecException e15) {
            throw new CMSException("MAC algorithm parameter spec invalid.", e15);
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] a(int i10, char[] cArr, org.bouncycastle.asn1.x509.b bVar, int i11) throws CMSException {
        d dVar;
        String str;
        q J = q.J(bVar.Q());
        if (i10 == 0) {
            try {
                dVar = this.f21947a;
                str = "PBKDF2with8BIT";
            } catch (GeneralSecurityException e10) {
                throw new CMSException("Unable to calculate derived key from password: " + e10.getMessage(), e10);
            }
        } else {
            dVar = this.f21947a;
            str = (String) f21944g.get(J.Q());
        }
        return dVar.m(str).generateSecret(new PBEKeySpec(cArr, J.S(), J.K().intValue(), i11)).getEncoded();
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameterGenerator b(y yVar) throws GeneralSecurityException {
        String str = (String) f21941d.get(yVar);
        if (str != null) {
            try {
                return this.f21947a.j(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.f21947a.j(yVar.d0());
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameters c(y yVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        String str = (String) f21941d.get(yVar);
        if (str != null) {
            try {
                return this.f21947a.v(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.f21947a.v(yVar.d0());
    }

    public e d(org.bouncycastle.asn1.x509.b bVar, PrivateKey privateKey) {
        return this.f21947a.h(bVar, a.a(privateKey));
    }

    public i e(org.bouncycastle.asn1.x509.b bVar, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        return this.f21947a.d(bVar, a.a(privateKey), bArr, bArr2);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Cipher f(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21942e     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.Cipher r4 = r1.e(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.Cipher r4 = r0.e(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create cipher: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.f(org.bouncycastle.asn1.y):javax.crypto.Cipher");
    }

    public Cipher g(Key key, org.bouncycastle.asn1.x509.b bVar) throws CMSException {
        return (Cipher) q(new a(bVar, key));
    }

    /* access modifiers changed from: package-private */
    public Mac h(Key key, org.bouncycastle.asn1.x509.b bVar) throws CMSException {
        return (Mac) q(new b(bVar, key));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.KeyAgreement i(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21941d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.KeyAgreement r4 = r1.g(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.KeyAgreement r4 = r0.g(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create key agreement: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.i(org.bouncycastle.asn1.y):javax.crypto.KeyAgreement");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.KeyFactory j(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21941d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            java.security.KeyFactory r4 = r1.b(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            java.security.KeyFactory r4 = r0.b(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create key factory: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.j(org.bouncycastle.asn1.y):java.security.KeyFactory");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.KeyGenerator k(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21941d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.KeyGenerator r4 = r1.s(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.KeyGenerator r4 = r0.s(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create key generator: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.k(org.bouncycastle.asn1.y):javax.crypto.KeyGenerator");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.KeyPairGenerator l(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21941d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            java.security.KeyPairGenerator r4 = r1.q(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            java.security.KeyPairGenerator r4 = r0.q(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create key pair generator: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.l(org.bouncycastle.asn1.y):java.security.KeyPairGenerator");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Mac m(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            java.util.Map r0 = f21943f     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.cms.jcajce.d r1 = r3.f21947a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.Mac r4 = r1.u(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.cms.jcajce.d r0 = r3.f21947a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.Mac r4 = r0.u(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cms.CMSException r0 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create mac: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.m(org.bouncycastle.asn1.y):javax.crypto.Mac");
    }

    /* access modifiers changed from: package-private */
    public Cipher n(y yVar) throws CMSException {
        String str = (String) f21941d.get(yVar);
        if (str != null) {
            try {
                return this.f21947a.e(str + "RFC3211Wrap");
            } catch (GeneralSecurityException e10) {
                throw new CMSException("cannot create cipher: " + e10.getMessage(), e10);
            }
        } else {
            throw new CMSException("no name for " + yVar);
        }
    }

    /* access modifiers changed from: package-private */
    public SecretKeyFactory o(String str) throws NoSuchProviderException, NoSuchAlgorithmException {
        return this.f21947a.m(str);
    }

    public h0 p(org.bouncycastle.asn1.x509.b bVar, SecretKey secretKey) {
        return this.f21947a.p(bVar, secretKey);
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameters r(y yVar, SecretKey secretKey, SecureRandom secureRandom) throws CMSException {
        try {
            AlgorithmParameterGenerator b10 = b(yVar);
            if (yVar.T(org.bouncycastle.cms.c.f21802c)) {
                byte[] bArr = new byte[8];
                secureRandom.nextBytes(bArr);
                b10.init(new RC2ParameterSpec(secretKey.getEncoded().length * 8, bArr), secureRandom);
            }
            return b10.generateParameters();
        } catch (InvalidAlgorithmParameterException e10) {
            throw new CMSException("parameters generation error: " + e10, e10);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (GeneralSecurityException e11) {
            throw new CMSException("exception creating algorithm parameter generator: " + e11, e11);
        }
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.asn1.x509.b s(y yVar, AlgorithmParameters algorithmParameters) throws CMSException {
        return new org.bouncycastle.asn1.x509.b(yVar, algorithmParameters != null ? a.d(algorithmParameters) : d2.f96091b);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: short} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: short} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.asn1.x509.b t(org.bouncycastle.asn1.y r4, java.security.spec.AlgorithmParameterSpec r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof javax.crypto.spec.IvParameterSpec
            if (r0 == 0) goto L_0x0015
            org.bouncycastle.asn1.x509.b r0 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.f2 r1 = new org.bouncycastle.asn1.f2
            javax.crypto.spec.IvParameterSpec r5 = (javax.crypto.spec.IvParameterSpec) r5
            byte[] r5 = r5.getIV()
            r1.<init>((byte[]) r5)
            r0.<init>(r4, r1)
            return r0
        L_0x0015:
            boolean r0 = r5 instanceof javax.crypto.spec.RC2ParameterSpec
            if (r0 == 0) goto L_0x0048
            javax.crypto.spec.RC2ParameterSpec r5 = (javax.crypto.spec.RC2ParameterSpec) r5
            int r0 = r5.getEffectiveKeyBits()
            r1 = -1
            if (r0 == r1) goto L_0x0039
            r1 = 256(0x100, float:3.59E-43)
            if (r0 >= r1) goto L_0x002a
            short[] r1 = f21945h
            short r0 = r1[r0]
        L_0x002a:
            org.bouncycastle.asn1.x509.b r1 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.pkcs.v r2 = new org.bouncycastle.asn1.pkcs.v
            byte[] r5 = r5.getIV()
            r2.<init>(r0, r5)
            r1.<init>(r4, r2)
            return r1
        L_0x0039:
            org.bouncycastle.asn1.x509.b r0 = new org.bouncycastle.asn1.x509.b
            org.bouncycastle.asn1.pkcs.v r1 = new org.bouncycastle.asn1.pkcs.v
            byte[] r5 = r5.getIV()
            r1.<init>((byte[]) r5)
            r0.<init>(r4, r1)
            return r0
        L_0x0048:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unknown parameter spec: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.c.t(org.bouncycastle.asn1.y, java.security.spec.AlgorithmParameterSpec):org.bouncycastle.asn1.x509.b");
    }

    /* access modifiers changed from: package-private */
    public String u(y yVar) {
        String str = (String) f21941d.get(yVar);
        return str == null ? yVar.d0() : str;
    }

    public Key v(y yVar, org.bouncycastle.operator.q qVar) {
        if (qVar.b() instanceof Key) {
            return (Key) qVar.b();
        }
        if (qVar.b() instanceof byte[]) {
            return new SecretKeySpec((byte[]) qVar.b(), u(yVar));
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    /* access modifiers changed from: package-private */
    public Key w(org.bouncycastle.operator.q qVar) {
        if (qVar.b() instanceof Key) {
            return (Key) qVar.b();
        }
        if (qVar.b() instanceof byte[]) {
            return new SecretKeySpec((byte[]) qVar.b(), "ENC");
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    /* access modifiers changed from: package-private */
    public boolean x(y yVar) {
        return f21940c.contains(yVar);
    }

    public void y(org.bouncycastle.asn1.x509.b bVar, Key key) throws CMSException {
        byte[] bArr;
        int b10 = f21939b.b(bVar);
        if (b10 > 0) {
            try {
                bArr = key.getEncoded();
            } catch (Exception unused) {
                bArr = null;
            }
            if (bArr != null && bArr.length * 8 != b10) {
                throw new CMSException("Expected key size for algorithm OID not found in recipient.");
            }
        }
    }
}
