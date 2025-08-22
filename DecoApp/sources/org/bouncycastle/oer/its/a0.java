package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class a0 extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100563c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100564d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100565e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100566f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f100567g = 4;

    /* renamed from: a  reason: collision with root package name */
    private int f100568a;

    /* renamed from: b  reason: collision with root package name */
    private h f100569b;

    public a0(int i10, h hVar) {
        this.f100568a = i10;
        this.f100569b = hVar;
    }

    public static a0 K(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        if (n10 == 0) {
            return new a0(n10, i.K(k02.m0()));
        }
        if (n10 == 1) {
            return new a0(n10, r1.J(k02.m0()));
        }
        if (n10 == 2) {
            return new a0(n10, x0.J(k02.m0()));
        }
        if (n10 == 3) {
            return new a0(n10, l1.K(k02.m0()));
        }
        if (n10 == 4) {
            return new a0(n10, z.Z(k02.m0()));
        }
        throw new IllegalStateException("unknown region choice " + n10);
    }

    public int J() {
        return this.f100568a;
    }

    public h L() {
        return this.f100569b;
    }

    public c0 o() {
        return new n2(this.f100568a, this.f100569b);
    }
}
