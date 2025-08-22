package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.digests.q0;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.engines.x0;
import org.bouncycastle.crypto.signers.s;

public class d extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private s f99030a;

    public static class a extends d {
        public a() {
            super(org.bouncycastle.crypto.util.f.b(), new x0());
        }
    }

    public static class b extends d {
        public b() {
            super(new z(), new x0());
        }
    }

    public static class c extends d {
        public c() {
            super(org.bouncycastle.crypto.util.f.c(), new x0());
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.rsa.d$d  reason: collision with other inner class name */
    public static class C0635d extends d {
        public C0635d() {
            super(org.bouncycastle.crypto.util.f.d(), new x0());
        }
    }

    public static class e extends d {
        public e() {
            super(org.bouncycastle.crypto.util.f.e(), new x0());
        }
    }

    public static class f extends d {
        public f() {
            super(org.bouncycastle.crypto.util.f.f(), new x0());
        }
    }

    public static class g extends d {
        public g() {
            super(org.bouncycastle.crypto.util.f.k(), new x0());
        }
    }

    public static class h extends d {
        public h() {
            super(org.bouncycastle.crypto.util.f.l(), new x0());
        }
    }

    public static class i extends d {
        public i() {
            super(org.bouncycastle.crypto.util.f.m(), new x0());
        }
    }

    public static class j extends d {
        public j() {
            super(new q0(), new x0());
        }
    }

    protected d(org.bouncycastle.crypto.s sVar, org.bouncycastle.crypto.b bVar) {
        this.f99030a = new s(bVar, sVar, true);
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        this.f99030a.a(true, h.c((RSAPrivateKey) privateKey));
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        this.f99030a.a(false, h.d((RSAPublicKey) publicKey));
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /* access modifiers changed from: protected */
    public byte[] engineSign() throws SignatureException {
        try {
            return this.f99030a.c();
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f99030a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f99030a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        return this.f99030a.b(bArr);
    }
}
