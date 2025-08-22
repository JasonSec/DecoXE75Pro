package org.bouncycastle.crypto.agreement;

import org.bouncycastle.crypto.d0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.r2;
import org.bouncycastle.crypto.params.s2;

public class o implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f34125a;

    /* renamed from: b  reason: collision with root package name */
    private r2 f34126b;

    public o(d0 d0Var) {
        this.f34125a = d0Var;
    }

    public void a(k kVar) {
        this.f34126b = (r2) kVar;
    }

    public void b(k kVar, byte[] bArr, int i10) {
        s2 s2Var = (s2) kVar;
        this.f34125a.a(this.f34126b.a());
        this.f34125a.b(s2Var.a(), bArr, i10);
        this.f34125a.a(this.f34126b.c());
        this.f34125a.b(s2Var.b(), bArr, i10 + this.f34125a.c());
    }

    public int c() {
        return this.f34125a.c() * 2;
    }
}
