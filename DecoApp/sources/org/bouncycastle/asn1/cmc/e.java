package org.bouncycastle.asn1.cmc;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final e f95514b;

    /* renamed from: c  reason: collision with root package name */
    public static final e f95515c;

    /* renamed from: d  reason: collision with root package name */
    public static final e f95516d;

    /* renamed from: e  reason: collision with root package name */
    public static final e f95517e;

    /* renamed from: f  reason: collision with root package name */
    public static final e f95518f;

    /* renamed from: g  reason: collision with root package name */
    public static final e f95519g;

    /* renamed from: h  reason: collision with root package name */
    public static final e f95520h;

    /* renamed from: i  reason: collision with root package name */
    public static final e f95521i;

    /* renamed from: j  reason: collision with root package name */
    public static final e f95522j;

    /* renamed from: k  reason: collision with root package name */
    public static final e f95523k;

    /* renamed from: l  reason: collision with root package name */
    public static final e f95524l;

    /* renamed from: m  reason: collision with root package name */
    public static final e f95525m;

    /* renamed from: n  reason: collision with root package name */
    public static final e f95526n;

    /* renamed from: o  reason: collision with root package name */
    public static final e f95527o;

    /* renamed from: p  reason: collision with root package name */
    private static Map f95528p;

    /* renamed from: a  reason: collision with root package name */
    private final t f95529a;

    static {
        e eVar = new e(new t(0));
        f95514b = eVar;
        e eVar2 = new e(new t(1));
        f95515c = eVar2;
        e eVar3 = new e(new t(2));
        f95516d = eVar3;
        e eVar4 = new e(new t(3));
        f95517e = eVar4;
        e eVar5 = new e(new t(4));
        f95518f = eVar5;
        e eVar6 = new e(new t(5));
        f95519g = eVar6;
        e eVar7 = new e(new t(6));
        f95520h = eVar7;
        e eVar8 = new e(new t(7));
        f95521i = eVar8;
        e eVar9 = new e(new t(8));
        f95522j = eVar9;
        e eVar10 = new e(new t(9));
        f95523k = eVar10;
        e eVar11 = new e(new t(10));
        f95524l = eVar11;
        e eVar12 = new e(new t(11));
        f95525m = eVar12;
        e eVar13 = new e(new t(12));
        f95526n = eVar13;
        e eVar14 = eVar12;
        e eVar15 = new e(new t(13));
        f95527o = eVar15;
        HashMap hashMap = new HashMap();
        f95528p = hashMap;
        hashMap.put(eVar.f95529a, eVar);
        f95528p.put(eVar2.f95529a, eVar2);
        f95528p.put(eVar3.f95529a, eVar3);
        f95528p.put(eVar4.f95529a, eVar4);
        f95528p.put(eVar5.f95529a, eVar5);
        f95528p.put(eVar9.f95529a, eVar9);
        f95528p.put(eVar6.f95529a, eVar6);
        f95528p.put(eVar7.f95529a, eVar7);
        f95528p.put(eVar8.f95529a, eVar8);
        f95528p.put(eVar9.f95529a, eVar9);
        f95528p.put(eVar10.f95529a, eVar10);
        f95528p.put(eVar5.f95529a, eVar5);
        f95528p.put(eVar9.f95529a, eVar9);
        f95528p.put(eVar11.f95529a, eVar11);
        f95528p.put(eVar14.f95529a, eVar14);
        e eVar16 = eVar13;
        f95528p.put(eVar16.f95529a, eVar16);
        f95528p.put(eVar15.f95529a, eVar15);
    }

    private e(t tVar) {
        this.f95529a = tVar;
    }

    public static e J(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj == null) {
            return null;
        }
        e eVar = (e) f95528p.get(t.Z(obj));
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("unknown object in getInstance(): " + obj.getClass().getName());
    }

    public c0 o() {
        return this.f95529a;
    }
}
