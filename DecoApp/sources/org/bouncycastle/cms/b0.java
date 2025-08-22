package org.bouncycastle.cms;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bouncycastle.asn1.cms.a0;
import org.bouncycastle.asn1.cms.c0;
import org.bouncycastle.asn1.cms.d0;
import org.bouncycastle.asn1.cms.l0;
import org.bouncycastle.asn1.cms.o0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.o;

class b0 {

    static class a implements i0 {

        /* renamed from: a  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f21736a;

        /* renamed from: b  reason: collision with root package name */
        private final y f21737b;

        /* renamed from: c  reason: collision with root package name */
        private h0 f21738c;

        a(org.bouncycastle.asn1.x509.b bVar, y yVar, h0 h0Var) {
            this.f21736a = bVar;
            this.f21737b = yVar;
            this.f21738c = h0Var;
        }

        public y getContentType() {
            return this.f21737b;
        }

        public InputStream getInputStream() throws IOException, CMSException {
            return this.f21738c.getInputStream();
        }
    }

    static class b implements i0 {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public o f21739a;

        /* renamed from: b  reason: collision with root package name */
        private final y f21740b;

        /* renamed from: c  reason: collision with root package name */
        private h0 f21741c;

        class a extends FilterInputStream {
            a(InputStream inputStream) {
                super(inputStream);
            }

            public int read() throws IOException {
                int read = this.in.read();
                if (read >= 0) {
                    b.this.f21739a.getOutputStream().write(read);
                }
                return read;
            }

            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int read = this.in.read(bArr, i10, i11);
                if (read >= 0) {
                    b.this.f21739a.getOutputStream().write(bArr, i10, read);
                }
                return read;
            }
        }

        public b(o oVar, y yVar, h0 h0Var) {
            this.f21739a = oVar;
            this.f21740b = yVar;
            this.f21741c = h0Var;
        }

        public byte[] b() {
            return this.f21739a.c();
        }

        public y getContentType() {
            return this.f21740b;
        }

        public InputStream getInputStream() throws IOException, CMSException {
            return new a(this.f21741c.getInputStream());
        }
    }

    static class c implements i0 {

        /* renamed from: a  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f21743a;

        /* renamed from: b  reason: collision with root package name */
        private final y f21744b;

        /* renamed from: c  reason: collision with root package name */
        private h0 f21745c;

        c(org.bouncycastle.asn1.x509.b bVar, y yVar, h0 h0Var) {
            this.f21743a = bVar;
            this.f21744b = yVar;
            this.f21745c = h0Var;
        }

        public y getContentType() {
            return this.f21744b;
        }

        public InputStream getInputStream() throws IOException, CMSException {
            return this.f21745c.getInputStream();
        }
    }

    b0() {
    }

    static y1 a(h0 h0Var, org.bouncycastle.asn1.x509.b bVar, i0 i0Var) {
        return b(h0Var, bVar, i0Var, (a) null);
    }

    static y1 b(h0 h0Var, org.bouncycastle.asn1.x509.b bVar, i0 i0Var, a aVar) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != h0Var.size(); i10++) {
            c(arrayList, o0.K(h0Var.b0(i10)), bVar, i0Var, aVar);
        }
        return new y1((Collection<x1>) arrayList);
    }

    private static void c(List list, o0 o0Var, org.bouncycastle.asn1.x509.b bVar, i0 i0Var, a aVar) {
        Object t1Var;
        h J = o0Var.J();
        if (J instanceof d0) {
            t1Var = new j1((d0) J, bVar, i0Var, aVar);
        } else if (J instanceof a0) {
            t1Var = new b1((a0) J, bVar, i0Var, aVar);
        } else if (J instanceof c0) {
            f1.q(list, (c0) J, bVar, i0Var, aVar);
            return;
        } else if (J instanceof l0) {
            t1Var = new t1((l0) J, bVar, i0Var, aVar);
        } else {
            return;
        }
        list.add(t1Var);
    }
}
