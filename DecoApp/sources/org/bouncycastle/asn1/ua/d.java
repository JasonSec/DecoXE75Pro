package org.bouncycastle.asn1.ua;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class d extends w {

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f97092d = {-87, -42, -21, 69, -15, 60, 112, -126, Byte.MIN_VALUE, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, c.f91098q1, -64, 55, 41, BinaryMemcacheOpcodes.GAT, 56, -39, 107, -16, c.f91083b1, -54, 78, BinaryMemcacheOpcodes.QUITQ, -8, -23, c.f91093l1, 13, -58, BinaryMemcacheOpcodes.INCREMENTQ, -76, HttpConstants.COLON, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, HttpConstants.COMMA, BinaryMemcacheOpcodes.QUITQ, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};

    /* renamed from: a  reason: collision with root package name */
    private y f97093a;

    /* renamed from: b  reason: collision with root package name */
    private b f97094b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f97095c = f97092d;

    public d(b bVar) {
        this.f97094b = bVar;
    }

    public d(y yVar) {
        this.f97093a = yVar;
    }

    public d(y yVar, byte[] bArr) {
        this.f97093a = yVar;
        this.f97095c = a.p(bArr);
    }

    public static byte[] K() {
        return a.p(f97092d);
    }

    public static d Q(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            f0 a02 = f0.a0(obj);
            d dVar = a02.c0(0) instanceof y ? new d(y.e0(a02.c0(0))) : new d(b.S(a02.c0(0)));
            if (a02.size() == 2) {
                byte[] b02 = z.Z(a02.c0(1)).b0();
                dVar.f97095c = b02;
                if (b02.length != f97092d.length) {
                    throw new IllegalArgumentException("object parse error");
                }
            }
            return dVar;
        }
        throw new IllegalArgumentException("object parse error");
    }

    public byte[] J() {
        return a.p(this.f97095c);
    }

    public b L() {
        return this.f97094b;
    }

    public y S() {
        return this.f97093a;
    }

    public boolean T() {
        return this.f97093a != null;
    }

    public c0 o() {
        i iVar = new i(2);
        h hVar = this.f97093a;
        if (hVar == null) {
            hVar = this.f97094b;
        }
        iVar.a(hVar);
        if (!a.g(this.f97095c, f97092d)) {
            iVar.a(new f2(this.f97095c));
        }
        return new j2(iVar);
    }
}
