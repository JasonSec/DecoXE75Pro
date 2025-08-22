package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class k2 extends a2 {

    /* renamed from: e  reason: collision with root package name */
    private final ByteArrayOutputStream f96501e = new ByteArrayOutputStream();

    public k2(OutputStream outputStream) throws IOException {
        super(outputStream);
    }

    public k2(OutputStream outputStream, int i10, boolean z10) throws IOException {
        super(outputStream, i10, z10);
    }

    public OutputStream a() {
        return this.f96501e;
    }

    public void e(h hVar) throws IOException {
        hVar.o().E(this.f96501e, j.f96487a);
    }

    public void f(c0 c0Var) throws IOException {
        c0Var.E(this.f96501e, j.f96487a);
    }

    public void g() throws IOException {
        b(48, this.f96501e.toByteArray());
    }
}
