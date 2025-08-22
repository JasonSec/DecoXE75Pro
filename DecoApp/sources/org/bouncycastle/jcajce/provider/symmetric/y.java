package org.bouncycastle.jcajce.provider.symmetric;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseStatus;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.v;
import org.bouncycastle.crypto.engines.o0;
import org.bouncycastle.crypto.engines.p0;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public final class y {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {

        /* renamed from: d  reason: collision with root package name */
        RC2ParameterSpec f99419d = null;

        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            if (this.f99419d == null) {
                byte[] bArr = new byte[8];
                if (this.f99335b == null) {
                    this.f99335b = org.bouncycastle.crypto.n.f();
                }
                this.f99335b.nextBytes(bArr);
                try {
                    AlgorithmParameters a10 = a("RC2");
                    a10.init(new IvParameterSpec(bArr));
                    return a10;
                } catch (Exception e10) {
                    throw new RuntimeException(e10.getMessage());
                }
            } else {
                try {
                    AlgorithmParameters a11 = a("RC2");
                    a11.init(this.f99419d);
                    return a11;
                } catch (Exception e11) {
                    throw new RuntimeException(e11.getMessage());
                }
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec instanceof RC2ParameterSpec) {
                this.f99419d = (RC2ParameterSpec) algorithmParameterSpec;
                return;
            }
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC2 parameter generation.");
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: c  reason: collision with root package name */
        private static final short[] f99420c = {189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 190, 126, 45, 123, BinaryMemcacheResponseStatus.ENOMEM, 249, 64, 181, 29, 115, 248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 170, 152, 157, 165, 100, 109, 122, 212, 16, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 185, 233, 76, 255, 67, 171};

        /* renamed from: d  reason: collision with root package name */
        private static final short[] f99421d = {93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 88, 105, 118, 161, 74, 181, 85, 9, 120, 51, BinaryMemcacheResponseStatus.ENOMEM, 215, 221, 121, 245, 27, 11, 222, 38, 33, 40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 19, 236, BinaryMemcacheResponseStatus.UNKNOWN_COMMAND, 21, 189, 34, 191, 159, 126, 169, 81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 95, 50, 136, 14, 53, 253};

        /* renamed from: a  reason: collision with root package name */
        private byte[] f99422a;

        /* renamed from: b  reason: collision with root package name */
        private int f99423b = 58;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            int i10;
            if ((cls == RC2ParameterSpec.class || cls == AlgorithmParameterSpec.class) && (i10 = this.f99423b) != -1) {
                return i10 < 256 ? new RC2ParameterSpec(f99421d[this.f99423b], this.f99422a) : new RC2ParameterSpec(this.f99423b, this.f99422a);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99422a);
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to RC2 parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() {
            return org.bouncycastle.util.a.p(this.f99422a);
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                int i10 = this.f99423b;
                return i10 == -1 ? new v(engineGetEncoded()).getEncoded() : new v(i10, engineGetEncoded()).getEncoded();
            } else if (str.equals("RAW")) {
                return engineGetEncoded();
            } else {
                return null;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: short} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: short} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: short} */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void engineInit(java.security.spec.AlgorithmParameterSpec r3) throws java.security.spec.InvalidParameterSpecException {
            /*
                r2 = this;
                boolean r0 = r3 instanceof javax.crypto.spec.IvParameterSpec
                if (r0 == 0) goto L_0x000d
                javax.crypto.spec.IvParameterSpec r3 = (javax.crypto.spec.IvParameterSpec) r3
                byte[] r3 = r3.getIV()
                r2.f99422a = r3
                goto L_0x002a
            L_0x000d:
                boolean r0 = r3 instanceof javax.crypto.spec.RC2ParameterSpec
                if (r0 == 0) goto L_0x002b
                javax.crypto.spec.RC2ParameterSpec r3 = (javax.crypto.spec.RC2ParameterSpec) r3
                int r0 = r3.getEffectiveKeyBits()
                r1 = -1
                if (r0 == r1) goto L_0x0024
                r1 = 256(0x100, float:3.59E-43)
                if (r0 >= r1) goto L_0x0022
                short[] r1 = f99420c
                short r0 = r1[r0]
            L_0x0022:
                r2.f99423b = r0
            L_0x0024:
                byte[] r3 = r3.getIV()
                r2.f99422a = r3
            L_0x002a:
                return
            L_0x002b:
                java.security.spec.InvalidParameterSpecException r3 = new java.security.spec.InvalidParameterSpecException
                java.lang.String r0 = "IvParameterSpec or RC2ParameterSpec required to initialise a RC2 parameters algorithm parameters object"
                r3.<init>(r0)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.y.b.engineInit(java.security.spec.AlgorithmParameterSpec):void");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99422a = org.bouncycastle.util.a.p(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                v K = v.K(c0.V(bArr));
                if (K.L() != null) {
                    this.f99423b = K.L().intValue();
                }
                this.f99422a = K.J();
            } else if (str.equals("RAW")) {
                engineInit(bArr);
            } else {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "RC2 Parameters";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public c() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new o0()), 64);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public d() {
            super(new org.bouncycastle.crypto.macs.c(new o0()));
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public e() {
            super(new org.bouncycastle.crypto.macs.d(new o0()));
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super((org.bouncycastle.crypto.f) new o0());
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public g() {
            super("RC2", 128, new org.bouncycastle.crypto.j());
        }
    }

    public static class h extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99424a = y.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99424a;
            sb2.append(str);
            sb2.append("$AlgParamGen");
            aVar.addAlgorithm("AlgorithmParameterGenerator.RC2", sb2.toString());
            aVar.addAlgorithm("AlgorithmParameterGenerator.1.2.840.113549.3.2", str + "$AlgParamGen");
            aVar.addAlgorithm("KeyGenerator.RC2", str + "$KeyGenerator");
            aVar.addAlgorithm("KeyGenerator.1.2.840.113549.3.2", str + "$KeyGenerator");
            aVar.addAlgorithm("AlgorithmParameters.RC2", str + "$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.1.2.840.113549.3.2", str + "$AlgParams");
            aVar.addAlgorithm("Cipher.RC2", str + "$ECB");
            aVar.addAlgorithm("Cipher.RC2WRAP", str + "$Wrap");
            aVar.addAlgorithm("Alg.Alias.Cipher", s.X7, "RC2WRAP");
            org.bouncycastle.asn1.y yVar = s.C5;
            aVar.addAlgorithm("Cipher", yVar, str + "$CBC");
            aVar.addAlgorithm("Mac.RC2MAC", str + "$CBCMAC");
            aVar.addAlgorithm("Alg.Alias.Mac.RC2", "RC2MAC");
            aVar.addAlgorithm("Mac.RC2MAC/CFB8", str + "$CFB8MAC");
            aVar.addAlgorithm("Alg.Alias.Mac.RC2/CFB8", "RC2MAC/CFB8");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD2ANDRC2-CBC", "PBEWITHMD2ANDRC2");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHMD5ANDRC2-CBC", "PBEWITHMD5ANDRC2");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1ANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            org.bouncycastle.asn1.y yVar2 = s.f96849t5;
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar2, "PBEWITHMD2ANDRC2");
            org.bouncycastle.asn1.y yVar3 = s.f96855v5;
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar3, "PBEWITHMD5ANDRC2");
            org.bouncycastle.asn1.y yVar4 = s.f96861x5;
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory", yVar4, "PBEWITHSHA1ANDRC2");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.5", "PBEWITHSHAAND128BITRC2-CBC");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.1.2.840.113549.1.12.1.6", "PBEWITHSHAAND40BITRC2-CBC");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHMD2ANDRC2", str + "$PBEWithMD2KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHMD5ANDRC2", str + "$PBEWithMD5KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHA1ANDRC2", str + "$PBEWithSHA1KeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND128BITRC2-CBC", str + "$PBEWithSHAAnd128BitKeyFactory");
            aVar.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND40BITRC2-CBC", str + "$PBEWithSHAAnd40BitKeyFactory");
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar2, "PBEWITHMD2ANDRC2");
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar3, "PBEWITHMD5ANDRC2");
            aVar.addAlgorithm("Alg.Alias.Cipher", yVar4, "PBEWITHSHA1ANDRC2");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.5", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.1.2.840.113549.1.12.1.6", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWithSHAAnd3KeyTripleDES", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.Cipher", s.T7, "PBEWITHSHAAND128BITRC2-CBC");
            aVar.addAlgorithm("Alg.Alias.Cipher", s.U7, "PBEWITHSHAAND40BITRC2-CBC");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITRC2-CBC", "PBEWITHSHAAND128BITRC2-CBC");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND40BITRC2-CBC", "PBEWITHSHAAND40BITRC2-CBC");
            aVar.addAlgorithm("Cipher.PBEWITHSHA1ANDRC2", str + "$PBEWithSHA1AndRC2");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1ANDRC2-CBC", "PBEWITHSHA1ANDRC2");
            aVar.addAlgorithm("Cipher.PBEWITHSHAAND128BITRC2-CBC", str + "$PBEWithSHAAnd128BitRC2");
            aVar.addAlgorithm("Cipher.PBEWITHSHAAND40BITRC2-CBC", str + "$PBEWithSHAAnd40BitRC2");
            aVar.addAlgorithm("Cipher.PBEWITHMD5ANDRC2", str + "$PBEWithMD5AndRC2");
            aVar.addAlgorithm("Alg.Alias.Cipher.PBEWITHMD5ANDRC2-CBC", "PBEWITHMD5ANDRC2");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1ANDRC2", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAANDRC2", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1ANDRC2-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND40BITRC2-CBC", "PKCS12PBE");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITRC2-CBC", "PKCS12PBE");
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public i() {
            super("PBEwithMD2andRC2", s.f96849t5, true, 0, 5, 64, 64);
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public j() {
            super(new org.bouncycastle.crypto.modes.c(new o0()), 0, 0, 64, 8);
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public k() {
            super("PBEwithMD5andRC2", s.f96855v5, true, 0, 0, 64, 64);
        }
    }

    public static class l extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public l() {
            super(new org.bouncycastle.crypto.modes.c(new o0()), 0, 1, 64, 8);
        }
    }

    public static class m extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public m() {
            super("PBEwithSHA1andRC2", s.f96861x5, true, 0, 1, 64, 64);
        }
    }

    public static class n extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public n() {
            super("PBEwithSHAand128BitRC2-CBC", s.T7, true, 2, 1, 128, 64);
        }
    }

    public static class o extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public o() {
            super(new org.bouncycastle.crypto.modes.c(new o0()), 2, 1, 128, 8);
        }
    }

    public static class p extends org.bouncycastle.jcajce.provider.symmetric.util.m {
        public p() {
            super("PBEwithSHAand40BitRC2-CBC", s.U7, true, 2, 1, 40, 64);
        }
    }

    public static class q extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public q() {
            super(new org.bouncycastle.crypto.modes.c(new o0()), 2, 1, 40, 8);
        }
    }

    public static class r extends BaseWrapCipher {
        public r() {
            super(new p0());
        }
    }

    private y() {
    }
}
