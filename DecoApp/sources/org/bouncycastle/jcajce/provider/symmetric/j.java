package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.engines.u;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.jcajce.provider.symmetric.i;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class j {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {
        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[8];
            if (this.f99335b == null) {
                this.f99335b = org.bouncycastle.crypto.n.f();
            }
            this.f99335b.nextBytes(bArr);
            try {
                AlgorithmParameters a10 = a("DES");
                a10.init(new IvParameterSpec(bArr));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DES parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public b() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new t()), 64);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.c(new t()));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.e(new t()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.c((org.bouncycastle.crypto.f) new t(), 64));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new org.bouncycastle.crypto.macs.c(new t(), 64, new org.bouncycastle.crypto.paddings.c()));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.d(new t()));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public h() {
            super((org.bouncycastle.crypto.f) new t());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public i() {
            super("DESede", (y) null);
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            return keySpec instanceof DESedeKeySpec ? new SecretKeySpec(((DESedeKeySpec) keySpec).getKey(), "DESede") : super.engineGenerateSecret(keySpec);
        }

        /* access modifiers changed from: protected */
        public KeySpec engineGetKeySpec(SecretKey secretKey, Class cls) throws InvalidKeySpecException {
            if (cls == null) {
                throw new InvalidKeySpecException("keySpec parameter is null");
            } else if (secretKey == null) {
                throw new InvalidKeySpecException("key parameter is null");
            } else if (SecretKeySpec.class.isAssignableFrom(cls)) {
                return new SecretKeySpec(secretKey.getEncoded(), this.f99366a);
            } else {
                if (DESedeKeySpec.class.isAssignableFrom(cls)) {
                    byte[] encoded = secretKey.getEncoded();
                    try {
                        if (encoded.length != 16) {
                            return new DESedeKeySpec(encoded);
                        }
                        byte[] bArr = new byte[24];
                        System.arraycopy(encoded, 0, bArr, 0, 16);
                        System.arraycopy(encoded, 0, bArr, 16, 8);
                        return new DESedeKeySpec(bArr);
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Invalid KeySpec");
                }
            }
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.j$j  reason: collision with other inner class name */
    public static class C0659j extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public C0659j() {
            super("DESede3", 192, new org.bouncycastle.crypto.generators.g());
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.d {

        /* renamed from: f  reason: collision with root package name */
        private boolean f99285f = false;

        public k() {
            super("DESede", 192, new org.bouncycastle.crypto.generators.g());
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateKey() {
            if (this.f99360e) {
                this.f99359d.b(new org.bouncycastle.crypto.y(org.bouncycastle.crypto.n.f(), this.f99358c));
                this.f99360e = false;
            }
            if (this.f99285f) {
                return new SecretKeySpec(this.f99359d.a(), this.f99356a);
            }
            byte[] a10 = this.f99359d.a();
            System.arraycopy(a10, 0, a10, 16, 8);
            return new SecretKeySpec(a10, this.f99356a);
        }

        /* access modifiers changed from: protected */
        public void engineInit(int i10, SecureRandom secureRandom) {
            super.engineInit(i10, secureRandom);
            this.f99285f = true;
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99286a = j.class.getName();

        /* renamed from: b  reason: collision with root package name */
        private static final String f99287b = "org.bouncycastle.jcajce.provider.symmetric";

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99286a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.DESEDE", sb2.toString());
            y yVar = s.B5;
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("Cipher.DESEDEWRAP", str + "$Wrap");
            aVar.addAlgorithm("Cipher", s.W7, str + "$Wrap");
            aVar.addAlgorithm("Cipher.DESEDERFC3211WRAP", str + "$RFC3211");
            aVar.addAlgorithm("Alg.Alias.Cipher.DESEDERFC3217WRAP", "DESEDEWRAP");
            aVar.addAlgorithm("Alg.Alias.Cipher.TDEA", "DESEDE");
            aVar.addAlgorithm("Alg.Alias.Cipher.TDEAWRAP", "DESEDEWRAP");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.TDEA", "DESEDE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.TDEA", "DESEDE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.TDEA", "DESEDE");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.TDEA", "DESEDE");
            if (aVar.hasAlgorithm("MessageDigest", "SHA-1")) {
                aVar.addAlgorithm("Cipher.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", str + "$PBEWithSHAAndDES3Key");
                aVar.addAlgorithm("Cipher.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", str + "$PBEWithSHAAndDES2Key");
                aVar.addAlgorithm("Alg.Alias.Cipher", s.Q7, "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher", s.R7, "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYTRIPLEDES-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYTRIPLEDES-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND3-KEYDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND2-KEYDESEDE-CBC", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
                aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDESEDE-CBC", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            }
            aVar.addAlgorithm("KeyGenerator.DESEDE", str + "$KeyGenerator");
            aVar.addAlgorithm("KeyGenerator." + yVar, str + "$KeyGenerator3");
            aVar.addAlgorithm("KeyGenerator.DESEDEWRAP", str + "$KeyGenerator");
            aVar.addAlgorithm("SecretKeyFactory.DESEDE", str + "$KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory", org.bouncycastle.asn1.oiw.b.f96699h, str + "$KeyFactory");
            aVar.addAlgorithm("Mac.DESEDECMAC", str + "$CMAC");
            aVar.addAlgorithm("Mac.DESEDEMAC", str + "$CBCMAC");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDE", "DESEDEMAC");
            aVar.addAlgorithm("Mac.DESEDEMAC/CFB8", str + "$DESedeCFB8");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDE/CFB8", "DESEDEMAC/CFB8");
            aVar.addAlgorithm("Mac.DESEDEMAC64", str + "$DESede64");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDE64", "DESEDEMAC64");
            aVar.addAlgorithm("Mac.DESEDEMAC64WITHISO7816-4PADDING", str + "$DESede64with7816d4");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDE64WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDEISO9797ALG1MACWITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("Alg.Alias.Mac.DESEDEISO9797ALG1WITHISO7816-4PADDING", "DESEDEMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("AlgorithmParameters.DESEDE", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + yVar, "DESEDE");
            aVar.addAlgorithm("AlgorithmParameterGenerator.DESEDE", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, "DESEDE");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", str + "$PBEWithSHAAndDES3KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", str + "$PBEWithSHAAndDES2KeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDESEDE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND3-KEYTRIPLEDES-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND2-KEYTRIPLEDES-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES3KEY-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDDES2KEY-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBE", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.3", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.4", "PBEWITHSHAAND2-KEYTRIPLEDES-CBC");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.3", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.4", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWithSHAAnd3KeyTripleDES", "PBEWITHSHAAND3-KEYTRIPLEDES-CBC");
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public m() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 2, 1, 128, 8);
        }
    }

    public static class n extends i.j {
        public n() {
            super("PBEwithSHAandDES2Key-CBC", s.R7, true, 2, 1, 128, 64);
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public o() {
            super(new org.bouncycastle.crypto.modes.c(new t()), 2, 1, 192, 8);
        }
    }

    public static class p extends i.j {
        public p() {
            super("PBEwithSHAandDES3Key-CBC", s.Q7, true, 2, 1, 192, 64);
        }
    }

    public static class q extends BaseWrapCipher {
        public q() {
            super(new u0(new t()), 8);
        }
    }

    public static class r extends BaseWrapCipher {
        public r() {
            super(new u());
        }
    }

    private j() {
    }
}
