package org.bouncycastle.math.ec;

import java.math.BigInteger;

public class m {

    /* renamed from: a  reason: collision with root package name */
    public static final String f100287a = "bc_fixed_point";

    static class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f100288a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f100289b;

        a(e eVar, i iVar) {
            this.f100288a = eVar;
            this.f100289b = iVar;
        }

        private boolean b(l lVar, int i10) {
            return lVar != null && c(lVar.a(), i10);
        }

        private boolean c(g gVar, int i10) {
            return gVar != null && gVar.a() >= i10;
        }

        public q a(q qVar) {
            l lVar = qVar instanceof l ? (l) qVar : null;
            int a10 = m.a(this.f100288a);
            int i10 = a10 > 250 ? 6 : 5;
            int i11 = 1 << i10;
            if (b(lVar, i11)) {
                return lVar;
            }
            int i12 = ((a10 + i10) - 1) / i10;
            i[] iVarArr = new i[(i10 + 1)];
            iVarArr[0] = this.f100289b;
            for (int i13 = 1; i13 < i10; i13++) {
                iVarArr[i13] = iVarArr[i13 - 1].L(i12);
            }
            iVarArr[i10] = iVarArr[0].J(iVarArr[1]);
            this.f100288a.C(iVarArr);
            i[] iVarArr2 = new i[i11];
            iVarArr2[0] = iVarArr[0];
            for (int i14 = i10 - 1; i14 >= 0; i14--) {
                i iVar = iVarArr[i14];
                int i15 = 1 << i14;
                for (int i16 = i15; i16 < i11; i16 += i15 << 1) {
                    iVarArr2[i16] = iVarArr2[i16 - i15].a(iVar);
                }
            }
            this.f100288a.C(iVarArr2);
            l lVar2 = new l();
            lVar2.d(this.f100288a.f(iVarArr2, 0, i11));
            lVar2.e(iVarArr[i10]);
            lVar2.f(i10);
            return lVar2;
        }
    }

    public static int a(e eVar) {
        BigInteger y10 = eVar.y();
        return y10 == null ? eVar.v() + 1 : y10.bitLength();
    }

    public static l b(q qVar) {
        if (qVar instanceof l) {
            return (l) qVar;
        }
        return null;
    }

    public static l c(i iVar) {
        e i10 = iVar.i();
        return (l) i10.E(iVar, f100287a, new a(i10, iVar));
    }
}
