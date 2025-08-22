package org.bouncycastle.openssl.jcajce;

import com.tplink.tpm5.component.more.wan.b;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.openssl.EncryptionException;
import org.bouncycastle.openssl.PEMException;

class j {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f100982a;

    /* renamed from: b  reason: collision with root package name */
    private static final Set f100983b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f100984c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f100985d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map f100986e;

    static {
        HashMap hashMap = new HashMap();
        f100982a = hashMap;
        HashSet hashSet = new HashSet();
        f100983b = hashSet;
        HashSet hashSet2 = new HashSet();
        f100984c = hashSet2;
        HashMap hashMap2 = new HashMap();
        f100985d = hashMap2;
        HashMap hashMap3 = new HashMap();
        f100986e = hashMap3;
        hashSet.add(s.f96846s5);
        hashSet.add(s.f96849t5);
        hashSet.add(s.f96852u5);
        hashSet.add(s.f96855v5);
        hashSet.add(s.f96858w5);
        hashSet.add(s.f96861x5);
        hashSet2.add(s.f96864y5);
        y yVar = s.B5;
        hashSet2.add(yVar);
        y yVar2 = d.f96619y;
        hashSet2.add(yVar2);
        y yVar3 = d.G;
        hashSet2.add(yVar3);
        y yVar4 = d.O;
        hashSet2.add(yVar4);
        hashMap.put(yVar.d0(), org.bouncycastle.util.j.g(192));
        hashMap.put(yVar2.d0(), org.bouncycastle.util.j.g(128));
        hashMap.put(yVar3.d0(), org.bouncycastle.util.j.g(192));
        hashMap.put(yVar4.d0(), org.bouncycastle.util.j.g(256));
        hashMap.put(s.N7.d0(), org.bouncycastle.util.j.g(128));
        hashMap.put(s.O7, org.bouncycastle.util.j.g(40));
        hashMap.put(s.R7, org.bouncycastle.util.j.g(128));
        hashMap.put(s.Q7, org.bouncycastle.util.j.g(192));
        hashMap.put(s.T7, org.bouncycastle.util.j.g(128));
        hashMap.put(s.U7, org.bouncycastle.util.j.g(40));
        y yVar5 = s.J5;
        hashMap2.put(yVar5, "PBKDF2withHMACSHA1");
        y yVar6 = s.L5;
        hashMap2.put(yVar6, "PBKDF2withHMACSHA256");
        y yVar7 = s.O5;
        hashMap2.put(yVar7, "PBKDF2withHMACSHA512");
        y yVar8 = s.K5;
        hashMap2.put(yVar8, "PBKDF2withHMACSHA224");
        y yVar9 = s.N5;
        hashMap2.put(yVar9, "PBKDF2withHMACSHA384");
        y yVar10 = d.f96609o;
        hashMap2.put(yVar10, "PBKDF2withHMACSHA3-224");
        y yVar11 = d.f96610p;
        hashMap2.put(yVar11, "PBKDF2withHMACSHA3-256");
        y yVar12 = d.f96611q;
        hashMap2.put(yVar12, "PBKDF2withHMACSHA3-384");
        y yVar13 = d.f96612r;
        hashMap2.put(yVar13, "PBKDF2withHMACSHA3-512");
        y yVar14 = a.f96025c;
        hashMap2.put(yVar14, "PBKDF2withHMACGOST3411");
        hashMap3.put(yVar5, org.bouncycastle.util.j.g(20));
        hashMap3.put(yVar6, org.bouncycastle.util.j.g(32));
        hashMap3.put(yVar7, org.bouncycastle.util.j.g(64));
        hashMap3.put(yVar8, org.bouncycastle.util.j.g(28));
        hashMap3.put(yVar9, org.bouncycastle.util.j.g(48));
        hashMap3.put(yVar10, org.bouncycastle.util.j.g(28));
        hashMap3.put(yVar11, org.bouncycastle.util.j.g(32));
        hashMap3.put(yVar12, org.bouncycastle.util.j.g(48));
        hashMap3.put(yVar13, org.bouncycastle.util.j.g(64));
        hashMap3.put(yVar14, org.bouncycastle.util.j.g(32));
    }

    j() {
    }

