package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.a;

public class e0 implements r0, h0 {

    /* renamed from: a  reason: collision with root package name */
    private final y f21872a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f21873b;

    public e0(y yVar, byte[] bArr) {
        this.f21872a = yVar;
        this.f21873b = bArr;
    }

    public e0(byte[] bArr) {
        this(k.f95921t4, bArr);
    }

    public Object a() {
        return a.p(this.f21873b);
    }

    public void b(OutputStream outputStream) throws IOException, CMSException {
        outputStream.write(this.f21873b);
    }

    public y getContentType() {
        return this.f21872a;
    }

    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.f21873b);
    }
}
