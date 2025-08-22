package org.bouncycastle.math.ec.endo;

import java.math.BigInteger;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.ec.p;
import org.bouncycastle.math.ec.q;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f100245a = "bc_endo";

    static class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f100246a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f100247b;

        a(a aVar, i iVar) {
            this.f100246a = aVar;
            this.f100247b = iVar;
        }

        private boolean b(b bVar, a aVar) {
            return (bVar == null || bVar.a() != aVar || bVar.b() == null) ? false : true;
        }

        public q a(q qVar) {
            b bVar = qVar instanceof b ? (b) qVar : null;
            if (b(bVar, this.f100246a)) {
                return bVar;
            }
            i a10 = this.f100246a.b().a(this.f100247b);
            b bVar2 = new b();
            bVar2.c(this.f100246a);
            bVar2.d(a10);
            return bVar2;
        }
    }

    private static BigInteger a(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        boolean z10 = bigInteger2.signum() < 0;
        BigInteger multiply = bigInteger.multiply(bigInteger2.abs());
        boolean testBit = multiply.testBit(i10 - 1);
        BigInteger shiftRight = multiply.shiftRight(i10);
        if (testBit) {
            shiftRight = shiftRight.add(d.f100195b);
        }
        return z10 ? shiftRight.negate() : shiftRight;
    }

    public static BigInteger[] b(i iVar, BigInteger bigInteger) {
        int b10 = iVar.b();
        BigInteger a10 = a(bigInteger, iVar.c(), b10);
        BigInteger a11 = a(bigInteger, iVar.d(), b10);
        return new BigInteger[]{bigInteger.subtract(a10.multiply(iVar.e()).add(a11.multiply(iVar.g()))), a10.multiply(iVar.f()).add(a11.multiply(iVar.h())).negate()};
    }

    public static i c(a aVar, i iVar) {
        return ((b) iVar.i().E(iVar, f100245a, new a(aVar, iVar))).b();
    }
}
