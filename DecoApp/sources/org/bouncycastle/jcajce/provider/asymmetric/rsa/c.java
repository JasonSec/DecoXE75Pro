package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.crypto.digests.a0;
import org.bouncycastle.crypto.digests.t;
import org.bouncycastle.crypto.digests.w;
import org.bouncycastle.crypto.digests.y;
import org.bouncycastle.crypto.digests.z;
import org.bouncycastle.crypto.engines.x0;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.s;

public class c extends SignatureSpi {

    /* renamed from: a  reason: collision with root package name */
    private s f99027a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.crypto.b f99028b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f99029c;

    public static class a extends c {
        public a() {
            super(org.bouncycastle.asn1.pkcs.s.F5, new org.bouncycastle.crypto.digests.s(), new co.c(new x0()));
        }
    }

    public static class b extends c {
        public b() {
            super(org.bouncycastle.asn1.pkcs.s.H5, new t(), new co.c(new x0()));
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.rsa.c$c  reason: collision with other inner class name */
    public static class C0634c extends c {
        public C0634c() {
            super(org.bouncycastle.asn1.pkcs.s.I5, org.bouncycastle.crypto.util.f.b(), new co.c(new x0()));
        }
    }

    public static class d extends c {
        public d() {
            super(org.bouncycastle.asn1.teletrust.b.f97009c, new y(), new co.c(new x0()));
        }
    }

    public static class e extends c {
        public e() {
            super(org.bouncycastle.asn1.teletrust.b.f97008b, new z(), new co.c(new x0()));
        }
    }

    public static class f extends c {
        public f() {
            super(org.bouncycastle.asn1.teletrust.b.f97010d, new a0(), new co.c(new x0()));
        }
    }

    public static class g extends c {
        public g() {
            super(org.bouncycastle.asn1.oiw.b.f96700i, org.bouncycastle.crypto.util.f.c(), new co.c(new x0()));
        }
    }

    public static class h extends c {
        public h() {
            super(org.bouncycastle.asn1.nist.d.f96592f, org.bouncycastle.crypto.util.f.d(), new co.c(new x0()));
        }
    }

    public static class i extends c {
        public i() {
            super(org.bouncycastle.asn1.nist.d.f96586c, org.bouncycastle.crypto.util.f.e(), new co.c(new x0()));
        }
    }

    public static class j extends c {
        public j() {
            super(org.bouncycastle.asn1.nist.d.f96588d, org.bouncycastle.crypto.util.f.f(), new co.c(new x0()));
        }
    }

    public static class k extends c {
        public k() {
            super(org.bouncycastle.asn1.nist.d.f96598i, org.bouncycastle.crypto.util.f.g(), new co.c(new x0()));
        }
    }

    public static class l extends c {
        public l() {
            super(org.bouncycastle.asn1.nist.d.f96600j, org.bouncycastle.crypto.util.f.h(), new co.c(new x0()));
        }
    }

    public static class m extends c {
        public m() {
            super(org.bouncycastle.asn1.nist.d.f96602k, org.bouncycastle.crypto.util.f.i(), new co.c(new x0()));
        }
    }

    public static class n extends c {
        public n() {
            super(org.bouncycastle.asn1.nist.d.f96604l, org.bouncycastle.crypto.util.f.j(), new co.c(new x0()));
        }
    }

    public static class o extends c {
        public o() {
            super(org.bouncycastle.asn1.nist.d.f96590e, org.bouncycastle.crypto.util.f.k(), new co.c(new x0()));
        }
    }

    public static class p extends c {
        public p() {
            super(org.bouncycastle.asn1.nist.d.f96594g, org.bouncycastle.crypto.util.f.l(), new co.c(new x0()));
        }
    }

    public static class q extends c {
        public q() {
            super(org.bouncycastle.asn1.nist.d.f96596h, org.bouncycastle.crypto.util.f.m(), new co.c(new x0()));
        }
    }

    public static class r extends c {
        public r() {
            super(new w(), new co.c(new x0()));
        }
    }

    protected c(org.bouncycastle.asn1.y yVar, s sVar, org.bouncycastle.crypto.b bVar) {
        this.f99027a = sVar;
        this.f99028b = bVar;
        this.f99029c = new org.bouncycastle.asn1.x509.b(yVar, d2.f96091b);
    }

    protected c(s sVar, org.bouncycastle.crypto.b bVar) {
        this.f99027a = sVar;
        this.f99028b = bVar;
        this.f99029c = null;
    }

    private byte[] a(byte[] bArr) throws IOException {
        org.bouncycastle.asn1.x509.b bVar = this.f99029c;
        return bVar == null ? bArr : new org.bouncycastle.asn1.x509.t(bVar, bArr).G(org.bouncycastle.asn1.j.f96487a);
    }

    private String b(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass().getName();
    }

    /* access modifiers changed from: protected */
    public Object engineGetParameter(String str) {
        return null;
    }

    /* access modifiers changed from: protected */
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof RSAPrivateKey) {
            e2 c10 = h.c((RSAPrivateKey) privateKey);
            this.f99027a.reset();
            this.f99028b.a(true, c10);
            return;
        }
        throw new InvalidKeyException("Supplied key (" + b(privateKey) + ") is not a RSAPrivateKey instance");
    }

    /* access modifiers changed from: protected */
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof RSAPublicKey) {
            e2 d10 = h.d((RSAPublicKey) publicKey);
            this.f99027a.reset();
            this.f99028b.a(false, d10);
            return;
        }
        throw new InvalidKeyException("Supplied key (" + b(publicKey) + ") is not a RSAPublicKey instance");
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
        byte[] bArr = new byte[this.f99027a.e()];
        this.f99027a.doFinal(bArr, 0);
        try {
            byte[] a10 = a(bArr);
            return this.f99028b.d(a10, 0, a10.length);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new SignatureException("key too small for signature type");
        } catch (Exception e10) {
            throw new SignatureException(e10.toString());
        }
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte b10) throws SignatureException {
        this.f99027a.update(b10);
    }

    /* access modifiers changed from: protected */
    public void engineUpdate(byte[] bArr, int i10, int i11) throws SignatureException {
        this.f99027a.update(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean engineVerify(byte[] bArr) throws SignatureException {
        byte[] bArr2 = new byte[this.f99027a.e()];
        this.f99027a.doFinal(bArr2, 0);
        try {
            byte[] d10 = this.f99028b.d(bArr, 0, bArr.length);
            byte[] a10 = a(bArr2);
            if (d10.length == a10.length) {
                return org.bouncycastle.util.a.I(d10, a10);
            }
            if (d10.length == a10.length - 2) {
                a10[1] = (byte) (a10[1] - 2);
                byte b10 = (byte) (a10[3] - 2);
                a10[3] = b10;
                int i10 = b10 + 4;
                int i11 = i10 + 2;
                byte b11 = 0;
                for (int i12 = 0; i12 < a10.length - i11; i12++) {
                    b11 |= d10[i10 + i12] ^ a10[i11 + i12];
                }
                for (int i13 = 0; i13 < i10; i13++) {
                    b11 |= d10[i13] ^ a10[i13];
                }
                return b11 == 0;
            }
            org.bouncycastle.util.a.I(a10, a10);
            return false;
        } catch (Exception unused) {
        }
    }
}
