package org.bouncycastle.pkcs.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.y;
import org.bouncycastle.pkcs.d;

public class c implements d {

    /* renamed from: a  reason: collision with root package name */
    private v f101160a;

    /* renamed from: b  reason: collision with root package name */
    private b f101161b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101162c;

    /* renamed from: d  reason: collision with root package name */
    private int f101163d;

    /* renamed from: e  reason: collision with root package name */
    private int f101164e;

    public c() {
        this(new c0(), new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b));
    }

    public c(v vVar, b bVar) {
        this.f101164e = 1024;
        this.f101160a = vVar;
        this.f101161b = bVar;
        this.f101163d = vVar.e();
    }

    public y a(char[] cArr) {
        if (this.f101162c == null) {
            this.f101162c = new SecureRandom();
        }
        byte[] bArr = new byte[this.f101163d];
        this.f101162c.nextBytes(bArr);
        return g.b(this.f101161b.J(), this.f101160a, new r(bArr, this.f101164e), cArr);
    }

    public b b() {
        return this.f101161b;
    }

    public c c(int i10) {
        this.f101164e = i10;
        return this;
    }
}
