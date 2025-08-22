package org.bouncycastle.cms;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.o;
import org.bouncycastle.asn1.cms.t0;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.m1;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.s;

public class n0 extends r {

    /* renamed from: l  reason: collision with root package name */
    private static final q0 f22107l = q0.f22161a;

    /* renamed from: m  reason: collision with root package name */
    private static final j f22108m = new j();

    /* renamed from: c  reason: collision with root package name */
    private t0 f22109c;

    /* renamed from: d  reason: collision with root package name */
    private y f22110d;

    /* renamed from: e  reason: collision with root package name */
    private s0 f22111e;

    /* renamed from: f  reason: collision with root package name */
    private Map f22112f;

    /* renamed from: g  reason: collision with root package name */
    private Set<b> f22113g;

    /* renamed from: h  reason: collision with root package name */
    private e2 f22114h;

    /* renamed from: i  reason: collision with root package name */
    private h0 f22115i;

    /* renamed from: j  reason: collision with root package name */
    private h0 f22116j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f22117k;

    public n0(p pVar, InputStream inputStream) throws CMSException {
        this(pVar, (s0) null, inputStream);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0086 A[Catch:{ IOException -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008d A[Catch:{ IOException -> 0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public n0(org.bouncycastle.operator.p r5, org.bouncycastle.cms.s0 r6, java.io.InputStream r7) throws org.bouncycastle.cms.CMSException {
        /*
            r4 = this;
            r4.<init>(r7)
            r4.f22111e = r6     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.cms.o r7 = r4.f22172a     // Catch:{ IOException -> 0x0095 }
            r0 = 16
            org.bouncycastle.asn1.h r7 = r7.a(r0)     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.cms.t0 r7 = org.bouncycastle.asn1.cms.t0.e(r7)     // Catch:{ IOException -> 0x0095 }
            r4.f22109c = r7     // Catch:{ IOException -> 0x0095 }
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ IOException -> 0x0095 }
            r7.<init>()     // Catch:{ IOException -> 0x0095 }
            r4.f22112f = r7     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.cms.t0 r7 = r4.f22109c     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.i0 r7 = r7.c()     // Catch:{ IOException -> 0x0095 }
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ IOException -> 0x0095 }
            r0.<init>()     // Catch:{ IOException -> 0x0095 }
        L_0x0025:
            org.bouncycastle.asn1.h r1 = r7.readObject()     // Catch:{ IOException -> 0x0095 }
            if (r1 == 0) goto L_0x0042
            org.bouncycastle.asn1.x509.b r1 = org.bouncycastle.asn1.x509.b.K(r1)     // Catch:{ IOException -> 0x0095 }
            r0.add(r1)     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.operator.o r2 = r5.a(r1)     // Catch:{ OperatorCreationException -> 0x0025 }
            if (r2 == 0) goto L_0x0025
            java.util.Map r3 = r4.f22112f     // Catch:{ OperatorCreationException -> 0x0025 }
            org.bouncycastle.asn1.y r1 = r1.J()     // Catch:{ OperatorCreationException -> 0x0025 }
            r3.put(r1, r2)     // Catch:{ OperatorCreationException -> 0x0025 }
            goto L_0x0025
        L_0x0042:
            java.util.Set r5 = java.util.Collections.unmodifiableSet(r0)     // Catch:{ IOException -> 0x0095 }
            r4.f22113g = r5     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.cms.t0 r5 = r4.f22109c     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.cms.o r5 = r5.d()     // Catch:{ IOException -> 0x0095 }
            r7 = 4
            org.bouncycastle.asn1.h r7 = r5.a(r7)     // Catch:{ IOException -> 0x0095 }
            boolean r0 = r7 instanceof org.bouncycastle.asn1.a0     // Catch:{ IOException -> 0x0095 }
            if (r0 == 0) goto L_0x0071
            org.bouncycastle.asn1.a0 r7 = (org.bouncycastle.asn1.a0) r7     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.cms.s0 r0 = new org.bouncycastle.cms.s0     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.y r1 = r5.b()     // Catch:{ IOException -> 0x0095 }
            java.io.InputStream r7 = r7.b()     // Catch:{ IOException -> 0x0095 }
            r0.<init>((org.bouncycastle.asn1.y) r1, (java.io.InputStream) r7)     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.cms.s0 r7 = r4.f22111e     // Catch:{ IOException -> 0x0095 }
            if (r7 != 0) goto L_0x006d
        L_0x006a:
            r4.f22111e = r0     // Catch:{ IOException -> 0x0095 }
            goto L_0x0084
        L_0x006d:
            r0.a()     // Catch:{ IOException -> 0x0095 }
            goto L_0x0084
        L_0x0071:
            if (r7 == 0) goto L_0x0084
            org.bouncycastle.cms.p1 r0 = new org.bouncycastle.cms.p1     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.y r1 = r5.b()     // Catch:{ IOException -> 0x0095 }
            r0.<init>(r1, r7)     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.cms.s0 r7 = r4.f22111e     // Catch:{ IOException -> 0x0095 }
            if (r7 != 0) goto L_0x0081
            goto L_0x006a
        L_0x0081:
            r0.a()     // Catch:{ IOException -> 0x0095 }
        L_0x0084:
            if (r6 != 0) goto L_0x008d
            org.bouncycastle.asn1.y r5 = r5.b()     // Catch:{ IOException -> 0x0095 }
        L_0x008a:
            r4.f22110d = r5     // Catch:{ IOException -> 0x0095 }
            goto L_0x0094
        L_0x008d:
            org.bouncycastle.cms.s0 r5 = r4.f22111e     // Catch:{ IOException -> 0x0095 }
            org.bouncycastle.asn1.y r5 = r5.c()     // Catch:{ IOException -> 0x0095 }
            goto L_0x008a
        L_0x0094:
            return
        L_0x0095:
            r5 = move-exception
            org.bouncycastle.cms.CMSException r6 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "io exception: "
            r7.append(r0)
            java.lang.String r0 = r5.getMessage()
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.n0.<init>(org.bouncycastle.operator.p, org.bouncycastle.cms.s0, java.io.InputStream):void");
    }

    public n0(p pVar, s0 s0Var, byte[] bArr) throws CMSException {
        this(pVar, s0Var, (InputStream) new ByteArrayInputStream(bArr));
    }

    public n0(p pVar, byte[] bArr) throws CMSException {
        this(pVar, (InputStream) new ByteArrayInputStream(bArr));
    }

    private static h0 b(i0 i0Var) {
        if (i0Var == null) {
            return null;
        }
        return h0.Z(i0Var.o());
    }

    private static void l(o oVar, OutputStream outputStream) throws IOException {
        a0 a0Var = (a0) oVar.a(4);
        if (a0Var != null) {
            m(a0Var, outputStream);
        }
    }

    private static void m(a0 a0Var, OutputStream outputStream) throws IOException {
        OutputStream e10 = t0.e(outputStream, 0, true, 0);
        c.b(a0Var.b(), e10);
        e10.close();
    }

    private void n() throws CMSException {
        if (!this.f22117k) {
            this.f22117k = true;
            try {
                this.f22115i = b(this.f22109c.a());
                this.f22116j = b(this.f22109c.b());
            } catch (IOException e10) {
                throw new CMSException("problem parsing cert/crl sets", e10);
            }
        }
    }

    public static OutputStream o(InputStream inputStream, s sVar, s sVar2, s sVar3, OutputStream outputStream) throws CMSException, IOException {
        t0 e10 = t0.e(new o((g0) new j0(inputStream).j()).a(16));
        j1 j1Var = new j1(outputStream);
        j1Var.f(k.f95922u4);
        j1 j1Var2 = new j1(j1Var.a(), 0, true);
        j1Var2.f(e10.g());
        j1Var2.a().write(e10.c().o().getEncoded());
        o d10 = e10.d();
        j1 j1Var3 = new j1(j1Var2.a());
        j1Var3.f(d10.b());
        l(d10, j1Var3.a());
        j1Var3.g();
        b(e10.a());
        b(e10.b());
        if (!(sVar == null && sVar3 == null)) {
            ArrayList arrayList = new ArrayList();
            if (sVar != null) {
                arrayList.addAll(t0.j(sVar));
            }
            if (sVar3 != null) {
                arrayList.addAll(t0.h(sVar3));
            }
            h0 f10 = t0.f(arrayList);
            if (f10.size() > 0) {
                j1Var2.a().write(new n2(false, 0, (h) f10).getEncoded());
            }
        }
        if (sVar2 != null) {
            h0 f11 = t0.f(t0.i(sVar2));
            if (f11.size() > 0) {
                j1Var2.a().write(new n2(false, 1, (h) f11).getEncoded());
            }
        }
        j1Var2.a().write(e10.f().o().getEncoded());
        j1Var2.g();
        j1Var.g();
        return outputStream;
    }

    public static OutputStream p(InputStream inputStream, e2 e2Var, OutputStream outputStream) throws CMSException, IOException {
        t0 e10 = t0.e(new o((g0) new j0(inputStream).j()).a(16));
        j1 j1Var = new j1(outputStream);
        j1Var.f(k.f95922u4);
        j1 j1Var2 = new j1(j1Var.a(), 0, true);
        j1Var2.f(e10.g());
        e10.c().o();
        i iVar = new i();
        for (d2 i10 : e2Var.c()) {
            iVar.a(q0.f22161a.b(i10.i(), f22108m));
        }
        j1Var2.a().write(new l2(iVar).getEncoded());
        o d10 = e10.d();
        j1 j1Var3 = new j1(j1Var2.a());
        j1Var3.f(d10.b());
        l(d10, j1Var3.a());
        j1Var3.g();
        q(j1Var2, e10.a(), 0);
        q(j1Var2, e10.b(), 1);
        i iVar2 = new i();
        for (d2 v10 : e2Var.c()) {
            iVar2.a(v10.v());
        }
        j1Var2.a().write(new l2(iVar2).getEncoded());
        j1Var2.g();
        j1Var.g();
        return outputStream;
    }

    private static void q(org.bouncycastle.asn1.p pVar, i0 i0Var, int i10) throws IOException {
        h0 b10 = b(i0Var);
        if (b10 != null) {
            boolean z10 = i0Var instanceof m1;
            OutputStream a10 = pVar.a();
            if (z10) {
                a10.write(new n1(false, i10, (h) b10).getEncoded());
            } else {
                a10.write(new n2(false, i10, (h) b10).getEncoded());
            }
        }
    }

    public s c() throws CMSException {
        n();
        return f22107l.c(this.f22115i);
    }

    public s d() throws CMSException {
        n();
        return f22107l.d(this.f22116j);
    }

    public s e() throws CMSException {
        n();
        return f22107l.e(this.f22115i);
    }

    public Set<b> f() {
        return this.f22113g;
    }

    public s g(y yVar) throws CMSException {
        n();
        return f22107l.g(yVar, this.f22116j);
    }

    public s0 h() {
        if (this.f22111e == null) {
            return null;
        }
        return new s0(this.f22111e.c(), t0.b(this.f22112f.values(), this.f22111e.b()));
    }

    public String i() {
        return this.f22110d.d0();
    }

    public e2 j() throws CMSException {
        if (this.f22114h == null) {
            n();
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            for (Object next : this.f22112f.keySet()) {
                hashMap.put(next, ((org.bouncycastle.operator.o) this.f22112f.get(next)).c());
            }
            try {
                i0 f10 = this.f22109c.f();
                while (true) {
                    h readObject = f10.readObject();
                    if (readObject == null) {
                        break;
                    }
                    v0 S = v0.S(readObject.o());
                    arrayList.add(new d2(S, this.f22110d, (d0) null, (byte[]) hashMap.get(S.K().J())));
                }
                this.f22114h = new e2((Collection<d2>) arrayList);
            } catch (IOException e10) {
                throw new CMSException("io exception: " + e10.getMessage(), e10);
            }
        }
        return this.f22114h;
    }

    public int k() {
        return this.f22109c.g().i0();
    }
}
