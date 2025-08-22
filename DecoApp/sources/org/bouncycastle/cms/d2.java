package org.bouncycastle.cms;

import dp.e;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.cms.b;
import org.bouncycastle.asn1.cms.j;
import org.bouncycastle.asn1.cms.u0;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.cms.w0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.x509.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.e0;
import org.bouncycastle.operator.g;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.a;

public class d2 {

    /* renamed from: a  reason: collision with root package name */
    private final a2 f21849a;

    /* renamed from: b  reason: collision with root package name */
    private final d0 f21850b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f21851c;

    /* renamed from: d  reason: collision with root package name */
    private final y f21852d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f21853e;

    /* renamed from: f  reason: collision with root package name */
    private b f21854f;

    /* renamed from: g  reason: collision with root package name */
    private b f21855g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f21856h;

    /* renamed from: i  reason: collision with root package name */
    protected final v0 f21857i;

    /* renamed from: j  reason: collision with root package name */
    protected final org.bouncycastle.asn1.x509.b f21858j;

    /* renamed from: k  reason: collision with root package name */
    protected final org.bouncycastle.asn1.x509.b f21859k;

    /* renamed from: l  reason: collision with root package name */
    protected final h0 f21860l;

    /* renamed from: m  reason: collision with root package name */
    protected final h0 f21861m;

    d2(v0 v0Var, y yVar, d0 d0Var, byte[] bArr) {
        a2 a2Var;
        this.f21857i = v0Var;
        this.f21852d = yVar;
        this.f21853e = yVar == null;
        u0 T = v0Var.T();
        boolean L = T.L();
        h J = T.J();
        if (L) {
            a2Var = new a2(z.Z(J).b0());
        } else {
            org.bouncycastle.asn1.cms.y J2 = org.bouncycastle.asn1.cms.y.J(J);
            a2Var = new a2(J2.K(), J2.L().c0());
        }
        this.f21849a = a2Var;
        this.f21858j = v0Var.K();
        this.f21860l = v0Var.J();
        this.f21861m = v0Var.V();
        this.f21859k = v0Var.L();
        this.f21851c = v0Var.Q().b0();
        this.f21850b = d0Var;
        this.f21856h = bArr;
    }

    protected d2(d2 d2Var) {
        this(d2Var, d2Var.f21857i);
    }

    protected d2(d2 d2Var, v0 v0Var) {
        this.f21857i = v0Var;
        this.f21852d = d2Var.f21852d;
        this.f21853e = d2Var.t();
        this.f21849a = d2Var.m();
        this.f21858j = v0Var.K();
        this.f21860l = v0Var.J();
        this.f21861m = v0Var.V();
        this.f21859k = v0Var.L();
        this.f21851c = v0Var.Q().b0();
        this.f21850b = d2Var.f21850b;
        this.f21856h = d2Var.f21856h;
        this.f21854f = o();
        this.f21855g = r();
    }

    private void A() throws CMSException {
        c0 q10 = q(j.f95913b, "message-digest");
        if (q10 == null) {
            if (this.f21860l != null) {
                throw new CMSException("the message-digest signed attribute type MUST be present when there are any signed attributes present");
            }
        } else if (!(q10 instanceof z)) {
            throw new CMSException("message-digest attribute value not of ASN.1 type 'OCTET STRING'");
        } else if (!a.I(this.f21856h, ((z) q10).b0())) {
            throw new CMSSignerDigestMismatchException("message-digest attribute value does not match calculated value");
        }
    }

    public static d2 a(d2 d2Var, e2 e2Var) {
        v0 v0Var = d2Var.f21857i;
        b r10 = d2Var.r();
        i h10 = r10 != null ? r10.h() : new i();
        i iVar = new i();
        for (d2 v10 : e2Var.c()) {
            iVar.a(v10.v());
        }
        h10.a(new org.bouncycastle.asn1.cms.a(j.f95915d, new l2(iVar)));
        return new d2(new v0(v0Var.T(), v0Var.K(), v0Var.J(), v0Var.L(), v0Var.Q(), (h0) new l2(h10)), d2Var.f21852d, d2Var.f21850b, (byte[]) null);
    }

