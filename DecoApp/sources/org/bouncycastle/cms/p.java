package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.c0;

public class p {

    /* renamed from: b  reason: collision with root package name */
    public static final String f22127b = "1.2.840.113549.1.9.16.3.8";

    /* renamed from: a  reason: collision with root package name */
    private int f22128a;

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private OutputStream f22129a;

        /* renamed from: b  reason: collision with root package name */
        private j1 f22130b;

        /* renamed from: c  reason: collision with root package name */
        private j1 f22131c;

        /* renamed from: d  reason: collision with root package name */
        private j1 f22132d;

        a(OutputStream outputStream, j1 j1Var, j1 j1Var2, j1 j1Var3) {
            this.f22129a = outputStream;
            this.f22130b = j1Var;
            this.f22131c = j1Var2;
            this.f22132d = j1Var3;
        }

        public void close() throws IOException {
            this.f22129a.close();
            this.f22132d.g();
            this.f22131c.g();
            this.f22130b.g();
        }

        public void write(int i10) throws IOException {
            this.f22129a.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f22129a.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22129a.write(bArr, i10, i11);
        }
    }

    public OutputStream a(OutputStream outputStream, c0 c0Var) throws IOException {
        return b(k.f95921t4, outputStream, c0Var);
    }

    public OutputStream b(y yVar, OutputStream outputStream, c0 c0Var) throws IOException {
        j1 j1Var = new j1(outputStream);
        j1Var.f(k.A4);
        j1 j1Var2 = new j1(j1Var.a(), 0, true);
        j1Var2.f(new t(0));
        j1Var2.e(c0Var.a());
        j1 j1Var3 = new j1(j1Var2.a());
        j1Var3.f(yVar);
        return new a(c0Var.b(t0.e(j1Var3.a(), 0, true, this.f22128a)), j1Var, j1Var2, j1Var3);
    }

    public void c(int i10) {
        this.f22128a = i10;
    }
}
