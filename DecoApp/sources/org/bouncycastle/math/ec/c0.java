package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

public class c0 extends b {

    /* renamed from: a  reason: collision with root package name */
    static final String f99851a = "bc_wtnaf";

    static class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i.b f99852a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte f99853b;

        a(i.b bVar, byte b10) {
            this.f99852a = bVar;
            this.f99853b = b10;
        }

        public q a(q qVar) {
            if (qVar instanceof d0) {
                return qVar;
            }
            d0 d0Var = new d0();
            d0Var.b(x.f(this.f99852a, this.f99853b));
            return d0Var;
        }
    }

    private static i.b d(i.b bVar, byte[] bArr) {
        e.b bVar2 = (e.b) bVar.i();
        i.b[] a10 = ((d0) bVar2.E(bVar, f99851a, new a(bVar, bVar2.o().v().byteValue()))).a();
        i.b[] bVarArr = new i.b[a10.length];
        for (int i10 = 0; i10 < a10.length; i10++) {
            bVarArr[i10] = (i.b) a10[i10].A();
        }
        i.b bVar3 = (i.b) bVar.i().w();
        int i11 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i11++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                bVar3 = (i.b) bVar3.P(i11).a(b10 > 0 ? a10[b10 >>> 1] : bVarArr[(-b10) >>> 1]);
                i11 = 0;
            }
        }
        return i11 > 0 ? bVar3.P(i11) : bVar3;
    }

    private i.b e(i.b bVar, e0 e0Var, byte b10, byte b11) {
        e0[] e0VarArr = b10 == 0 ? x.f100409f : x.f100411h;
        return d(bVar, x.t(b11, e0Var, (byte) 4, BigInteger.valueOf(16), x.j(b11, 4), e0VarArr));
    }

    /* access modifiers changed from: protected */
    public i c(i iVar, BigInteger bigInteger) {
        if (iVar instanceof i.b) {
            i.b bVar = (i.b) iVar;
            e.b bVar2 = (e.b) bVar.i();
            int v10 = bVar2.v();
            byte byteValue = bVar2.o().v().byteValue();
            byte c10 = x.c(byteValue);
            return e(bVar, x.p(bigInteger, v10, byteValue, bVar2.K(), c10, (byte) 10), byteValue, c10);
        }
        throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
    }
}
