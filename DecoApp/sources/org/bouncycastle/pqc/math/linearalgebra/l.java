package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import java.util.Vector;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    protected final SecureRandom f102227a;

    /* renamed from: b  reason: collision with root package name */
    protected int f102228b;

    /* renamed from: c  reason: collision with root package name */
    protected f f102229c;

    /* renamed from: d  reason: collision with root package name */
    protected Vector f102230d;

    /* renamed from: e  reason: collision with root package name */
    protected Vector f102231e;

    protected l(SecureRandom secureRandom) {
        this.f102227a = secureRandom;
    }

    /* access modifiers changed from: protected */
    public abstract void a(l lVar);

    /* access modifiers changed from: protected */
    public abstract void b();

    public final k c(k kVar, l lVar) throws RuntimeException {
        if (lVar == this || this.f102229c.equals(lVar.f102229c)) {
            return (k) kVar.clone();
        }
        if (this.f102228b == lVar.f102228b) {
            int indexOf = this.f102230d.indexOf(lVar);
            if (indexOf == -1) {
                a(lVar);
                indexOf = this.f102230d.indexOf(lVar);
            }
            f[] fVarArr = (f[]) this.f102231e.elementAt(indexOf);
            k kVar2 = (k) kVar.clone();
            if (kVar2 instanceof m) {
                ((m) kVar2).I();
            }
            f fVar = new f(this.f102228b, kVar2.j());
            fVar.i(this.f102228b);
            f fVar2 = new f(this.f102228b);
            for (int i10 = 0; i10 < this.f102228b; i10++) {
                if (fVar.a0(fVarArr[i10])) {
                    fVar2.I((this.f102228b - 1) - i10);
                }
            }
            if (lVar instanceof q) {
                return new p((q) lVar, fVar2);
            }
            if (lVar instanceof n) {
                m mVar = new m((n) lVar, fVar2.W());
                mVar.I();
                return mVar;
            }
            throw new RuntimeException("GF2nField.convert: B1 must be an instance of GF2nPolynomialField or GF2nONBField!");
        }
        throw new RuntimeException("GF2nField.convert: B1 has a different degree and thus cannot be coverted to!");
    }

    public final int d() {
        return this.f102228b;
    }

    public final f e() {
        if (this.f102229c == null) {
            b();
        }
        return new f(this.f102229c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f102228b != this.f102228b || !this.f102229c.equals(lVar.f102229c)) {
            return false;
        }
        if (!(this instanceof q) || (lVar instanceof q)) {
            return !(this instanceof n) || (lVar instanceof n);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract k f(f fVar);

    /* access modifiers changed from: protected */
    public final f[] g(f[] fVarArr) {
        f[] fVarArr2 = new f[fVarArr.length];
        f[] fVarArr3 = new f[fVarArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < this.f102228b; i11++) {
            fVarArr2[i11] = new f(fVarArr[i11]);
            f fVar = new f(this.f102228b);
            fVarArr3[i11] = fVar;
            fVar.I((this.f102228b - 1) - i11);
        }
        while (true) {
            int i12 = this.f102228b;
            if (i10 < i12 - 1) {
                int i13 = i10;
                while (true) {
                    int i14 = this.f102228b;
                    if (i13 < i14 && !fVarArr2[i13].U((i14 - 1) - i10)) {
                        i13++;
                    }
                }
                if (i13 < this.f102228b) {
                    if (i10 != i13) {
                        f fVar2 = fVarArr2[i10];
                        fVarArr2[i10] = fVarArr2[i13];
                        fVarArr2[i13] = fVar2;
                        f fVar3 = fVarArr3[i10];
                        fVarArr3[i10] = fVarArr3[i13];
                        fVarArr3[i13] = fVar3;
                    }
                    int i15 = i10 + 1;
                    int i16 = i15;
                    while (true) {
                        int i17 = this.f102228b;
                        if (i16 >= i17) {
                            break;
                        }
                        if (fVarArr2[i16].U((i17 - 1) - i10)) {
                            fVarArr2[i16].b(fVarArr2[i10]);
                            fVarArr3[i16].b(fVarArr3[i10]);
                        }
                        i16++;
                    }
                    i10 = i15;
                } else {
                    throw new RuntimeException("GF2nField.invertMatrix: Matrix cannot be inverted!");
                }
            } else {
                for (int i18 = i12 - 1; i18 > 0; i18--) {
                    for (int i19 = i18 - 1; i19 >= 0; i19--) {
                        if (fVarArr2[i19].U((this.f102228b - 1) - i18)) {
                            fVarArr2[i19].b(fVarArr2[i18]);
                            fVarArr3[i19].b(fVarArr3[i18]);
                        }
                    }
                }
                return fVarArr3;
            }
        }
    }

    public int hashCode() {
        return this.f102228b + this.f102229c.hashCode();
    }
}
