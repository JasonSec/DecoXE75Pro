package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.jcajce.PBKDF2Key;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.l;

public class v {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final Map f99411a;

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        q f99412a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == PBEParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new PBEParameterSpec(this.f99412a.S(), this.f99412a.K().intValue());
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PBKDF2 PBE parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() {
            try {
                return this.f99412a.G(org.bouncycastle.asn1.j.f96487a);
            } catch (IOException e10) {
                throw new RuntimeException("Oooops! " + e10.toString());
            }
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) {
            if (a(str)) {
                return engineGetEncoded();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                this.f99412a = new q(pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
                return;
            }
            throw new InvalidParameterSpecException("PBEParameterSpec required to initialise a PBKDF2 PBE parameters algorithm parameters object");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99412a = q.J(c0.V(bArr));
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                engineInit(bArr);
                return;
            }
            throw new IOException("Unknown parameters format in PBKDF2 parameters object");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "PBKDF2 Parameters";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.symmetric.util.f {

        /* renamed from: c  reason: collision with root package name */
        private int f99413c;

        /* renamed from: d  reason: collision with root package name */
        private int f99414d;

        public b(String str, int i10) {
            this(str, i10, 1);
        }

        public b(String str, int i10, int i11) {
            super(str, s.f96867z5);
            this.f99413c = i10;
            this.f99414d = i11;
        }

        private int a(y yVar) throws InvalidKeySpecException {
            Integer num = (Integer) v.f99411a.get(yVar);
            if (num != null) {
                return num.intValue();
            }
            throw new InvalidKeySpecException("Invalid KeySpec: unknown PRF algorithm " + yVar);
        }

        /* access modifiers changed from: protected */
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            if (keySpec instanceof PBEKeySpec) {
                PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
                if (pBEKeySpec.getSalt() == null) {
                    return new PBKDF2Key(pBEKeySpec.getPassword(), this.f99413c == 1 ? PasswordConverter.ASCII : PasswordConverter.UTF8);
                } else if (pBEKeySpec.getIterationCount() <= 0) {
                    throw new InvalidKeySpecException("positive iteration count required: " + pBEKeySpec.getIterationCount());
                } else if (pBEKeySpec.getKeyLength() <= 0) {
                    throw new InvalidKeySpecException("positive key length required: " + pBEKeySpec.getKeyLength());
                } else if (pBEKeySpec.getPassword().length == 0) {
                    throw new IllegalArgumentException("password empty");
                } else if (pBEKeySpec instanceof org.bouncycastle.jcajce.spec.q) {
                    int a10 = a(((org.bouncycastle.jcajce.spec.q) pBEKeySpec).a().J());
                    int keyLength = pBEKeySpec.getKeyLength();
                    return new BCPBEKey(this.f99366a, this.f99367b, this.f99413c, a10, keyLength, -1, pBEKeySpec, l.a.d(pBEKeySpec, this.f99413c, a10, keyLength));
                } else {
                    int i10 = this.f99414d;
                    int keyLength2 = pBEKeySpec.getKeyLength();
                    return new BCPBEKey(this.f99366a, this.f99367b, this.f99413c, i10, keyLength2, -1, pBEKeySpec, l.a.d(pBEKeySpec, this.f99413c, i10, keyLength2));
                }
            } else {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99415a = v.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99415a;
            sb2.append(str);
            sb2.append("$AlgParams");
            aVar.addAlgorithm("AlgorithmParameters.PBKDF2", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.AlgorithmParameters.");
            y yVar = s.f96867z5;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "PBKDF2");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2", str + "$PBKDF2withUTF8");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1", "PBKDF2");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1ANDUTF8", "PBKDF2");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory." + yVar, "PBKDF2");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHASCII", str + "$PBKDF2with8BIT");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBKDF2WITH8BIT", "PBKDF2WITHASCII");
            aVar.addAlgorithm("Alg.Alias.SecretKeyFactory.PBKDF2WITHHMACSHA1AND8BIT", "PBKDF2WITHASCII");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA224", str + "$PBKDF2withSHA224");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA256", str + "$PBKDF2withSHA256");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA384", str + "$PBKDF2withSHA384");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA512", str + "$PBKDF2withSHA512");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA3-224", str + "$PBKDF2withSHA3_224");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA3-256", str + "$PBKDF2withSHA3_256");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA3-384", str + "$PBKDF2withSHA3_384");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSHA3-512", str + "$PBKDF2withSHA3_512");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACGOST3411", str + "$PBKDF2withGOST3411");
            aVar.addAlgorithm("SecretKeyFactory.PBKDF2WITHHMACSM3", str + "$PBKDF2withSM3");
        }
    }

    public static class d extends b {
        public d() {
            super("PBKDF2", 1);
        }
    }

    public static class e extends b {
        public e() {
            super("PBKDF2", 5, 6);
        }
    }

    public static class f extends b {
        public f() {
            super("PBKDF2", 5, 7);
        }
    }

    public static class g extends b {
        public g() {
            super("PBKDF2", 5, 4);
        }
    }

    public static class h extends b {
        public h() {
            super("PBKDF2", 5, 8);
        }
    }

    public static class i extends b {
        public i() {
            super("PBKDF2", 5, 10);
        }
    }

    public static class j extends b {
        public j() {
            super("PBKDF2", 5, 11);
        }
    }

    public static class k extends b {
        public k() {
            super("PBKDF2", 5, 12);
        }
    }

    public static class l extends b {
        public l() {
            super("PBKDF2", 5, 13);
        }
    }

    public static class m extends b {
        public m() {
            super("PBKDF2", 5, 9);
        }
    }

    public static class n extends b {
        public n() {
            super("PBKDF2", 5, 14);
        }
    }

    public static class o extends b {
        public o() {
            super("PBKDF2", 5);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f99411a = hashMap;
        hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96025c, org.bouncycastle.util.j.g(6));
        hashMap.put(s.J5, org.bouncycastle.util.j.g(1));
        hashMap.put(s.L5, org.bouncycastle.util.j.g(4));
        hashMap.put(s.K5, org.bouncycastle.util.j.g(7));
        hashMap.put(s.N5, org.bouncycastle.util.j.g(8));
        hashMap.put(s.O5, org.bouncycastle.util.j.g(9));
        hashMap.put(org.bouncycastle.asn1.nist.d.f96610p, org.bouncycastle.util.j.g(11));
        hashMap.put(org.bouncycastle.asn1.nist.d.f96609o, org.bouncycastle.util.j.g(10));
        hashMap.put(org.bouncycastle.asn1.nist.d.f96611q, org.bouncycastle.util.j.g(12));
        hashMap.put(org.bouncycastle.asn1.nist.d.f96612r, org.bouncycastle.util.j.g(13));
        hashMap.put(org.bouncycastle.asn1.gm.b.f96379c0, org.bouncycastle.util.j.g(14));
    }

    private v() {
    }
}
