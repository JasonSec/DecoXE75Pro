package org.bouncycastle.asn1.ua;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.field.g;
import org.bouncycastle.util.a;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    BigInteger f97081a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    a f97082b;

    /* renamed from: c  reason: collision with root package name */
    t f97083c;

    /* renamed from: d  reason: collision with root package name */
    z f97084d;

    /* renamed from: e  reason: collision with root package name */
    t f97085e;

    /* renamed from: f  reason: collision with root package name */
    z f97086f;

    private b(f0 f0Var) {
        int i10 = 0;
        if (f0Var.c0(0) instanceof n0) {
            n0 n0Var = (n0) f0Var.c0(0);
            if (!n0Var.o0() || n0Var.n() != 0) {
                throw new IllegalArgumentException("object parse error");
            }
            this.f97081a = t.Z(n0Var.k()).c0();
            i10 = 1;
        }
        this.f97082b = a.J(f0Var.c0(i10));
        int i11 = i10 + 1;
        this.f97083c = t.Z(f0Var.c0(i11));
        int i12 = i11 + 1;
        this.f97084d = z.Z(f0Var.c0(i12));
        int i13 = i12 + 1;
        this.f97085e = t.Z(f0Var.c0(i13));
        this.f97086f = z.Z(f0Var.c0(i13 + 1));
    }

    public b(g0 g0Var) {
        a aVar;
        e a10 = g0Var.a();
        if (c.m(a10)) {
            int[] b10 = ((g) a10.u()).e().b();
            if (b10.length == 3) {
                aVar = new a(b10[2], b10[1]);
            } else if (b10.length == 5) {
                aVar = new a(b10[4], b10[1], b10[2], b10[3]);
            } else {
                throw new IllegalArgumentException("curve must have a trinomial or pentanomial basis");
            }
            this.f97082b = aVar;
            this.f97083c = new t(a10.o().v());
            this.f97084d = new f2(a10.q().e());
            this.f97085e = new t(g0Var.e());
            this.f97086f = new f2(e.b(g0Var.b()));
            return;
        }
        throw new IllegalArgumentException("only binary domain is possible");
    }

    public static b S(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(f0.a0(obj));
        }
        return null;
    }

    public BigInteger J() {
        return this.f97083c.c0();
    }

    public byte[] K() {
        return a.p(this.f97084d.b0());
    }

    public a L() {
        return this.f97082b;
    }

    public byte[] Q() {
        return a.p(this.f97086f.b0());
    }

    public BigInteger T() {
        return this.f97085e.c0();
    }

    public c0 o() {
        i iVar = new i(6);
        if (this.f97081a.compareTo(BigInteger.valueOf(0)) != 0) {
            iVar.a(new n2(true, 0, (h) new t(this.f97081a)));
        }
        iVar.a(this.f97082b);
        iVar.a(this.f97083c);
        iVar.a(this.f97084d);
        iVar.a(this.f97085e);
        iVar.a(this.f97086f);
        return new j2(iVar);
    }
}
