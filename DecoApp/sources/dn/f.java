package dn;

import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.asn1.z1;
import org.bouncycastle.util.a;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f87610a;

    /* renamed from: b  reason: collision with root package name */
    private final String f87611b;

    /* renamed from: c  reason: collision with root package name */
    private final o f87612c;

    /* renamed from: d  reason: collision with root package name */
    private final o f87613d;

    /* renamed from: e  reason: collision with root package name */
    private final z f87614e;

    /* renamed from: f  reason: collision with root package name */
    private final String f87615f;

    public f(BigInteger bigInteger, String str, Date date, Date date2, byte[] bArr, String str2) {
        this.f87610a = bigInteger;
        this.f87611b = str;
        this.f87612c = new z1(date);
        this.f87613d = new z1(date2);
        this.f87614e = new f2(a.p(bArr));
        this.f87615f = str2;
    }

    private f(f0 f0Var) {
        this.f87610a = t.Z(f0Var.c0(0)).c0();
        this.f87611b = r0.Z(f0Var.c0(1)).getString();
        this.f87612c = o.d0(f0Var.c0(2));
        this.f87613d = o.d0(f0Var.c0(3));
        this.f87614e = z.Z(f0Var.c0(4));
        this.f87615f = f0Var.size() == 6 ? r0.Z(f0Var.c0(5)).getString() : null;
    }

    public static f S(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public String J() {
        return this.f87615f;
    }

    public o K() {
        return this.f87612c;
    }

    public byte[] L() {
        return a.p(this.f87614e.b0());
    }

    public String Q() {
        return this.f87611b;
    }

    public o T() {
        return this.f87613d;
    }

    public BigInteger V() {
        return this.f87610a;
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(new t(this.f87610a));
        iVar.a(new p2(this.f87611b));
        iVar.a(this.f87612c);
        iVar.a(this.f87613d);
        iVar.a(this.f87614e);
        if (this.f87615f != null) {
            iVar.a(new p2(this.f87615f));
        }
        return new j2(iVar);
    }
}