    static byte[] a(boolean z10, org.bouncycastle.jcajce.util.d dVar, byte[] bArr, char[] cArr, String str, byte[] bArr2) throws PEMException {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        SecretKey secretKey;
        byte[] bArr3;
        AlgorithmParameterSpec rC2ParameterSpec;
        org.bouncycastle.jcajce.util.d dVar2 = dVar;
        char[] cArr2 = cArr;
        String str7 = str;
        byte[] bArr4 = bArr2;
        AlgorithmParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (str7.endsWith("-CFB")) {
            str3 = "CFB";
            str2 = "NoPadding";
        } else {
            str3 = "CBC";
            str2 = "PKCS5Padding";
        }
        if (str7.endsWith("-ECB") || "DES-EDE".equals(str7) || "DES-EDE3".equals(str7)) {
            str3 = "ECB";
            ivParameterSpec = null;
        }
        AlgorithmParameterSpec algorithmParameterSpec = ivParameterSpec;
        if (str7.endsWith("-OFB")) {
            str5 = "OFB";
            str4 = "NoPadding";
        } else {
            str4 = str2;
            str5 = str3;
        }
        int i10 = 1;
        if (str7.startsWith("DES-EDE")) {
            str6 = "DESede";
            secretKey = e(dVar, cArr, str6, 24, bArr2, !str7.startsWith("DES-EDE3"));
        } else if (str7.startsWith("DES-")) {
            str6 = "DES";
            secretKey = d(dVar, cArr2, str6, 8, bArr4);
        } else if (str7.startsWith("BF-")) {
            str6 = "Blowfish";
            secretKey = d(dVar, cArr2, str6, 16, bArr4);
        } else {
            int i11 = 128;
            if (str7.startsWith("RC2-")) {
                if (str7.startsWith("RC2-40-")) {
                    i11 = 40;
                } else if (str7.startsWith("RC2-64-")) {
                    i11 = 64;
                }
                str6 = "RC2";
                secretKey = d(dVar, cArr2, str6, i11 / 8, bArr4);
                if (algorithmParameterSpec != null) {
                    rC2ParameterSpec = new RC2ParameterSpec(i11, bArr4);
                }
                algorithmParameterSpec = rC2ParameterSpec;
            } else if (str7.startsWith("AES-")) {
                if (bArr4.length > 8) {
                    bArr3 = new byte[8];
                    System.arraycopy(bArr4, 0, bArr3, 0, 8);
                } else {
                    bArr3 = bArr4;
                }
                if (!str7.startsWith("AES-128-")) {
                    if (str7.startsWith("AES-192-")) {
                        i11 = 192;
                    } else if (str7.startsWith("AES-256-")) {
                        i11 = 256;
                    } else {
                        throw new EncryptionException("unknown AES encryption with private key");
                    }
                }
                str6 = "AES";
                secretKey = d(dVar, cArr2, str6, i11 / 8, bArr3);
            } else {
                throw new EncryptionException("unknown encryption with private key");
            }
        }
        try {
            Cipher e10 = dVar.e(str6 + b.K + str5 + b.K + str4);
            if (!z10) {
                i10 = 2;
            }
            if (algorithmParameterSpec == null) {
                e10.init(i10, secretKey);
            } else {
                e10.init(i10, secretKey, algorithmParameterSpec);
            }
            byte[] bArr5 = bArr;
            return e10.doFinal(bArr);
        } catch (Exception e11) {
            throw new EncryptionException("exception using cipher - please check password and data.", e11);
        }
    }

    public static SecretKey b(org.bouncycastle.jcajce.util.d dVar, String str, char[] cArr, byte[] bArr, int i10) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeySpecException {
        return new SecretKeySpec(dVar.m("PBKDF2with8BIT").generateSecret(new PBEKeySpec(cArr, bArr, i10, f(str))).getEncoded(), str);
    }

    public static SecretKey c(org.bouncycastle.jcajce.util.d dVar, String str, char[] cArr, byte[] bArr, int i10, org.bouncycastle.asn1.x509.b bVar) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeySpecException {
        String str2 = (String) f100985d.get(bVar.J());
        if (str2 != null) {
            return new SecretKeySpec(dVar.m(str2).generateSecret(new PBEKeySpec(cArr, bArr, i10, f(str))).getEncoded(), str);
        }
        throw new NoSuchAlgorithmException("unknown PRF in PKCS#2: " + bVar.J());
    }

    private static SecretKey d(org.bouncycastle.jcajce.util.d dVar, char[] cArr, String str, int i10, byte[] bArr) throws PEMException {
        return e(dVar, cArr, str, i10, bArr, false);
    }

    private static SecretKey e(org.bouncycastle.jcajce.util.d dVar, char[] cArr, String str, int i10, byte[] bArr, boolean z10) throws PEMException {
        try {
            byte[] encoded = dVar.m("PBKDF-OpenSSL").generateSecret(new PBEKeySpec(cArr, bArr, 1, i10 * 8)).getEncoded();
            if (z10 && encoded.length >= 24) {
                System.arraycopy(encoded, 0, encoded, 16, 8);
            }
            return new SecretKeySpec(encoded, str);
        } catch (GeneralSecurityException e10) {
            throw new PEMException("Unable to create OpenSSL PBDKF: " + e10.getMessage(), e10);
        }
    }

    static int f(String str) {
        Map map = f100982a;
        if (map.containsKey(str)) {
            return ((Integer) map.get(str)).intValue();
        }
        throw new IllegalStateException("no key size for algorithm: " + str);
    }

    static int g(y yVar) {
        Map map = f100986e;
        if (map.containsKey(yVar)) {
            return ((Integer) map.get(yVar)).intValue();
        }
        throw new IllegalStateException("no salt size for algorithm: " + yVar);
    }

    static boolean h(org.bouncycastle.asn1.x509.b bVar) {
        return bVar == null || bVar.J().T(s.J5);
    }

    public static boolean i(y yVar) {
        return yVar.d0().startsWith(s.M7.d0());
    }

    static boolean j(y yVar) {
        return f100983b.contains(yVar);
    }

    static boolean k(y yVar) {
        return f100984c.contains(yVar);
    }
}
