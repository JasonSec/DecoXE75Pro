package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class a0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private final g0[] f95498a;

    /* renamed from: b  reason: collision with root package name */
    private final j0[] f95499b;

    /* renamed from: c  reason: collision with root package name */
    private final i0[] f95500c;

    /* renamed from: d  reason: collision with root package name */
    private final y[] f95501d;

    private a0(f0 f0Var) {
        if (f0Var.size() == 4) {
            int i10 = 0;
            f0 f0Var2 = (f0) f0Var.c0(0);
            this.f95498a = new g0[f0Var2.size()];
            int i11 = 0;
            while (true) {
                g0[] g0VarArr = this.f95498a;
                if (i11 >= g0VarArr.length) {
                    break;
                }
                g0VarArr[i11] = g0.Q(f0Var2.c0(i11));
                i11++;
            }
            f0 f0Var3 = (f0) f0Var.c0(1);
            this.f95499b = new j0[f0Var3.size()];
            int i12 = 0;
            while (true) {
                j0[] j0VarArr = this.f95499b;
                if (i12 >= j0VarArr.length) {
                    break;
                }
                j0VarArr[i12] = j0.J(f0Var3.c0(i12));
                i12++;
            }
            f0 f0Var4 = (f0) f0Var.c0(2);
            this.f95500c = new i0[f0Var4.size()];
            int i13 = 0;
            while (true) {
                i0[] i0VarArr = this.f95500c;
                if (i13 >= i0VarArr.length) {
                    break;
                }
                i0VarArr[i13] = i0.L(f0Var4.c0(i13));
                i13++;
            }
            f0 f0Var5 = (f0) f0Var.c0(3);
            this.f95501d = new y[f0Var5.size()];
            while (true) {
                y[] yVarArr = this.f95501d;
                if (i10 < yVarArr.length) {
                    yVarArr[i10] = y.K(f0Var5.c0(i10));
                    i10++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sequence not 4 elements.");
        }
    }

    public a0(g0[] g0VarArr, j0[] j0VarArr, i0[] i0VarArr, y[] yVarArr) {
        this.f95498a = K(g0VarArr);
        this.f95499b = Q(j0VarArr);
        this.f95500c = L(i0VarArr);
        this.f95501d = J(yVarArr);
    }

    private y[] J(y[] yVarArr) {
        int length = yVarArr.length;
        y[] yVarArr2 = new y[length];
        System.arraycopy(yVarArr, 0, yVarArr2, 0, length);
        return yVarArr2;
    }

    private g0[] K(g0[] g0VarArr) {
        int length = g0VarArr.length;
        g0[] g0VarArr2 = new g0[length];
        System.arraycopy(g0VarArr, 0, g0VarArr2, 0, length);
        return g0VarArr2;
    }

    private i0[] L(i0[] i0VarArr) {
        int length = i0VarArr.length;
        i0[] i0VarArr2 = new i0[length];
        System.arraycopy(i0VarArr, 0, i0VarArr2, 0, length);
        return i0VarArr2;
    }

    private j0[] Q(j0[] j0VarArr) {
        int length = j0VarArr.length;
        j0[] j0VarArr2 = new j0[length];
        System.arraycopy(j0VarArr, 0, j0VarArr2, 0, length);
        return j0VarArr2;
    }

    public static a0 V(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        if (obj != null) {
            return new a0(f0.a0(obj));
        }
        return null;
    }

    public i0[] S() {
        return L(this.f95500c);
    }

    public g0[] T() {
        return K(this.f95498a);
    }

    public y[] W() {
        return J(this.f95501d);
    }

    public j0[] X() {
        return Q(this.f95499b);
    }

    public c0 o() {
        return new j2(new h[]{new j2((h[]) this.f95498a), new j2((h[]) this.f95499b), new j2((h[]) this.f95500c), new j2((h[]) this.f95501d)});
    }
}
