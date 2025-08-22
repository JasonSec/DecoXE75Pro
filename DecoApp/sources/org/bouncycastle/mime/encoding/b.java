package org.bouncycastle.mime.encoding;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.util.encoders.d;

public class b extends FilterOutputStream {

    /* renamed from: d  reason: collision with root package name */
    private static final d f100453d = new d();

    /* renamed from: e  reason: collision with root package name */
    private static final int f100454e = 54;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100455f = 74;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f100456a = new byte[54];

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f100457b;

    /* renamed from: c  reason: collision with root package name */
    private int f100458c;

    public b(OutputStream outputStream) {
        super(outputStream);
        byte[] bArr = new byte[74];
        this.f100457b = bArr;
        this.f100458c = 0;
        bArr[72] = 13;
        bArr[73] = 10;
    }

    private void a(byte[] bArr, int i10) throws IOException {
        f100453d.g(bArr, i10, 54, this.f100457b, 0);
        this.out.write(this.f100457b, 0, 74);
    }

    public void close() throws IOException {
        int i10 = this.f100458c;
        if (i10 > 0) {
            int g10 = f100453d.g(this.f100456a, 0, i10, this.f100457b, 0);
            this.f100458c = 0;
            byte[] bArr = this.f100457b;
            int i11 = g10 + 1;
            bArr[g10] = 13;
            bArr[i11] = 10;
            this.out.write(bArr, 0, i11 + 1);
        }
        this.out.close();
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f100456a;
        int i11 = this.f100458c;
        int i12 = i11 + 1;
        this.f100458c = i12;
        bArr[i11] = (byte) i10;
        if (i12 == 54) {
            a(bArr, 0);
            this.f100458c = 0;
        }
    }

    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f100458c;
        int i14 = 54 - i13;
        if (i11 < i14) {
            System.arraycopy(bArr, i10, this.f100456a, i13, i11);
            this.f100458c += i11;
            return;
        }
        if (i13 > 0) {
            System.arraycopy(bArr, i10, this.f100456a, i13, i14);
            i12 = i14 + 0;
            a(this.f100456a, 0);
        } else {
            i12 = 0;
        }
        while (true) {
            int i15 = i11 - i12;
            if (i15 >= 54) {
                a(bArr, i10 + i12);
                i12 += 54;
            } else {
                System.arraycopy(bArr, i10 + i12, this.f100456a, 0, i15);
                this.f100458c = i15;
                return;
            }
        }
    }
}
