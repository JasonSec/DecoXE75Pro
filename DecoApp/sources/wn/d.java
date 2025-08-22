package wn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class d extends w {

    /* renamed from: c  reason: collision with root package name */
    public static final y f98481c = s.f96859w6;

    /* renamed from: d  reason: collision with root package name */
    public static final y f98482d = s.f96862x6;

    /* renamed from: e  reason: collision with root package name */
    public static final y f98483e = s.f96865y6;

    /* renamed from: f  reason: collision with root package name */
    public static final y f98484f = new y("1.3.14.3.2.7");

    /* renamed from: g  reason: collision with root package name */
    public static final y f98485g = s.B5;

    /* renamed from: h  reason: collision with root package name */
    public static final y f98486h = s.C5;

    /* renamed from: i  reason: collision with root package name */
    public static final y f98487i = org.bouncycastle.asn1.nist.d.f96619y;

    /* renamed from: j  reason: collision with root package name */
    public static final y f98488j = org.bouncycastle.asn1.nist.d.G;

    /* renamed from: k  reason: collision with root package name */
    public static final y f98489k = org.bouncycastle.asn1.nist.d.O;

    /* renamed from: a  reason: collision with root package name */
    private y f98490a;

    /* renamed from: b  reason: collision with root package name */
    private h f98491b;

    public d(f0 f0Var) {
        this.f98490a = (y) f0Var.c0(0);
        if (f0Var.size() > 1) {
            this.f98491b = (c0) f0Var.c0(1);
        }
    }

    public d(y yVar, h hVar) {
        this.f98490a = yVar;
        this.f98491b = hVar;
    }

    public static d K(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (obj instanceof f0) {
            return new d((f0) obj);
        }
        throw new IllegalArgumentException("Invalid SMIMECapability");
    }

    public y J() {
        return this.f98490a;
    }

    public h L() {
        return this.f98491b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f98490a);
        h hVar = this.f98491b;
        if (hVar != null) {
            iVar.a(hVar);
        }
        return new j2(iVar);
    }
}
