package xn;

import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x500.b;

public class a extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private b f98507a;

    /* renamed from: b  reason: collision with root package name */
    private b f98508b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f98509c;

    public a(String str) {
        this(new b(str));
    }

    private a(f0 f0Var) {
        if (f0Var.size() != 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        } else if (f0Var.c0(0) instanceof k0) {
            this.f98508b = b.J(f0Var.c0(0));
            this.f98509c = f0.a0(f0Var.c0(1));
        } else {
            throw new IllegalArgumentException("Bad object encountered: " + f0Var.c0(0).getClass());
        }
    }

    public a(b bVar) {
        this.f98507a = bVar;
    }

    public a(b bVar, f0 f0Var) {
        this.f98508b = bVar;
        this.f98509c = f0Var;
    }

    public static a K(Object obj) {
        if (obj == null || (obj instanceof a)) {
            return (a) obj;
        }
        if (obj instanceof k0) {
            return new a(b.J(obj));
        }
        if (obj instanceof f0) {
            return new a((f0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public b[] J() {
        b[] bVarArr = new b[this.f98509c.size()];
        Enumeration d02 = this.f98509c.d0();
        int i10 = 0;
        while (d02.hasMoreElements()) {
            bVarArr[i10] = b.J(d02.nextElement());
            i10++;
        }
        return bVarArr;
    }

    public b L() {
        return this.f98507a;
    }

    public b Q() {
        return this.f98508b;
    }

    public c0 o() {
        b bVar = this.f98507a;
        if (bVar != null) {
            return bVar.o();
        }
        i iVar = new i(2);
        iVar.a(this.f98508b);
        iVar.a(this.f98509c);
        return new j2(iVar);
    }
}
