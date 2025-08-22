package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.engines.o;
import org.bouncycastle.crypto.engines.p;
import org.bouncycastle.crypto.j;
import org.bouncycastle.jcajce.provider.symmetric.util.k;

public final class h {

    public static class a extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "ChaCha7539 IV";
        }
    }

    public static class b extends k {
        /* access modifiers changed from: protected */
        public String engineToString() {
            return "ChaCha20-Poly1305 IV";
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public c() {
            super(new o(), 12);
        }
    }

    public static class d extends org.bouncycastle.jcajce.provider.symmetric.util.g {
        public d() {
            super(new p(), 8);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.symmetric.util.c {
        public e() {
            super((org.bouncycastle.crypto.modes.b) new org.bouncycastle.crypto.modes.g(), true, 12);
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public f() {
            super("ChaCha7539", 256, new j());
        }
    }

    public static class g extends org.bouncycastle.jcajce.provider.symmetric.util.d {
        public g() {
            super("ChaCha", 128, new j());
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.symmetric.h$h  reason: collision with other inner class name */
    public static class C0657h extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99275a = h.class.getName();

        public void a(qo.a aVar) {
            StringBuilder sb2 = new StringBuilder();
            String str = f99275a;
            sb2.append(str);
            sb2.append("$Base");
            aVar.addAlgorithm("Cipher.CHACHA", sb2.toString());
            aVar.addAlgorithm("KeyGenerator.CHACHA", str + "$KeyGen");
            aVar.addAlgorithm("Cipher.CHACHA7539", str + "$Base7539");
            aVar.addAlgorithm("KeyGenerator.CHACHA7539", str + "$KeyGen7539");
            aVar.addAlgorithm("AlgorithmParameters.CHACHA7539", str + "$AlgParams");
            aVar.addAlgorithm("Alg.Alias.Cipher.CHACHA20", "CHACHA7539");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20", "CHACHA7539");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.CHACHA20", "CHACHA7539");
            aVar.addAlgorithm("Alg.Alias.KeyGenerator.CHACHA20-POLY1305", "CHACHA7539");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.KeyGenerator.");
            y yVar = s.K6;
            sb3.append(yVar);
            aVar.addAlgorithm(sb3.toString(), "CHACHA7539");
            aVar.addAlgorithm("Cipher.CHACHA20-POLY1305", str + "$BaseCC20P1305");
            aVar.addAlgorithm("AlgorithmParameters.CHACHA20-POLY1305", str + "$AlgParamsCC1305");
            aVar.addAlgorithm("Alg.Alias.Cipher." + yVar, "CHACHA20-POLY1305");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + yVar, "CHACHA20-POLY1305");
            aVar.addAlgorithm("Alg.Alias.Cipher.OID." + yVar, "CHACHA20-POLY1305");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters.OID." + yVar, "CHACHA20-POLY1305");
        }
    }

    private h() {
    }
}
