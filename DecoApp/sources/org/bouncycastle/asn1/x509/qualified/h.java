package org.bouncycastle.asn1.x509.qualified;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class h extends w implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final int f97498b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97499c = 1;

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.h f97500a;

    public h(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f97500a = new t((long) i10);
            return;
        }
        throw new IllegalArgumentException("unknow PredefinedBiometricType : " + i10);
    }

    public h(y yVar) {
        this.f97500a = yVar;
    }

    public static h K(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (obj instanceof t) {
            return new h(t.Z(obj).i0());
        }
        if (obj instanceof y) {
            return new h(y.e0(obj));
        }
        throw new IllegalArgumentException("unknown object in getInstance");
    }

    public y J() {
        return (y) this.f97500a;
    }

    public int L() {
        return ((t) this.f97500a).i0();
    }

    public boolean Q() {
        return this.f97500a instanceof t;
    }

    public c0 o() {
        return this.f97500a.o();
    }
}
