package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;

public class r {

    /* renamed from: a  reason: collision with root package name */
    private y f95960a;

    /* renamed from: b  reason: collision with root package name */
    private b f95961b;

    /* renamed from: c  reason: collision with root package name */
    private o0 f95962c;

    public r(g0 g0Var) throws IOException {
        this.f95960a = (y) g0Var.readObject();
        this.f95961b = b.K(g0Var.readObject().o());
        this.f95962c = (o0) g0Var.readObject();
    }

    public b a() {
        return this.f95961b;
    }

    public y b() {
        return this.f95960a;
    }

    public h c(int i10) throws IOException {
        return v0.p(this.f95962c, 0, false, i10);
    }
}
