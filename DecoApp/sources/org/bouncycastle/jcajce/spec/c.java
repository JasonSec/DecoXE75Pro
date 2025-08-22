package org.bouncycastle.jcajce.spec;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.v;

public class c extends DHParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f99448a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f99449b;

    /* renamed from: c  reason: collision with root package name */
    private final int f99450c;

    /* renamed from: d  reason: collision with root package name */
    private v f99451d;

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, (BigInteger) null, 0);
    }

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, (BigInteger) null, i10);
    }

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4, 0, i10);
    }

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, int i11) {
        super(bigInteger, bigInteger3, i11);
        this.f99448a = bigInteger2;
        this.f99449b = bigInteger4;
        this.f99450c = i10;
    }

    public c(q qVar) {
        this(qVar.f(), qVar.g(), qVar.b(), qVar.c(), qVar.e(), qVar.d());
        this.f99451d = qVar.h();
    }

    public q a() {
        return new q(getP(), getG(), this.f99448a, this.f99450c, getL(), this.f99449b, this.f99451d);
    }

    public BigInteger b() {
        return this.f99449b;
    }

    public int c() {
        return this.f99450c;
    }

    public BigInteger d() {
        return this.f99448a;
    }
}
