package org.bouncycastle.openssl.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.k;
import org.bouncycastle.asn1.pkcs.m;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.q;

public class g {

    /* renamed from: l  reason: collision with root package name */
    public static final String f100948l = d.f96619y.d0();

    /* renamed from: m  reason: collision with root package name */
    public static final String f100949m = d.G.d0();

    /* renamed from: n  reason: collision with root package name */
    public static final String f100950n = d.O.d0();

    /* renamed from: o  reason: collision with root package name */
    public static final String f100951o = s.B5.d0();

    /* renamed from: p  reason: collision with root package name */
    public static final String f100952p = s.N7.d0();

    /* renamed from: q  reason: collision with root package name */
    public static final String f100953q = s.O7.d0();

    /* renamed from: r  reason: collision with root package name */
    public static final String f100954r = s.Q7.d0();

    /* renamed from: s  reason: collision with root package name */
    public static final String f100955s = s.R7.d0();

    /* renamed from: t  reason: collision with root package name */
    public static final String f100956t = s.T7.d0();

    /* renamed from: u  reason: collision with root package name */
    public static final String f100957u = s.U7.d0();

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.jcajce.util.d f100958a = new c();

    /* renamed from: b  reason: collision with root package name */
    private AlgorithmParameters f100959b;

    /* renamed from: c  reason: collision with root package name */
    private y f100960c;

    /* renamed from: d  reason: collision with root package name */
    byte[] f100961d;

    /* renamed from: e  reason: collision with root package name */
    int f100962e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Cipher f100963f;

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f100964g;

    /* renamed from: h  reason: collision with root package name */
    private AlgorithmParameterGenerator f100965h;

    /* renamed from: i  reason: collision with root package name */
    private char[] f100966i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public SecretKey f100967j;

    /* renamed from: k  reason: collision with root package name */
    private b f100968k = new b(s.J5, d2.f96091b);

    class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f100969a;

        a(b bVar) {
            this.f100969a = bVar;
        }

        public b a() {
            return this.f100969a;
        }

        public OutputStream b(OutputStream outputStream) {
            return new org.bouncycastle.jcajce.io.b(outputStream, g.this.f100963f);
        }

        public q getKey() {
            return new org.bouncycastle.operator.jcajce.g(this.f100969a, g.this.f100967j);
        }
    }

    public g(y yVar) {
        this.f100960c = yVar;
        this.f100962e = 2048;
    }

    public d0 c() throws OperatorCreationException {
        b bVar;
        if (this.f100964g == null) {
            this.f100964g = new SecureRandom();
        }
        try {
            this.f100963f = this.f100958a.e(this.f100960c.d0());
            if (j.k(this.f100960c)) {
                this.f100965h = this.f100958a.j(this.f100960c.d0());
            }
            if (j.k(this.f100960c)) {
                byte[] bArr = new byte[j.g(this.f100968k.J())];
                this.f100961d = bArr;
                this.f100964g.nextBytes(bArr);
                AlgorithmParameters generateParameters = this.f100965h.generateParameters();
                this.f100959b = generateParameters;
                try {
                    k kVar = new k(this.f100960c, c0.V(generateParameters.getEncoded()));
                    m mVar = new m(s.f96867z5, new org.bouncycastle.asn1.pkcs.q(this.f100961d, this.f100962e, this.f100968k));
                    i iVar = new i();
                    iVar.a(mVar);
                    iVar.a(kVar);
                    bVar = new b(s.f96864y5, p.K(new j2(iVar)));
                    try {
                        this.f100967j = j.h(this.f100968k) ? j.b(this.f100958a, this.f100960c.d0(), this.f100966i, this.f100961d, this.f100962e) : j.c(this.f100958a, this.f100960c.d0(), this.f100966i, this.f100961d, this.f100962e, this.f100968k);
                        this.f100963f.init(1, this.f100967j, this.f100959b);
                    } catch (GeneralSecurityException e10) {
                        throw new OperatorCreationException(e10.getMessage(), e10);
                    }
                } catch (IOException e11) {
                    throw new OperatorCreationException(e11.getMessage(), e11);
                }
            } else if (j.i(this.f100960c)) {
                i iVar2 = new i();
                byte[] bArr2 = new byte[20];
                this.f100961d = bArr2;
                this.f100964g.nextBytes(bArr2);
                iVar2.a(new f2(this.f100961d));
                iVar2.a(new t((long) this.f100962e));
                b bVar2 = new b(this.f100960c, r.K(new j2(iVar2)));
                try {
                    this.f100963f.init(1, new PKCS12KeyWithParameters(this.f100966i, this.f100961d, this.f100962e));
                    bVar = bVar2;
                } catch (GeneralSecurityException e12) {
                    throw new OperatorCreationException(e12.getMessage(), e12);
                }
            } else {
                throw new OperatorCreationException("unknown algorithm: " + this.f100960c, (Throwable) null);
            }
            return new a(bVar);
        } catch (GeneralSecurityException e13) {
            throw new OperatorCreationException(this.f100960c + " not available: " + e13.getMessage(), e13);
        }
    }

    public g d(int i10) {
        this.f100962e = i10;
        return this;
    }

    public g e(b bVar) {
        this.f100968k = bVar;
        return this;
    }

    public g f(char[] cArr) {
        this.f100966i = cArr;
        return this;
    }

    public g g(char[] cArr) {
        this.f100966i = cArr;
        return this;
    }

    public g h(String str) {
        this.f100958a = new org.bouncycastle.jcajce.util.g(str);
        return this;
    }

    public g i(Provider provider) {
        this.f100958a = new org.bouncycastle.jcajce.util.i(provider);
        return this;
    }

    public g j(SecureRandom secureRandom) {
        this.f100964g = secureRandom;
        return this;
    }
}
