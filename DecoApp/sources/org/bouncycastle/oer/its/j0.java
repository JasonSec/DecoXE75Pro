package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class j0 extends w implements g, j1 {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100701c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100702d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100703e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100704f = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f100705a;

    /* renamed from: b  reason: collision with root package name */
    private h f100706b;

    public j0(int i10, h hVar) {
        this.f100705a = i10;
        this.f100706b = hVar;
    }

    public static j0 J(Object obj) {
        if (obj instanceof j0) {
            return (j0) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        c0 m02 = k02.m0();
        if (n10 == 0) {
            return new j0(n10, m.L(m02));
        }
        if (n10 == 1) {
            return new j0(n10, l.L(m02));
        }
        if (n10 == 2) {
            return new j0(n10, i1.J(m02));
        }
        if (n10 == 3) {
            return new j0(n10, z.Z(m02));
        }
        throw new IllegalArgumentException("unknown choice " + n10);
    }

    public c0 o() {
        return new n2(this.f100705a, (w) this.f100706b).o();
    }
}
