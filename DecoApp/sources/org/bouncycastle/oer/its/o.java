package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class o extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f100751c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f100752d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f100753e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f100754f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f100755g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f100756h = 5;

    /* renamed from: i  reason: collision with root package name */
    public static final int f100757i = 6;

    /* renamed from: a  reason: collision with root package name */
    private final int f100758a;

    /* renamed from: b  reason: collision with root package name */
    private final int f100759b;

    public o(int i10, int i11) {
        this.f100758a = i10;
        this.f100759b = i11;
    }

    public static o J(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        n0 k02 = n0.k0(obj);
        int n10 = k02.n();
        switch (n10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                try {
                    return new o(n10, t.Z(k02.m0()).c0().intValue());
                } catch (Exception e10) {
                    throw new IllegalStateException(e10.getMessage(), e10);
                }
            default:
                throw new IllegalArgumentException("invalid choice value " + n10);
        }
    }

    public int K() {
        return this.f100758a;
    }

    public int L() {
        return this.f100759b;
    }

    public c0 o() {
        return new n2(this.f100758a, new t((long) this.f100759b));
    }
}
