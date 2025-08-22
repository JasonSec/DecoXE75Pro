package org.bouncycastle.asn1.ua;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f97077a;

    /* renamed from: b  reason: collision with root package name */
    private int f97078b;

    /* renamed from: c  reason: collision with root package name */
    private int f97079c;

    /* renamed from: d  reason: collision with root package name */
    private int f97080d;

    public a(int i10, int i11) {
        this(i10, i11, 0, 0);
    }

    public a(int i10, int i11, int i12, int i13) {
        this.f97077a = i10;
        this.f97078b = i11;
        this.f97079c = i12;
        this.f97080d = i13;
    }

    private a(f0 f0Var) {
        this.f97077a = t.Z(f0Var.c0(0)).g0();
        if (f0Var.c0(1) instanceof t) {
            this.f97078b = ((t) f0Var.c0(1)).g0();
        } else if (f0Var.c0(1) instanceof f0) {
            f0 a02 = f0.a0(f0Var.c0(1));
            this.f97078b = t.Z(a02.c0(0)).g0();
            this.f97079c = t.Z(a02.c0(1)).g0();
            this.f97080d = t.Z(a02.c0(2)).g0();
        } else {
            throw new IllegalArgumentException("object parse error");
        }
    }

    public static a J(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public int K() {
        return this.f97078b;
    }

    public int L() {
        return this.f97079c;
    }

    public int Q() {
        return this.f97080d;
    }

    public int S() {
        return this.f97077a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new t((long) this.f97077a));
        if (this.f97079c == 0) {
            iVar.a(new t((long) this.f97078b));
        } else {
            i iVar2 = new i(3);
            iVar2.a(new t((long) this.f97078b));
            iVar2.a(new t((long) this.f97079c));
            iVar2.a(new t((long) this.f97080d));
            iVar.a(new j2(iVar2));
        }
        return new j2(iVar);
    }
}
