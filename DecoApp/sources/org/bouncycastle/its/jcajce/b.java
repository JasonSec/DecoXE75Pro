package org.bouncycastle.its.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import oo.c;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.oer.its.e1;
import org.bouncycastle.oer.its.k2;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.o;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.its.a f16398a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f16399b;

    /* renamed from: c  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f16400c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final ECPublicKey f16401d;

    /* renamed from: e  reason: collision with root package name */
    private final int f16402e;

    /* renamed from: f  reason: collision with root package name */
    private d f16403f;

    class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OutputStream f16404a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o f16405b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Signature f16406c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ byte[] f16407d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ byte[] f16408e;

        a(OutputStream outputStream, o oVar, Signature signature, byte[] bArr, byte[] bArr2) {
            this.f16404a = outputStream;
            this.f16405b = oVar;
            this.f16406c = signature;
            this.f16407d = bArr;
            this.f16408e = bArr2;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return null;
        }

        public OutputStream getOutputStream() {
            return this.f16404a;
        }

        public boolean verify(byte[] bArr) {
            byte[] c10 = this.f16405b.c();
            try {
                this.f16406c.initVerify(b.this.f16401d);
                this.f16406c.update(c10);
                byte[] bArr2 = this.f16407d;
                if (bArr2 == null || !org.bouncycastle.util.a.g(c10, bArr2)) {
                    this.f16406c.update(this.f16408e);
                } else {
                    this.f16406c.update(this.f16405b.c());
                }
                return this.f16406c.verify(bArr);
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
    }

    /* renamed from: org.bouncycastle.its.jcajce.b$b  reason: collision with other inner class name */
    public static class C0176b {

        /* renamed from: a  reason: collision with root package name */
        private d f16410a = new org.bouncycastle.jcajce.util.c();

        public b a(org.bouncycastle.its.a aVar) {
            return new b(aVar, this.f16410a, (a) null);
        }

        public C0176b b(String str) {
            this.f16410a = new org.bouncycastle.jcajce.util.g(str);
            return this;
        }

        public C0176b c(Provider provider) {
            this.f16410a = new i(provider);
            return this;
        }
    }

    private b(org.bouncycastle.its.a aVar, d dVar) {
        org.bouncycastle.asn1.x509.b bVar;
        this.f16398a = aVar;
        this.f16403f = dVar;
        try {
            this.f16399b = aVar.getEncoded();
            k2 n02 = aVar.e().b().S().n0();
            if (n02.Q() instanceof e1) {
                e1 Q = e1.Q(n02.Q());
                this.f16402e = Q.K();
                int K = Q.K();
                if (K == 0) {
                    bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96586c);
                } else if (K == 1) {
                    bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96586c);
                } else if (K == 3) {
                    bVar = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.nist.d.f96588d);
                } else {
                    throw new IllegalArgumentException("unknown key type");
                }
                this.f16400c = bVar;
                this.f16401d = (ECPublicKey) new e(Q, dVar).c();
                return;
            }
            throw new IllegalArgumentException("not public verification key");
        } catch (IOException e10) {
            throw new IllegalStateException("unable to extract parent data: " + e10.getMessage());
        }
    }

    /* synthetic */ b(org.bouncycastle.its.a aVar, d dVar, a aVar2) {
        this(aVar, dVar);
    }

    public org.bouncycastle.its.a b() {
        return this.f16398a;
    }

    public boolean c() {
        return this.f16398a != null;
    }

    public g get(int i10) throws OperatorCreationException {
        byte[] bArr;
        d dVar;
        String str;
        if (this.f16402e == i10) {
            try {
                o a10 = new org.bouncycastle.operator.jcajce.d().c(this.f16403f).b().a(this.f16400c);
                try {
                    OutputStream outputStream = a10.getOutputStream();
                    byte[] bArr2 = this.f16399b;
                    outputStream.write(bArr2, 0, bArr2.length);
                    byte[] c10 = a10.c();
                    if (this.f16398a.a().S()) {
                        byte[] a11 = org.bouncycastle.oer.b.a(this.f16398a.e().b().S(), wo.a.L);
                        outputStream.write(a11, 0, a11.length);
                        bArr = a10.c();
                    } else {
                        bArr = null;
                    }
                    byte[] bArr3 = bArr;
                    int i11 = this.f16402e;
                    if (i11 == 0 || i11 == 1) {
                        dVar = this.f16403f;
                        str = "SHA256withECDSA";
                    } else if (i11 == 3) {
                        dVar = this.f16403f;
                        str = "SHA384withECDSA";
                    } else {
                        throw new IllegalArgumentException("choice " + this.f16402e + " not supported");
                    }
                    return new a(outputStream, a10, dVar.a(str), bArr3, c10);
                } catch (Exception e10) {
                    throw new IllegalStateException(e10.getMessage(), e10);
                }
            } catch (Exception e11) {
                throw new IllegalStateException(e11.getMessage(), e11);
            }
        } else {
            throw new OperatorCreationException("wrong verifier for algorithm: " + i10);
        }
    }
}
