package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;

public class z implements k {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f51189a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51190b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51191c;

    /* renamed from: d  reason: collision with root package name */
    private c0 f51192d;

    public z(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f51189a = bigInteger3;
        this.f51191c = bigInteger;
        this.f51190b = bigInteger2;
    }

    public z(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, c0 c0Var) {
        this.f51189a = bigInteger3;
        this.f51191c = bigInteger;
        this.f51190b = bigInteger2;
        this.f51192d = c0Var;
    }

    public BigInteger a() {
        return this.f51189a;
    }

    public BigInteger b() {
        return this.f51191c;
    }

    public BigInteger c() {
        return this.f51190b;
    }

    public c0 d() {
        return this.f51192d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return zVar.b().equals(this.f51191c) && zVar.c().equals(this.f51190b) && zVar.a().equals(this.f51189a);
    }

    public int hashCode() {
        return (b().hashCode() ^ c().hashCode()) ^ a().hashCode();
    }
}
