package dp;

import java.io.IOException;
import java.io.OutputStream;

public class a extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f98731a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f98732b;

    /* renamed from: c  reason: collision with root package name */
    private int f98733c;

    public a(OutputStream outputStream) {
        this.f98731a = outputStream;
        this.f98732b = new byte[4096];
    }

    public a(OutputStream outputStream, int i10) {
        this.f98731a = outputStream;
        this.f98732b = new byte[i10];
    }

    public void close() throws IOException {
        flush();
        this.f98731a.close();
    }

    public void flush() throws IOException {
        this.f98731a.write(this.f98732b, 0, this.f98733c);
        this.f98733c = 0;
        org.bouncycastle.util.a.d0(this.f98732b, (byte) 0);
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f98732b;
        int i11 = this.f98733c;
        int i12 = i11 + 1;
        this.f98733c = i12;
        bArr[i11] = (byte) i10;
        if (i12 == bArr.length) {
            flush();
        }
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2;
        byte[] bArr3 = this.f98732b;
        int length = bArr3.length;
        int i12 = this.f98733c;
        if (i11 < length - i12) {
            System.arraycopy(bArr, i10, bArr3, i12, i11);
        } else {
            int length2 = bArr3.length - i12;
            System.arraycopy(bArr, i10, bArr3, i12, length2);
            this.f98733c += length2;
            flush();
            int i13 = i10 + length2;
            i11 -= length2;
            while (true) {
                bArr2 = this.f98732b;
                if (i11 < bArr2.length) {
                    break;
                }
                this.f98731a.write(bArr, i13, bArr2.length);
                byte[] bArr4 = this.f98732b;
                i13 += bArr4.length;
                i11 -= bArr4.length;
            }
            if (i11 > 0) {
                System.arraycopy(bArr, i13, bArr2, this.f98733c, i11);
            } else {
                return;
            }
        }
        this.f98733c += i11;
    }
}
