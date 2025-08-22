package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.m;

public class h implements k {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f51031a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51032b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51033c;

    /* renamed from: d  reason: collision with root package name */
    private s f51034d;

    public h(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, s sVar) {
        this.f51031a = bigInteger;
        this.f51032b = bigInteger2;
        this.f51033c = bigInteger3;
        s sVar2 = (s) ((m) sVar).copy();
        this.f51034d = sVar2;
        sVar2.reset();
    }

    public BigInteger a() {
        return this.f51032b;
    }

    public BigInteger b() {
        return this.f51033c;
    }

    public s c() {
        return (s) ((m) this.f51034d).copy();
    }

    public BigInteger d() {
        return this.f51031a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return hVar.d().equals(this.f51031a) && hVar.a().equals(this.f51032b) && hVar.b().equals(this.f51033c);
    }

    public int hashCode() {
        return (d().hashCode() ^ a().hashCode()) ^ b().hashCode();
    }
}
