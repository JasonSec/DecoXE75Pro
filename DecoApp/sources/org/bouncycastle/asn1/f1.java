package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public class f1 extends d1 {

    private class a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f96357a;

        /* renamed from: b  reason: collision with root package name */
        private int f96358b = 0;

        /* renamed from: c  reason: collision with root package name */
        private h2 f96359c;

        a(byte[] bArr) {
            this.f96357a = bArr;
            this.f96359c = new h2(f1.this.f96704a);
        }

        public void close() throws IOException {
            int i10 = this.f96358b;
            if (i10 != 0) {
                f2.d0(this.f96359c, true, this.f96357a, 0, i10);
            }
            this.f96359c.e();
            f1.this.b();
        }

        public void write(int i10) throws IOException {
            byte[] bArr = this.f96357a;
            int i11 = this.f96358b;
            int i12 = i11 + 1;
            this.f96358b = i12;
            bArr[i11] = (byte) i10;
            if (i12 == bArr.length) {
                f2.d0(this.f96359c, true, bArr, 0, bArr.length);
                this.f96358b = 0;
            }
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            int i12;
            byte[] bArr2 = this.f96357a;
            int length = bArr2.length;
            int i13 = this.f96358b;
            int i14 = length - i13;
            if (i11 < i14) {
                System.arraycopy(bArr, i10, bArr2, i13, i11);
                this.f96358b += i11;
                return;
            }
            if (i13 > 0) {
                System.arraycopy(bArr, i10, bArr2, i13, i14);
                i12 = i14 + 0;
                f2.d0(this.f96359c, true, this.f96357a, 0, length);
            } else {
                i12 = 0;
            }
            while (true) {
                int i15 = i11 - i12;
                if (i15 >= length) {
                    f2.d0(this.f96359c, true, bArr, i10 + i12, length);
                    i12 += length;
                } else {
                    System.arraycopy(bArr, i10 + i12, this.f96357a, 0, i15);
                    this.f96358b = i15;
                    return;
                }
            }
        }
    }

    public f1(OutputStream outputStream) throws IOException {
        super(outputStream);
        c(36);
    }

    public f1(OutputStream outputStream, int i10, boolean z10) throws IOException {
        super(outputStream, i10, z10);
        c(36);
    }

    public OutputStream e() {
        return f(new byte[1000]);
    }

    public OutputStream f(byte[] bArr) {
        return new a(bArr);
    }
}
