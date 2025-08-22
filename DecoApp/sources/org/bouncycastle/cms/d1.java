package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.cert.selector.d;

public class d1 extends v1 {

    /* renamed from: f  reason: collision with root package name */
    private d f21848f;

    public d1(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger) {
        this(dVar, bigInteger, (byte[]) null);
    }

    public d1(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger, byte[] bArr) {
        this(new d(dVar, bigInteger, bArr));
    }

    private d1(d dVar) {
        super(2);
        this.f21848f = dVar;
    }

    public d1(byte[] bArr) {
        this((org.bouncycastle.asn1.x500.d) null, (BigInteger) null, bArr);
    }

    public org.bouncycastle.asn1.x500.d b() {
        return this.f21848f.b();
    }

    public Object clone() {
        return new d1(this.f21848f);
    }

    public BigInteger d() {
        return this.f21848f.d();
    }

    public byte[] e() {
        return this.f21848f.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d1)) {
            return false;
        }
        return this.f21848f.equals(((d1) obj).f21848f);
    }

    public boolean h8(Object obj) {
        return obj instanceof f1 ? ((f1) obj).j().equals(this) : this.f21848f.h8(obj);
    }

    public int hashCode() {
        return this.f21848f.hashCode();
    }
}
