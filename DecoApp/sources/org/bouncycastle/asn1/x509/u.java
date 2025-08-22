package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.s2;
import org.bouncycastle.asn1.t1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x0;

public class u extends w implements g {

    /* renamed from: c  reason: collision with root package name */
    public static final int f97542c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97543d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97544e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97545f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97546g = 200;

    /* renamed from: a  reason: collision with root package name */
    int f97547a;

    /* renamed from: b  reason: collision with root package name */
    k0 f97548b;

    public u(int i10, String str) {
        str = str.length() > 200 ? str.substring(0, 200) : str;
        this.f97547a = i10;
        this.f97548b = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? new p2(str) : new s2(str) : new p2(str) : new t1(str) : new c2(str);
    }

    public u(String str) {
        str = str.length() > 200 ? str.substring(0, 200) : str;
        this.f97547a = 2;
        this.f97548b = new p2(str);
    }

    private u(k0 k0Var) {
        int i10;
        this.f97548b = k0Var;
        if (k0Var instanceof r0) {
            i10 = 2;
        } else if (k0Var instanceof c) {
            i10 = 1;
        } else if (k0Var instanceof r) {
            i10 = 0;
        } else if (k0Var instanceof x0) {
            i10 = 3;
        } else {
            throw new IllegalArgumentException("unknown STRING type in DisplayText");
        }
        this.f97547a = i10;
    }

    public static u J(Object obj) {
        if (obj instanceof k0) {
            return new u((k0) obj);
        }
        if (obj == null || (obj instanceof u)) {
            return (u) obj;
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static u K(n0 n0Var, boolean z10) {
        return J(n0Var.m0());
    }

    public String getString() {
        return this.f97548b.getString();
    }

    public c0 o() {
        return (c0) this.f97548b;
    }
}
