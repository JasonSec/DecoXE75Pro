package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class q {

    /* renamed from: a  reason: collision with root package name */
    BigInteger f50125a;

    /* renamed from: b  reason: collision with root package name */
    BigInteger f50126b;

    /* renamed from: c  reason: collision with root package name */
    BigInteger f50127c;

    /* renamed from: d  reason: collision with root package name */
    BigInteger f50128d;

    public q() {
    }

    public q(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f50125a = bigInteger;
        this.f50126b = bigInteger2;
        this.f50127c = bigInteger3;
        this.f50128d = bigInteger4;
    }

    public q(byte[] bArr) {
        int a10 = o.a(bArr, 0) + 4;
        this.f50125a = new BigInteger(a.W(bArr, 4, a10));
        int a11 = o.a(bArr, a10);
        int i10 = a10 + 4;
        int i11 = a11 + i10;
        this.f50126b = new BigInteger(a.W(bArr, i10, i11));
        int a12 = o.a(bArr, i11);
        int i12 = i11 + 4;
        int i13 = a12 + i12;
        this.f50127c = new BigInteger(a.W(bArr, i12, i13));
        int a13 = o.a(bArr, i13);
        int i14 = i13 + 4;
        this.f50128d = new BigInteger(a.W(bArr, i14, a13 + i14));
    }

    public BigInteger a() {
        return this.f50127c;
    }

    public BigInteger b() {
        return this.f50125a;
    }

    public BigInteger c() {
        return this.f50126b;
    }

    public BigInteger d() {
        return this.f50128d;
    }

    public void e(BigInteger bigInteger) {
        this.f50127c = bigInteger;
    }

    public void f(BigInteger bigInteger) {
        this.f50125a = bigInteger;
    }

    public void g(BigInteger bigInteger) {
        this.f50126b = bigInteger;
    }

    public void h(BigInteger bigInteger) {
        this.f50128d = bigInteger;
    }

    public byte[] i() {
        byte[] byteArray = this.f50125a.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.f50126b.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.f50127c.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.f50128d.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[(length + length2 + length3 + length4 + 16)];
        o.h(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        int i10 = length + 4;
        o.h(length2, bArr, i10);
        int i11 = i10 + 4;
        System.arraycopy(byteArray2, 0, bArr, i11, length2);
        int i12 = i11 + length2;
        o.h(length3, bArr, i12);
        int i13 = i12 + 4;
        System.arraycopy(byteArray3, 0, bArr, i13, length3);
        int i14 = i13 + length3;
        o.h(length4, bArr, i14);
        System.arraycopy(byteArray4, 0, bArr, i14 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("u1: " + this.f50125a.toString());
        stringBuffer.append("\nu2: " + this.f50126b.toString());
        stringBuffer.append("\ne: " + this.f50127c.toString());
        stringBuffer.append("\nv: " + this.f50128d.toString());
        return stringBuffer.toString();
    }
}
