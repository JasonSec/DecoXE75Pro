package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;

public class b1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f50972a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f50973b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50974c;

    /* renamed from: d  reason: collision with root package name */
    private e1 f50975d;

    public b1(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f50972a = bigInteger;
        this.f50973b = bigInteger2;
        this.f50974c = bigInteger3;
    }

    public b1(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, e1 e1Var) {
        this.f50974c = bigInteger3;
        this.f50972a = bigInteger;
        this.f50973b = bigInteger2;
        this.f50975d = e1Var;
    }

    public BigInteger a() {
        return this.f50974c;
    }

    public BigInteger b() {
        return this.f50972a;
    }

    public BigInteger c() {
        return this.f50973b;
    }

    public e1 d() {
        return this.f50975d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return b1Var.b().equals(this.f50972a) && b1Var.c().equals(this.f50973b) && b1Var.a().equals(this.f50974c);
    }

    public int hashCode() {
        return (this.f50972a.hashCode() ^ this.f50973b.hashCode()) ^ this.f50974c.hashCode();
    }
}
