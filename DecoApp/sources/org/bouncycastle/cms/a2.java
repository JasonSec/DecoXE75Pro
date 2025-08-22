package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.cert.selector.d;
import org.bouncycastle.util.q;

public class a2 implements q {

    /* renamed from: a  reason: collision with root package name */
    private d f21734a;

    public a2(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger) {
        this(dVar, bigInteger, (byte[]) null);
    }

    public a2(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger, byte[] bArr) {
        this(new d(dVar, bigInteger, bArr));
    }

    private a2(d dVar) {
        this.f21734a = dVar;
    }

    public a2(byte[] bArr) {
        this((org.bouncycastle.asn1.x500.d) null, (BigInteger) null, bArr);
    }

    public org.bouncycastle.asn1.x500.d a() {
        return this.f21734a.b();
    }

    public BigInteger b() {
        return this.f21734a.d();
    }

    public Object clone() {
        return new a2(this.f21734a);
    }

    public byte[] d() {
        return this.f21734a.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a2)) {
            return false;
        }
        return this.f21734a.equals(((a2) obj).f21734a);
    }

    public boolean h8(Object obj) {
        return obj instanceof d2 ? ((d2) obj).m().equals(this) : this.f21734a.h8(obj);
    }

    public int hashCode() {
        return this.f21734a.hashCode();
    }
}
