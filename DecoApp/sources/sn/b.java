package sn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private final a f98255a;

    /* renamed from: b  reason: collision with root package name */
    private final f0 f98256b;

    private b(f0 f0Var) {
        this.f98256b = f0Var;
        this.f98255a = a.L(f0Var.c0(0));
    }

    public static b J(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public a K() {
        return this.f98255a;
    }

    public d L() {
        return d.b0(this.f98256b.c0(2));
    }

    public org.bouncycastle.asn1.x509.b Q() {
        return org.bouncycastle.asn1.x509.b.K(this.f98256b.c0(1));
    }

    public c0 o() {
        return this.f98256b;
    }
}
