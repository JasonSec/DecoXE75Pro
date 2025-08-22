package org.bouncycastle.math.ec;

import com.alibaba.android.arouter.utils.b;
import java.math.BigInteger;

class v {

    /* renamed from: c  reason: collision with root package name */
    private static final long f100400c = 1;

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f100401a;

    /* renamed from: b  reason: collision with root package name */
    private final int f100402b;

    public v(BigInteger bigInteger, int i10) {
        if (i10 >= 0) {
            this.f100401a = bigInteger;
            this.f100402b = i10;
            return;
        }
        throw new IllegalArgumentException("scale may not be negative");
    }

    private void d(v vVar) {
        if (this.f100402b != vVar.f100402b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public static v j(BigInteger bigInteger, int i10) {
        return new v(bigInteger.shiftLeft(i10), i10);
    }

    public v a(BigInteger bigInteger) {
        return new v(this.f100401a.add(bigInteger.shiftLeft(this.f100402b)), this.f100402b);
    }

    public v b(v vVar) {
        d(vVar);
        return new v(this.f100401a.add(vVar.f100401a), this.f100402b);
    }

    public v c(int i10) {
        if (i10 >= 0) {
            int i11 = this.f100402b;
            return i10 == i11 ? this : new v(this.f100401a.shiftLeft(i10 - i11), i10);
        }
        throw new IllegalArgumentException("scale may not be negative");
    }

    public int e(BigInteger bigInteger) {
        return this.f100401a.compareTo(bigInteger.shiftLeft(this.f100402b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f100401a.equals(vVar.f100401a) && this.f100402b == vVar.f100402b;
    }

    public int f(v vVar) {
        d(vVar);
        return this.f100401a.compareTo(vVar.f100401a);
    }

    public v g(BigInteger bigInteger) {
        return new v(this.f100401a.divide(bigInteger), this.f100402b);
    }

    public v h(v vVar) {
        d(vVar);
        return new v(this.f100401a.shiftLeft(this.f100402b).divide(vVar.f100401a), this.f100402b);
    }

    public int hashCode() {
        return this.f100401a.hashCode() ^ this.f100402b;
    }

    public BigInteger i() {
        return this.f100401a.shiftRight(this.f100402b);
    }

    public int k() {
        return this.f100402b;
    }

    public int l() {
        return i().intValue();
    }

    public long m() {
        return i().longValue();
    }

    public v n(BigInteger bigInteger) {
        return new v(this.f100401a.multiply(bigInteger), this.f100402b);
    }

    public v o(v vVar) {
        d(vVar);
        BigInteger multiply = this.f100401a.multiply(vVar.f100401a);
        int i10 = this.f100402b;
        return new v(multiply, i10 + i10);
    }

    public v p() {
        return new v(this.f100401a.negate(), this.f100402b);
    }

    public BigInteger q() {
        return b(new v(d.f100195b, 1).c(this.f100402b)).i();
    }

    public v r(int i10) {
        return new v(this.f100401a.shiftLeft(i10), this.f100402b);
    }

    public v s(BigInteger bigInteger) {
        return new v(this.f100401a.subtract(bigInteger.shiftLeft(this.f100402b)), this.f100402b);
    }

    public v t(v vVar) {
        return b(vVar.p());
    }

    public String toString() {
        if (this.f100402b == 0) {
            return this.f100401a.toString();
        }
        BigInteger i10 = i();
        BigInteger subtract = this.f100401a.subtract(i10.shiftLeft(this.f100402b));
        if (this.f100401a.signum() == -1) {
            subtract = d.f100195b.shiftLeft(this.f100402b).subtract(subtract);
        }
        if (i10.signum() == -1 && !subtract.equals(d.f100194a)) {
            i10 = i10.add(d.f100195b);
        }
        String bigInteger = i10.toString();
        char[] cArr = new char[this.f100402b];
        String bigInteger2 = subtract.toString(2);
        int length = bigInteger2.length();
        int i11 = this.f100402b - length;
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = '0';
        }
        for (int i13 = 0; i13 < length; i13++) {
            cArr[i11 + i13] = bigInteger2.charAt(i13);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(bigInteger);
        stringBuffer.append(b.f17338h);
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
