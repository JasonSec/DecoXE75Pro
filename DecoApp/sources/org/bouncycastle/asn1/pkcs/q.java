package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class q extends w {

    /* renamed from: e  reason: collision with root package name */
    private static final b f96785e = new b(s.J5, d2.f96091b);

    /* renamed from: a  reason: collision with root package name */
    private final z f96786a;

    /* renamed from: b  reason: collision with root package name */
    private final t f96787b;

    /* renamed from: c  reason: collision with root package name */
    private final t f96788c;

    /* renamed from: d  reason: collision with root package name */
    private final b f96789d;

    private q(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96786a = (z) d02.nextElement();
        this.f96787b = (t) d02.nextElement();
        if (d02.hasMoreElements()) {
            Object nextElement = d02.nextElement();
            if (nextElement instanceof t) {
                this.f96788c = t.Z(nextElement);
                nextElement = d02.hasMoreElements() ? d02.nextElement() : null;
            } else {
                this.f96788c = null;
            }
            if (nextElement != null) {
                this.f96789d = b.K(nextElement);
                return;
            }
        } else {
            this.f96788c = null;
        }
        this.f96789d = null;
    }

    public q(byte[] bArr, int i10) {
        this(bArr, i10, 0);
    }

    public q(byte[] bArr, int i10, int i11) {
        this(bArr, i10, i11, (b) null);
    }

    public q(byte[] bArr, int i10, int i11, b bVar) {
        this.f96786a = new f2(a.p(bArr));
        this.f96787b = new t((long) i10);
        this.f96788c = i11 > 0 ? new t((long) i11) : null;
        this.f96789d = bVar;
    }

    public q(byte[] bArr, int i10, b bVar) {
        this(bArr, i10, 0, bVar);
    }

    public static q J(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(f0.a0(obj));
        }
        return null;
    }

    public BigInteger K() {
        return this.f96787b.c0();
    }

    public BigInteger L() {
        t tVar = this.f96788c;
        if (tVar != null) {
            return tVar.c0();
        }
        return null;
    }

    public b Q() {
        b bVar = this.f96789d;
        return bVar != null ? bVar : f96785e;
    }

    public byte[] S() {
        return this.f96786a.b0();
    }

    public boolean T() {
        b bVar = this.f96789d;
        return bVar == null || bVar.equals(f96785e);
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(this.f96786a);
        iVar.a(this.f96787b);
        t tVar = this.f96788c;
        if (tVar != null) {
            iVar.a(tVar);
        }
        b bVar = this.f96789d;
        if (bVar != null && !bVar.equals(f96785e)) {
            iVar.a(this.f96789d);
        }
        return new j2(iVar);
    }
}
