package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import org.bouncycastle.asn1.b3;
import org.bouncycastle.asn1.cms.g0;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.l1;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.b0;
import org.bouncycastle.operator.d0;
import org.bouncycastle.operator.q;

public class z extends a0 {

    /* renamed from: y  reason: collision with root package name */
    private int f22230y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f22231z;

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final d0 f22232a;

        /* renamed from: b  reason: collision with root package name */
        private final OutputStream f22233b;

        /* renamed from: c  reason: collision with root package name */
        private OutputStream f22234c;

        /* renamed from: d  reason: collision with root package name */
        private j1 f22235d;

        /* renamed from: e  reason: collision with root package name */
        private j1 f22236e;

        /* renamed from: f  reason: collision with root package name */
        private j1 f22237f;

        public a(d0 d0Var, OutputStream outputStream, j1 j1Var, j1 j1Var2, j1 j1Var3) {
            this.f22232a = d0Var;
            this.f22234c = outputStream;
            this.f22233b = d0Var.b(outputStream);
            this.f22235d = j1Var;
            this.f22236e = j1Var2;
            this.f22237f = j1Var3;
        }

        public void close() throws IOException {
            this.f22233b.close();
            d0 d0Var = this.f22232a;
            if (d0Var instanceof b0) {
                this.f22234c.write(((b0) d0Var).d());
                this.f22234c.close();
            }
            this.f22237f.g();
            d dVar = z.this.f21730b;
            if (dVar != null) {
                this.f22236e.f(new n2(false, 1, (h) new l1(dVar.a(Collections.EMPTY_MAP).h())));
            }
            this.f22236e.g();
            this.f22235d.g();
        }

        public void write(int i10) throws IOException {
            this.f22233b.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f22233b.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22233b.write(bArr, i10, i11);
        }
    }

    private OutputStream d(y yVar, OutputStream outputStream, d0 d0Var) throws IOException, CMSException {
        i iVar = new i();
        q key = d0Var.getKey();
        for (w1 a10 : this.f21729a) {
            iVar.a(a10.a(key));
        }
        return h(yVar, outputStream, iVar, d0Var);
    }

    private t e(i iVar) {
        return this.f21730b != null ? new t((long) org.bouncycastle.asn1.cms.t.J(this.f21731c, new b3(iVar), new b3())) : new t((long) org.bouncycastle.asn1.cms.t.J(this.f21731c, new b3(iVar), (h0) null));
    }

    /* access modifiers changed from: protected */
    public OutputStream f(OutputStream outputStream, i iVar, d0 d0Var) throws CMSException {
        try {
            j1 j1Var = new j1(outputStream);
            j1Var.f(k.f95923v4);
            j1 j1Var2 = new j1(j1Var.a(), 0, true);
            w l1Var = this.f22231z ? new l1(iVar) : new l2(iVar);
            j1Var2.f(e(iVar));
            g0 g0Var = this.f21731c;
            if (g0Var != null) {
                j1Var2.f(new n2(false, 0, (h) g0Var));
            }
            j1Var2.a().write(l1Var.getEncoded());
            j1 j1Var3 = new j1(j1Var2.a());
            j1Var3.f(k.f95921t4);
            j1Var3.a().write(d0Var.a().getEncoded());
            return new a(d0Var, t0.e(j1Var3.a(), 0, false, this.f22230y), j1Var, j1Var2, j1Var3);
        } catch (IOException e10) {
            throw new CMSException("exception decoding algorithm parameters.", e10);
        }
    }

    public OutputStream g(OutputStream outputStream, d0 d0Var) throws CMSException, IOException {
        return d(new y(k.f95921t4.d0()), outputStream, d0Var);
    }

    /* access modifiers changed from: protected */
    public OutputStream h(y yVar, OutputStream outputStream, i iVar, d0 d0Var) throws IOException {
        j1 j1Var = new j1(outputStream);
        j1Var.f(k.f95923v4);
        j1 j1Var2 = new j1(j1Var.a(), 0, true);
        j1Var2.f(e(iVar));
        g0 g0Var = this.f21731c;
        if (g0Var != null) {
            j1Var2.f(new n2(false, 0, (h) g0Var));
        }
        if (this.f22231z) {
            j1Var2.a().write(new l1(iVar).getEncoded());
        } else {
            j1Var2.a().write(new l2(iVar).getEncoded());
        }
        j1 j1Var3 = new j1(j1Var2.a());
        j1Var3.f(yVar);
        j1Var3.a().write(d0Var.a().getEncoded());
        return new a(d0Var, t0.e(j1Var3.a(), 0, false, this.f22230y), j1Var, j1Var2, j1Var3);
    }

    public OutputStream i(y yVar, OutputStream outputStream, d0 d0Var) throws CMSException, IOException {
        return d(yVar, outputStream, d0Var);
    }

    public void j(boolean z10) {
        this.f22231z = z10;
    }

    public void k(int i10) {
        this.f22230y = i10;
    }
}
