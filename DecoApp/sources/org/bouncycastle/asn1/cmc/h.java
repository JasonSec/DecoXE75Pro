package org.bouncycastle.asn1.cmc;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final h f95571b;

    /* renamed from: c  reason: collision with root package name */
    public static final h f95572c;

    /* renamed from: d  reason: collision with root package name */
    public static final h f95573d;

    /* renamed from: e  reason: collision with root package name */
    public static final h f95574e;

    /* renamed from: f  reason: collision with root package name */
    public static final h f95575f;

    /* renamed from: g  reason: collision with root package name */
    public static final h f95576g;

    /* renamed from: h  reason: collision with root package name */
    public static final h f95577h;

    /* renamed from: i  reason: collision with root package name */
    private static Map f95578i;

    /* renamed from: a  reason: collision with root package name */
    private final t f95579a;

    static {
        h hVar = new h(new t(0));
        f95571b = hVar;
        h hVar2 = new h(new t(2));
        f95572c = hVar2;
        h hVar3 = new h(new t(3));
        f95573d = hVar3;
        h hVar4 = new h(new t(4));
        f95574e = hVar4;
        h hVar5 = new h(new t(5));
        f95575f = hVar5;
        h hVar6 = new h(new t(6));
        f95576g = hVar6;
        h hVar7 = new h(new t(7));
        f95577h = hVar7;
        HashMap hashMap = new HashMap();
        f95578i = hashMap;
        hashMap.put(hVar.f95579a, hVar);
        f95578i.put(hVar2.f95579a, hVar2);
        f95578i.put(hVar3.f95579a, hVar3);
        f95578i.put(hVar4.f95579a, hVar4);
        f95578i.put(hVar5.f95579a, hVar5);
        f95578i.put(hVar6.f95579a, hVar6);
        f95578i.put(hVar7.f95579a, hVar7);
    }

    private h(t tVar) {
        this.f95579a = tVar;
    }

    public static h J(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj == null) {
            return null;
        }
        h hVar = (h) f95578i.get(t.Z(obj));
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
    }

    public c0 o() {
        return this.f95579a;
    }
}
