package org.bouncycastle.asn1.misc;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f96556a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f96557b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f96558c;

    /* renamed from: d  reason: collision with root package name */
    private final BigInteger f96559d;

    /* renamed from: e  reason: collision with root package name */
    private final BigInteger f96560e;

    private f(f0 f0Var) {
        if (f0Var.size() == 4 || f0Var.size() == 5) {
            this.f96556a = a.p(z.Z(f0Var.c0(0)).b0());
            this.f96557b = t.Z(f0Var.c0(1)).c0();
            this.f96558c = t.Z(f0Var.c0(2)).c0();
            this.f96559d = t.Z(f0Var.c0(3)).c0();
            this.f96560e = f0Var.size() == 5 ? t.Z(f0Var.c0(4)).c0() : null;
            return;
        }
        throw new IllegalArgumentException("invalid sequence: size = " + f0Var.size());
    }

    public f(byte[] bArr, int i10, int i11, int i12) {
        this(bArr, BigInteger.valueOf((long) i10), BigInteger.valueOf((long) i11), BigInteger.valueOf((long) i12), (BigInteger) null);
    }

    public f(byte[] bArr, int i10, int i11, int i12, int i13) {
        this(bArr, BigInteger.valueOf((long) i10), BigInteger.valueOf((long) i11), BigInteger.valueOf((long) i12), BigInteger.valueOf((long) i13));
    }

    public f(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f96556a = a.p(bArr);
        this.f96557b = bigInteger;
        this.f96558c = bigInteger2;
        this.f96559d = bigInteger3;
        this.f96560e = bigInteger4;
    }

    public static f L(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(f0.a0(obj));
        }
        return null;
    }

    public BigInteger J() {
        return this.f96558c;
    }

    public BigInteger K() {
        return this.f96557b;
    }

    public BigInteger Q() {
        return this.f96560e;
    }

    public BigInteger S() {
        return this.f96559d;
    }

    public byte[] T() {
        return a.p(this.f96556a);
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(new f2(this.f96556a));
        iVar.a(new t(this.f96557b));
        iVar.a(new t(this.f96558c));
        iVar.a(new t(this.f96559d));
        if (this.f96560e != null) {
            iVar.a(new t(this.f96560e));
        }
        return new j2(iVar);
    }
}
