package org.bouncycastle.cms;

import dp.e;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Map;
import org.bouncycastle.asn1.cms.f;
import org.bouncycastle.asn1.cms.g0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.y;

public class k extends l {
    private int A;
    private boolean B;
    private y C;

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private OutputStream f22080a;

        /* renamed from: b  reason: collision with root package name */
        private j1 f22081b;

        /* renamed from: c  reason: collision with root package name */
        private j1 f22082c;

        /* renamed from: d  reason: collision with root package name */
        private j1 f22083d;

        /* renamed from: e  reason: collision with root package name */
        private y f22084e;

        /* renamed from: f  reason: collision with root package name */
        private o f22085f;

        /* renamed from: g  reason: collision with root package name */
        private org.bouncycastle.asn1.y f22086g;

        public a(y yVar, o oVar, org.bouncycastle.asn1.y yVar2, OutputStream outputStream, j1 j1Var, j1 j1Var2, j1 j1Var3) {
            this.f22084e = yVar;
            this.f22085f = oVar;
            this.f22086g = yVar2;
            this.f22080a = outputStream;
            this.f22081b = j1Var;
            this.f22082c = j1Var2;
            this.f22083d = j1Var3;
        }

        public void close() throws IOException {
            Map map;
            this.f22080a.close();
            this.f22083d.g();
            o oVar = this.f22085f;
            if (oVar != null) {
                map = Collections.unmodifiableMap(k.this.d(this.f22086g, oVar.a(), this.f22084e.a(), this.f22085f.c()));
                k kVar = k.this;
                if (kVar.f22088y == null) {
                    kVar.f22088y = new u0();
                }
                l2 l2Var = new l2(k.this.f22088y.a(map).h());
                OutputStream outputStream = this.f22084e.getOutputStream();
                outputStream.write(l2Var.G(j.f96487a));
                outputStream.close();
                this.f22082c.f(new n2(false, 2, (h) l2Var));
            } else {
                map = Collections.EMPTY_MAP;
            }
            this.f22082c.f(new f2(this.f22084e.getMac()));
            if (k.this.f22089z != null) {
                this.f22082c.f(new n2(false, 3, (h) new l1(k.this.f22089z.a(map).h())));
            }
            this.f22082c.g();
            this.f22081b.g();
        }

        public void write(int i10) throws IOException {
            this.f22080a.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f22080a.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22080a.write(bArr, i10, i11);
        }
    }

    public OutputStream g(OutputStream outputStream, y yVar) throws CMSException {
        return i(org.bouncycastle.asn1.cms.k.f95921t4, outputStream, yVar);
    }

    public OutputStream h(OutputStream outputStream, y yVar, o oVar) throws CMSException {
        return j(org.bouncycastle.asn1.cms.k.f95921t4, outputStream, yVar, oVar);
    }

    public OutputStream i(org.bouncycastle.asn1.y yVar, OutputStream outputStream, y yVar2) throws CMSException {
        return j(yVar, outputStream, yVar2, (o) null);
    }

    public OutputStream j(org.bouncycastle.asn1.y yVar, OutputStream outputStream, y yVar2, o oVar) throws CMSException {
        this.C = yVar2;
        try {
            i iVar = new i();
            for (w1 a10 : this.f21729a) {
                iVar.a(a10.a(yVar2.getKey()));
            }
            j1 j1Var = new j1(outputStream);
            j1Var.f(org.bouncycastle.asn1.cms.k.f95927z4);
            j1 j1Var2 = new j1(j1Var.a(), 0, true);
            j1Var2.f(new t((long) f.J(this.f21731c)));
            g0 g0Var = this.f21731c;
            if (g0Var != null) {
                j1Var2.f(new n2(false, 0, (h) g0Var));
            }
            if (this.B) {
                j1Var2.a().write(new l1(iVar).getEncoded());
            } else {
                j1Var2.a().write(new l2(iVar).getEncoded());
            }
            j1Var2.a().write(yVar2.a().getEncoded());
            if (oVar != null) {
                j1Var2.f(new n2(false, 1, (h) oVar.a()));
            }
            j1 j1Var3 = new j1(j1Var2.a());
            j1Var3.f(yVar);
            OutputStream e10 = t0.e(j1Var3.a(), 0, true, this.A);
            return new a(yVar2, oVar, yVar, oVar != null ? new e(e10, oVar.getOutputStream()) : new e(e10, yVar2.getOutputStream()), j1Var, j1Var2, j1Var3);
        } catch (IOException e11) {
            throw new CMSException("exception decoding algorithm parameters.", e11);
        }
    }

    public void k(boolean z10) {
        this.B = z10;
    }

    public void l(int i10) {
        this.A = i10;
    }
}
