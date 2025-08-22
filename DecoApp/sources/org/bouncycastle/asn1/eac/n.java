package org.bouncycastle.asn1.eac;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f96257a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96258b;

    public n(int i10, BigInteger bigInteger) {
        this.f96257a = i10;
        this.f96258b = bigInteger;
    }

    private n(n0 n0Var) {
        this.f96257a = n0Var.n();
        this.f96258b = new BigInteger(1, z.a0(n0Var, false).b0());
    }

    private byte[] J() {
        byte[] byteArray = this.f96258b.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    public static n K(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(n0.k0(obj));
        }
        return null;
    }

    public BigInteger L() {
        return this.f96258b;
    }

    public int n() {
        return this.f96257a;
    }

    public c0 o() {
        return new n2(false, this.f96257a, (h) new f2(J()));
    }
}
