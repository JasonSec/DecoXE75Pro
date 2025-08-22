package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.q;
import org.bouncycastle.pkcs.d;

public class e implements d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.jcajce.util.d f101204a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public y f101205b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101206c;

    /* renamed from: d  reason: collision with root package name */
    private int f101207d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f101208e;

    class a implements org.bouncycastle.operator.y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ byte[] f101209a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Mac f101210b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SecretKey f101211c;

        a(byte[] bArr, Mac mac, SecretKey secretKey) {
            this.f101209a = bArr;
            this.f101210b = mac;
            this.f101211c = secretKey;
        }

        public b a() {
            return new b(e.this.f101205b, new r(this.f101209a, e.this.f101208e));
        }

        public q getKey() {
            return new q(a(), this.f101211c.getEncoded());
        }

        public byte[] getMac() {
            return this.f101210b.doFinal();
        }

        public OutputStream getOutputStream() {
            return new org.bouncycastle.jcajce.io.d(this.f101210b);
        }
    }

    public e() {
        this(org.bouncycastle.asn1.oiw.b.f96700i);
    }

    public e(y yVar) {
        this.f101204a = new c();
        this.f101208e = 1024;
        this.f101205b = yVar;
    }

    public org.bouncycastle.operator.y a(char[] cArr) throws OperatorCreationException {
        if (this.f101206c == null) {
            this.f101206c = new SecureRandom();
        }
        try {
            Mac u10 = this.f101204a.u(this.f101205b.d0());
            int macLength = u10.getMacLength();
            this.f101207d = macLength;
            byte[] bArr = new byte[macLength];
            this.f101206c.nextBytes(bArr);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, this.f101208e);
            PKCS12Key pKCS12Key = new PKCS12Key(cArr);
            u10.init(pKCS12Key, pBEParameterSpec);
            return new a(bArr, u10, pKCS12Key);
        } catch (Exception e10) {
            throw new OperatorCreationException("unable to create MAC calculator: " + e10.getMessage(), e10);
        }
    }

    public b b() {
        return new b(this.f101205b, d2.f96091b);
    }

    public e e(int i10) {
        this.f101208e = i10;
        return this;
    }

    public e f(String str) {
        this.f101204a = new g(str);
        return this;
    }

    public e g(Provider provider) {
        this.f101204a = new i(provider);
        return this;
    }
}
