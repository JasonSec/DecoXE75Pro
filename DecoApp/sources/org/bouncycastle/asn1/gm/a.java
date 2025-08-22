package org.bouncycastle.asn1.gm;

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
    static m f96369a = new C0608a();

    /* renamed from: b  reason: collision with root package name */
    static m f96370b = new b();

    /* renamed from: c  reason: collision with root package name */
    static final Hashtable f96371c = new Hashtable();

    /* renamed from: d  reason: collision with root package name */
    static final Hashtable f96372d = new Hashtable();

    /* renamed from: e  reason: collision with root package name */
    static final Hashtable f96373e = new Hashtable();

    /* renamed from: org.bouncycastle.asn1.gm.a$a  reason: collision with other inner class name */
    static class C0608a extends m {
        C0608a() {
        }

        /* access modifiers changed from: protected */
        public l a() {
            BigInteger a10 = a.g("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF");
            BigInteger a11 = a.g("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC");
            BigInteger a12 = a.g("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93");
            BigInteger a13 = a.g("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123");
            BigInteger valueOf = BigInteger.valueOf(1);
            e b10 = a.e(new e.f(a10, a11, a12, a13, valueOf));
            return new l(b10, a.d(b10, "0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0"), a13, valueOf, (byte[]) null);
        }
    }

    static class b extends m {
        b() {
        }

        /* access modifiers changed from: protected */
        public l a() {
            BigInteger a10 = a.g("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F");
            BigInteger a11 = a.g("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985");
            BigInteger a12 = a.g("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1");
            BigInteger a13 = a.g("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677");
            BigInteger valueOf = BigInteger.valueOf(1);
            e b10 = a.e(new e.f(a10, a11, a12, a13, valueOf));
            return new l(b10, a.d(b10, "044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2"), a13, valueOf, (byte[]) null);
        }
    }

    static {
        f("wapip192v1", b.J, f96370b);
        f("sm2p256v1", b.F, f96369a);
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
        f96371c.put(Strings.k(str), yVar);
        f96373e.put(yVar, str);
        f96372d.put(yVar, mVar);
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
        m mVar = (m) f96372d.get(yVar);
        if (mVar == null) {
            return null;
        }
        return mVar.b();
    }

    public static String j(y yVar) {
        return (String) f96373e.get(yVar);
    }

    public static Enumeration k() {
        return f96373e.elements();
    }

    public static y l(String str) {
        return (y) f96371c.get(Strings.k(str));
    }
}
