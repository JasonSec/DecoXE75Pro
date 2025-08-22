package org.bouncycastle.asn1.icao;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96432a;

    /* renamed from: b  reason: collision with root package name */
    z f96433b;

    public b(int i10, z zVar) {
        this.f96432a = new t((long) i10);
        this.f96433b = zVar;
    }

    private b(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96432a = t.Z(d02.nextElement());
        this.f96433b = z.Z(d02.nextElement());
    }

    public static b L(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public z J() {
        return this.f96433b;
    }

    public int K() {
        return this.f96432a.i0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96432a);
        iVar.a(this.f96433b);
        return new j2(iVar);
    }
}
