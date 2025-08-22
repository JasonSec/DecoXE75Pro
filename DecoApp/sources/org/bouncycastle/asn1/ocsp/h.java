package org.bouncycastle.asn1.ocsp;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final int f96653b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f96654c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f96655d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f96656e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f96657f = 5;

    /* renamed from: g  reason: collision with root package name */
    public static final int f96658g = 6;

    /* renamed from: a  reason: collision with root package name */
    private k f96659a;

    public h(int i10) {
        this(new k(i10));
    }

    private h(k kVar) {
        this.f96659a = kVar;
    }

    public static h J(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(k.Z(obj));
        }
        return null;
    }

    public int K() {
        return this.f96659a.e0();
    }

    public BigInteger L() {
        return this.f96659a.b0();
    }

    public c0 o() {
        return this.f96659a;
    }
}
