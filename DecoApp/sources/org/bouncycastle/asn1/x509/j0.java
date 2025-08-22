package org.bouncycastle.asn1.x509;

import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import zl.c;

public class j0 extends w {

    /* renamed from: b  reason: collision with root package name */
    private static final y f97326b;

    /* renamed from: c  reason: collision with root package name */
    public static final j0 f97327c = new j0(y.f97646x.Y("0"));

    /* renamed from: d  reason: collision with root package name */
    public static final j0 f97328d;

    /* renamed from: e  reason: collision with root package name */
    public static final j0 f97329e;

    /* renamed from: f  reason: collision with root package name */
    public static final j0 f97330f;

    /* renamed from: g  reason: collision with root package name */
    public static final j0 f97331g;

    /* renamed from: h  reason: collision with root package name */
    public static final j0 f97332h;

    /* renamed from: i  reason: collision with root package name */
    public static final j0 f97333i;

    /* renamed from: j  reason: collision with root package name */
    public static final j0 f97334j;

    /* renamed from: k  reason: collision with root package name */
    public static final j0 f97335k;

    /* renamed from: l  reason: collision with root package name */
    public static final j0 f97336l;

    /* renamed from: m  reason: collision with root package name */
    public static final j0 f97337m;

    /* renamed from: n  reason: collision with root package name */
    public static final j0 f97338n;

    /* renamed from: o  reason: collision with root package name */
    public static final j0 f97339o;

    /* renamed from: p  reason: collision with root package name */
    public static final j0 f97340p;

    /* renamed from: q  reason: collision with root package name */
    public static final j0 f97341q;

    /* renamed from: r  reason: collision with root package name */
    public static final j0 f97342r;

    /* renamed from: s  reason: collision with root package name */
    public static final j0 f97343s;

    /* renamed from: t  reason: collision with root package name */
    public static final j0 f97344t;

    /* renamed from: u  reason: collision with root package name */
    public static final j0 f97345u;

    /* renamed from: v  reason: collision with root package name */
    public static final j0 f97346v;

    /* renamed from: w  reason: collision with root package name */
    public static final j0 f97347w = new j0(new y("1.3.6.1.4.1.311.20.2.2"));

    /* renamed from: x  reason: collision with root package name */
    public static final j0 f97348x = new j0(new y("1.3.6.1.1.1.1.22"));

    /* renamed from: y  reason: collision with root package name */
    public static final j0 f97349y = new j0(new y("1.3.6.1.4.1.311.10.3.3"));

    /* renamed from: z  reason: collision with root package name */
    public static final j0 f97350z = new j0(new y("2.16.840.1.113730.4.1"));

    /* renamed from: a  reason: collision with root package name */
    private y f97351a;

    static {
        y yVar = new y("1.3.6.1.5.5.7.3");
        f97326b = yVar;
        f97328d = new j0(yVar.Y(TerminalMeta.ANDROID));
        f97329e = new j0(yVar.Y("2"));
        f97330f = new j0(yVar.Y("3"));
        f97331g = new j0(yVar.Y(TerminalMeta.IPAD));
        f97332h = new j0(yVar.Y(c.f98594b));
        f97333i = new j0(yVar.Y("6"));
        f97334j = new j0(yVar.Y("7"));
        f97335k = new j0(yVar.Y("8"));
        f97336l = new j0(yVar.Y("9"));
        f97337m = new j0(yVar.Y("10"));
        f97338n = new j0(yVar.Y("11"));
        f97339o = new j0(yVar.Y("12"));
        f97340p = new j0(yVar.Y("13"));
        f97341q = new j0(yVar.Y(c.f98595c));
        f97342r = new j0(yVar.Y("15"));
        f97343s = new j0(yVar.Y("16"));
        f97344t = new j0(yVar.Y("17"));
        f97345u = new j0(yVar.Y("18"));
        f97346v = new j0(yVar.Y("19"));
    }

    private j0(y yVar) {
        this.f97351a = yVar;
    }

    public static j0 K(Object obj) {
        if (obj instanceof j0) {
            return (j0) obj;
        }
        if (obj != null) {
            return new j0(y.e0(obj));
        }
        return null;
    }

    public String J() {
        return this.f97351a.d0();
    }

    public y L() {
        return this.f97351a;
    }

    public c0 o() {
        return this.f97351a;
    }

    public String toString() {
        return this.f97351a.toString();
    }
}
