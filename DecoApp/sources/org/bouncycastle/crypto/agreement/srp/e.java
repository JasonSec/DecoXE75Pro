package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import org.bouncycastle.crypto.params.i2;
import org.bouncycastle.crypto.s;

public class e {

    /* renamed from: a  reason: collision with root package name */
    protected BigInteger f34176a;

    /* renamed from: b  reason: collision with root package name */
    protected BigInteger f34177b;

    /* renamed from: c  reason: collision with root package name */
    protected s f34178c;

    public BigInteger a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.f34177b.modPow(d.f(this.f34178c, this.f34176a, bArr, bArr2, bArr3), this.f34176a);
    }

    public void b(BigInteger bigInteger, BigInteger bigInteger2, s sVar) {
        this.f34176a = bigInteger;
        this.f34177b = bigInteger2;
        this.f34178c = sVar;
    }

    public void c(i2 i2Var, s sVar) {
        this.f34176a = i2Var.b();
        this.f34177b = i2Var.a();
        this.f34178c = sVar;
    }
}
