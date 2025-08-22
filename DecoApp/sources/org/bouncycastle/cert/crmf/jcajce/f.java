package org.bouncycastle.cert.crmf.jcajce;

import java.io.InputStream;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.q;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.jcajce.e;
import org.bouncycastle.operator.s;

public class f implements q {

    /* renamed from: a  reason: collision with root package name */
    private PrivateKey f97879a;

    /* renamed from: b  reason: collision with root package name */
    private a f97880b = new a(new c());

    /* renamed from: c  reason: collision with root package name */
    private Provider f97881c = null;

    /* renamed from: d  reason: collision with root package name */
    private String f97882d = null;

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f97883a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f97884b;

        a(b bVar, Cipher cipher) {
            this.f97883a = bVar;
            this.f97884b = cipher;
        }

        public b a() {
            return this.f97883a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f97884b);
        }
    }

    public f(PrivateKey privateKey) {
        this.f97879a = privateKey;
    }

    private Key b(b bVar, b bVar2, byte[] bArr) throws CRMFException {
        try {
            e eVar = new e(bVar, this.f97879a);
            Provider provider = this.f97881c;
            if (provider != null) {
                eVar.f(provider);
            }
            String str = this.f97882d;
            if (str != null) {
                eVar.e(str);
            }
            return new SecretKeySpec((byte[]) eVar.b(bVar2, bArr).b(), bVar2.J().d0());
        } catch (OperatorException e10) {
            throw new CRMFException("key invalid in message: " + e10.getMessage(), e10);
        }
    }

    public s a(b bVar, b bVar2, byte[] bArr) throws CRMFException {
        return new a(bVar2, this.f97880b.d(b(bVar, bVar2, bArr), bVar2));
    }

    public f c(String str) {
        this.f97880b = new a(new g(str));
        this.f97881c = null;
        this.f97882d = str;
        return this;
    }

    public f d(Provider provider) {
        this.f97880b = new a(new i(provider));
        this.f97881c = provider;
        this.f97882d = null;
        return this;
    }
}
