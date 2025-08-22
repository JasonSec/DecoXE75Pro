package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class a0 extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final int f95655b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f95656c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f95657d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f95658e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f95659f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f95660g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f95661h = 6;

    /* renamed from: i  reason: collision with root package name */
    public static final a0 f95662i = new a0(0);

    /* renamed from: j  reason: collision with root package name */
    public static final a0 f95663j = new a0(1);

    /* renamed from: k  reason: collision with root package name */
    public static final a0 f95664k = new a0(2);

    /* renamed from: l  reason: collision with root package name */
    public static final a0 f95665l = new a0(3);

    /* renamed from: m  reason: collision with root package name */
    public static final a0 f95666m = new a0(4);

    /* renamed from: n  reason: collision with root package name */
    public static final a0 f95667n = new a0(5);

    /* renamed from: o  reason: collision with root package name */
    public static final a0 f95668o = new a0(6);

    /* renamed from: a  reason: collision with root package name */
    private t f95669a;

    private a0(int i10) {
        this(new t((long) i10));
    }

    private a0(t tVar) {
        this.f95669a = tVar;
    }

    public static a0 J(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        if (obj != null) {
            return new a0(t.Z(obj));
        }
        return null;
    }

    public BigInteger K() {
        return this.f95669a.c0();
    }

    public c0 o() {
        return this.f95669a;
    }
}
