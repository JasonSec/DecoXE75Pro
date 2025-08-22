package org.bouncycastle.asn1.x500;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.style.c;
import org.bouncycastle.asn1.y;

public class d extends w implements g {

    /* renamed from: f  reason: collision with root package name */
    private static f f97144f = c.Q;

    /* renamed from: a  reason: collision with root package name */
    private boolean f97145a;

    /* renamed from: b  reason: collision with root package name */
    private int f97146b;

    /* renamed from: c  reason: collision with root package name */
    private f f97147c;

    /* renamed from: d  reason: collision with root package name */
    private c[] f97148d;

    /* renamed from: e  reason: collision with root package name */
    private j2 f97149e;

    public d(String str) {
        this(f97144f, str);
    }

    private d(f0 f0Var) {
        this(f97144f, f0Var);
    }

    public d(f fVar, String str) {
        this(fVar.b(str));
        this.f97147c = fVar;
    }

    private d(f fVar, f0 f0Var) {
        this.f97147c = fVar;
        this.f97148d = new c[f0Var.size()];
        Enumeration d02 = f0Var.d0();
        boolean z10 = true;
        int i10 = 0;
        while (d02.hasMoreElements()) {
            Object nextElement = d02.nextElement();
            c Q = c.Q(nextElement);
            z10 &= Q == nextElement;
            this.f97148d[i10] = Q;
            i10++;
        }
        this.f97149e = z10 ? j2.l0(f0Var) : new j2((h[]) this.f97148d);
    }

    public d(f fVar, d dVar) {
        this.f97147c = fVar;
        this.f97148d = dVar.f97148d;
        this.f97149e = dVar.f97149e;
    }

    public d(f fVar, c[] cVarArr) {
        this.f97147c = fVar;
        this.f97148d = (c[]) cVarArr.clone();
        this.f97149e = new j2((h[]) this.f97148d);
    }

    public d(c[] cVarArr) {
        this(f97144f, cVarArr);
    }

    public static f K() {
        return f97144f;
    }

    public static d L(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public static d Q(n0 n0Var, boolean z10) {
        return L(f0.b0(n0Var, true));
    }

    public static d S(f fVar, Object obj) {
        if (obj instanceof d) {
            return new d(fVar, (d) obj);
        }
        if (obj != null) {
            return new d(fVar, f0.a0(obj));
        }
        return null;
    }

    public static void W(f fVar) {
        if (fVar != null) {
            f97144f = fVar;
            return;
        }
        throw new NullPointerException("cannot set style to null");
    }

    public y[] J() {
        int i10 = 0;
        for (c size : this.f97148d) {
            i10 += size.size();
        }
        y[] yVarArr = new y[i10];
        int i11 = 0;
        for (c J : this.f97148d) {
            i11 += J.J(yVarArr, i11);
        }
        return yVarArr;
    }

    public c[] T() {
        return (c[]) this.f97148d.clone();
    }

    public c[] V(y yVar) {
        int length = this.f97148d.length;
        c[] cVarArr = new c[length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            c[] cVarArr2 = this.f97148d;
            if (i10 == cVarArr2.length) {
                break;
            }
            c cVar = cVarArr2[i10];
            if (cVar.K(yVar)) {
                cVarArr[i11] = cVar;
                i11++;
            }
            i10++;
        }
        if (i11 >= length) {
            return cVarArr;
        }
        c[] cVarArr3 = new c[i11];
        System.arraycopy(cVarArr, 0, cVarArr3, 0, i11);
        return cVarArr3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) && !(obj instanceof f0)) {
            return false;
        }
        if (o().T(((h) obj).o())) {
            return true;
        }
        try {
            return this.f97147c.a(this, new d(f0.a0(((h) obj).o())));
        } catch (Exception unused) {
            return false;
        }
    }

    public int hashCode() {
        if (this.f97145a) {
            return this.f97146b;
        }
        this.f97145a = true;
        int d10 = this.f97147c.d(this);
        this.f97146b = d10;
        return d10;
    }

    public c0 o() {
        return this.f97149e;
    }

    public String toString() {
        return this.f97147c.h(this);
    }
}
