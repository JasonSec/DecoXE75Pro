package org.bouncycastle.pqc.crypto.newhope;

import java.io.IOException;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.util.e;
import org.bouncycastle.crypto.y;
import yo.g;

public class f {

    /* renamed from: a  reason: collision with root package name */
    protected final e.b f101620a;

    /* renamed from: b  reason: collision with root package name */
    protected final SecureRandom f101621b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f101622c = false;

    public static class a extends f {

        /* renamed from: d  reason: collision with root package name */
        private c f101623d;

        /* renamed from: e  reason: collision with root package name */
        private c f101624e = new c();

        public a(org.bouncycastle.asn1.x509.b bVar, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
            super(bVar, bArr, bArr2, secureRandom);
            e eVar = new e();
            eVar.a(new y(secureRandom, 2048));
            c b10 = eVar.b();
            this.f101623d = b10;
            this.f101624e.b(b10.a());
        }

        public e e(byte[] bArr) {
            if (!this.f101622c) {
                this.f101622c = true;
                this.f101620a.b(this.f101624e.a(f.d(bArr)));
                return this.f101620a.a();
            }
            throw new IllegalStateException("builder already used");
        }

        public byte[] f() {
            return f.c((h) this.f101623d.b());
        }

        public f g(byte[] bArr) {
            this.f101620a.c(bArr);
            return this;
        }
    }

    public static class b extends f {
        public b(org.bouncycastle.asn1.x509.b bVar, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
            super(bVar, bArr, bArr2, secureRandom);
        }

        public e e() {
            if (!this.f101622c) {
                this.f101622c = true;
                return this.f101620a.a();
            }
            throw new IllegalStateException("builder already used");
        }

        public byte[] f(byte[] bArr) {
            zo.c a10 = new d(this.f101621b).a(f.d(bArr));
            this.f101620a.b(a10.b());
            return f.c((h) a10.a());
        }

        public f g(byte[] bArr) {
            this.f101620a.c(bArr);
            return this;
        }
    }

    public f(org.bouncycastle.asn1.x509.b bVar, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        this.f101620a = new e.b(bVar, bArr, bArr2);
        this.f101621b = secureRandom;
    }

    /* access modifiers changed from: private */
    public static byte[] c(h hVar) {
        try {
            return new c1(new org.bouncycastle.asn1.x509.b(g.f104527v), hVar.f()).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static h d(byte[] bArr) {
        return new h(c1.L(bArr).T().d0());
    }
}
