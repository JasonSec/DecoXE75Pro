package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.w;
import org.bouncycastle.util.j;

public class m extends w {

    /* renamed from: b  reason: collision with root package name */
    public static final int f97375b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97376c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f97377d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97378e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97379f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97380g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f97381h = 6;

    /* renamed from: i  reason: collision with root package name */
    public static final int f97382i = 8;

    /* renamed from: j  reason: collision with root package name */
    public static final int f97383j = 9;

    /* renamed from: k  reason: collision with root package name */
    public static final int f97384k = 10;

    /* renamed from: l  reason: collision with root package name */
    public static final int f97385l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f97386m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f97387n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f97388o = 3;

    /* renamed from: p  reason: collision with root package name */
    public static final int f97389p = 4;

    /* renamed from: q  reason: collision with root package name */
    public static final int f97390q = 5;

    /* renamed from: r  reason: collision with root package name */
    public static final int f97391r = 6;

    /* renamed from: s  reason: collision with root package name */
    public static final int f97392s = 8;

    /* renamed from: t  reason: collision with root package name */
    public static final int f97393t = 9;

    /* renamed from: u  reason: collision with root package name */
    public static final int f97394u = 10;

    /* renamed from: v  reason: collision with root package name */
    private static final String[] f97395v = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* renamed from: w  reason: collision with root package name */
    private static final Hashtable f97396w = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    private k f97397a;

    private m(int i10) {
        if (i10 >= 0) {
            this.f97397a = new k(i10);
            return;
        }
        throw new IllegalArgumentException("Invalid CRL reason : not in (0..MAX)");
    }

    public static m J(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return L(k.Z(obj).e0());
        }
        return null;
    }

    public static m L(int i10) {
        Integer g10 = j.g(i10);
        Hashtable hashtable = f97396w;
        if (!hashtable.containsKey(g10)) {
            hashtable.put(g10, new m(i10));
        }
        return (m) hashtable.get(g10);
    }

    public BigInteger K() {
        return this.f97397a.b0();
    }

    public c0 o() {
        return this.f97397a;
    }

    public String toString() {
        int intValue = K().intValue();
        String str = (intValue < 0 || intValue > 10) ? "invalid" : f97395v[intValue];
        return "CRLReason: " + str;
    }
}
