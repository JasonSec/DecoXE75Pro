package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.d0;
import org.bouncycastle.crypto.generators.z;
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.params.p2;
import org.bouncycastle.crypto.params.r2;
import org.bouncycastle.crypto.params.s2;
import org.bouncycastle.crypto.q;
import org.bouncycastle.jcajce.spec.w;
import org.bouncycastle.jcajce.spec.x;

public class a extends org.bouncycastle.jcajce.provider.asymmetric.util.a {

    /* renamed from: i  reason: collision with root package name */
    private d0 f98948i;

    /* renamed from: j  reason: collision with root package name */
    private org.bouncycastle.jcajce.spec.f f98949j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f98950k;

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.edec.a$a  reason: collision with other inner class name */
    public static final class C0629a extends a {
        public C0629a() {
            super(x.f99518b);
        }
    }

    public static class b extends a {
        public b() {
            super("X25519UwithSHA256CKDF", new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class c extends a {
        public c() {
            super("X25519UwithSHA256KDF", new z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static final class d extends a {
        public d() {
            super("X25519withSHA256CKDF", new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static final class e extends a {
        public e() {
            super("X25519withSHA256KDF", new z(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class f extends a {
        public f() {
            super("X25519withSHA384CKDF", new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static class g extends a {
        public g() {
            super("X25519withSHA512CKDF", new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static final class h extends a {
        public h() {
            super(x.f99519c);
        }
    }

    public static class i extends a {
        public i() {
            super("X448UwithSHA512CKDF", new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static class j extends a {
        public j() {
            super("X448UwithSHA512KDF", new z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static final class k extends a {
        public k() {
            super("X448withSHA256CKDF", new ao.a(org.bouncycastle.crypto.util.f.e()));
        }
    }

    public static class l extends a {
        public l() {
            super("X448withSHA384CKDF", new ao.a(org.bouncycastle.crypto.util.f.f()));
        }
    }

    public static final class m extends a {
        public m() {
            super("X448withSHA512CKDF", new ao.a(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static final class n extends a {
        public n() {
            super("X448withSHA512KDF", new z(org.bouncycastle.crypto.util.f.k()));
        }
    }

    public static final class o extends a {
        public o() {
            super("XDH");
        }
    }

    a(String str) {
        super(str, (q) null);
    }

    a(String str, q qVar) {
        super(str, qVar);
    }

    private d0 f(String str) throws InvalidKeyException {
        if (this.f99068a.equals("XDH") || this.f99068a.startsWith(str)) {
            int indexOf = this.f99068a.indexOf(85);
            boolean startsWith = str.startsWith(x.f99519c);
            return indexOf > 0 ? startsWith ? new org.bouncycastle.crypto.agreement.o(new org.bouncycastle.crypto.agreement.n()) : new org.bouncycastle.crypto.agreement.o(new org.bouncycastle.crypto.agreement.m()) : startsWith ? new org.bouncycastle.crypto.agreement.n() : new org.bouncycastle.crypto.agreement.m();
        }
        throw new InvalidKeyException("inappropriate key for " + this.f99068a);
    }

    private static org.bouncycastle.crypto.params.c g(Key key) throws InvalidKeyException {
        if (key instanceof BCXDHPrivateKey) {
            return ((BCXDHPrivateKey) key).engineGetKeyParameters();
        }
        throw new InvalidKeyException("cannot identify XDH private key");
    }

    private org.bouncycastle.crypto.params.c h(Key key) throws InvalidKeyException {
        if (key instanceof BCXDHPublicKey) {
            return ((BCXDHPublicKey) key).engineGetKeyParameters();
        }
        throw new InvalidKeyException("cannot identify XDH public key");
    }

    /* access modifiers changed from: protected */
    public byte[] a() {
        return this.f98950k;
    }

    /* access modifiers changed from: protected */
    public Key engineDoPhase(Key key, boolean z10) throws InvalidKeyException, IllegalStateException {
        if (this.f98948i == null) {
            throw new IllegalStateException(this.f99068a + " not initialised.");
        } else if (z10) {
            org.bouncycastle.crypto.params.c h10 = h(key);
            byte[] bArr = new byte[this.f98948i.c()];
            this.f98950k = bArr;
            org.bouncycastle.jcajce.spec.f fVar = this.f98949j;
            if (fVar != null) {
                this.f98948i.b(new s2(h10, ((BCXDHPublicKey) fVar.c()).engineGetKeyParameters()), this.f98950k, 0);
                return null;
            }
            this.f98948i.b(h10, bArr, 0);
            return null;
        } else {
            throw new IllegalStateException(this.f99068a + " can only be between two parties.");
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        String str;
        org.bouncycastle.crypto.params.c g10 = g(key);
        if (g10 instanceof m2) {
            str = x.f99518b;
        } else if (g10 instanceof p2) {
            str = x.f99519c;
        } else {
            throw new IllegalStateException("unsupported private key type");
        }
        this.f98948i = f(str);
        this.f98948i.a(g10);
        if (this.f99069b != null) {
            this.f99070c = new byte[0];
        } else {
            this.f99070c = null;
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        org.bouncycastle.crypto.params.c g10 = g(key);
        if (g10 instanceof m2) {
            str = x.f99518b;
        } else if (g10 instanceof p2) {
            str = x.f99519c;
        } else {
            throw new IllegalStateException("unsupported private key type");
        }
        this.f98948i = f(str);
        this.f99070c = null;
        if (!(algorithmParameterSpec instanceof org.bouncycastle.jcajce.spec.f)) {
            this.f98948i.a(g10);
            if (!(algorithmParameterSpec instanceof w)) {
                throw new InvalidAlgorithmParameterException("unknown ParameterSpec");
            } else if (this.f99069b != null) {
                this.f99070c = ((w) algorithmParameterSpec).a();
            } else {
                throw new InvalidAlgorithmParameterException("no KDF specified for UserKeyingMaterialSpec");
            }
        } else if (this.f99068a.indexOf(85) >= 0) {
            org.bouncycastle.jcajce.spec.f fVar = (org.bouncycastle.jcajce.spec.f) algorithmParameterSpec;
            this.f98949j = fVar;
            this.f99070c = fVar.d();
            this.f98948i.a(new r2(g10, ((BCXDHPrivateKey) this.f98949j.a()).engineGetKeyParameters(), ((BCXDHPublicKey) this.f98949j.b()).engineGetKeyParameters()));
        } else {
            throw new InvalidAlgorithmParameterException("agreement algorithm not DHU based");
        }
        if (this.f99069b != null && this.f99070c == null) {
            this.f99070c = new byte[0];
        }
    }
}
