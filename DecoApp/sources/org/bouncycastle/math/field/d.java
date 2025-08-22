package org.bouncycastle.math.field;

import org.bouncycastle.util.a;

class d implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final int[] f100419a;

    d(int[] iArr) {
        this.f100419a = a.s(iArr);
    }

    public int a() {
        int[] iArr = this.f100419a;
        return iArr[iArr.length - 1];
    }

    public int[] b() {
        return a.s(this.f100419a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        return a.i(this.f100419a, ((d) obj).f100419a);
    }

    public int hashCode() {
        return a.v0(this.f100419a);
    }
}
