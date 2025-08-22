package org.bouncycastle.cms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.k0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.n;

public class p0 {
    private static final String A;
    private static final String B;
    private static final String C;
    private static final String D;
    private static final Set E;
    private static final Map F;

    /* renamed from: g  reason: collision with root package name */
    public static final String f22134g = k.f95921t4.d0();

    /* renamed from: h  reason: collision with root package name */
    public static final String f22135h;

    /* renamed from: i  reason: collision with root package name */
    public static final String f22136i;

    /* renamed from: j  reason: collision with root package name */
    public static final String f22137j;

    /* renamed from: k  reason: collision with root package name */
    public static final String f22138k;

    /* renamed from: l  reason: collision with root package name */
    public static final String f22139l;

    /* renamed from: m  reason: collision with root package name */
    public static final String f22140m = s.I5.d0();

    /* renamed from: n  reason: collision with root package name */
    public static final String f22141n = a.f96024b.d0();

    /* renamed from: o  reason: collision with root package name */
    public static final String f22142o = b.f97009c.d0();

    /* renamed from: p  reason: collision with root package name */
    public static final String f22143p = b.f97008b.d0();

    /* renamed from: q  reason: collision with root package name */
    public static final String f22144q = b.f97010d.d0();

    /* renamed from: r  reason: collision with root package name */
    public static final String f22145r = s.Z4.d0();

    /* renamed from: s  reason: collision with root package name */
    public static final String f22146s;

    /* renamed from: t  reason: collision with root package name */
    public static final String f22147t;

    /* renamed from: u  reason: collision with root package name */
    public static final String f22148u = s.f96816i5.d0();

    /* renamed from: v  reason: collision with root package name */
    public static final String f22149v = a.f96034l.d0();

    /* renamed from: w  reason: collision with root package name */
    public static final String f22150w = a.f96035m.d0();

    /* renamed from: x  reason: collision with root package name */
    public static final String f22151x = vn.a.f98438g.d0();

    /* renamed from: y  reason: collision with root package name */
    public static final String f22152y = vn.a.f98439h.d0();

    /* renamed from: z  reason: collision with root package name */
    private static final String f22153z;

    /* renamed from: a  reason: collision with root package name */
    protected List f22154a;

    /* renamed from: b  reason: collision with root package name */
    protected List f22155b;

    /* renamed from: c  reason: collision with root package name */
    protected List f22156c;

    /* renamed from: d  reason: collision with root package name */
    protected List f22157d;

    /* renamed from: e  reason: collision with root package name */
    protected Map f22158e;

    /* renamed from: f  reason: collision with root package name */
    protected n f22159f;

    static {
        String d02 = org.bouncycastle.asn1.oiw.b.f96700i.d0();
        f22135h = d02;
        String d03 = d.f96592f.d0();
        f22136i = d03;
        String d04 = d.f96586c.d0();
        f22137j = d04;
        String d05 = d.f96588d.d0();
        f22138k = d05;
        String d06 = d.f96590e.d0();
        f22139l = d06;
        String d07 = r.F9.d0();
        f22146s = d07;
        y yVar = r.S8;
        String d08 = yVar.d0();
        f22147t = d08;
        String d09 = yVar.d0();
        f22153z = d09;
        String d010 = r.W8.d0();
        A = d010;
        String d011 = r.X8.d0();
        B = d011;
        String d012 = r.Y8.d0();
        C = d012;
        String d013 = r.Z8.d0();
        D = d013;
        HashSet hashSet = new HashSet();
        E = hashSet;
        HashMap hashMap = new HashMap();
        F = hashMap;
        hashSet.add(d07);
        hashSet.add(d08);
        hashSet.add(d09);
        hashSet.add(d010);
        hashSet.add(d011);
        hashSet.add(d012);
        hashSet.add(d013);
        hashMap.put(d02, d09);
        hashMap.put(d03, d010);
        hashMap.put(d04, d011);
        hashMap.put(d05, d012);
        hashMap.put(d06, d013);
    }

    protected p0() {
        this(new j());
    }

    protected p0(n nVar) {
        this.f22154a = new ArrayList();
        this.f22155b = new ArrayList();
        this.f22156c = new ArrayList();
        this.f22157d = new ArrayList();
        this.f22158e = new HashMap();
        this.f22159f = nVar;
    }

    public void a(X509AttributeCertificateHolder x509AttributeCertificateHolder) throws CMSException {
        this.f22154a.add(new n2(false, 2, (h) x509AttributeCertificateHolder.toASN1Structure()));
    }

    public void b(org.bouncycastle.util.s sVar) throws CMSException {
        this.f22154a.addAll(t0.h(sVar));
    }

    public void c(X509CRLHolder x509CRLHolder) {
        this.f22155b.add(x509CRLHolder.toASN1Structure());
    }

    public void d(org.bouncycastle.util.s sVar) throws CMSException {
        this.f22155b.addAll(t0.i(sVar));
    }

    public void e(X509CertificateHolder x509CertificateHolder) throws CMSException {
        this.f22154a.add(x509CertificateHolder.toASN1Structure());
    }

    public void f(org.bouncycastle.util.s sVar) throws CMSException {
        this.f22154a.addAll(t0.j(sVar));
    }

    public void g(y yVar, h hVar) {
        this.f22155b.add(new n2(false, 1, (h) new k0(yVar, hVar)));
    }

    public void h(y yVar, org.bouncycastle.util.s sVar) {
        this.f22155b.addAll(t0.k(yVar, sVar));
    }

    public void i(b2 b2Var) {
        this.f22157d.add(b2Var);
    }

    public void j(e2 e2Var) {
        for (d2 add : e2Var.c()) {
            this.f22156c.add(add);
        }
    }

    /* access modifiers changed from: protected */
    public Map k(y yVar, org.bouncycastle.asn1.x509.b bVar, byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put(d.f21842a, yVar);
        hashMap.put(d.f21845d, bVar);
        hashMap.put(d.f21843b, org.bouncycastle.util.a.p(bArr));
        return hashMap;
    }

    public Map l() {
        return new HashMap(this.f22158e);
    }
}
