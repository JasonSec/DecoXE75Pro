package org.bouncycastle.pkcs.jcajce;

import java.io.OutputStream;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;
import org.bouncycastle.pkcs.e;

public class f implements e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d f101213a = new c();

    class a implements org.bouncycastle.pkcs.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f101214a;

        /* renamed from: org.bouncycastle.pkcs.jcajce.f$a$a  reason: collision with other inner class name */
        class C0685a implements y {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ org.bouncycastle.asn1.y f101216a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ r f101217b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Mac f101218c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ SecretKey f101219d;

            C0685a(org.bouncycastle.asn1.y yVar, r rVar, Mac mac, SecretKey secretKey) {
                this.f101216a = yVar;
                this.f101217b = rVar;
                this.f101218c = mac;
                this.f101219d = secretKey;
            }

            public b a() {
                return new b(this.f101216a, this.f101217b);
            }

            public q getKey() {
                return new q(a(), this.f101219d.getEncoded());
            }

            public byte[] getMac() {
                return this.f101218c.doFinal();
            }

            public OutputStream getOutputStream() {
                return new org.bouncycastle.jcajce.io.d(this.f101218c);
            }
        }

        a(b bVar) {
            this.f101214a = bVar;
        }

        public y a(char[] cArr) throws OperatorCreationException {
            r K = r.K(this.f101214a.Q());
            try {
                org.bouncycastle.asn1.y J = this.f101214a.J();
                Mac u10 = f.this.f101213a.u(J.d0());
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(K.J(), K.L().intValue());
                PKCS12Key pKCS12Key = new PKCS12Key(cArr);
                u10.init(pKCS12Key, pBEParameterSpec);
                return new C0685a(J, K, u10, pKCS12Key);
            } catch (Exception e10) {
                throw new OperatorCreationException("unable to create MAC calculator: " + e10.getMessage(), e10);
            }
        }

        public b b() {
            return new b(this.f101214a.J(), d2.f96091b);
        }
    }

    public org.bouncycastle.pkcs.d a(b bVar) {
        return new a(bVar);
    }

    public f c(String str) {
        this.f101213a = new g(str);
        return this;
    }

    public f d(Provider provider) {
        this.f101213a = new i(provider);
        return this;
    }
}
