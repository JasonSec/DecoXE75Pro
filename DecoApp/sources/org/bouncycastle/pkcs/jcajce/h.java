package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.misc.f;
import org.bouncycastle.asn1.pkcs.m;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.util.i;
import org.bouncycastle.crypto.util.j;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.spec.t;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.b;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.q;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final j f101229a;

    /* renamed from: b  reason: collision with root package name */
    private d f101230b;

    /* renamed from: c  reason: collision with root package name */
    private y f101231c;

    /* renamed from: d  reason: collision with root package name */
    private y f101232d;

    /* renamed from: e  reason: collision with root package name */
    private SecureRandom f101233e;

    /* renamed from: f  reason: collision with root package name */
    private f0 f101234f;

    /* renamed from: g  reason: collision with root package name */
    private b f101235g;

    /* renamed from: h  reason: collision with root package name */
    private int f101236h;

    /* renamed from: i  reason: collision with root package name */
    private i.b f101237i;

    class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f101238a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f101239b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ char[] f101240c;

        a(org.bouncycastle.asn1.x509.b bVar, Cipher cipher, char[] cArr) {
            this.f101238a = bVar;
            this.f101239b = cipher;
            this.f101240c = cArr;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f101238a;
        }

        public OutputStream b(OutputStream outputStream) {
            return new org.bouncycastle.jcajce.io.b(outputStream, this.f101239b);
        }

        public q getKey() {
            return h.this.g(this.f101238a.J()) ? new q(this.f101238a, h.a(this.f101240c)) : new q(this.f101238a, h.b(this.f101240c));
        }
    }

    public h(y yVar) {
        this.f101230b = new c();
        this.f101234f = k.f101138a;
        this.f101235g = new org.bouncycastle.operator.i();
        this.f101236h = 1024;
        this.f101237i = new i.b();
        this.f101229a = null;
        if (g(yVar)) {
            this.f101231c = yVar;
        } else {
            this.f101231c = s.f96864y5;
        }
        this.f101232d = yVar;
    }

    public h(j jVar, y yVar) {
        this.f101230b = new c();
        this.f101234f = k.f101138a;
        this.f101235g = new org.bouncycastle.operator.i();
        this.f101236h = 1024;
        this.f101237i = new i.b();
        this.f101231c = s.f96864y5;
        this.f101229a = jVar;
        this.f101232d = yVar;
    }

    /* access modifiers changed from: private */
    public static byte[] a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[((cArr.length + 1) * 2)];
        for (int i10 = 0; i10 != cArr.length; i10++) {
            int i11 = i10 * 2;
            char c10 = cArr[i10];
            bArr[i11] = (byte) (c10 >>> 8);
            bArr[i11 + 1] = (byte) c10;
        }
        return bArr;
    }

    /* access modifiers changed from: private */
    public static byte[] b(char[] cArr) {
        if (cArr == null) {
            return new byte[0];
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) cArr[i10];
        }
        return bArr;
    }

    /* access modifiers changed from: private */
    public boolean g(y yVar) {
        return yVar.i0(s.M7) || yVar.i0(dn.a.f87582i) || yVar.i0(dn.a.f87584k);
    }

    private SecretKey n(SecretKey secretKey) {
        return (!this.f101235g.c(this.f101232d) || this.f101235g.b(this.f101232d).indexOf("AES") < 0) ? secretKey : new SecretKeySpec(secretKey.getEncoded(), "AES");
    }

    public d0 f(char[] cArr) throws OperatorCreationException {
        Cipher cipher;
        org.bouncycastle.asn1.x509.b bVar;
        Cipher cipher2;
        if (this.f101233e == null) {
            this.f101233e = new SecureRandom();
        }
        try {
            if (g(this.f101231c)) {
                byte[] bArr = new byte[20];
                this.f101233e.nextBytes(bArr);
                cipher = this.f101230b.e(this.f101231c.d0());
                cipher.init(1, new PKCS12KeyWithParameters(cArr, bArr, this.f101236h));
                bVar = new org.bouncycastle.asn1.x509.b(this.f101231c, new r(bArr, this.f101236h));
            } else if (this.f101231c.T(s.f96864y5)) {
                j jVar = this.f101229a;
                if (jVar == null) {
                    jVar = this.f101237i.d();
                }
                y yVar = org.bouncycastle.asn1.misc.c.M;
                if (yVar.T(jVar.a())) {
                    org.bouncycastle.crypto.util.q qVar = (org.bouncycastle.crypto.util.q) jVar;
                    byte[] bArr2 = new byte[qVar.e()];
                    this.f101233e.nextBytes(bArr2);
                    f fVar = new f(bArr2, qVar.c(), qVar.b(), qVar.d());
                    SecretKey generateSecret = this.f101230b.m("SCRYPT").generateSecret(new t(cArr, bArr2, qVar.c(), qVar.b(), qVar.d(), this.f101234f.b(new org.bouncycastle.asn1.x509.b(this.f101232d))));
                    cipher2 = this.f101230b.e(this.f101232d.d0());
                    cipher2.init(1, n(generateSecret), this.f101233e);
                    bVar = new org.bouncycastle.asn1.x509.b(this.f101231c, cipher2.getParameters() != null ? new p(new m(yVar, fVar), new org.bouncycastle.asn1.pkcs.k(this.f101232d, c0.V(cipher2.getParameters().getEncoded()))) : new p(new m(yVar, fVar), new org.bouncycastle.asn1.pkcs.k(this.f101232d)));
                } else {
                    i iVar = (i) jVar;
                    byte[] bArr3 = new byte[iVar.d()];
                    this.f101233e.nextBytes(bArr3);
                    SecretKey generateSecret2 = this.f101230b.m(i.a(iVar.c().J())).generateSecret(new PBEKeySpec(cArr, bArr3, iVar.b(), this.f101234f.b(new org.bouncycastle.asn1.x509.b(this.f101232d))));
                    cipher2 = this.f101230b.e(this.f101232d.d0());
                    cipher2.init(1, n(generateSecret2), this.f101233e);
                    bVar = new org.bouncycastle.asn1.x509.b(this.f101231c, cipher2.getParameters() != null ? new p(new m(s.f96867z5, new org.bouncycastle.asn1.pkcs.q(bArr3, iVar.b(), iVar.c())), new org.bouncycastle.asn1.pkcs.k(this.f101232d, c0.V(cipher2.getParameters().getEncoded()))) : new p(new m(s.f96867z5, new org.bouncycastle.asn1.pkcs.q(bArr3, iVar.b(), iVar.c())), new org.bouncycastle.asn1.pkcs.k(this.f101232d)));
                }
                cipher = cipher2;
            } else {
                throw new OperatorCreationException("unrecognised algorithm");
            }
            return new a(bVar, cipher, cArr);
        } catch (Exception e10) {
            throw new OperatorCreationException("unable to create OutputEncryptor: " + e10.getMessage(), e10);
        }
    }

    public h h(int i10) {
        if (this.f101229a == null) {
            this.f101236h = i10;
            this.f101237i.e(i10);
            return this;
        }
        throw new IllegalStateException("set iteration count using PBKDFDef");
    }

    public h i(f0 f0Var) {
        this.f101234f = f0Var;
        return this;
    }

    public h j(org.bouncycastle.asn1.x509.b bVar) {
        if (this.f101229a == null) {
            this.f101237i.f(bVar);
            return this;
        }
        throw new IllegalStateException("set PRF count using PBKDFDef");
    }

    public h k(String str) {
        this.f101230b = new g(str);
        return this;
    }

    public h l(Provider provider) {
        this.f101230b = new org.bouncycastle.jcajce.util.i(provider);
        return this;
    }

    public h m(SecureRandom secureRandom) {
        this.f101233e = secureRandom;
        return this;
    }
}
