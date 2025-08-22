package org.bouncycastle.cms;

import java.math.BigInteger;
import org.bouncycastle.cert.selector.d;

public class h1 extends v1 {

    /* renamed from: f  reason: collision with root package name */
    private d f21901f;

    public h1(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger) {
        this(dVar, bigInteger, (byte[]) null);
    }

    public h1(org.bouncycastle.asn1.x500.d dVar, BigInteger bigInteger, byte[] bArr) {
        this(new d(dVar, bigInteger, bArr));
    }

    private h1(d dVar) {
        super(0);
        this.f21901f = dVar;
    }

    public h1(byte[] bArr) {
        this((org.bouncycastle.asn1.x500.d) null, (BigInteger) null, bArr);
    }

    public org.bouncycastle.asn1.x500.d b() {
        return this.f21901f.b();
    }

    public Object clone() {
        return new h1(this.f21901f);
    }

    public BigInteger d() {
        return this.f21901f.d();
    }

    public byte[] e() {
        return this.f21901f.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h1)) {
            return false;
        }
        return this.f21901f.equals(((h1) obj).f21901f);
    }

    public boolean h8(Object obj) {
        return obj instanceof j1 ? ((j1) obj).j().equals(this) : this.f21901f.h8(obj);
    }

    public int hashCode() {
        return this.f21901f.hashCode();
    }
}
