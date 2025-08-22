package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.u1;

public class w extends org.bouncycastle.asn1.w {

    /* renamed from: b  reason: collision with root package name */
    public static final int f100847b = 128;

    /* renamed from: c  reason: collision with root package name */
    public static final int f100848c = 64;

    /* renamed from: a  reason: collision with root package name */
    private final d f100849a;

    public w(int i10) {
        this(new u1(i10));
    }

    public w(u1 u1Var) {
        this.f100849a = u1Var;
    }

    public static w J(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(u1.j0(obj));
        }
        return null;
    }

    public c0 o() {
        return this.f100849a;
    }
}
