package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.b3;
import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.cms.s0;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.j;
import org.bouncycastle.util.g;

public class l0 implements g {

    /* renamed from: f  reason: collision with root package name */
    private static final q0 f22090f = q0.f22161a;

    /* renamed from: g  reason: collision with root package name */
    private static final j f22091g = new j();

    /* renamed from: a  reason: collision with root package name */
    s0 f22092a;

    /* renamed from: b  reason: collision with root package name */
    n f22093b;

    /* renamed from: c  reason: collision with root package name */
    r0 f22094c;

    /* renamed from: d  reason: collision with root package name */
    e2 f22095d;

    /* renamed from: e  reason: collision with root package name */
    private Map f22096e;

    class a implements r0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f22097a;

        a(d0 d0Var) {
            this.f22097a = d0Var;
        }

        public Object a() {
            return this.f22097a.a();
        }

        public void b(OutputStream outputStream) throws IOException, CMSException {
            this.f22097a.b(outputStream);
        }

        public y getContentType() {
            return l0.this.f22092a.T().K();
        }
    }

    public l0(InputStream inputStream) throws CMSException {
        this(t0.t(inputStream));
    }

    public l0(Map map, n nVar) throws CMSException {
        this.f22096e = map;
        this.f22093b = nVar;
        this.f22092a = j();
    }

    public l0(Map map, byte[] bArr) throws CMSException {
        this(map, t0.v(bArr));
    }

    public l0(n nVar) throws CMSException {
        this.f22093b = nVar;
        s0 j10 = j();
        this.f22092a = j10;
        h J = j10.T().J();
        if (J != null) {
            this.f22094c = J instanceof z ? new e0(this.f22092a.T().K(), ((z) J).b0()) : new o1(this.f22092a.T().K(), J);
        } else {
            this.f22094c = null;
        }
    }

    public l0(d0 d0Var, InputStream inputStream) throws CMSException {
        this(d0Var, t0.t(new s(inputStream)));
    }

    public l0(d0 d0Var, n nVar) throws CMSException {
        if (d0Var instanceof r0) {
            this.f22094c = (r0) d0Var;
        } else {
            this.f22094c = new a(d0Var);
        }
        this.f22093b = nVar;
        this.f22092a = j();
    }

    public l0(d0 d0Var, byte[] bArr) throws CMSException {
        this(d0Var, t0.v(bArr));
    }

    private l0(l0 l0Var) {
        this.f22092a = l0Var.f22092a;
        this.f22093b = l0Var.f22093b;
        this.f22094c = l0Var.f22094c;
        this.f22095d = l0Var.f22095d;
    }

    public l0(byte[] bArr) throws CMSException {
        this(t0.v(bArr));
    }

    public static l0 a(l0 l0Var, b bVar) {
        Set<b> e10 = l0Var.e();
        b b10 = q0.f22161a.b(bVar, f22091g);
        if (e10.contains(b10)) {
            return l0Var;
        }
        l0 l0Var2 = new l0(l0Var);
        HashSet hashSet = new HashSet();
        for (b b11 : e10) {
            hashSet.add(q0.f22161a.b(b11, f22091g));
        }
        hashSet.add(b10);
        h0 d10 = t0.d(hashSet);
        f0 f0Var = (f0) l0Var.f22092a.o();
        i iVar = new i();
        iVar.a(f0Var.c0(0));
        iVar.a(d10);
        for (int i10 = 2; i10 != f0Var.size(); i10++) {
            iVar.a(f0Var.c0(i10));
        }
        l0Var2.f22092a = s0.V(new i1(iVar));
        l0Var2.f22093b = new n(l0Var2.f22093b.K(), l0Var2.f22092a);
        return l0Var2;
    }

    private s0 j() throws CMSException {
        try {
            return s0.V(this.f22093b.J());
        } catch (ClassCastException e10) {
            throw new CMSException("Malformed content.", e10);
        } catch (IllegalArgumentException e11) {
            throw new CMSException("Malformed content.", e11);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.cms.l0 o(org.bouncycastle.cms.l0 r8, org.bouncycastle.util.s r9, org.bouncycastle.util.s r10, org.bouncycastle.util.s r11) throws org.bouncycastle.cms.CMSException {
        /*
            org.bouncycastle.cms.l0 r0 = new org.bouncycastle.cms.l0
            r0.<init>((org.bouncycastle.cms.l0) r8)
            r1 = 0
            if (r9 != 0) goto L_0x000a
            if (r10 == 0) goto L_0x002d
        L_0x000a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r9 == 0) goto L_0x0018
            java.util.List r9 = org.bouncycastle.cms.t0.j(r9)
            r2.addAll(r9)
        L_0x0018:
            if (r10 == 0) goto L_0x0021
            java.util.List r9 = org.bouncycastle.cms.t0.h(r10)
            r2.addAll(r9)
        L_0x0021:
            org.bouncycastle.asn1.h0 r9 = org.bouncycastle.cms.t0.f(r2)
            int r10 = r9.size()
            if (r10 == 0) goto L_0x002d
            r5 = r9
            goto L_0x002e
        L_0x002d:
            r5 = r1
        L_0x002e:
            if (r11 == 0) goto L_0x0040
            java.util.List r9 = org.bouncycastle.cms.t0.i(r11)
            org.bouncycastle.asn1.h0 r9 = org.bouncycastle.cms.t0.f(r9)
            int r10 = r9.size()
            if (r10 == 0) goto L_0x0040
            r6 = r9
            goto L_0x0041
        L_0x0040:
            r6 = r1
        L_0x0041:
            org.bouncycastle.asn1.cms.s0 r9 = new org.bouncycastle.asn1.cms.s0
            org.bouncycastle.asn1.cms.s0 r10 = r8.f22092a
            org.bouncycastle.asn1.h0 r3 = r10.S()
            org.bouncycastle.asn1.cms.s0 r10 = r8.f22092a
            org.bouncycastle.asn1.cms.n r4 = r10.T()
            org.bouncycastle.asn1.cms.s0 r8 = r8.f22092a
            org.bouncycastle.asn1.h0 r7 = r8.W()
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r0.f22092a = r9
            org.bouncycastle.asn1.cms.n r8 = new org.bouncycastle.asn1.cms.n
            org.bouncycastle.asn1.cms.n r9 = r0.f22093b
            org.bouncycastle.asn1.y r9 = r9.K()
            org.bouncycastle.asn1.cms.s0 r10 = r0.f22092a
            r8.<init>(r9, r10)
            r0.f22093b = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.l0.o(org.bouncycastle.cms.l0, org.bouncycastle.util.s, org.bouncycastle.util.s, org.bouncycastle.util.s):org.bouncycastle.cms.l0");
    }

    public static l0 p(l0 l0Var, e2 e2Var) {
        l0 l0Var2 = new l0(l0Var);
        l0Var2.f22095d = e2Var;
        HashSet hashSet = new HashSet();
        i iVar = new i();
        for (d2 next : e2Var.c()) {
            t0.a(hashSet, next, f22091g);
            iVar.a(next.v());
        }
        h0 d10 = t0.d(hashSet);
        b3 b3Var = new b3(iVar);
        f0 f0Var = (f0) l0Var.f22092a.o();
        i iVar2 = new i();
        iVar2.a(f0Var.c0(0));
        iVar2.a(d10);
        for (int i10 = 2; i10 != f0Var.size() - 1; i10++) {
            iVar2.a(f0Var.c0(i10));
        }
        iVar2.a(b3Var);
        l0Var2.f22092a = s0.V(new i1(iVar2));
        l0Var2.f22093b = new n(l0Var2.f22093b.K(), l0Var2.f22092a);
        return l0Var2;
    }

    private boolean r(d2 d2Var, g2 g2Var) throws OperatorCreationException, CMSException {
        if (!d2Var.w(g2Var.a(d2Var.m()))) {
            return false;
        }
        for (d2 r10 : d2Var.f().c()) {
            if (!r(r10, g2Var)) {
                return false;
            }
        }
        return true;
    }

    public org.bouncycastle.util.s<X509AttributeCertificateHolder> b() {
        return f22090f.c(this.f22092a.Q());
    }

    public org.bouncycastle.util.s<X509CRLHolder> c() {
        return f22090f.d(this.f22092a.L());
    }

    public org.bouncycastle.util.s<X509CertificateHolder> d() {
        return f22090f.e(this.f22092a.Q());
    }

    public Set<b> e() {
        HashSet hashSet = new HashSet(this.f22092a.S().size());
        Enumeration c02 = this.f22092a.S().c0();
        while (c02.hasMoreElements()) {
            hashSet.add(b.K(c02.nextElement()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public byte[] f(String str) throws IOException {
        return this.f22093b.G(str);
    }

    public org.bouncycastle.util.s g(y yVar) {
        return f22090f.g(yVar, this.f22092a.L());
    }

    public byte[] getEncoded() throws IOException {
        return this.f22093b.getEncoded();
    }

    public r0 h() {
        return this.f22094c;
    }

    public String i() {
        return this.f22092a.T().K().d0();
    }

    public e2 k() {
        Object obj;
        Map map;
        if (this.f22095d == null) {
            h0 W = this.f22092a.W();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 != W.size(); i10++) {
                v0 S = v0.S(W.b0(i10));
                y K = this.f22092a.T().K();
                Map map2 = this.f22096e;
                if (map2 == null) {
                    arrayList.add(new d2(S, K, this.f22094c, (byte[]) null));
                } else {
                    if (map2.keySet().iterator().next() instanceof String) {
                        map = this.f22096e;
                        obj = S.K().J().d0();
                    } else {
                        map = this.f22096e;
                        obj = S.K().J();
                    }
                    arrayList.add(new d2(S, K, (d0) null, (byte[]) map.get(obj)));
                }
            }
            this.f22095d = new e2((Collection<d2>) arrayList);
        }
        return this.f22095d;
    }

    public int l() {
        return this.f22092a.X().i0();
    }

    public boolean m() {
        return this.f22092a.T().J() == null && this.f22092a.W().size() == 0;
    }

    public boolean n() {
        return this.f22092a.T().J() == null && this.f22092a.W().size() > 0;
    }

    public n q() {
        return this.f22093b;
    }

    public boolean s(g2 g2Var) throws CMSException {
        return t(g2Var, false);
    }

    public boolean t(g2 g2Var, boolean z10) throws CMSException {
        for (d2 next : k().c()) {
            try {
                if (!next.w(g2Var.a(next.m()))) {
                    return false;
                }
                if (!z10) {
                    for (d2 r10 : next.f().c()) {
                        if (!r(r10, g2Var)) {
                            return false;
                        }
                    }
                    continue;
                }
            } catch (OperatorCreationException e10) {
                throw new CMSException("failure in verifier provider: " + e10.getMessage(), e10);
            }
        }
        return true;
    }
}
