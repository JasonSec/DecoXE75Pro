package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.prng.drbg.d;
import org.bouncycastle.crypto.prng.drbg.e;
import org.bouncycastle.crypto.s;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private final SecureRandom f51273a;

    /* renamed from: b  reason: collision with root package name */
    private final e f51274b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f51275c;

    /* renamed from: d  reason: collision with root package name */
    private int f51276d;

    /* renamed from: e  reason: collision with root package name */
    private int f51277e;

    private static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final f f51278a;

        /* renamed from: b  reason: collision with root package name */
        private final int f51279b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f51280c;

        /* renamed from: d  reason: collision with root package name */
        private final byte[] f51281d;

        /* renamed from: e  reason: collision with root package name */
        private final int f51282e;

        public a(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11) {
            this.f51278a = fVar;
            this.f51279b = i10;
            this.f51280c = bArr;
            this.f51281d = bArr2;
            this.f51282e = i11;
        }

        public org.bouncycastle.crypto.prng.drbg.f a(d dVar) {
            return new org.bouncycastle.crypto.prng.drbg.a(this.f51278a, this.f51279b, this.f51282e, dVar, this.f51281d, this.f51280c);
        }

        public String getAlgorithm() {
            if (this.f51278a instanceof t) {
                return "CTR-DRBG-3KEY-TDES";
            }
            return "CTR-DRBG-" + this.f51278a.b() + this.f51279b;
        }
    }

    private static class b implements b {

        /* renamed from: a  reason: collision with root package name */
        private final a0 f51283a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f51284b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f51285c;

        /* renamed from: d  reason: collision with root package name */
        private final int f51286d;

        public b(a0 a0Var, byte[] bArr, byte[] bArr2, int i10) {
            this.f51283a = a0Var;
            this.f51284b = bArr;
            this.f51285c = bArr2;
            this.f51286d = i10;
        }

        public org.bouncycastle.crypto.prng.drbg.f a(d dVar) {
            return new d(this.f51283a, this.f51286d, dVar, this.f51285c, this.f51284b);
        }

        public String getAlgorithm() {
            StringBuilder sb2;
            String b10;
            if (this.f51283a instanceof k) {
                sb2 = new StringBuilder();
                sb2.append("HMAC-DRBG-");
                b10 = i.e(((k) this.f51283a).e());
            } else {
                sb2 = new StringBuilder();
                sb2.append("HMAC-DRBG-");
                b10 = this.f51283a.b();
            }
            sb2.append(b10);
            return sb2.toString();
        }
    }

    private static class c implements b {

        /* renamed from: a  reason: collision with root package name */
        private final s f51287a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f51288b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f51289c;

        /* renamed from: d  reason: collision with root package name */
        private final int f51290d;

        public c(s sVar, byte[] bArr, byte[] bArr2, int i10) {
            this.f51287a = sVar;
            this.f51288b = bArr;
            this.f51289c = bArr2;
            this.f51290d = i10;
        }

        public org.bouncycastle.crypto.prng.drbg.f a(d dVar) {
            return new e(this.f51287a, this.f51290d, dVar, this.f51289c, this.f51288b);
        }

        public String getAlgorithm() {
            return "HASH-DRBG-" + i.e(this.f51287a);
        }
    }

    public i() {
        this(n.f(), false);
    }

    public i(SecureRandom secureRandom, boolean z10) {
        this.f51276d = 256;
        this.f51277e = 256;
        this.f51273a = secureRandom;
        this.f51274b = new a(secureRandom, z10);
    }

    public i(e eVar) {
        this.f51276d = 256;
        this.f51277e = 256;
        this.f51273a = null;
        this.f51274b = eVar;
    }

    /* access modifiers changed from: private */
    public static String e(s sVar) {
        String b10 = sVar.b();
        int indexOf = b10.indexOf(45);
        if (indexOf <= 0 || b10.startsWith("SHA3")) {
            return b10;
        }
        return b10.substring(0, indexOf) + b10.substring(indexOf + 1);
    }

    public SP800SecureRandom b(f fVar, int i10, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f51273a, this.f51274b.get(this.f51277e), new a(fVar, i10, bArr, this.f51275c, this.f51276d), z10);
    }

    public SP800SecureRandom c(a0 a0Var, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f51273a, this.f51274b.get(this.f51277e), new b(a0Var, bArr, this.f51275c, this.f51276d), z10);
    }

    public SP800SecureRandom d(s sVar, byte[] bArr, boolean z10) {
        return new SP800SecureRandom(this.f51273a, this.f51274b.get(this.f51277e), new c(sVar, bArr, this.f51275c, this.f51276d), z10);
    }

    public i f(int i10) {
        this.f51277e = i10;
        return this;
    }

    public i g(byte[] bArr) {
        this.f51275c = org.bouncycastle.util.a.p(bArr);
        return this;
    }

    public i h(int i10) {
        this.f51276d = i10;
        return this;
    }
}
