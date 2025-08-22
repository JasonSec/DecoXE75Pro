package org.bouncycastle.operator.jcajce;

import java.io.InputStream;
import java.security.Provider;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.spec.j;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.s;
import org.bouncycastle.operator.t;

public class h {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d f101115a = new c();

    class a implements t {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Cipher f101116a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public b f101117b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f101118c;

        /* renamed from: org.bouncycastle.operator.jcajce.h$a$a  reason: collision with other inner class name */
        class C0683a implements s {
            C0683a() {
            }

            public b a() {
                return a.this.f101117b;
            }

            public InputStream b(InputStream inputStream) {
                return new org.bouncycastle.jcajce.io.a(inputStream, a.this.f101116a);
            }
        }

        a(byte[] bArr) {
            this.f101118c = bArr;
        }

        public s a(b bVar) throws OperatorCreationException {
            Cipher cipher;
            AlgorithmParameterSpec jVar;
            this.f101117b = bVar;
            y J = bVar.J();
            try {
                this.f101116a = h.this.f101115a.e(J.d0());
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f101118c, J.d0());
                org.bouncycastle.asn1.h Q = bVar.Q();
                if (Q instanceof z) {
                    cipher = this.f101116a;
                    jVar = new IvParameterSpec(z.Z(Q).b0());
                } else {
                    org.bouncycastle.asn1.cryptopro.d L = org.bouncycastle.asn1.cryptopro.d.L(Q);
                    cipher = this.f101116a;
                    jVar = new j(L.J(), L.K());
                }
                cipher.init(2, secretKeySpec, jVar);
                return new C0683a();
            } catch (Exception e10) {
                throw new OperatorCreationException("unable to create InputDecryptor: " + e10.getMessage(), e10);
            }
        }
    }

    public t b(byte[] bArr) {
        return new a(org.bouncycastle.util.a.p(bArr));
    }

    public h c(String str) {
        this.f101115a = new g(str);
        return this;
    }

    public h d(Provider provider) {
        this.f101115a = new i(provider);
        return this;
    }
}
