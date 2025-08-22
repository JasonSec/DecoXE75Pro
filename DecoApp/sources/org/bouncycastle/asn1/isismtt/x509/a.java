package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96441a;

    public a(String str) {
        this(new b(str));
    }

    private a(b bVar) {
        this.f96441a = bVar;
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(b.J(obj));
        }
        return null;
    }

    public b J() {
        return this.f96441a;
    }

    public c0 o() {
        return this.f96441a.o();
    }
}
