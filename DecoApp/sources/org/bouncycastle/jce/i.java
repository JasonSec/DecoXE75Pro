package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.security.cert.LDAPCertStoreParameters;
import org.bouncycastle.x509.s;

public class i implements s, CertStoreParameters {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;

    /* renamed from: a  reason: collision with root package name */
    private String f99542a;

    /* renamed from: b  reason: collision with root package name */
    private String f99543b;

    /* renamed from: c  reason: collision with root package name */
    private String f99544c;

    /* renamed from: d  reason: collision with root package name */
    private String f99545d;

    /* renamed from: e  reason: collision with root package name */
    private String f99546e;

    /* renamed from: f  reason: collision with root package name */
    private String f99547f;

    /* renamed from: g  reason: collision with root package name */
    private String f99548g;

    /* renamed from: h  reason: collision with root package name */
    private String f99549h;

    /* renamed from: i  reason: collision with root package name */
    private String f99550i;

    /* renamed from: j  reason: collision with root package name */
    private String f99551j;

    /* renamed from: k  reason: collision with root package name */
    private String f99552k;

    /* renamed from: l  reason: collision with root package name */
    private String f99553l;

    /* renamed from: m  reason: collision with root package name */
    private String f99554m;

    /* renamed from: n  reason: collision with root package name */
    private String f99555n;

    /* renamed from: o  reason: collision with root package name */
    private String f99556o;

    /* renamed from: p  reason: collision with root package name */
    private String f99557p;

    /* renamed from: q  reason: collision with root package name */
    private String f99558q;

    /* renamed from: r  reason: collision with root package name */
    private String f99559r;

    /* renamed from: s  reason: collision with root package name */
    private String f99560s;

    /* renamed from: t  reason: collision with root package name */
    private String f99561t;

    /* renamed from: u  reason: collision with root package name */
    private String f99562u;

    /* renamed from: v  reason: collision with root package name */
    private String f99563v;

    /* renamed from: w  reason: collision with root package name */
    private String f99564w;

    /* renamed from: x  reason: collision with root package name */
    private String f99565x;

    /* renamed from: y  reason: collision with root package name */
    private String f99566y;

    /* renamed from: z  reason: collision with root package name */
    private String f99567z;

    public static class b {
        /* access modifiers changed from: private */
        public String A;
        /* access modifiers changed from: private */
        public String B;
        /* access modifiers changed from: private */
        public String C;
        /* access modifiers changed from: private */
        public String D;
        /* access modifiers changed from: private */
        public String E;
        /* access modifiers changed from: private */
        public String F;
        /* access modifiers changed from: private */
        public String G;
        /* access modifiers changed from: private */
        public String H;
        /* access modifiers changed from: private */
        public String I;
        /* access modifiers changed from: private */
        public String J;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f99568a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f99569b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f99570c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f99571d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f99572e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f99573f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public String f99574g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public String f99575h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public String f99576i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public String f99577j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public String f99578k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public String f99579l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public String f99580m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public String f99581n;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public String f99582o;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public String f99583p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public String f99584q;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public String f99585r;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public String f99586s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public String f99587t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public String f99588u;
        /* access modifiers changed from: private */

        /* renamed from: v  reason: collision with root package name */
        public String f99589v;
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public String f99590w;
        /* access modifiers changed from: private */

        /* renamed from: x  reason: collision with root package name */
        public String f99591x;
        /* access modifiers changed from: private */

        /* renamed from: y  reason: collision with root package name */
        public String f99592y;
        /* access modifiers changed from: private */

        /* renamed from: z  reason: collision with root package name */
        public String f99593z;

        public b() {
            this("ldap://localhost:389", "");
        }

        public b(String str, String str2) {
            this.f99568a = str;
            if (str2 == null) {
                this.f99569b = "";
            } else {
                this.f99569b = str2;
            }
            this.f99570c = "userCertificate";
            this.f99571d = "cACertificate";
            this.f99572e = "crossCertificatePair";
            this.f99573f = "certificateRevocationList";
            this.f99574g = "deltaRevocationList";
            this.f99575h = "authorityRevocationList";
            this.f99576i = "attributeCertificateAttribute";
            this.f99577j = "aACertificate";
            this.f99578k = "attributeDescriptorCertificate";
            this.f99579l = "attributeCertificateRevocationList";
            this.f99580m = "attributeAuthorityRevocationList";
            this.f99581n = "cn";
            this.f99582o = "cn ou o";
            this.f99583p = "cn ou o";
            this.f99584q = "cn ou o";
            this.f99585r = "cn ou o";
            this.f99586s = "cn ou o";
            this.f99587t = "cn";
            this.f99588u = "cn o ou";
            this.f99589v = "cn o ou";
            this.f99590w = "cn o ou";
            this.f99591x = "cn o ou";
            this.f99592y = "cn";
            this.f99593z = "o ou";
            this.A = "o ou";
            this.B = "o ou";
            this.C = "o ou";
            this.D = "o ou";
            this.E = "cn";
            this.F = "o ou";
            this.G = "o ou";
            this.H = "o ou";
            this.I = "o ou";
            this.J = "uid serialNumber cn";
        }

