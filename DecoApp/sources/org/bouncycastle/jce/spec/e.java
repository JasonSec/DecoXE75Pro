package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.math.ec.i;

public class e implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.math.ec.e f99788a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f99789b;

    /* renamed from: c  reason: collision with root package name */
    private i f99790c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f99791d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f99792e;

    public e(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger) {
        this.f99788a = eVar;
        this.f99790c = iVar.B();
        this.f99791d = bigInteger;
        this.f99792e = BigInteger.valueOf(1);
        this.f99789b = null;
    }

    public e(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f99788a = eVar;
        this.f99790c = iVar.B();
        this.f99791d = bigInteger;
        this.f99792e = bigInteger2;
        this.f99789b = null;
    }

    public e(org.bouncycastle.math.ec.e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f99788a = eVar;
        this.f99790c = iVar.B();
        this.f99791d = bigInteger;
        this.f99792e = bigInteger2;
        this.f99789b = bArr;
    }

    public org.bouncycastle.math.ec.e a() {
        return this.f99788a;
    }

    public i b() {
        return this.f99790c;
    }

    public BigInteger c() {
        return this.f99792e;
    }

    public BigInteger d() {
        return this.f99791d;
    }

    public byte[] e() {
        return this.f99789b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return a().m(eVar.a()) && b().e(eVar.b());
    }

    public int hashCode() {
        return a().hashCode() ^ b().hashCode();
    }
}
