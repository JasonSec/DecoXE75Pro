package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.misc.c;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.k;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.j;

public abstract class a extends KeyAgreementSpi {

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, y> f99063d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Integer> f99064e;

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, String> f99065f;

    /* renamed from: g  reason: collision with root package name */
    private static final Hashtable f99066g;

    /* renamed from: h  reason: collision with root package name */
    private static final Hashtable f99067h;

    /* renamed from: a  reason: collision with root package name */
    protected final String f99068a;

    /* renamed from: b  reason: collision with root package name */
    protected final q f99069b;

    /* renamed from: c  reason: collision with root package name */
    protected byte[] f99070c;

    static {
        HashMap hashMap = new HashMap();
        f99063d = hashMap;
        HashMap hashMap2 = new HashMap();
        f99064e = hashMap2;
        HashMap hashMap3 = new HashMap();
        f99065f = hashMap3;
        Hashtable hashtable = new Hashtable();
        f99066g = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f99067h = hashtable2;
        Integer g10 = j.g(64);
        Integer g11 = j.g(128);
        Integer g12 = j.g(192);
        Integer g13 = j.g(256);
        hashMap2.put("DES", g10);
        hashMap2.put("DESEDE", g12);
        hashMap2.put("BLOWFISH", g11);
        hashMap2.put("AES", g13);
        hashMap2.put(d.f96618x.d0(), g11);
        hashMap2.put(d.F.d0(), g12);
        hashMap2.put(d.N.d0(), g13);
        hashMap2.put(d.f96619y.d0(), g11);
        hashMap2.put(d.G.d0(), g12);
        y yVar = d.O;
        hashMap2.put(yVar.d0(), g13);
        hashMap2.put(d.A.d0(), g11);
        hashMap2.put(d.I.d0(), g12);
        hashMap2.put(d.Q.d0(), g13);
        hashMap2.put(d.f96620z.d0(), g11);
        hashMap2.put(d.H.d0(), g12);
        hashMap2.put(d.P.d0(), g13);
        y yVar2 = d.B;
        hashMap2.put(yVar2.d0(), g11);
        hashMap2.put(d.J.d0(), g12);
        hashMap2.put(d.R.d0(), g13);
        y yVar3 = d.D;
        hashMap2.put(yVar3.d0(), g11);
        hashMap2.put(d.L.d0(), g12);
        hashMap2.put(d.T.d0(), g13);
        hashMap2.put(d.C.d0(), g11);
        hashMap2.put(d.K.d0(), g12);
        hashMap2.put(d.S.d0(), g13);
        y yVar4 = un.a.f98375d;
        Hashtable hashtable3 = hashtable2;
        hashMap2.put(yVar4.d0(), g11);
        y yVar5 = un.a.f98376e;
        Hashtable hashtable4 = hashtable;
        hashMap2.put(yVar5.d0(), g12);
        y yVar6 = un.a.f98377f;
        y yVar7 = yVar3;
        hashMap2.put(yVar6.d0(), g13);
        y yVar8 = qn.a.f98243d;
        y yVar9 = yVar2;
        hashMap2.put(yVar8.d0(), g11);
        y yVar10 = s.W7;
        hashMap2.put(yVar10.d0(), g12);
        y yVar11 = s.B5;
        y yVar12 = yVar8;
        hashMap2.put(yVar11.d0(), g12);
        y yVar13 = b.f96696e;
        hashMap2.put(yVar13.d0(), g10);
        y yVar14 = org.bouncycastle.asn1.cryptopro.a.f96028f;
        hashMap2.put(yVar14.d0(), g13);
        hashMap2.put(org.bouncycastle.asn1.cryptopro.a.f96026d.d0(), g13);
        hashMap2.put(org.bouncycastle.asn1.cryptopro.a.f96027e.d0(), g13);
        y yVar15 = s.J5;
        y yVar16 = yVar14;
        y yVar17 = yVar6;
        hashMap2.put(yVar15.d0(), j.g(160));
        y yVar18 = s.L5;
        hashMap2.put(yVar18.d0(), g13);
        y yVar19 = s.N5;
        y yVar20 = yVar5;
        hashMap2.put(yVar19.d0(), j.g(384));
        y yVar21 = s.O5;
        hashMap2.put(yVar21.d0(), j.g(512));
        hashMap.put("DESEDE", yVar11);
        hashMap.put("AES", yVar);
        y yVar22 = un.a.f98374c;
        hashMap.put("CAMELLIA", yVar22);
        y yVar23 = qn.a.f98240a;
        hashMap.put("SEED", yVar23);
        hashMap.put("DES", yVar13);
        hashMap3.put(c.f96542u.d0(), "CAST5");
        hashMap3.put(c.f96544w.d0(), "IDEA");
        hashMap3.put(c.f96547z.d0(), "Blowfish");
        hashMap3.put(c.A.d0(), "Blowfish");
        hashMap3.put(c.B.d0(), "Blowfish");
        hashMap3.put(c.C.d0(), "Blowfish");
        hashMap3.put(b.f96695d.d0(), "DES");
        hashMap3.put(yVar13.d0(), "DES");
        hashMap3.put(b.f96698g.d0(), "DES");
        hashMap3.put(b.f96697f.d0(), "DES");
        hashMap3.put(b.f96699h.d0(), "DESede");
        hashMap3.put(yVar11.d0(), "DESede");
        hashMap3.put(yVar10.d0(), "DESede");
        hashMap3.put(s.X7.d0(), "RC2");
        hashMap3.put(yVar15.d0(), "HmacSHA1");
        hashMap3.put(s.K5.d0(), "HmacSHA224");
        hashMap3.put(yVar18.d0(), "HmacSHA256");
        hashMap3.put(yVar19.d0(), "HmacSHA384");
        hashMap3.put(yVar21.d0(), "HmacSHA512");
        hashMap3.put(un.a.f98372a.d0(), "Camellia");
        hashMap3.put(un.a.f98373b.d0(), "Camellia");
        hashMap3.put(yVar22.d0(), "Camellia");
        hashMap3.put(yVar4.d0(), "Camellia");
        hashMap3.put(yVar20.d0(), "Camellia");
        hashMap3.put(yVar17.d0(), "Camellia");
        hashMap3.put(yVar12.d0(), "SEED");
        hashMap3.put(yVar23.d0(), "SEED");
        hashMap3.put(qn.a.f98241b.d0(), "SEED");
        hashMap3.put(yVar16.d0(), "GOST28147");
        hashMap3.put(yVar9.d0(), "AES");
        hashMap3.put(yVar7.d0(), "AES");
        hashMap3.put(yVar7.d0(), "AES");
        Hashtable hashtable5 = hashtable4;
        hashtable5.put("DESEDE", yVar11);
        hashtable5.put("AES", yVar);
        hashtable5.put("DES", yVar13);
        Hashtable hashtable6 = hashtable3;
        hashtable6.put("DES", "DES");
        hashtable6.put("DESEDE", "DES");
        hashtable6.put(yVar13.d0(), "DES");
        hashtable6.put(yVar11.d0(), "DES");
        hashtable6.put(yVar10.d0(), "DES");
    }

