package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.params.p0;
import org.bouncycastle.crypto.params.q2;
import org.bouncycastle.crypto.params.s0;
import org.bouncycastle.crypto.util.g;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.jcajce.spec.o;
import org.bouncycastle.jcajce.spec.p;
import org.bouncycastle.jcajce.spec.r;
import org.bouncycastle.jcajce.spec.x;
import org.bouncycastle.util.encoders.h;

public class b extends org.bouncycastle.jcajce.provider.asymmetric.util.c implements org.bouncycastle.jcajce.provider.util.c {

    /* renamed from: d  reason: collision with root package name */
    static final byte[] f98951d = h.b("3042300506032b656f033900");

    /* renamed from: e  reason: collision with root package name */
    static final byte[] f98952e = h.b("302a300506032b656e032100");

    /* renamed from: f  reason: collision with root package name */
    static final byte[] f98953f = h.b("3043300506032b6571033a00");

    /* renamed from: g  reason: collision with root package name */
    static final byte[] f98954g = h.b("302a300506032b6570032100");

    /* renamed from: h  reason: collision with root package name */
    private static final byte f98955h = 111;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f98956i = 110;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f98957j = 113;

    /* renamed from: k  reason: collision with root package name */
    private static final byte f98958k = 112;

    /* renamed from: a  reason: collision with root package name */
    String f98959a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f98960b;

    /* renamed from: c  reason: collision with root package name */
    private final int f98961c;

