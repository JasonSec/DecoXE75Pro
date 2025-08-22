package org.bouncycastle.tsp;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.asn1.ess.c;
import org.bouncycastle.asn1.ess.g;
import org.bouncycastle.asn1.ess.h;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.tsp.j;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.h0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSAttributeTableGenerationException;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.b2;
import org.bouncycastle.cms.d;
import org.bouncycastle.cms.e0;
import org.bouncycastle.cms.m0;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.e;
import org.bouncycastle.util.q;

public class i {

    /* renamed from: n  reason: collision with root package name */
    public static final int f102349n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f102350o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f102351p = 2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f102352q = 2;

    /* renamed from: r  reason: collision with root package name */
    public static final int f102353r = 3;

    /* renamed from: a  reason: collision with root package name */
    private int f102354a;

    /* renamed from: b  reason: collision with root package name */
    private Locale f102355b;

    /* renamed from: c  reason: collision with root package name */
    private int f102356c;

    /* renamed from: d  reason: collision with root package name */
    private int f102357d;

    /* renamed from: e  reason: collision with root package name */
    private int f102358e;

    /* renamed from: f  reason: collision with root package name */
    boolean f102359f;

    /* renamed from: g  reason: collision with root package name */
    b0 f102360g;

    /* renamed from: h  reason: collision with root package name */
    private y f102361h;

    /* renamed from: i  reason: collision with root package name */
    private List f102362i;

    /* renamed from: j  reason: collision with root package name */
    private List f102363j;

    /* renamed from: k  reason: collision with root package name */
    private List f102364k;

    /* renamed from: l  reason: collision with root package name */
    private Map f102365l;

    /* renamed from: m  reason: collision with root package name */
    private b2 f102366m;

    class a implements d {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b2 f102367g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ c f102368h;

        a(b2 b2Var, c cVar) {
            this.f102367g = b2Var;
            this.f102368h = cVar;
        }

        public org.bouncycastle.asn1.cms.b a(Map map) throws CMSAttributeTableGenerationException {
            org.bouncycastle.asn1.cms.b a10 = this.f102367g.j().a(map);
            y yVar = s.f96797b7;
            return a10.d(yVar) == null ? a10.a(yVar, new g(this.f102368h)) : a10;
        }
    }

    class b implements d {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ b2 f102370g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.ess.d f102371h;

        b(b2 b2Var, org.bouncycastle.asn1.ess.d dVar) {
            this.f102370g = b2Var;
            this.f102371h = dVar;
        }

        public org.bouncycastle.asn1.cms.b a(Map map) throws CMSAttributeTableGenerationException {
            org.bouncycastle.asn1.cms.b a10 = this.f102370g.j().a(map);
            y yVar = s.f96800c7;
            return a10.d(yVar) == null ? a10.a(yVar, new h(this.f102371h)) : a10;
        }
    }

    public i(b2 b2Var, o oVar, y yVar) throws IllegalArgumentException, TSPException {
        this(b2Var, oVar, yVar, false);
    }

