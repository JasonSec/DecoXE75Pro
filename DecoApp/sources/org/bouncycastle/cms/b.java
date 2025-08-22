package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.y;

public class b implements r0, h0 {

    /* renamed from: a  reason: collision with root package name */
    private final y f21735a;

    public b() {
        this(k.f95921t4);
    }

    public b(y yVar) {
        this.f21735a = yVar;
    }

    public Object a() {
        return null;
    }

    public void b(OutputStream outputStream) throws IOException, CMSException {
    }

    public y getContentType() {
        return this.f21735a;
    }

    public InputStream getInputStream() {
        return null;
    }
}
