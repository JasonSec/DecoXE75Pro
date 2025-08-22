package org.bouncycastle.cms;

import dp.c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.cms.k;
import org.bouncycastle.asn1.y;

public class f0 implements r0, h0 {

    /* renamed from: d  reason: collision with root package name */
    private static final int f21879d = 32768;

    /* renamed from: a  reason: collision with root package name */
    private final y f21880a;

    /* renamed from: b  reason: collision with root package name */
    private final File f21881b;

    /* renamed from: c  reason: collision with root package name */
    private final int f21882c;

    public f0(File file) {
        this(file, 32768);
    }

    public f0(File file, int i10) {
        this(k.f95921t4, file, i10);
    }

    public f0(y yVar, File file, int i10) {
        this.f21880a = yVar;
        this.f21881b = file;
        this.f21882c = i10;
    }

    public Object a() {
        return this.f21881b;
    }

    public void b(OutputStream outputStream) throws IOException, CMSException {
        FileInputStream fileInputStream = new FileInputStream(this.f21881b);
        c.c(fileInputStream, outputStream, this.f21882c);
        fileInputStream.close();
    }

    public y getContentType() {
        return this.f21880a;
    }

    public InputStream getInputStream() throws IOException, CMSException {
        return new BufferedInputStream(new FileInputStream(this.f21881b), this.f21882c);
    }
}
