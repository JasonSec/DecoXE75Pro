package org.bouncycastle.cms;

import dp.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

class g0 implements d0, h0 {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f21891a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f21892b = false;

    public g0(InputStream inputStream) {
        this.f21891a = inputStream;
    }

    private synchronized void c() {
        if (!this.f21892b) {
            this.f21892b = true;
        } else {
            throw new IllegalStateException("CMSProcessableInputStream can only be used once");
        }
    }

    public Object a() {
        return getInputStream();
    }

    public void b(OutputStream outputStream) throws IOException, CMSException {
        c();
        c.b(this.f21891a, outputStream);
        this.f21891a.close();
    }

    public InputStream getInputStream() {
        c();
        return this.f21891a;
    }
}
