package org.bouncycastle.asn1.ua;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.math.ec.i;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private z f97096a;

    private f(z zVar) {
        this.f97096a = zVar;
    }

    public f(i iVar) {
        this.f97096a = new f2(e.b(iVar));
    }

    public static f J(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(z.Z(obj));
        }
        return null;
    }

    public c0 o() {
        return this.f97096a;
    }
}
