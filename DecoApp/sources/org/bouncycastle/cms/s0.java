package org.bouncycastle.cms;

import dp.c;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;

public class s0 {

    /* renamed from: c  reason: collision with root package name */
    private static final int f22176c = 32768;

    /* renamed from: a  reason: collision with root package name */
    private final y f22177a;

    /* renamed from: b  reason: collision with root package name */
    protected InputStream f22178b;

    private static class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        public int read(byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            int h10 = c.h(this.in, bArr, i10, i11);
            if (h10 > 0) {
                return h10;
            }
            return -1;
        }
    }

    public s0(InputStream inputStream) {
        this(s.S5.d0(), inputStream, 32768);
    }

    public s0(String str, InputStream inputStream) {
        this(new y(str), inputStream, 32768);
    }

    public s0(String str, InputStream inputStream, int i10) {
        this(new y(str), inputStream, i10);
    }

    protected s0(y yVar) {
        this.f22177a = yVar;
    }

    public s0(y yVar, InputStream inputStream) {
        this(yVar, inputStream, 32768);
    }

    public s0(y yVar, InputStream inputStream, int i10) {
        this.f22177a = yVar;
        this.f22178b = new a(new BufferedInputStream(inputStream, i10));
    }

    public void a() throws IOException {
        c.a(this.f22178b);
        this.f22178b.close();
    }

    public InputStream b() {
        return this.f22178b;
    }

    public y c() {
        return this.f22177a;
    }
}
