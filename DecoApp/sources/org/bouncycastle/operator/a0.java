package org.bouncycastle.operator;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.util.a;

public class a0 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f101011a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101012b;

    /* renamed from: c  reason: collision with root package name */
    int f101013c = 0;

    public a0(OutputStream outputStream, int i10) {
        this.f101011a = outputStream;
        this.f101012b = new byte[i10];
    }

    public byte[] a() {
        return a.p(this.f101012b);
    }

    public void write(int i10) throws IOException {
        int i11 = this.f101013c;
        byte[] bArr = this.f101012b;
        if (i11 == bArr.length) {
            byte b10 = bArr[0];
            System.arraycopy(bArr, 1, bArr, 0, bArr.length - 1);
            byte[] bArr2 = this.f101012b;
            bArr2[bArr2.length - 1] = (byte) i10;
            this.f101011a.write(b10);
            return;
        }
        this.f101013c = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = this.f101012b;
        if (i11 >= bArr2.length) {
            this.f101011a.write(bArr2, 0, this.f101013c);
            byte[] bArr3 = this.f101012b;
            this.f101013c = bArr3.length;
            System.arraycopy(bArr, (i10 + i11) - bArr3.length, bArr3, 0, bArr3.length);
            this.f101011a.write(bArr, i10, i11 - this.f101012b.length);
            return;
        }
        for (int i12 = 0; i12 != i11; i12++) {
            write(bArr[i10 + i12]);
        }
    }
}
