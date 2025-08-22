package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGeneratorSpi;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import org.bouncycastle.crypto.generators.o0;
import org.bouncycastle.crypto.generators.p0;
import org.bouncycastle.crypto.generators.q;
import org.bouncycastle.crypto.generators.r;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.l2;
import org.bouncycastle.crypto.params.n0;
import org.bouncycastle.crypto.params.o2;
import org.bouncycastle.crypto.params.q0;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jcajce.spec.h;
import org.bouncycastle.jcajce.spec.x;

public class c extends KeyPairGeneratorSpi {

    /* renamed from: e  reason: collision with root package name */
    private static final int f98962e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f98963f = -2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f98964g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f98965h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f98966i = 3;

    /* renamed from: j  reason: collision with root package name */
    private static final int f98967j = 4;

    /* renamed from: a  reason: collision with root package name */
    private final int f98968a;

    /* renamed from: b  reason: collision with root package name */
    private int f98969b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f98970c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.crypto.d f98971d;

    public static final class a extends c {
        public a() {
            super(1);
        }
    }

    public static final class b extends c {
        public b() {
            super(2);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.edec.c$c  reason: collision with other inner class name */
    public static final class C0631c extends c {
        public C0631c() {
            super(-1);
        }
    }

    public static final class d extends c {
        public d() {
            super(3);
        }
    }

    public static final class e extends c {
        public e() {
            super(4);
        }
    }

    public static final class f extends c {
        public f() {
            super(-2);
        }
    }

    c(int i10) {
        this.f98968a = i10;
        if (a(i10) != i10) {
            this.f98969b = i10;
        }
    }

    private static int a(int i10) {
        if (i10 == 1 || i10 == 2) {
            return -1;
        }
        if (i10 == 3 || i10 == 4) {
            return -2;
        }
        return i10;
    }

    private static int b(String str) throws InvalidAlgorithmParameterException {
        if (str.equalsIgnoreCase(x.f99518b) || str.equals(jn.a.f92160b.d0())) {
            return 3;
        }
        if (str.equalsIgnoreCase(h.f99460b) || str.equals(jn.a.f92162d.d0())) {
            return 1;
        }
        if (str.equalsIgnoreCase(x.f99519c) || str.equals(jn.a.f92161c.d0())) {
            return 4;
        }
        if (str.equalsIgnoreCase(h.f99461c) || str.equals(jn.a.f92163e.d0())) {
            return 2;
        }
        throw new InvalidAlgorithmParameterException("invalid parameterSpec name: " + str);
    }

    private int c(int i10) {
        if (i10 == 255 || i10 == 256) {
            int i11 = this.f98968a;
            if (i11 != -2) {
                if (i11 == -1 || i11 == 1) {
                    return 1;
                }
                if (i11 != 3) {
                    throw new InvalidParameterException("key size not configurable");
                }
            }
            return 3;
        } else if (i10 == 448) {
            int i12 = this.f98968a;
            if (i12 != -2) {
                if (i12 == -1 || i12 == 2) {
                    return 2;
                }
                if (i12 != 4) {
                    throw new InvalidParameterException("key size not configurable");
                }
            }
            return 4;
        } else {
            throw new InvalidParameterException("unknown key size");
        }
    }

    private static String d(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        return algorithmParameterSpec instanceof ECGenParameterSpec ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : algorithmParameterSpec instanceof org.bouncycastle.jce.spec.b ? ((org.bouncycastle.jce.spec.b) algorithmParameterSpec).a() : algorithmParameterSpec instanceof h ? ((h) algorithmParameterSpec).a() : algorithmParameterSpec instanceof x ? ((x) algorithmParameterSpec).a() : i.h(algorithmParameterSpec);
    }

    private org.bouncycastle.crypto.d e() {
        if (this.f98970c == null) {
            this.f98970c = n.f();
        }
        int i10 = this.f98969b;
        if (i10 == 1) {
            q qVar = new q();
            qVar.a(new n0(this.f98970c));
            return qVar;
        } else if (i10 == 2) {
            r rVar = new r();
            rVar.a(new q0(this.f98970c));
            return rVar;
        } else if (i10 == 3) {
            o0 o0Var = new o0();
            o0Var.a(new l2(this.f98970c));
            return o0Var;
        } else if (i10 == 4) {
            p0 p0Var = new p0();
            p0Var.a(new o2(this.f98970c));
            return p0Var;
        } else {
            throw new IllegalStateException("generator not correctly initialized");
        }
    }

    public KeyPair generateKeyPair() {
        if (this.f98969b != 0) {
            if (this.f98971d == null) {
                this.f98971d = e();
            }
            org.bouncycastle.crypto.c b10 = this.f98971d.b();
            int i10 = this.f98969b;
            if (i10 == 1 || i10 == 2) {
                return new KeyPair(new BCEdDSAPublicKey(b10.b()), new BCEdDSAPrivateKey(b10.a()));
            }
            if (i10 == 3 || i10 == 4) {
                return new KeyPair(new BCXDHPublicKey(b10.b()), new BCXDHPrivateKey(b10.a()));
            }
            throw new IllegalStateException("generator not correctly initialized");
        }
        throw new IllegalStateException("generator not correctly initialized");
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        this.f98969b = c(i10);
        this.f98970c = secureRandom;
        this.f98971d = null;
    }

    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String d10 = d(algorithmParameterSpec);
        if (d10 != null) {
            int b10 = b(d10);
            int i10 = this.f98968a;
            if (i10 == b10 || i10 == a(b10)) {
                this.f98969b = b10;
                this.f98970c = secureRandom;
                this.f98971d = null;
                return;
            }
            throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
        }
        throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
    }
}
