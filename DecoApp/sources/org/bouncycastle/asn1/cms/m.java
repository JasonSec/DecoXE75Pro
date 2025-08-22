package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;

public class m {

    /* renamed from: a  reason: collision with root package name */
    private t f95937a;

    /* renamed from: b  reason: collision with root package name */
    private b f95938b;

    /* renamed from: c  reason: collision with root package name */
    private o f95939c;

    public m(g0 g0Var) throws IOException {
        this.f95937a = (t) g0Var.readObject();
        this.f95938b = b.K(g0Var.readObject().o());
        this.f95939c = new o((g0) g0Var.readObject());
    }

    public b a() {
        return this.f95938b;
    }

    public o b() {
        return this.f95939c;
    }

    public t c() {
        return this.f95937a;
    }
}