        public i K() {
            if (this.f99581n != null && this.f99582o != null && this.f99583p != null && this.f99584q != null && this.f99585r != null && this.f99586s != null && this.f99587t != null && this.f99588u != null && this.f99589v != null && this.f99590w != null && this.f99591x != null && this.f99592y != null && this.f99593z != null && this.A != null && this.B != null && this.C != null && this.D != null && this.E != null && this.F != null && this.G != null && this.H != null && this.I != null) {
                return new i(this);
            }
            throw new IllegalArgumentException("Necessary parameters not specified.");
        }

        public b L(String str) {
            this.f99577j = str;
            return this;
        }

        public b M(String str) {
            this.F = str;
            return this;
        }

        public b N(String str) {
            this.f99580m = str;
            return this;
        }

        public b O(String str) {
            this.I = str;
            return this;
        }

        public b P(String str) {
            this.f99576i = str;
            return this;
        }

        public b Q(String str) {
            this.E = str;
            return this;
        }

        public b R(String str) {
            this.f99579l = str;
            return this;
        }

        public b S(String str) {
            this.H = str;
            return this;
        }

        public b T(String str) {
            this.f99578k = str;
            return this;
        }

        public b U(String str) {
            this.G = str;
            return this;
        }

        public b V(String str) {
            this.f99575h = str;
            return this;
        }

        public b W(String str) {
            this.D = str;
            return this;
        }

        public b X(String str) {
            this.f99571d = str;
            return this;
        }

        public b Y(String str) {
            this.f99593z = str;
            return this;
        }

        public b Z(String str) {
            this.f99573f = str;
            return this;
        }

        public b a0(String str) {
            this.B = str;
            return this;
        }

        public b b0(String str) {
            this.f99572e = str;
            return this;
        }

        public b c0(String str) {
            this.A = str;
            return this;
        }

        public b d0(String str) {
            this.f99574g = str;
            return this;
        }

        public b e0(String str) {
            this.C = str;
            return this;
        }

        public b f0(String str) {
            this.f99588u = str;
            return this;
        }

        public b g0(String str) {
            this.f99591x = str;
            return this;
        }

        public b h0(String str) {
            this.f99587t = str;
            return this;
        }

        public b i0(String str) {
            this.f99590w = str;
            return this;
        }

        public b j0(String str) {
            this.f99589v = str;
            return this;
        }

        public b k0(String str) {
            this.f99586s = str;
            return this;
        }

        public b l0(String str) {
            this.f99582o = str;
            return this;
        }

        public b m0(String str) {
            this.f99584q = str;
            return this;
        }

        public b n0(String str) {
            this.f99583p = str;
            return this;
        }

        public b o0(String str) {
            this.f99585r = str;
            return this;
        }

        public b p0(String str) {
            this.f99581n = str;
            return this;
        }

        public b q0(String str) {
            this.J = str;
            return this;
        }

        public b r0(String str) {
            this.f99570c = str;
            return this;
        }

        public b s0(String str) {
            this.f99592y = str;
            return this;
        }
    }

    private i(b bVar) {
        this.f99542a = bVar.f99568a;
        this.f99543b = bVar.f99569b;
        this.f99544c = bVar.f99570c;
        this.f99545d = bVar.f99571d;
        this.f99546e = bVar.f99572e;
        this.f99547f = bVar.f99573f;
        this.f99548g = bVar.f99574g;
        this.f99549h = bVar.f99575h;
        this.f99550i = bVar.f99576i;
        this.f99551j = bVar.f99577j;
        this.f99552k = bVar.f99578k;
        this.f99553l = bVar.f99579l;
        this.f99554m = bVar.f99580m;
        this.f99555n = bVar.f99581n;
        this.f99556o = bVar.f99582o;
        this.f99557p = bVar.f99583p;
        this.f99558q = bVar.f99584q;
        this.f99559r = bVar.f99585r;
        this.f99560s = bVar.f99586s;
        this.f99561t = bVar.f99587t;
        this.f99562u = bVar.f99588u;
        this.f99563v = bVar.f99589v;
        this.f99564w = bVar.f99590w;
        this.f99565x = bVar.f99591x;
        this.f99566y = bVar.f99592y;
        this.f99567z = bVar.f99593z;
        this.A = bVar.A;
        this.B = bVar.B;
        this.C = bVar.C;
        this.D = bVar.D;
        this.E = bVar.E;
        this.F = bVar.F;
        this.G = bVar.G;
        this.H = bVar.H;
        this.I = bVar.I;
        this.J = bVar.J;
    }

