package org.bouncycastle.asn1.eac;

import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.a;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.j;

public class d extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final y f96134c = g.f96150a.Y("3.1.2.1");

    /* renamed from: d  reason: collision with root package name */
    public static final int f96135d = 192;

    /* renamed from: e  reason: collision with root package name */
    public static final int f96136e = 128;

    /* renamed from: f  reason: collision with root package name */
    public static final int f96137f = 64;

    /* renamed from: g  reason: collision with root package name */
    public static final int f96138g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final int f96139h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f96140i = 1;

    /* renamed from: j  reason: collision with root package name */
    static Hashtable f96141j = new Hashtable();

    /* renamed from: k  reason: collision with root package name */
    static BidirectionalMap f96142k = new BidirectionalMap();

    /* renamed from: l  reason: collision with root package name */
    static Hashtable f96143l = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    y f96144a;

    /* renamed from: b  reason: collision with root package name */
    a f96145b;

    static {
        f96141j.put(j.g(2), "RADG4");
        f96141j.put(j.g(1), "RADG3");
        f96142k.put(j.g(192), "CVCA");
        f96142k.put(j.g(128), "DV_DOMESTIC");
        f96142k.put(j.g(64), "DV_FOREIGN");
        f96142k.put(j.g(0), "IS");
    }

    public d(a aVar) throws IOException {
        if (aVar.Z() == 76) {
            V(new s(aVar.a0()));
        }
    }

    public d(y yVar, int i10) throws IOException {
        T(yVar);
        S((byte) i10);
    }

    public static int K(String str) {
        Integer num = (Integer) f96142k.getReverse(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("Unknown value " + str);
    }

    public static String Q(int i10) {
        return (String) f96142k.get(j.g(i10));
    }

    private void S(byte b10) {
        this.f96145b = new s1(19, new byte[]{b10});
    }

    private void T(y yVar) {
        this.f96144a = yVar;
    }

    private void V(s sVar) throws IOException {
        c0 r10 = sVar.r();
        if (r10 instanceof y) {
            this.f96144a = (y) r10;
            c0 r11 = sVar.r();
            if (r11 instanceof a) {
                this.f96145b = (a) r11;
                return;
            }
            throw new IllegalArgumentException("No access rights in CerticateHolderAuthorization");
        }
        throw new IllegalArgumentException("no Oid in CerticateHolderAuthorization");
    }

    public int J() {
        return this.f96145b.a0()[0] & 255;
    }

    public y L() {
        return this.f96144a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96144a);
        iVar.a(this.f96145b);
        return new s1(76, iVar);
    }
}
