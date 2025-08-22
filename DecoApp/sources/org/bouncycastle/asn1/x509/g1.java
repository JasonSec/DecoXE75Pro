package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class g1 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f97304c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97305d = 1;

    /* renamed from: a  reason: collision with root package name */
    private b0 f97306a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f97307b;

    public g1(int i10, b0 b0Var) {
        this(new n2(i10, b0Var));
    }

    private g1(n0 n0Var) {
        int n10 = n0Var.n();
        if (n10 == 0) {
            this.f97306a = b0.L(n0Var, true);
        } else if (n10 == 1) {
            this.f97307b = b0.L(n0Var, true);
        } else {
            throw new IllegalArgumentException("unknown tag: " + n0Var.n());
        }
    }

    public static g1 J(Object obj) {
        if (obj == null || (obj instanceof g1)) {
            return (g1) obj;
        }
        if (obj instanceof n0) {
            return new g1((n0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass());
    }

    public b0 K() {
        return this.f97307b;
    }

    public b0 L() {
        return this.f97306a;
    }

    public c0 o() {
        b0 b0Var = this.f97306a;
        return b0Var != null ? new n2(true, 0, (h) b0Var) : new n2(true, 1, (h) this.f97307b);
    }
}
