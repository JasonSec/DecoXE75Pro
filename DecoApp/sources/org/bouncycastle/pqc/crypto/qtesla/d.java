package org.bouncycastle.pqc.crypto.qtesla;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.y;

public final class d implements org.bouncycastle.crypto.d {

    /* renamed from: g  reason: collision with root package name */
    private int f101660g;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f101661h;

    private byte[] c(int i10) {
        return new byte[g.b(i10)];
    }

    private byte[] d(int i10) {
        return new byte[g.c(i10)];
    }

    public void a(y yVar) {
        c cVar = (c) yVar;
        this.f101661h = cVar.a();
        this.f101660g = cVar.c();
    }

    public c b() {
        byte[] c10 = c(this.f101660g);
        byte[] d10 = d(this.f101660g);
        int i10 = this.f101660g;
        if (i10 == 5) {
            i.l(d10, c10, this.f101661h);
        } else if (i10 == 6) {
            j.m(d10, c10, this.f101661h);
        } else {
            throw new IllegalArgumentException("unknown security category: " + this.f101660g);
        }
        return new c((org.bouncycastle.crypto.params.c) new f(this.f101660g, d10), (org.bouncycastle.crypto.params.c) new e(this.f101660g, c10));
    }
}
