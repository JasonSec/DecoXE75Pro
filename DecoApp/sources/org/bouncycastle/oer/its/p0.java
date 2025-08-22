package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class p0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final i0 f100762a;

    /* renamed from: b  reason: collision with root package name */
    private final q0 f100763b;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f100764c;

    private p0(f0 f0Var) {
        if (f0Var.size() == 2 || f0Var.size() == 3) {
            this.f100762a = i0.J(f0Var.c0(2));
            this.f100763b = q0.f0(f0Var.c0(2));
            this.f100764c = b0.J(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("sequence must be size 2 or 3");
    }

    public static p0 J(Object obj) {
        if (obj instanceof p0) {
            return (p0) obj;
        }
        if (obj != null) {
            return new p0(f0.a0(obj));
        }
        return null;
    }

    public c0 o() {
        return new j2(new i());
    }
}
