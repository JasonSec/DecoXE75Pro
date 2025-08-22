package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.a0;
import org.bouncycastle.crypto.engines.r;
import org.bouncycastle.crypto.engines.z;
import org.bouncycastle.crypto.modes.m;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.util.Strings;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    private static Map<y, String> f99292a = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static Map<String, y> f99293b = new HashMap();

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.a {

        /* renamed from: d  reason: collision with root package name */
        byte[] f99294d = new byte[8];

        /* renamed from: e  reason: collision with root package name */
        byte[] f99295e = z.i("E-A");

        /* access modifiers changed from: protected */
        public AlgorithmParameters engineGenerateParameters() {
            if (this.f99335b == null) {
                this.f99335b = n.f();
            }
            this.f99335b.nextBytes(this.f99294d);
            try {
                AlgorithmParameters a10 = a("GOST28147");
                a10.init(new org.bouncycastle.jcajce.spec.j(this.f99295e, this.f99294d));
                return a10;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.j) {
                this.f99295e = ((org.bouncycastle.jcajce.spec.j) algorithmParameterSpec).c();
                return;
            }
            throw new InvalidAlgorithmParameterException("parameter spec not supported");
        }
    }

    public static class b extends c {

        /* renamed from: c  reason: collision with root package name */
        private y f99296c = org.bouncycastle.asn1.cryptopro.a.f96030h;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f99297d;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99297d);
            }
            if (cls == org.bouncycastle.jcajce.spec.j.class || cls == AlgorithmParameterSpec.class) {
                return new org.bouncycastle.jcajce.spec.j(this.f99296c, this.f99297d);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] e() throws IOException {
            return new org.bouncycastle.asn1.cryptopro.d(this.f99297d, this.f99296c).getEncoded();
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f99297d = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.j) {
                this.f99297d = ((org.bouncycastle.jcajce.spec.j) algorithmParameterSpec).a();
                try {
                    this.f99296c = c.d(((org.bouncycastle.jcajce.spec.j) algorithmParameterSpec).c());
                } catch (IllegalArgumentException e10) {
                    throw new InvalidParameterSpecException(e10.getMessage());
                }
            } else {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
            }
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "GOST 28147 IV Parameters";
        }

        /* access modifiers changed from: protected */
        public void f(byte[] bArr) throws IOException {
            c0 V = c0.V(bArr);
            if (V instanceof org.bouncycastle.asn1.z) {
                this.f99297d = org.bouncycastle.asn1.z.Z(V).b0();
            } else if (V instanceof f0) {
                org.bouncycastle.asn1.cryptopro.d L = org.bouncycastle.asn1.cryptopro.d.L(V);
                this.f99296c = L.J();
                this.f99297d = L.K();
            } else {
                throw new IOException("Unable to recognize parameters");
            }
        }
    }

    public static abstract class c extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        private y f99298a = org.bouncycastle.asn1.cryptopro.a.f96030h;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f99299b;

        protected static y c(String str) {
            y yVar = str != null ? (y) l.f99293b.get(Strings.o(str)) : null;
            if (yVar != null) {
                return yVar;
            }
            throw new IllegalArgumentException("Unknown SBOX name: " + str);
        }

        protected static y d(byte[] bArr) {
            return c(z.j(bArr));
        }

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.f99299b);
            }
            if (cls == org.bouncycastle.jcajce.spec.j.class || cls == AlgorithmParameterSpec.class) {
                return new org.bouncycastle.jcajce.spec.j(this.f99298a, this.f99299b);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        /* access modifiers changed from: protected */
        public byte[] e() throws IOException {
            return new org.bouncycastle.asn1.cryptopro.d(this.f99299b, this.f99298a).getEncoded();
        }

        /* access modifiers changed from: protected */
        public final byte[] engineGetEncoded() throws IOException {
            return engineGetEncoded("ASN.1");
        }

        /* access modifiers changed from: protected */
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (a(str)) {
                return e();
            }
            throw new IOException("Unknown parameter format: " + str);
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.f99299b = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else if (algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.j) {
                this.f99299b = ((org.bouncycastle.jcajce.spec.j) algorithmParameterSpec).a();
                try {
                    this.f99298a = d(((org.bouncycastle.jcajce.spec.j) algorithmParameterSpec).c());
                } catch (IllegalArgumentException e10) {
                    throw new InvalidParameterSpecException(e10.getMessage());
                }
            } else {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
            }
        }

        /* access modifiers changed from: protected */
        public final void engineInit(byte[] bArr) throws IOException {
            engineInit(bArr, "ASN.1");
        }

        /* access modifiers changed from: protected */
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("Encoded parameters cannot be null");
            } else if (a(str)) {
                try {
                    f(bArr);
                } catch (IOException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new IOException("Parameter parsing failed: " + e11.getMessage());
                }
            } else {
                throw new IOException("Unknown parameter format: " + str);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void f(byte[] bArr) throws IOException;
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public d() {
            super((org.bouncycastle.crypto.f) new org.bouncycastle.crypto.modes.c(new z()), 64);
        }
    }

    public static class e extends BaseWrapCipher {
        public e() {
            super(new r());
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public f() {
            super((org.bouncycastle.crypto.f) new z());
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public g() {
            super(new org.bouncycastle.crypto.h(new m(new z())), 64);
        }
    }

    public static class h extends BaseWrapCipher {
        public h() {
            super(new a0());
        }
    }

    public static class i extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public i() {
            this(256);
        }

        public i(int i10) {
            super("GOST28147", i10, new org.bouncycastle.crypto.j());
        }
    }

    public static class j extends org.bouncycastle.jcajce.provider.symmetric.util.e {
        public j() {
            super(new org.bouncycastle.crypto.macs.j());
        }
    }

    public static class k extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99300a = l.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99300a;
            sb2.append(str);
            sb2.append("$ECB");
            aVar.addAlgorithm("Cipher.GOST28147", sb2.toString());
            aVar.addAlgorithm("Alg.Alias.Cipher.GOST", "GOST28147");
            aVar.addAlgorithm("Alg.Alias.Cipher.GOST-28147", "GOST28147");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Cipher.");
            y yVar = org.bouncycastle.asn1.cryptopro.a.f96028f;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), str + "$GCFB");
            aVar.addAlgorithm("KeyGenerator.GOST28147", str + "$KeyGen");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.GOST", "GOST28147");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.GOST-28147", "GOST28147");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator." + yVar, "GOST28147");
            aVar.addAlgorithm("AlgorithmParameters.GOST28147", str + "$AlgParams");
            aVar.addAlgorithm("AlgorithmParameterGenerator.GOST28147", str + "$AlgParamGen");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + yVar, "GOST28147");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, "GOST28147");
            aVar.addAlgorithm("Cipher." + org.bouncycastle.asn1.cryptopro.a.f96027e, str + "$CryptoProWrap");
            aVar.addAlgorithm("Cipher." + org.bouncycastle.asn1.cryptopro.a.f96026d, str + "$GostWrap");
            aVar.addAlgorithm("Mac.GOST28147MAC", str + "$Mac");
            aVar.addAlgorithm("Alg.Alias.Mac.GOST28147", "GOST28147MAC");
        }
    }

    static {
        f99292a.put(org.bouncycastle.asn1.cryptopro.a.f96029g, "E-TEST");
        Map<y, String> map = f99292a;
        y yVar = org.bouncycastle.asn1.cryptopro.a.f96030h;
        map.put(yVar, "E-A");
        Map<y, String> map2 = f99292a;
        y yVar2 = org.bouncycastle.asn1.cryptopro.a.f96031i;
        map2.put(yVar2, "E-B");
        Map<y, String> map3 = f99292a;
        y yVar3 = org.bouncycastle.asn1.cryptopro.a.f96032j;
        map3.put(yVar3, "E-C");
        Map<y, String> map4 = f99292a;
        y yVar4 = org.bouncycastle.asn1.cryptopro.a.f96033k;
        map4.put(yVar4, "E-D");
        Map<y, String> map5 = f99292a;
        y yVar5 = vn.a.f98451t;
        map5.put(yVar5, "PARAM-Z");
        f99293b.put("E-A", yVar);
        f99293b.put("E-B", yVar2);
        f99293b.put("E-C", yVar3);
        f99293b.put("E-D", yVar4);
        f99293b.put("PARAM-Z", yVar5);
    }

    private l() {
    }
}
