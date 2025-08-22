package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.cms.g0;

public class g extends a0 {
    protected d A = null;
    protected g0 B;

    /* renamed from: y  reason: collision with root package name */
    final List f21889y = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    protected d f21890z = null;

    protected g() {
    }

    public void a(w1 w1Var) {
        this.f21889y.add(w1Var);
    }

    public void b(n1 n1Var) {
        this.B = n1Var.c();
    }

    public void d(d dVar) {
        this.f21890z = dVar;
    }

    public void e(d dVar) {
        this.A = dVar;
    }
}