    public a(String str, q qVar) {
        this.f99068a = str;
        this.f99069b = qVar;
    }

    protected static String b(String str) {
        if (str.indexOf(91) > 0) {
            return str.substring(0, str.indexOf(91));
        }
        if (str.startsWith(d.f96617w.d0())) {
            return "AES";
        }
        if (str.startsWith(kn.a.f92219i.d0())) {
            return "Serpent";
        }
        String str2 = f99065f.get(Strings.o(str));
        return str2 != null ? str2 : str;
    }

    protected static int c(String str) {
        if (str.indexOf(91) > 0) {
            return Integer.parseInt(str.substring(str.indexOf(91) + 1, str.indexOf(93)));
        }
        String o10 = Strings.o(str);
        Map<String, Integer> map = f99064e;
        if (!map.containsKey(o10)) {
            return -1;
        }
        return map.get(o10).intValue();
    }

    private byte[] d(byte[] bArr, String str, int i10) throws NoSuchAlgorithmException {
        r rVar;
        q qVar = this.f99069b;
        if (qVar != null) {
            if (i10 >= 0) {
                int i11 = i10 / 8;
                byte[] bArr2 = new byte[i11];
                if (!(qVar instanceof ao.c)) {
                    rVar = new m1(bArr, this.f99070c);
                } else if (str != null) {
                    try {
                        rVar = new ao.b(new y(str), i10, bArr, this.f99070c);
                    } catch (IllegalArgumentException unused) {
                        throw new NoSuchAlgorithmException("no OID for algorithm: " + str);
                    }
                } else {
                    throw new NoSuchAlgorithmException("algorithm OID is null");
                }
                this.f99069b.a(rVar);
                this.f99069b.b(bArr2, 0, i11);
                org.bouncycastle.util.a.n(bArr);
                return bArr2;
            }
            throw new NoSuchAlgorithmException("unknown algorithm encountered: " + str);
        } else if (i10 <= 0) {
            return bArr;
        } else {
            int i12 = i10 / 8;
            byte[] bArr3 = new byte[i12];
            System.arraycopy(bArr, 0, bArr3, 0, i12);
            org.bouncycastle.util.a.n(bArr);
            return bArr3;
        }
    }

    protected static byte[] e(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int i10 = 0;
        while (i10 < bArr.length && bArr[i10] == 0) {
            i10++;
        }
        int length = bArr.length - i10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i10, bArr2, 0, length);
        return bArr2;
    }

    /* access modifiers changed from: protected */
    public abstract byte[] a();

    /* access modifiers changed from: protected */
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        byte[] engineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i10 >= engineGenerateSecret.length) {
            System.arraycopy(engineGenerateSecret, 0, bArr, i10, engineGenerateSecret.length);
            return engineGenerateSecret.length;
        }
        throw new ShortBufferException(this.f99068a + " key agreement: need " + engineGenerateSecret.length + " bytes");
    }

    /* access modifiers changed from: protected */
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        String o10 = Strings.o(str);
        Hashtable hashtable = f99066g;
        String d02 = hashtable.containsKey(o10) ? ((y) hashtable.get(o10)).d0() : str;
        byte[] d10 = d(a(), d02, c(d02));
        String b10 = b(str);
        if (f99067h.containsKey(b10)) {
            k.c(d10);
        }
        return new SecretKeySpec(d10, b10);
    }

    /* access modifiers changed from: protected */
    public byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.f99069b == null) {
            return a();
        }
        byte[] a10 = a();
        try {
            return d(a10, (String) null, a10.length * 8);
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
