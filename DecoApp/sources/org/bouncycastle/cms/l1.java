package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.util.a;
import org.bouncycastle.util.q;

class l1 implements q {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f22099a;

    /* renamed from: b  reason: collision with root package name */
    private d f22100b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f22101c;

    public l1(d dVar, BigInteger bigInteger) {
        d(dVar, bigInteger);
    }

    public l1(d dVar, BigInteger bigInteger, byte[] bArr) {
        d(dVar, bigInteger);
        e(bArr);
    }

    public l1(byte[] bArr) {
        e(bArr);
    }

    private boolean a(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    private void d(d dVar, BigInteger bigInteger) {
        this.f22100b = dVar;
        this.f22101c = bigInteger;
    }

    private void e(byte[] bArr) {
        this.f22099a = bArr;
    }

    public d b() {
        return this.f22100b;
    }

    public Object clone() {
        return new l1(this.f22100b, this.f22101c, this.f22099a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return a.g(this.f22099a, l1Var.f22099a) && a(this.f22101c, l1Var.f22101c) && a(this.f22100b, l1Var.f22100b);
    }

    public boolean h8(Object obj) {
        return false;
    }

    public int hashCode() {
        int s02 = a.s0(this.f22099a);
        BigInteger bigInteger = this.f22101c;
        if (bigInteger != null) {
            s02 ^= bigInteger.hashCode();
        }
        d dVar = this.f22100b;
        return dVar != null ? s02 ^ dVar.hashCode() : s02;
    }
}
