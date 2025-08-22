package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    z f96326a;

    private b(z zVar) {
        this.f96326a = zVar;
    }

    public b(byte[] bArr) {
        this((z) new f2(bArr));
    }

    public static b J(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(z.Z(obj));
        }
        return null;
    }

    public z K() {
        return this.f96326a;
    }

    public c0 o() {
        return this.f96326a;
    }
}
