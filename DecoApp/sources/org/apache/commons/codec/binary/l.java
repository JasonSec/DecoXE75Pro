package org.apache.commons.codec.binary;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import org.apache.commons.codec.binary.j;

public class l extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f94436a;

    /* renamed from: b  reason: collision with root package name */
    private final j f94437b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f94438c = new byte[1];

    /* renamed from: d  reason: collision with root package name */
    private final j.a f94439d = new j.a();

    public l(OutputStream outputStream, j jVar, boolean z10) {
        super(outputStream);
        this.f94437b = jVar;
        this.f94436a = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = new byte[r0];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c(boolean r6) throws java.io.IOException {
        /*
            r5 = this;
            org.apache.commons.codec.binary.j r0 = r5.f94437b
            org.apache.commons.codec.binary.j$a r1 = r5.f94439d
            int r0 = r0.f(r1)
            if (r0 <= 0) goto L_0x001c
            byte[] r1 = new byte[r0]
            org.apache.commons.codec.binary.j r2 = r5.f94437b
            org.apache.commons.codec.binary.j$a r3 = r5.f94439d
            r4 = 0
            int r0 = r2.A(r1, r4, r0, r3)
            if (r0 <= 0) goto L_0x001c
            java.io.OutputStream r2 = r5.out
            r2.write(r1, r4, r0)
        L_0x001c:
            if (r6 == 0) goto L_0x0023
            java.io.OutputStream r6 = r5.out
            r6.flush()
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.l.c(boolean):void");
    }

    public void a() throws IOException {
        if (this.f94436a) {
            this.f94437b.l(this.f94438c, 0, -1, this.f94439d);
        } else {
            this.f94437b.j(this.f94438c, 0, -1, this.f94439d);
        }
    }

    public void close() throws IOException {
        a();
        flush();
        this.out.close();
    }

    public boolean e() {
        return this.f94437b.y();
    }

    public void flush() throws IOException {
        c(true);
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f94438c;
        bArr[0] = (byte) i10;
        write(bArr, 0, 1);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        Objects.requireNonNull(bArr, "array");
        if (i10 < 0 || i11 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i10 > bArr.length || i10 + i11 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else if (i11 > 0) {
            if (this.f94436a) {
                this.f94437b.l(bArr, i10, i11, this.f94439d);
            } else {
                this.f94437b.j(bArr, i10, i11, this.f94439d);
            }
            c(false);
        }
    }
}