    private boolean b(f2 f2Var) throws CMSException {
        String f10 = q0.f22161a.f(k());
        try {
            g b10 = f2Var.b(this.f21859k, this.f21857i.K());
            try {
                OutputStream outputStream = b10.getOutputStream();
                if (this.f21856h == null) {
                    o c10 = f2Var.c(i());
                    if (this.f21850b != null) {
                        OutputStream outputStream2 = c10.getOutputStream();
                        if (this.f21860l != null) {
                            this.f21850b.b(outputStream2);
                            outputStream.write(j());
                        } else if (b10 instanceof e0) {
                            this.f21850b.b(outputStream2);
                        } else {
                            e eVar = new e(outputStream2, outputStream);
                            this.f21850b.b(eVar);
                            eVar.close();
                        }
                        outputStream2.close();
                    } else if (this.f21860l != null) {
                        outputStream.write(j());
                    } else {
                        throw new CMSException("data not encapsulated in signature - use detached constructor.");
                    }
                    this.f21856h = c10.c();
                } else if (this.f21860l == null) {
                    d0 d0Var = this.f21850b;
                    if (d0Var != null) {
                        d0Var.b(outputStream);
                    }
                } else {
                    outputStream.write(j());
                }
                outputStream.close();
                y();
                b o10 = o();
                x(o10);
                A();
                z(o10);
                try {
                    if (this.f21860l != null || this.f21856h == null || !(b10 instanceof e0)) {
                        return b10.verify(n());
                    }
                    e0 e0Var = (e0) b10;
                    return f10.equals("RSA") ? e0Var.b(new t(new org.bouncycastle.asn1.x509.b(this.f21858j.J(), org.bouncycastle.asn1.d2.f96091b), this.f21856h).G(org.bouncycastle.asn1.j.f96487a), n()) : e0Var.b(this.f21856h, n());
                } catch (IOException e10) {
                    throw new CMSException("can't process mime object to create signature.", e10);
                }
            } catch (IOException e11) {
                throw new CMSException("can't process mime object to create signature.", e11);
            } catch (OperatorCreationException e12) {
                throw new CMSException("can't create digest calculator: " + e12.getMessage(), e12);
            }
        } catch (OperatorCreationException e13) {
            throw new CMSException("can't create content verifier: " + e13.getMessage(), e13);
        }
    }

    private byte[] c(h hVar) throws IOException {
        if (hVar != null) {
            return hVar.o().getEncoded();
        }
        return null;
    }

