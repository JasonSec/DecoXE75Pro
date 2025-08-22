package org.bouncycastle.pkcs.jcajce;

import java.io.InputStream;
import java.security.AlgorithmParameters;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.misc.f;
import org.bouncycastle.asn1.pkcs.o;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.jcajce.PBKDF1Key;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.spec.j;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.operator.s;
import org.bouncycastle.operator.t;

public class g {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d f101221a = new c();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f101222b = false;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public f0 f101223c = k.f101138a;

    class a implements t {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Cipher f101224a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public b f101225b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ char[] f101226c;

        /* renamed from: org.bouncycastle.pkcs.jcajce.g$a$a  reason: collision with other inner class name */
        class C0686a implements s {
            C0686a() {
            }

            public b a() {
                return a.this.f101225b;
            }

            public InputStream b(InputStream inputStream) {
                return new org.bouncycastle.jcajce.io.a(inputStream, a.this.f101224a);
            }
        }

        a(char[] cArr) {
            this.f101226c = cArr;
        }

        public s a(b bVar) throws OperatorCreationException {
            SecretKey secretKey;
            y J = bVar.J();
            try {
                if (J.i0(org.bouncycastle.asn1.pkcs.s.M7)) {
                    r K = r.K(bVar.Q());
                    Cipher e10 = g.this.f101221a.e(J.d0());
                    this.f101224a = e10;
                    e10.init(2, new PKCS12KeyWithParameters(this.f101226c, g.this.f101222b, K.J(), K.L().intValue()));
                    this.f101225b = bVar;
                } else if (J.T(org.bouncycastle.asn1.pkcs.s.f96864y5)) {
                    p K2 = p.K(bVar.Q());
                    if (org.bouncycastle.asn1.misc.c.M.T(K2.L().J())) {
                        f L = f.L(K2.L().L());
                        secretKey = g.this.f101221a.m("SCRYPT").generateSecret(new org.bouncycastle.jcajce.spec.t(this.f101226c, L.T(), L.K().intValue(), L.J().intValue(), L.S().intValue(), g.this.f101223c.b(b.K(K2.J()))));
                    } else {
                        SecretKeyFactory m10 = g.this.f101221a.m(K2.L().J().d0());
                        q J2 = q.J(K2.L().L());
                        b K3 = b.K(K2.J());
                        secretKey = J2.T() ? m10.generateSecret(new PBEKeySpec(this.f101226c, J2.S(), J2.K().intValue(), g.this.f101223c.b(K3))) : m10.generateSecret(new org.bouncycastle.jcajce.spec.q(this.f101226c, J2.S(), J2.K().intValue(), g.this.f101223c.b(K3), J2.Q()));
                    }
                    this.f101224a = g.this.f101221a.e(K2.J().J().d0());
                    this.f101225b = b.K(K2.J());
                    h L2 = K2.J().L();
                    if (L2 instanceof z) {
                        this.f101224a.init(2, secretKey, new IvParameterSpec(z.Z(L2).b0()));
                    } else if ((L2 instanceof org.bouncycastle.asn1.f0) && g.this.f(K2.J())) {
                        AlgorithmParameters instance = AlgorithmParameters.getInstance(K2.J().J().d0());
                        instance.init(((org.bouncycastle.asn1.f0) L2).getEncoded());
                        this.f101224a.init(2, secretKey, instance);
                    } else if (L2 == null) {
                        this.f101224a.init(2, secretKey);
                    } else {
                        org.bouncycastle.asn1.cryptopro.d L3 = org.bouncycastle.asn1.cryptopro.d.L(L2);
                        this.f101224a.init(2, secretKey, new j(L3.J(), L3.K()));
                    }
                } else {
                    if (!J.T(org.bouncycastle.asn1.pkcs.s.f96852u5)) {
                        if (!J.T(org.bouncycastle.asn1.pkcs.s.f96858w5)) {
                            throw new OperatorCreationException("unable to create InputDecryptor: algorithm " + J + " unknown.");
                        }
                    }
                    o J3 = o.J(bVar.Q());
                    Cipher e11 = g.this.f101221a.e(J.d0());
                    this.f101224a = e11;
                    e11.init(2, new PBKDF1Key(this.f101226c, PasswordConverter.ASCII), new PBEParameterSpec(J3.L(), J3.K().intValue()));
                }
                return new C0686a();
            } catch (Exception e12) {
                throw new OperatorCreationException("unable to create InputDecryptor: " + e12.getMessage(), e12);
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean f(h hVar) {
        h Q = b.K(hVar).Q();
        if (!(Q instanceof org.bouncycastle.asn1.f0)) {
            return false;
        }
        org.bouncycastle.asn1.f0 a02 = org.bouncycastle.asn1.f0.a0(Q);
        if (a02.size() == 2) {
            return a02.c0(1) instanceof org.bouncycastle.asn1.t;
        }
        return false;
    }

    public t e(char[] cArr) {
        return new a(cArr);
    }

    public g g(f0 f0Var) {
        this.f101223c = f0Var;
        return this;
    }

    public g h(String str) {
        this.f101221a = new org.bouncycastle.jcajce.util.g(str);
        return this;
    }

    public g i(Provider provider) {
        this.f101221a = new i(provider);
        return this;
    }

    public g j(boolean z10) {
        this.f101222b = z10;
        return this;
    }
}