    public i(b2 b2Var, o oVar, y yVar, boolean z10) throws IllegalArgumentException, TSPException {
        b2 b2Var2;
        this.f102354a = 0;
        h0 h0Var = null;
        this.f102355b = null;
        this.f102356c = -1;
        this.f102357d = -1;
        this.f102358e = -1;
        this.f102359f = false;
        this.f102360g = null;
        this.f102362i = new ArrayList();
        this.f102363j = new ArrayList();
        this.f102364k = new ArrayList();
        this.f102365l = new HashMap();
        this.f102366m = b2Var;
        this.f102361h = yVar;
        if (b2Var.l()) {
            X509CertificateHolder b10 = b2Var.b();
            c.e(b10);
            try {
                OutputStream outputStream = oVar.getOutputStream();
                outputStream.write(b10.getEncoded());
                outputStream.close();
                if (oVar.a().J().T(org.bouncycastle.asn1.oiw.b.f96700i)) {
                    b2Var2 = new b2(b2Var, new a(b2Var, new c(oVar.c(), z10 ? new h0(new c0(new b0(b10.getIssuer())), b10.getSerialNumber()) : h0Var)), b2Var.k());
                } else {
                    b2Var2 = new b2(b2Var, new b(b2Var, new org.bouncycastle.asn1.ess.d(new org.bouncycastle.asn1.x509.b(oVar.a().J()), oVar.c(), z10 ? new h0(new c0(new b0(b10.getIssuer())), new t(b10.getSerialNumber())) : h0Var)), b2Var.k());
                }
                this.f102366m = b2Var2;
            } catch (IOException e10) {
                throw new TSPException("Exception processing certificate.", e10);
            }
        } else {
            throw new IllegalArgumentException("SignerInfoGenerator must have an associated certificate");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0067, code lost:
        if (r1.length() > r4) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0070, code lost:
        if (r1.length() > r4) goto L_0x0072;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0086 A[LOOP:0: B:21:0x0079->B:23:0x0086, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0096  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.asn1.o e(java.util.Date r6) throws org.bouncycastle.tsp.TSPException {
        /*
            r5 = this;
            java.util.Locale r0 = r5.f102355b
            java.lang.String r1 = "yyyyMMddHHmmss.SSS"
            if (r0 != 0) goto L_0x000c
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r0.<init>(r1)
            goto L_0x0013
        L_0x000c:
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.util.Locale r2 = r5.f102355b
            r0.<init>(r1, r2)
        L_0x0013:
            java.util.SimpleTimeZone r1 = new java.util.SimpleTimeZone
            r2 = 0
            java.lang.String r3 = "Z"
            r1.<init>(r2, r3)
            r0.setTimeZone(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = r0.format(r6)
            r1.<init>(r6)
            java.lang.String r6 = "."
            int r6 = r1.indexOf(r6)
            if (r6 >= 0) goto L_0x003c
            r1.append(r3)
            org.bouncycastle.asn1.o r6 = new org.bouncycastle.asn1.o
            java.lang.String r0 = r1.toString()
            r6.<init>((java.lang.String) r0)
            return r6
        L_0x003c:
            int r0 = r5.f102354a
            r2 = 1
            if (r0 == r2) goto L_0x006a
            r4 = 2
            if (r0 == r4) goto L_0x0061
            r4 = 3
            if (r0 != r4) goto L_0x0048
            goto L_0x0079
        L_0x0048:
            org.bouncycastle.tsp.TSPException r6 = new org.bouncycastle.tsp.TSPException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unknown time-stamp resolution: "
            r0.append(r1)
            int r1 = r5.f102354a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L_0x0061:
            int r0 = r1.length()
            int r4 = r6 + 3
            if (r0 <= r4) goto L_0x0079
            goto L_0x0072
        L_0x006a:
            int r0 = r1.length()
            int r4 = r6 + 2
            if (r0 <= r4) goto L_0x0079
        L_0x0072:
            int r0 = r1.length()
            r1.delete(r4, r0)
        L_0x0079:
            int r0 = r1.length()
            int r0 = r0 - r2
            char r0 = r1.charAt(r0)
            r4 = 48
            if (r0 != r4) goto L_0x008f
            int r0 = r1.length()
            int r0 = r0 - r2
            r1.deleteCharAt(r0)
            goto L_0x0079
        L_0x008f:
            int r0 = r1.length()
            int r0 = r0 - r2
            if (r0 != r6) goto L_0x009e
            int r6 = r1.length()
            int r6 = r6 - r2
            r1.deleteCharAt(r6)
        L_0x009e:
            r1.append(r3)
            org.bouncycastle.asn1.o r6 = new org.bouncycastle.asn1.o
            java.lang.String r0 = r1.toString()
            r6.<init>((java.lang.String) r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.tsp.i.e(java.util.Date):org.bouncycastle.asn1.o");
    }

    public void a(org.bouncycastle.util.s sVar) {
        this.f102364k.addAll(sVar.b((q) null));
    }

    public void b(org.bouncycastle.util.s sVar) {
        this.f102363j.addAll(sVar.b((q) null));
    }

    public void c(org.bouncycastle.util.s sVar) {
        this.f102362i.addAll(sVar.b((q) null));
    }

    public void d(y yVar, org.bouncycastle.util.s sVar) {
        this.f102365l.put(yVar, sVar.b((q) null));
    }

    public h f(d dVar, BigInteger bigInteger, Date date) throws TSPException {
        return g(dVar, bigInteger, date, (z) null);
    }

    public h g(d dVar, BigInteger bigInteger, Date date, z zVar) throws TSPException {
        org.bouncycastle.asn1.tsp.a aVar;
        z zVar2;
        org.bouncycastle.asn1.o oVar;
        org.bouncycastle.asn1.tsp.h hVar = new org.bouncycastle.asn1.tsp.h(dVar.h(), dVar.j());
        int i10 = this.f102356c;
        if (i10 > 0 || this.f102357d > 0 || this.f102358e > 0) {
            aVar = new org.bouncycastle.asn1.tsp.a(i10 > 0 ? new t((long) this.f102356c) : null, this.f102357d > 0 ? new t((long) this.f102357d) : null, this.f102358e > 0 ? new t((long) this.f102358e) : null);
        } else {
            aVar = null;
        }
        boolean z10 = this.f102359f;
        f c02 = z10 ? f.c0(z10) : null;
        t tVar = dVar.l() != null ? new t(dVar.l()) : null;
        y yVar = this.f102361h;
        if (dVar.m() != null) {
            yVar = dVar.m();
        }
        y yVar2 = yVar;
        z g10 = dVar.g();
        if (zVar != null) {
            a0 a0Var = new a0();
            if (g10 != null) {
                Enumeration a02 = g10.a0();
                while (a02.hasMoreElements()) {
                    a0Var.c(g10.L(y.e0(a02.nextElement())));
                }
            }
            Enumeration a03 = zVar.a0();
            while (a03.hasMoreElements()) {
                a0Var.c(zVar.L(y.e0(a03.nextElement())));
            }
            zVar2 = a0Var.e();
        } else {
            zVar2 = g10;
        }
        if (this.f102354a == 0) {
            oVar = this.f102355b == null ? new org.bouncycastle.asn1.o(date) : new org.bouncycastle.asn1.o(date, this.f102355b);
        } else {
            oVar = e(date);
        }
        j jVar = new j(yVar2, hVar, new t(bigInteger), oVar, aVar, c02, tVar, this.f102360g, zVar2);
        try {
            m0 m0Var = new m0();
            if (dVar.b()) {
                m0Var.f(new e(this.f102362i));
                m0Var.b(new e(this.f102364k));
            }
            m0Var.d(new e(this.f102363j));
            if (!this.f102365l.isEmpty()) {
                for (y yVar3 : this.f102365l.keySet()) {
                    m0Var.h(yVar3, new e((Collection) this.f102365l.get(yVar3)));
                }
            }
            m0Var.i(this.f102366m);
            return new h(m0Var.n(new e0(s.B6, jVar.G(org.bouncycastle.asn1.j.f96487a)), true));
        } catch (CMSException e10) {
            throw new TSPException("Error generating time-stamp token", e10);
        } catch (IOException e11) {
            throw new TSPException("Exception encoding info", e11);
        }
    }

    public void h(int i10) {
        this.f102358e = i10;
    }

    public void i(int i10) {
        this.f102357d = i10;
    }

    public void j(int i10) {
        this.f102356c = i10;
    }

    public void k(Locale locale) {
        this.f102355b = locale;
    }

    public void l(boolean z10) {
        this.f102359f = z10;
    }

    public void m(int i10) {
        this.f102354a = i10;
    }

    public void n(b0 b0Var) {
        this.f102360g = b0Var;
    }
}