    private w0 p() throws CMSException {
        c0 q10 = q(j.f95914c, "signing-time");
        if (q10 == null) {
            return null;
        }
        try {
            return w0.K(q10);
        } catch (IllegalArgumentException unused) {
            throw new CMSException("signing-time attribute value not a valid 'Time' structure");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0035, code lost:
        r4 = r0.e(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.asn1.c0 q(org.bouncycastle.asn1.y r4, java.lang.String r5) throws org.bouncycastle.cms.CMSException {
        /*
            r3 = this;
            org.bouncycastle.asn1.cms.b r0 = r3.r()
            if (r0 == 0) goto L_0x002d
            org.bouncycastle.asn1.i r0 = r0.e(r4)
            int r0 = r0.i()
            if (r0 > 0) goto L_0x0011
            goto L_0x002d
        L_0x0011:
            org.bouncycastle.cms.CMSException r4 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "The "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " attribute MUST NOT be an unsigned attribute"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L_0x002d:
            org.bouncycastle.asn1.cms.b r0 = r3.o()
            r1 = 0
            if (r0 != 0) goto L_0x0035
            return r1
        L_0x0035:
            org.bouncycastle.asn1.i r4 = r0.e(r4)
            int r0 = r4.i()
            if (r0 == 0) goto L_0x0094
            r1 = 1
            if (r0 != r1) goto L_0x0078
            r0 = 0
            org.bouncycastle.asn1.h r4 = r4.g(r0)
            org.bouncycastle.asn1.cms.a r4 = (org.bouncycastle.asn1.cms.a) r4
            org.bouncycastle.asn1.h0 r4 = r4.K()
            int r2 = r4.size()
            if (r2 != r1) goto L_0x005c
            org.bouncycastle.asn1.h r4 = r4.b0(r0)
            org.bouncycastle.asn1.c0 r4 = r4.o()
            return r4
        L_0x005c:
            org.bouncycastle.cms.CMSException r4 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "A "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " attribute MUST have a single attribute value"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L_0x0078:
            org.bouncycastle.cms.CMSException r4 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "The SignedAttributes in a signerInfo MUST NOT include multiple instances of the "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " attribute"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L_0x0094:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.d2.q(org.bouncycastle.asn1.y, java.lang.String):org.bouncycastle.asn1.c0");
    }

    public static d2 u(d2 d2Var, b bVar) {
        v0 v0Var = d2Var.f21857i;
        return new d2(new v0(v0Var.T(), v0Var.K(), v0Var.J(), v0Var.L(), v0Var.Q(), (h0) bVar != null ? new l2(bVar.h()) : null), d2Var.f21852d, d2Var.f21850b, (byte[]) null);
    }

    private void x(b bVar) throws CMSException {
        b r10 = r();
        if (r10 != null && r10.e(j.f95918g).i() > 0) {
            throw new CMSException("A cmsAlgorithmProtect attribute MUST be a signed attribute");
        } else if (bVar != null) {
            i e10 = bVar.e(j.f95918g);
            if (e10.i() > 1) {
                throw new CMSException("Only one instance of a cmsAlgorithmProtect attribute can be present");
            } else if (e10.i() > 0) {
                org.bouncycastle.asn1.cms.a Q = org.bouncycastle.asn1.cms.a.Q(e10.g(0));
                if (Q.K().size() == 1) {
                    org.bouncycastle.asn1.cms.i K = org.bouncycastle.asn1.cms.i.K(Q.L()[0]);
                    if (!t0.p(K.J(), this.f21857i.K())) {
                        throw new CMSException("CMS Algorithm Identifier Protection check failed for digestAlgorithm");
                    } else if (!t0.p(K.Q(), this.f21857i.L())) {
                        throw new CMSException("CMS Algorithm Identifier Protection check failed for signatureAlgorithm");
                    }
                } else {
                    throw new CMSException("A cmsAlgorithmProtect attribute MUST contain exactly one value");
                }
            }
        }
    }

    private void y() throws CMSException {
        c0 q10 = q(j.f95912a, "content-type");
        if (q10 == null) {
            if (!this.f21853e && this.f21860l != null) {
                throw new CMSException("The content-type attribute type MUST be present whenever signed attributes are present in signed-data");
            }
        } else if (this.f21853e) {
            throw new CMSException("[For counter signatures,] the signedAttributes field MUST NOT contain a content-type attribute");
        } else if (!(q10 instanceof y)) {
            throw new CMSException("content-type attribute value not of ASN.1 type 'OBJECT IDENTIFIER'");
        } else if (!((y) q10).T(this.f21852d)) {
            throw new CMSException("content-type attribute value does not match eContentType");
        }
    }

    private void z(b bVar) throws CMSException {
        if (bVar == null || bVar.e(j.f95915d).i() <= 0) {
            b r10 = r();
            if (r10 != null) {
                i e10 = r10.e(j.f95915d);
                int i10 = 0;
                while (i10 < e10.i()) {
                    if (org.bouncycastle.asn1.cms.a.Q(e10.g(i10)).K().size() >= 1) {
                        i10++;
                    } else {
                        throw new CMSException("A countersignature attribute MUST contain at least one AttributeValue");
                    }
                }
                return;
            }
            return;
        }
        throw new CMSException("A countersignature attribute MUST NOT be a signed attribute");
    }

    public byte[] d() {
        byte[] bArr = this.f21856h;
        if (bArr != null) {
            return a.p(bArr);
        }
        throw new IllegalStateException("method can only be called after verify.");
    }

    public y e() {
        return this.f21852d;
    }

    public e2 f() {
        b r10 = r();
        if (r10 == null) {
            return new e2((Collection<d2>) new ArrayList(0));
        }
        ArrayList arrayList = new ArrayList();
        i e10 = r10.e(j.f95915d);
        for (int i10 = 0; i10 < e10.i(); i10++) {
            h0 K = ((org.bouncycastle.asn1.cms.a) e10.g(i10)).K();
            K.size();
            Enumeration c02 = K.c0();
            while (c02.hasMoreElements()) {
                arrayList.add(new d2(v0.S(c02.nextElement()), (y) null, new e0(n()), (byte[]) null));
            }
        }
        return new e2((Collection<d2>) arrayList);
    }

    public String g() {
        return this.f21858j.J().d0();
    }

    public byte[] h() {
        try {
            return c(this.f21858j.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting digest parameters " + e10);
        }
    }

    public org.bouncycastle.asn1.x509.b i() {
        return this.f21858j;
    }

    public byte[] j() throws IOException {
        h0 h0Var = this.f21860l;
        if (h0Var != null) {
            return h0Var.G(org.bouncycastle.asn1.j.f96487a);
        }
        return null;
    }

    public String k() {
        return this.f21859k.J().d0();
    }

    public byte[] l() {
        try {
            return c(this.f21859k.Q());
        } catch (Exception e10) {
            throw new RuntimeException("exception getting encryption parameters " + e10);
        }
    }

    public a2 m() {
        return this.f21849a;
    }

    public byte[] n() {
        return a.p(this.f21851c);
    }

    public b o() {
        h0 h0Var = this.f21860l;
        if (h0Var != null && this.f21854f == null) {
            this.f21854f = new b(h0Var);
        }
        return this.f21854f;
    }

    public b r() {
        h0 h0Var = this.f21861m;
        if (h0Var != null && this.f21855g == null) {
            this.f21855g = new b(h0Var);
        }
        return this.f21855g;
    }

    public int s() {
        return this.f21857i.W().i0();
    }

    public boolean t() {
        return this.f21853e;
    }

    public v0 v() {
        return this.f21857i;
    }

    public boolean w(f2 f2Var) throws CMSException {
        w0 p10 = p();
        if (!f2Var.d() || p10 == null || f2Var.a().isValidOn(p10.J())) {
            return b(f2Var);
        }
        throw new CMSVerifierCertificateNotValidException("verifier not valid at signingTime");
    }
}