    public static i A(LDAPCertStoreParameters lDAPCertStoreParameters) {
        return new b("ldap://" + lDAPCertStoreParameters.getServerName() + ":" + lDAPCertStoreParameters.getPort(), "").K();
    }

    private int a(int i10, Object obj) {
        return (i10 * 29) + (obj == null ? 0 : obj.hashCode());
    }

    private boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public String B() {
        return this.f99562u;
    }

    public String C() {
        return this.f99565x;
    }

    public String D() {
        return this.f99561t;
    }

    public String E() {
        return this.f99564w;
    }

    public String F() {
        return this.f99563v;
    }

    public String G() {
        return this.f99560s;
    }

    public String H() {
        return this.f99556o;
    }

    public String I() {
        return this.f99558q;
    }

    public String J() {
        return this.f99557p;
    }

    public String K() {
        return this.f99559r;
    }

    public String L() {
        return this.f99542a;
    }

    public String M() {
        return this.f99555n;
    }

    public String N() {
        return this.J;
    }

    public String O() {
        return this.f99544c;
    }

    public String P() {
        return this.f99566y;
    }

    public Object clone() {
        return this;
    }

    public boolean d(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return b(this.f99542a, iVar.f99542a) && b(this.f99543b, iVar.f99543b) && b(this.f99544c, iVar.f99544c) && b(this.f99545d, iVar.f99545d) && b(this.f99546e, iVar.f99546e) && b(this.f99547f, iVar.f99547f) && b(this.f99548g, iVar.f99548g) && b(this.f99549h, iVar.f99549h) && b(this.f99550i, iVar.f99550i) && b(this.f99551j, iVar.f99551j) && b(this.f99552k, iVar.f99552k) && b(this.f99553l, iVar.f99553l) && b(this.f99554m, iVar.f99554m) && b(this.f99555n, iVar.f99555n) && b(this.f99556o, iVar.f99556o) && b(this.f99557p, iVar.f99557p) && b(this.f99558q, iVar.f99558q) && b(this.f99559r, iVar.f99559r) && b(this.f99560s, iVar.f99560s) && b(this.f99561t, iVar.f99561t) && b(this.f99562u, iVar.f99562u) && b(this.f99563v, iVar.f99563v) && b(this.f99564w, iVar.f99564w) && b(this.f99565x, iVar.f99565x) && b(this.f99566y, iVar.f99566y) && b(this.f99567z, iVar.f99567z) && b(this.A, iVar.A) && b(this.B, iVar.B) && b(this.C, iVar.C) && b(this.D, iVar.D) && b(this.E, iVar.E) && b(this.F, iVar.F) && b(this.G, iVar.G) && b(this.H, iVar.H) && b(this.I, iVar.I) && b(this.J, iVar.J);
    }

    public String e() {
        return this.f99551j;
    }

    public String f() {
        return this.F;
    }

    public String g() {
        return this.f99554m;
    }

    public String h() {
        return this.I;
    }

    public int hashCode() {
        return a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(0, this.f99544c), this.f99545d), this.f99546e), this.f99547f), this.f99548g), this.f99549h), this.f99550i), this.f99551j), this.f99552k), this.f99553l), this.f99554m), this.f99555n), this.f99556o), this.f99557p), this.f99558q), this.f99559r), this.f99560s), this.f99561t), this.f99562u), this.f99563v), this.f99564w), this.f99565x), this.f99566y), this.f99567z), this.A), this.B), this.C), this.D), this.E), this.F), this.G), this.H), this.I), this.J);
    }

    public String i() {
        return this.f99550i;
    }

    public String j() {
        return this.E;
    }

    public String k() {
        return this.f99553l;
    }

    public String l() {
        return this.H;
    }

    public String n() {
        return this.f99552k;
    }

    public String o() {
        return this.G;
    }

    public String p() {
        return this.f99549h;
    }

    public String q() {
        return this.D;
    }

    public String r() {
        return this.f99543b;
    }

    public String s() {
        return this.f99545d;
    }

    public String t() {
        return this.f99567z;
    }

    public String u() {
        return this.f99547f;
    }

    public String v() {
        return this.B;
    }

    public String w() {
        return this.f99546e;
    }

    public String x() {
        return this.A;
    }

    public String y() {
        return this.f99548g;
    }

    public String z() {
        return this.C;
    }
}
