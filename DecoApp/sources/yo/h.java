package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.a;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f104532a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f104533b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f104534c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f104535d;

    public h(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f104532a = i10;
        this.f104533b = iArr;
        this.f104534c = iArr2;
        this.f104535d = iArr3;
    }

    private h(f0 f0Var) {
        if (f0Var.size() == 4) {
            this.f104532a = J(f0Var.c0(0));
            f0 f0Var2 = (f0) f0Var.c0(1);
            f0 f0Var3 = (f0) f0Var.c0(2);
            f0 f0Var4 = (f0) f0Var.c0(3);
            if (f0Var2.size() == this.f104532a && f0Var3.size() == this.f104532a && f0Var4.size() == this.f104532a) {
                this.f104533b = new int[f0Var2.size()];
                this.f104534c = new int[f0Var3.size()];
                this.f104535d = new int[f0Var4.size()];
                for (int i10 = 0; i10 < this.f104532a; i10++) {
                    this.f104533b[i10] = J(f0Var2.c0(i10));
                    this.f104534c[i10] = J(f0Var3.c0(i10));
                    this.f104535d[i10] = J(f0Var4.c0(i10));
                }
                return;
            }
            throw new IllegalArgumentException("invalid size of sequences");
        }
        throw new IllegalArgumentException("sie of seqOfParams = " + f0Var.size());
    }

    private static int J(org.bouncycastle.asn1.h hVar) {
        int i02 = ((t) hVar).i0();
        if (i02 > 0) {
            return i02;
        }
        throw new IllegalArgumentException("BigInteger not in Range: " + i02);
    }

    public static h L(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public int[] K() {
        return a.s(this.f104533b);
    }

    public int[] Q() {
        return a.s(this.f104535d);
    }

    public int S() {
        return this.f104532a;
    }

    public int[] T() {
        return a.s(this.f104534c);
    }

    public c0 o() {
        i iVar = new i();
        i iVar2 = new i();
        i iVar3 = new i();
        for (int i10 = 0; i10 < this.f104533b.length; i10++) {
            iVar.a(new t((long) this.f104533b[i10]));
            iVar2.a(new t((long) this.f104534c[i10]));
            iVar3.a(new t((long) this.f104535d[i10]));
        }
        i iVar4 = new i();
        iVar4.a(new t((long) this.f104532a));
        iVar4.a(new j2(iVar));
        iVar4.a(new j2(iVar2));
        iVar4.a(new j2(iVar3));
        return new j2(iVar4);
    }
}
