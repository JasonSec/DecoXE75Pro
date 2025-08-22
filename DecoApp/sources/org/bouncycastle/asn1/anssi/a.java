package org.bouncycastle.asn1.anssi;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.m;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.h;

public class a {

    /* renamed from: a  reason: collision with root package name */
    static m f95482a = new C0607a();

    /* renamed from: b  reason: collision with root package name */
    static final Hashtable f95483b = new Hashtable();

    /* renamed from: c  reason: collision with root package name */
    static final Hashtable f95484c = new Hashtable();

    /* renamed from: d  reason: collision with root package name */
    static final Hashtable f95485d = new Hashtable();

    /* renamed from: org.bouncycastle.asn1.anssi.a$a  reason: collision with other inner class name */
    static class C0607a extends m {
        C0607a() {
        }

        /* access modifiers changed from: protected */
        public l a() {
            BigInteger a10 = a.g("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03");
            BigInteger a11 = a.g("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00");
            BigInteger a12 = a.g("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F");
            BigInteger a13 = a.g("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1");
            BigInteger valueOf = BigInteger.valueOf(1);
            e b10 = a.e(new e.f(a10, a11, a12, a13, valueOf));
            return new l(b10, a.d(b10, "04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB"), a13, valueOf, (byte[]) null);
        }
    }

    static {
        f("FRP256v1", b.f95486a, f95482a);
    }

    /* access modifiers changed from: private */
    public static n d(e eVar, String str) {
        n nVar = new n(eVar, h.d(str));
        b0.c(nVar.J());
        return nVar;
    }

    /* access modifiers changed from: private */
    public static e e(e eVar) {
        return eVar;
    }

    static void f(String str, y yVar, m mVar) {
        f95483b.put(Strings.k(str), yVar);
        f95485d.put(yVar, str);
        f95484c.put(yVar, mVar);
    }

    /* access modifiers changed from: private */
    public static BigInteger g(String str) {
        return new BigInteger(1, h.d(str));
    }

    public static l h(String str) {
        y l10 = l(str);
        if (l10 == null) {
            return null;
        }
        return i(l10);
    }

    public static l i(y yVar) {
        m mVar = (m) f95484c.get(yVar);
        if (mVar == null) {
            return null;
        }
        return mVar.b();
    }

    public static String j(y yVar) {
        return (String) f95485d.get(yVar);
    }

    public static Enumeration k() {
        return f95485d.elements();
    }

    public static y l(String str) {
        return (y) f95483b.get(Strings.k(str));
    }
}
