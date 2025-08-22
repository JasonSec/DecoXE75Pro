package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z f100586a;

    /* renamed from: b  reason: collision with root package name */
    private final z f100587b;

    private b0(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f100586a = z.Z(f0Var.c0(0));
            this.f100587b = z.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("sequence not length 2");
    }

    public static b0 J(Object obj) {
        if (obj instanceof b0) {
            return (b0) obj;
        }
        if (obj != null) {
            return new b0(f0.a0(obj));
        }
        return null;
    }

    public z K() {
        return this.f100587b;
    }

    public z L() {
        return this.f100586a;
    }

    public c0 o() {
        return i2.e(this.f100586a, this.f100587b);
    }
}
