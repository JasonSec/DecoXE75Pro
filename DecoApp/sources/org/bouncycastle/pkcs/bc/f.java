package org.bouncycastle.pkcs.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.paddings.d;
import org.bouncycastle.crypto.paddings.e;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.q;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private v f101174a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public h f101175b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public y f101176c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f101177d;

    /* renamed from: e  reason: collision with root package name */
    private int f101178e;

    class a implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f101179a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ char[] f101180b;

        a(r rVar, char[] cArr) {
            this.f101179a = rVar;
            this.f101180b = cArr;
        }

        public b a() {
            return new b(f.this.f101176c, this.f101179a);
        }

        public OutputStream b(OutputStream outputStream) {
            return new org.bouncycastle.crypto.io.b(outputStream, f.this.f101175b);
        }

        public q getKey() {
            return new q(new b(f.this.f101176c, this.f101179a), c0.a(this.f101180b));
        }
    }

    public f(y yVar, org.bouncycastle.crypto.f fVar) {
        this(yVar, fVar, new org.bouncycastle.crypto.digests.c0());
    }

    public f(y yVar, org.bouncycastle.crypto.f fVar, v vVar) {
        this.f101178e = 1024;
        this.f101176c = yVar;
        this.f101175b = new e(fVar, new d());
        this.f101174a = vVar;
    }

    public d0 c(char[] cArr) {
        if (this.f101177d == null) {
            this.f101177d = new SecureRandom();
        }
        byte[] bArr = new byte[20];
        this.f101177d.nextBytes(bArr);
        r rVar = new r(bArr, this.f101178e);
        this.f101175b.f(true, g.a(this.f101176c, this.f101174a, this.f101175b.b(), rVar, cArr));
        return new a(rVar, cArr);
    }

    public f d(int i10) {
        this.f101178e = i10;
        return this;
    }
}
