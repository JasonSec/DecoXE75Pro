package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class k0 extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final int f97354b = 128;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97355c = 64;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97356d = 32;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97357e = 16;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97358f = 8;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97359g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f97360h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f97361i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f97362j = 32768;

    /* renamed from: a  reason: collision with root package name */
    private d f97363a;

    public k0(int i10) {
        this.f97363a = new u1(i10);
    }

    private k0(d dVar) {
        this.f97363a = dVar;
    }

    public static k0 J(z zVar) {
        return L(z.W(zVar, y.f97628f));
    }

    public static k0 L(Object obj) {
        if (obj instanceof k0) {
            return (k0) obj;
        }
        if (obj != null) {
            return new k0(d.b0(obj));
        }
        return null;
    }

    public byte[] K() {
        return this.f97363a.Z();
    }

    public boolean Q(int i10) {
        return (this.f97363a.f0() & i10) == i10;
    }

    public int i() {
        return this.f97363a.i();
    }

    public c0 o() {
        return this.f97363a;
    }

    public String toString() {
        StringBuilder sb2;
        byte b10;
        byte[] Z = this.f97363a.Z();
        if (Z.length == 1) {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            b10 = Z[0] & 255;
        } else {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            b10 = (Z[0] & 255) | ((Z[1] & 255) << 8);
        }
        sb2.append(Integer.toHexString(b10));
        return sb2.toString();
    }
}
