package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.y;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private y f95945a;

    /* renamed from: b  reason: collision with root package name */
    private o0 f95946b;

    public o(g0 g0Var) throws IOException {
        this.f95945a = (y) g0Var.readObject();
        this.f95946b = (o0) g0Var.readObject();
    }

    public h a(int i10) throws IOException {
        o0 o0Var = this.f95946b;
        if (o0Var != null) {
            return v0.s(o0Var, 0);
        }
        return null;
    }

    public y b() {
        return this.f95945a;
    }
}
