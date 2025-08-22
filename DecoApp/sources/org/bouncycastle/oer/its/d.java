package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private final z f100607a;

    /* renamed from: b  reason: collision with root package name */
    private final z f100608b;

    public d(z zVar, z zVar2) {
        this.f100607a = zVar;
        this.f100608b = zVar2;
    }

    public static d J(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj == null) {
            return null;
        }
        f0 a02 = f0.a0(obj);
        return new d(z.Z(a02.c0(0)), z.Z(a02.c0(1)));
    }

    public z K() {
        return this.f100608b;
    }

    public z L() {
        return this.f100607a;
    }

    public c0 o() {
        return i2.e(this.f100607a, this.f100608b);
    }
}
