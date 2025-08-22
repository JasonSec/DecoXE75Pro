package org.bouncycastle.oer.its;

import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.w;

public class c0 extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final c0 f100594b = new c0(0);

    /* renamed from: c  reason: collision with root package name */
    public static final c0 f100595c = new c0(1);

    /* renamed from: d  reason: collision with root package name */
    public static final c0 f100596d = new c0(2);

    /* renamed from: a  reason: collision with root package name */
    private final k f100597a;

    protected c0(int i10) {
        this.f100597a = new k(i10);
    }

    private c0(k kVar) {
        this.f100597a = kVar;
    }

    public static c0 J(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof c0 ? (c0) obj : new c0(k.Z(obj));
    }

    public org.bouncycastle.asn1.c0 o() {
        return this.f100597a;
    }
}
