package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c2;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.w1;

public class y0 implements b {

    /* renamed from: a  reason: collision with root package name */
    private z0 f50275a = new z0();

    /* renamed from: b  reason: collision with root package name */
    private e2 f50276b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50277c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50278d;

    private BigInteger e(BigInteger bigInteger) {
        return bigInteger.multiply(this.f50277c.modPow(this.f50276b.f(), this.f50276b.g())).mod(this.f50276b.g());
    }

    private BigInteger f(BigInteger bigInteger) {
        BigInteger g10 = this.f50276b.g();
        return bigInteger.multiply(org.bouncycastle.util.b.n(g10, this.f50277c)).mod(g10);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        c2 c2Var = (c2) kVar;
        this.f50275a.e(z10, c2Var.b());
        this.f50278d = z10;
        this.f50276b = c2Var.b();
        this.f50277c = c2Var.a();
    }

    public int b() {
        return this.f50275a.d();
    }

    public int c() {
        return this.f50275a.c();
    }

    public byte[] d(byte[] bArr, int i10, int i11) {
        BigInteger a10 = this.f50275a.a(bArr, i10, i11);
        return this.f50275a.b(this.f50278d ? e(a10) : f(a10));
    }
}
