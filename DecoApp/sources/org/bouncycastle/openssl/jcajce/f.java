package org.bouncycastle.openssl.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.pkcs.k;
import org.bouncycastle.asn1.pkcs.m;
import org.bouncycastle.asn1.pkcs.o;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.crypto.i;
import org.bouncycastle.jcajce.PBKDF1KeyWithParameters;
import org.bouncycastle.jcajce.PKCS12KeyWithParameters;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.openssl.PEMException;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.s;
import org.bouncycastle.operator.t;
import org.bouncycastle.util.Strings;

public class f {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d f100941a = new c();

    class a implements t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ char[] f100942a;

        /* renamed from: org.bouncycastle.openssl.jcajce.f$a$a  reason: collision with other inner class name */
        class C0677a implements i {
            C0677a() {
            }

            public byte[] convert(char[] cArr) {
                return Strings.j(cArr);
            }

            public String getType() {
                return "ASCII";
            }
        }

        class b implements s {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ org.bouncycastle.asn1.x509.b f100945a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Cipher f100946b;

            b(org.bouncycastle.asn1.x509.b bVar, Cipher cipher) {
                this.f100945a = bVar;
                this.f100946b = cipher;
            }

            public org.bouncycastle.asn1.x509.b a() {
                return this.f100945a;
            }

            public InputStream b(InputStream inputStream) {
                return new org.bouncycastle.jcajce.io.a(inputStream, this.f100946b);
            }
        }

        a(char[] cArr) {
            this.f100942a = cArr;
        }

        public s a(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
            Cipher cipher;
            Key pBKDF1KeyWithParameters;
            SecretKey secretKey;
            try {
                if (j.k(bVar.J())) {
                    p K = p.K(bVar.Q());
                    m L = K.L();
                    k J = K.J();
                    q qVar = (q) L.L();
                    int intValue = qVar.K().intValue();
                    byte[] S = qVar.S();
                    String d02 = J.J().d0();
                    if (j.h(qVar.Q())) {
                        secretKey = j.b(f.this.f100941a, d02, this.f100942a, S, intValue);
                    } else {
                        secretKey = j.c(f.this.f100941a, d02, this.f100942a, S, intValue, qVar.Q());
                    }
                    cipher = f.this.f100941a.e(d02);
                    AlgorithmParameters v10 = f.this.f100941a.v(d02);
                    v10.init(J.L().o().getEncoded());
                    cipher.init(2, secretKey, v10);
                } else {
                    if (j.i(bVar.J())) {
                        r K2 = r.K(bVar.Q());
                        cipher = f.this.f100941a.e(bVar.J().d0());
                        pBKDF1KeyWithParameters = new PKCS12KeyWithParameters(this.f100942a, K2.J(), K2.L().intValue());
                    } else if (j.j(bVar.J())) {
                        o J2 = o.J(bVar.Q());
                        cipher = f.this.f100941a.e(bVar.J().d0());
                        pBKDF1KeyWithParameters = new PBKDF1KeyWithParameters(this.f100942a, new C0677a(), J2.L(), J2.K().intValue());
                    } else {
                        throw new PEMException("Unknown algorithm: " + bVar.J());
                    }
                    cipher.init(2, pBKDF1KeyWithParameters);
                }
                return new b(bVar, cipher);
            } catch (IOException e10) {
                throw new OperatorCreationException(bVar.J() + " not available: " + e10.getMessage(), e10);
            } catch (GeneralSecurityException e11) {
                throw new OperatorCreationException(bVar.J() + " not available: " + e11.getMessage(), e11);
            }
        }
    }

    public t b(char[] cArr) throws OperatorCreationException {
        return new a(cArr);
    }

    public f c(String str) {
        this.f100941a = new g(str);
        return this;
    }

    public f d(Provider provider) {
        this.f100941a = new org.bouncycastle.jcajce.util.i(provider);
        return this;
    }
}