    public static class a extends b {
        public a() {
            super(org.bouncycastle.jcajce.spec.h.f99460b, false, 112);
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.edec.b$b  reason: collision with other inner class name */
    public static class C0630b extends b {
        public C0630b() {
            super(org.bouncycastle.jcajce.spec.h.f99461c, false, 113);
        }
    }

    public static class c extends b {
        public c() {
            super("EdDSA", false, 0);
        }
    }

    public static class d extends b {
        public d() {
            super(x.f99518b, true, 110);
        }
    }

    public static class e extends b {
        public e() {
            super(x.f99519c, true, 111);
        }
    }

    public static class f extends b {
        public f() {
            super("XDH", true, 0);
        }
    }

    public b(String str, boolean z10, int i10) {
        this.f98959a = str;
        this.f98960b = z10;
        this.f98961c = i10;
    }

    public PrivateKey a(u uVar) throws IOException {
        y J = uVar.S().J();
        if (this.f98960b) {
            int i10 = this.f98961c;
            if ((i10 == 0 || i10 == 111) && J.T(jn.a.f92161c)) {
                return new BCXDHPrivateKey(uVar);
            }
            int i11 = this.f98961c;
            if ((i11 == 0 || i11 == 110) && J.T(jn.a.f92160b)) {
                return new BCXDHPrivateKey(uVar);
            }
        } else {
            y yVar = jn.a.f92163e;
            if (J.T(yVar) || J.T(jn.a.f92162d)) {
                int i12 = this.f98961c;
                if ((i12 == 0 || i12 == 113) && J.T(yVar)) {
                    return new BCEdDSAPrivateKey(uVar);
                }
                int i13 = this.f98961c;
                if ((i13 == 0 || i13 == 112) && J.T(jn.a.f92162d)) {
                    return new BCEdDSAPrivateKey(uVar);
                }
            }
        }
        throw new IOException("algorithm identifier " + J + " in key not recognized");
    }

    public PublicKey b(c1 c1Var) throws IOException {
        y J = c1Var.J().J();
        if (this.f98960b) {
            int i10 = this.f98961c;
            if ((i10 == 0 || i10 == 111) && J.T(jn.a.f92161c)) {
                return new BCXDHPublicKey(c1Var);
            }
            int i11 = this.f98961c;
            if ((i11 == 0 || i11 == 110) && J.T(jn.a.f92160b)) {
                return new BCXDHPublicKey(c1Var);
            }
        } else {
            y yVar = jn.a.f92163e;
            if (J.T(yVar) || J.T(jn.a.f92162d)) {
                int i12 = this.f98961c;
                if ((i12 == 0 || i12 == 113) && J.T(yVar)) {
                    return new BCEdDSAPublicKey(c1Var);
                }
                int i13 = this.f98961c;
                if ((i13 == 0 || i13 == 112) && J.T(jn.a.f92162d)) {
                    return new BCEdDSAPublicKey(c1Var);
                }
            }
        }
        throw new IOException("algorithm identifier " + J + " in key not recognized");
    }

    /* access modifiers changed from: protected */
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof o)) {
            return super.engineGeneratePrivate(keySpec);
        }
        org.bouncycastle.crypto.params.c c10 = g.c(((o) keySpec).getEncoded());
        if (c10 instanceof o0) {
            return new BCEdDSAPrivateKey((org.bouncycastle.crypto.params.c) (o0) c10);
        }
        throw new IllegalStateException("openssh private key not Ed25519 private key");
    }

    /* access modifiers changed from: protected */
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof X509EncodedKeySpec) {
            byte[] encoded = ((X509EncodedKeySpec) keySpec).getEncoded();
            int i10 = this.f98961c;
            if (i10 == 0 || i10 == encoded[8]) {
                if (encoded[9] == 5 && encoded[10] == 0) {
                    c1 L = c1.L(encoded);
                    try {
                        encoded = new c1(new org.bouncycastle.asn1.x509.b(L.J().J()), L.T().Z()).G(j.f96487a);
                    } catch (IOException e10) {
                        throw new InvalidKeySpecException("attempt to reconstruct key failed: " + e10.getMessage());
                    }
                }
                switch (encoded[8]) {
                    case 110:
                        return new BCXDHPublicKey(f98952e, encoded);
                    case 111:
                        return new BCXDHPublicKey(f98951d, encoded);
                    case 112:
                        return new BCEdDSAPublicKey(f98954g, encoded);
                    case 113:
                        return new BCEdDSAPublicKey(f98953f, encoded);
                    default:
                        return super.engineGeneratePublic(keySpec);
                }
            }
        } else if (keySpec instanceof r) {
            byte[] encoded2 = ((r) keySpec).getEncoded();
            switch (this.f98961c) {
                case 110:
                    return new BCXDHPublicKey((org.bouncycastle.crypto.params.c) new n2(encoded2));
                case 111:
                    return new BCXDHPublicKey((org.bouncycastle.crypto.params.c) new q2(encoded2));
                case 112:
                    return new BCEdDSAPublicKey((org.bouncycastle.crypto.params.c) new p0(encoded2));
                case 113:
                    return new BCEdDSAPublicKey((org.bouncycastle.crypto.params.c) new s0(encoded2));
                default:
                    throw new InvalidKeySpecException("factory not a specific type, cannot recognise raw encoding");
            }
        } else if (keySpec instanceof p) {
            org.bouncycastle.crypto.params.c c10 = org.bouncycastle.crypto.util.h.c(((p) keySpec).getEncoded());
            if (c10 instanceof p0) {
                return new BCEdDSAPublicKey(new byte[0], ((p0) c10).getEncoded());
            }
            throw new IllegalStateException("openssh public key not Ed25519 public key");
        }
        return super.engineGeneratePublic(keySpec);
    }

    /* access modifiers changed from: protected */
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(o.class) && (key instanceof BCEdDSAPrivateKey)) {
            try {
                return new o(g.b(new o0(z.Z(c0.V(z.Z(f0.a0(key.getEncoded()).c0(2)).b0())).b0())));
            } catch (IOException e10) {
                throw new InvalidKeySpecException(e10.getMessage(), e10.getCause());
            }
        } else if (!cls.isAssignableFrom(p.class) || !(key instanceof BCEdDSAPublicKey)) {
            if (cls.isAssignableFrom(r.class)) {
                if (key instanceof XDHPublicKey) {
                    return new r(((XDHPublicKey) key).getUEncoding());
                }
                if (key instanceof EdDSAPublicKey) {
                    return new r(((EdDSAPublicKey) key).getPointEncoding());
                }
            }
            return super.engineGetKeySpec(key, cls);
        } else {
            try {
                byte[] encoded = key.getEncoded();
                byte[] bArr = f98954g;
                if (org.bouncycastle.util.a.f(bArr, 0, bArr.length, encoded, 0, encoded.length - 32)) {
                    return new p(org.bouncycastle.crypto.util.h.a(new p0(encoded, bArr.length)));
                }
                throw new InvalidKeySpecException("Invalid Ed25519 public key encoding");
            } catch (IOException e11) {
                throw new InvalidKeySpecException(e11.getMessage(), e11.getCause());
            }
        }
    }

    /* access modifiers changed from: protected */
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        throw new InvalidKeyException("key type unknown");
    }
}
