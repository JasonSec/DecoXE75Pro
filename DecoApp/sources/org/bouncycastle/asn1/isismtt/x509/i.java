package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96486a;

    public i(String str) {
        this.f96486a = new b(str);
    }

    private i(b bVar) {
        this.f96486a = bVar;
    }

    public static i J(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(b.J(obj));
        }
        return null;
    }

    public b K() {
        return this.f96486a;
    }

    public c0 o() {
        return this.f96486a.o();
    }
}
