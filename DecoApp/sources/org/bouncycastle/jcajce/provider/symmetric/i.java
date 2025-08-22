package org.bouncycastle.jcajce.provider.symmetric;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.jcajce.PBKDF1Key;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.l;

public final class i {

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
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.s()), 64);
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public c() {
            super(new org.bouncycastle.crypto.macs.c(new org.bouncycastle.crypto.engines.s()));
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.e(new org.bouncycastle.crypto.engines.s()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.c((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.s(), 64));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public f() {
            super(new org.bouncycastle.crypto.macs.c(new org.bouncycastle.crypto.engines.s(), 64, new org.bouncycastle.crypto.paddings.c()));
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public g() {
            super(new org.bouncycastle.crypto.macs.l(new org.bouncycastle.crypto.engines.s()));
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public h() {
            super(new org.bouncycastle.crypto.macs.l((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.s(), (org.bouncycastle.crypto.paddings.a) new org.bouncycastle.crypto.paddings.c()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.i$i  reason: collision with other inner class name */
    public static class C0658i extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public C0658i() {
            super(new org.bouncycastle.crypto.macs.d(new org.bouncycastle.crypto.engines.s()));
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.f {

        /* renamed from: c  reason: collision with root package name */
        private boolean f99277c;

        /* renamed from: d  reason: collision with root package name */
        private int f99278d;

        /* renamed from: e  reason: collision with root package name */
        private int f99279e;

        /* renamed from: f  reason: collision with root package name */
        private int f99280f;

        /* renamed from: g  reason: collision with root package name */
        private int f99281g;

        public j(String str, y yVar, boolean z10, int i10, int i11, int i12, int i13) {
            super(str, yVar);
            this.f99277c = z10;
            this.f99278d = i10;
            this.f99279e = i11;
            this.f99280f = i12;
            this.f99281g = i13;
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof PBEKeySpec) {
                PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
                if (pBEKeySpec.getSalt() == null) {
                    int i10 = this.f99278d;
                    if (i10 != 0 && i10 != 4) {
                        return new BCPBEKey(this.f99366a, this.f99367b, i10, this.f99279e, this.f99280f, this.f99281g, pBEKeySpec, (org.bouncycastle.crypto.k) null);
                    }
                    return new PBKDF1Key(pBEKeySpec.getPassword(), this.f99278d == 0 ? PasswordConverter.ASCII : PasswordConverter.UTF8);
                }
                org.bouncycastle.crypto.k f10 = this.f99277c ? l.a.f(pBEKeySpec, this.f99278d, this.f99279e, this.f99280f, this.f99281g) : l.a.d(pBEKeySpec, this.f99278d, this.f99279e, this.f99280f);
                org.bouncycastle.crypto.params.k.c((f10 instanceof v1 ? (n1) ((v1) f10).b() : (n1) f10).a());
                return new BCPBEKey(this.f99366a, this.f99367b, this.f99278d, this.f99279e, this.f99280f, this.f99281g, pBEKeySpec, f10);
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public k() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.engines.s());
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.f {
        public l() {
            super("DES", (y) null);
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            return keySpec instanceof DESKeySpec ? new SecretKeySpec(((DESKeySpec) keySpec).getKey(), "DES") : super.engineGenerateSecret(keySpec);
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
                if (DESKeySpec.class.isAssignableFrom(cls)) {
                    try {
                        return new DESKeySpec(secretKey.getEncoded());
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Invalid KeySpec");
                }
            }
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public m() {
            super("DES", 64, new org.bouncycastle.crypto.generators.f());
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateKey() {
            if (this.f99360e) {
                this.f99359d.b(new org.bouncycastle.crypto.y(org.bouncycastle.crypto.n.f(), this.f99358c));
                this.f99360e = false;
            }
            return new SecretKeySpec(this.f99359d.a(), this.f99356a);
        }

        /* access modifiers changed from: protected */
        public void engineInit(int i10, SecureRandom secureRandom) {
            super.engineInit(i10, secureRandom);
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99282a = i.class.getName();

        /* renamed from: b  reason: collision with root package name */
        private static final String f99283b = "org.bouncycastle.jcajce.provider.symmetric";

        private void b(qo.a aVar, y yVar, String str) {
            aVar.addAlgorithm("Alg.Alias.KeyGenerator." + yVar.d0(), str);
            aVar.addAlgorithm("Alg.Alias.KeyFactory." + yVar.d0(), str);
        }

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99282a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.DES", sb2.toString());
            y yVar = org.bouncycastle.asn1.oiw.b.f96696e;
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            b(aVar, yVar, "DES");
            aVar.addAlgorithm("Cipher.DESRFC3211WRAP", str + "$RFC3211");
            aVar.addAlgorithm("KeyGenerator.DES", str + "$KeyGenerator");
            aVar.addAlgorithm("SecretKeyFactory.DES", str + "$KeyFactory");
            aVar.addAlgorithm("Mac.DESCMAC", str + "$CMAC");
            aVar.addAlgorithm("Mac.DESMAC", str + "$CBCMAC");
            aVar.addAlgorithm("Alg.Alias.Mac.DES", "DESMAC");
            aVar.addAlgorithm("Mac.DESMAC/CFB8", str + "$DESCFB8");
            aVar.addAlgorithm("Alg.Alias.Mac.DES/CFB8", "DESMAC/CFB8");
            aVar.addAlgorithm("Mac.DESMAC64", str + "$DES64");
            aVar.addAlgorithm("Alg.Alias.Mac.DES64", "DESMAC64");
            aVar.addAlgorithm("Mac.DESMAC64WITHISO7816-4PADDING", str + "$DES64with7816d4");
            aVar.addAlgorithm("Alg.Alias.Mac.DES64WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("Alg.Alias.Mac.DESISO9797ALG1MACWITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("Alg.Alias.Mac.DESISO9797ALG1WITHISO7816-4PADDING", "DESMAC64WITHISO7816-4PADDING");
            aVar.addAlgorithm("Mac.DESWITHISO9797", str + "$DES9797Alg3");
            aVar.addAlgorithm("Alg.Alias.Mac.DESISO9797MAC", "DESWITHISO9797");
            aVar.addAlgorithm("Mac.ISO9797ALG3MAC", str + "$DES9797Alg3");
            aVar.addAlgorithm("Alg.Alias.Mac.ISO9797ALG3", "ISO9797ALG3MAC");
            aVar.addAlgorithm("Mac.ISO9797ALG3WITHISO7816-4PADDING", str + "$DES9797Alg3with7816d4");
            aVar.addAlgorithm("Alg.Alias.Mac.ISO9797ALG3MACWITHISO7816-4PADDING", "ISO9797ALG3WITHISO7816-4PADDING");
            aVar.addAlgorithm("AlgorithmParameters.DES", "org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters", yVar, "DES");
            aVar.addAlgorithm("AlgorithmParameterGenerator.DES", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, "DES");
            aVar.addAlgorithm("Cipher.PBEWITHMD2ANDDES", str + "$PBEWithMD2");
            aVar.addAlgorithm("Cipher.PBEWITHMD5ANDDES", str + "$PBEWithMD5");
            aVar.addAlgorithm("Cipher.PBEWITHSHA1ANDDES", str + "$PBEWithSHA1");
            y yVar2 = org.bouncycastle.asn1.pkcs.s.f96846s5;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar2, "PBEWITHMD2ANDDES");
            y yVar3 = org.bouncycastle.asn1.pkcs.s.f96852u5;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar3, "PBEWITHMD5ANDDES");
            y yVar4 = org.bouncycastle.asn1.pkcs.s.f96858w5;
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar4, "PBEWITHSHA1ANDDES");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHMD2ANDDES", str + "$PBEWithMD2KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHMD5ANDDES", str + "$PBEWithMD5KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHA1ANDDES", str + "$PBEWithSHA1KeyFactory");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDDES-CBC", "PBEWITHMD2ANDDES");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDDES-CBC", "PBEWITHMD5ANDDES");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDDES-CBC", "PBEWITHSHA1ANDDES");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar2, "PBEWITHMD2ANDDES");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar3, "PBEWITHMD5ANDDES");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar4, "PBEWITHSHA1ANDDES");
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public o() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.s()), 0, 5, 64, 8);
        }
    }

    public static class p extends j {
        public p() {
            super("PBEwithMD2andDES", org.bouncycastle.asn1.pkcs.s.f96846s5, true, 0, 5, 64, 64);
        }
    }

    public static class q extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public q() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.s()), 0, 0, 64, 8);
        }
    }

    public static class r extends j {
        public r() {
            super("PBEwithMD5andDES", org.bouncycastle.asn1.pkcs.s.f96852u5, true, 0, 0, 64, 64);
        }
    }

    public static class s extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public s() {
            super(new org.bouncycastle.crypto.modes.c(new org.bouncycastle.crypto.engines.s()), 0, 1, 64, 8);
        }
    }

    public static class t extends j {
        public t() {
            super("PBEwithSHA1andDES", org.bouncycastle.asn1.pkcs.s.f96858w5, true, 0, 1, 64, 64);
        }
    }

    public static class u extends BaseWrapCipher {
        public u() {
            super(new u0(new org.bouncycastle.crypto.engines.s()), 8);
        }
    }

    private i() {
    }
}
