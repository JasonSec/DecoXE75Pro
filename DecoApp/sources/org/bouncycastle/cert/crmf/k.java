package org.bouncycastle.cert.crmf;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.cmp.c;
import org.bouncycastle.asn1.cmp.r;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.RuntimeOperatorException;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;
import org.bouncycastle.util.Strings;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private b f97898a;

    /* renamed from: b  reason: collision with root package name */
    private int f97899b;

    /* renamed from: c  reason: collision with root package name */
    private b f97900c;

    /* renamed from: d  reason: collision with root package name */
    private int f97901d;

    /* renamed from: e  reason: collision with root package name */
    private SecureRandom f97902e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public n f97903f;

    /* renamed from: g  reason: collision with root package name */
    private r f97904g;

    /* renamed from: h  reason: collision with root package name */
    private int f97905h;

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        ByteArrayOutputStream f97906a = new ByteArrayOutputStream();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ r f97907b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f97908c;

        a(r rVar, byte[] bArr) {
            this.f97907b = rVar;
            this.f97908c = bArr;
        }

        public b a() {
            return new b(c.f95676a, this.f97907b);
        }

        public q getKey() {
            return new q(a(), this.f97908c);
        }

        public byte[] getMac() {
            try {
                return k.this.f97903f.b(this.f97908c, this.f97906a.toByteArray());
            } catch (CRMFException e10) {
                throw new RuntimeOperatorException("exception calculating mac: " + e10.getMessage(), e10);
            }
        }

        public OutputStream getOutputStream() {
            return this.f97906a;
        }
    }

    private k(b bVar, int i10, b bVar2, n nVar) {
        this.f97901d = 20;
        this.f97898a = bVar;
        this.f97899b = i10;
        this.f97900c = bVar2;
        this.f97903f = nVar;
    }

    public k(n nVar) {
        this(new b(org.bouncycastle.asn1.oiw.b.f96700i), 1000, new b(ln.a.f93012o, d2.f96091b), nVar);
    }

    public k(n nVar, int i10) {
        this.f97901d = 20;
        this.f97905h = i10;
        this.f97903f = nVar;
    }

    private void c(int i10) {
        int i11 = this.f97905h;
        if (i11 > 0 && i10 > i11) {
            throw new IllegalArgumentException("iteration count exceeds limit (" + i10 + " > " + this.f97905h + ")");
        }
    }

    private y d(r rVar, char[] cArr) throws CRMFException {
        byte[] n10 = Strings.n(cArr);
        byte[] b02 = rVar.S().b0();
        byte[] bArr = new byte[(n10.length + b02.length)];
        System.arraycopy(n10, 0, bArr, 0, n10.length);
        System.arraycopy(b02, 0, bArr, n10.length, b02.length);
        this.f97903f.c(rVar.Q(), rVar.L());
        int i02 = rVar.K().i0();
        do {
            bArr = this.f97903f.a(bArr);
            i02--;
        } while (i02 > 0);
        return new a(rVar, bArr);
    }

    public y b(char[] cArr) throws CRMFException {
        r rVar = this.f97904g;
        if (rVar != null) {
            return d(rVar, cArr);
        }
        byte[] bArr = new byte[this.f97901d];
        if (this.f97902e == null) {
            this.f97902e = new SecureRandom();
        }
        this.f97902e.nextBytes(bArr);
        return d(new r(bArr, this.f97898a, this.f97899b, this.f97900c), cArr);
    }

    public k e(int i10) {
        if (i10 >= 100) {
            c(i10);
            this.f97899b = i10;
            return this;
        }
        throw new IllegalArgumentException("iteration count must be at least 100");
    }

    public k f(r rVar) {
        c(rVar.K().i0());
        this.f97904g = rVar;
        return this;
    }

    public k g(int i10) {
        if (i10 >= 8) {
            this.f97901d = i10;
            return this;
        }
        throw new IllegalArgumentException("salt length must be at least 8 bytes");
    }

    public k h(SecureRandom secureRandom) {
        this.f97902e = secureRandom;
        return this;
    }
}
