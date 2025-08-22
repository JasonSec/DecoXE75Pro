package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;

public class v0 implements k {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f51163a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51164b;

    /* renamed from: c  reason: collision with root package name */
    private int f51165c;

    public v0(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public v0(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f51163a = bigInteger2;
        this.f51164b = bigInteger;
        this.f51165c = i10;
    }

    public BigInteger a() {
        return this.f51163a;
    }

    public int b() {
        return this.f51165c;
    }

    public BigInteger c() {
        return this.f51164b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return v0Var.c().equals(this.f51164b) && v0Var.a().equals(this.f51163a) && v0Var.b() == this.f51165c;
    }

    public int hashCode() {
        return (c().hashCode() ^ a().hashCode()) + this.f51165c;
    }
}
