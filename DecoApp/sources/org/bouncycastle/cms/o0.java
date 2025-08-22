package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.cms.v0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.n;

public class o0 extends p0 {
    private int G;

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private OutputStream f22119a;

        /* renamed from: b  reason: collision with root package name */
        private y f22120b;

        /* renamed from: c  reason: collision with root package name */
        private j1 f22121c;

        /* renamed from: d  reason: collision with root package name */
        private j1 f22122d;

        /* renamed from: e  reason: collision with root package name */
        private j1 f22123e;

        public a(OutputStream outputStream, y yVar, j1 j1Var, j1 j1Var2, j1 j1Var3) {
            this.f22119a = outputStream;
            this.f22120b = yVar;
            this.f22121c = j1Var;
            this.f22122d = j1Var2;
            this.f22123e = j1Var3;
        }

        public void close() throws IOException {
            this.f22119a.close();
            this.f22123e.g();
            o0.this.f22158e.clear();
            if (o0.this.f22154a.size() != 0) {
                this.f22122d.a().write(new n1(false, 0, (h) t0.f(o0.this.f22154a)).getEncoded());
            }
            if (o0.this.f22155b.size() != 0) {
                this.f22122d.a().write(new n1(false, 1, (h) t0.f(o0.this.f22155b)).getEncoded());
            }
            i iVar = new i();
            for (b2 b2Var : o0.this.f22157d) {
                try {
                    iVar.a(b2Var.a(this.f22120b));
                    o0.this.f22158e.put(b2Var.g().J().d0(), b2Var.e());
                } catch (CMSException e10) {
                    throw new CMSStreamException("exception generating signers: " + e10.getMessage(), e10);
                }
            }
            for (d2 v10 : o0.this.f22156c) {
                iVar.a(v10.v());
            }
            this.f22122d.a().write(new l2(iVar).getEncoded());
            this.f22122d.g();
            this.f22121c.g();
        }

        public void write(int i10) throws IOException {
            this.f22119a.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f22119a.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22119a.write(bArr, i10, i11);
        }
    }

    public o0() {
    }

    public o0(n nVar) {
        super(nVar);
    }

    private t m(y yVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        List list = this.f22154a;
        boolean z13 = false;
        if (list != null) {
            z12 = false;
            z11 = false;
            z10 = false;
            for (Object next : list) {
                if (next instanceof n0) {
                    n0 n0Var = (n0) next;
                    if (n0Var.n() == 1) {
                        z11 = true;
                    } else if (n0Var.n() == 2) {
                        z10 = true;
                    } else if (n0Var.n() == 3) {
                        z12 = true;
                    }
                }
            }
        } else {
            z12 = false;
            z11 = false;
            z10 = false;
        }
        if (z12) {
            return new t(5);
        }
        List<Object> list2 = this.f22155b;
        if (list2 != null) {
            for (Object obj : list2) {
                if (obj instanceof n0) {
                    z13 = true;
                }
            }
        }
        return z13 ? new t(5) : z10 ? new t(4) : z11 ? new t(3) : n(this.f22156c, this.f22157d) ? new t(3) : !k.f95921t4.T(yVar) ? new t(3) : new t(1);
    }

    private boolean n(List list, List list2) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (v0.S(((d2) it2.next()).v()).W().i0() == 3) {
                return true;
            }
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            if (((b2) it3.next()).h() == 3) {
                return true;
            }
        }
        return false;
    }

    public List<b> o() {
        ArrayList arrayList = new ArrayList();
        for (d2 i10 : this.f22156c) {
            arrayList.add(q0.f22161a.b(i10.i(), this.f22159f));
        }
        for (b2 g10 : this.f22157d) {
            arrayList.add(g10.g());
        }
        return arrayList;
    }

    public OutputStream p(OutputStream outputStream) throws IOException {
        return q(outputStream, false);
    }

    public OutputStream q(OutputStream outputStream, boolean z10) throws IOException {
        return s(k.f95921t4, outputStream, z10);
    }

    public OutputStream r(OutputStream outputStream, boolean z10, OutputStream outputStream2) throws IOException {
        return t(k.f95921t4, outputStream, z10, outputStream2);
    }

    public OutputStream s(y yVar, OutputStream outputStream, boolean z10) throws IOException {
        return t(yVar, outputStream, z10, (OutputStream) null);
    }

    public OutputStream t(y yVar, OutputStream outputStream, boolean z10, OutputStream outputStream2) throws IOException {
        j1 j1Var = new j1(outputStream);
        j1Var.f(k.f95922u4);
        j1 j1Var2 = new j1(j1Var.a(), 0, true);
        j1Var2.f(m(yVar));
        HashSet hashSet = new HashSet();
        for (d2 a10 : this.f22156c) {
            t0.a(hashSet, a10, this.f22159f);
        }
        for (b2 g10 : this.f22157d) {
            hashSet.add(g10.g());
        }
        j1Var2.a().write(t0.d(hashSet).getEncoded());
        j1 j1Var3 = new j1(j1Var2.a());
        j1Var3.f(yVar);
        return new a(t0.c(this.f22157d, t0.m(outputStream2, z10 ? t0.e(j1Var3.a(), 0, true, this.G) : null)), yVar, j1Var, j1Var2, j1Var3);
    }

    public void u(int i10) {
        this.G = i10;
    }
}
