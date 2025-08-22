package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public abstract class a2 extends p {

    /* renamed from: b  reason: collision with root package name */
    private boolean f95478b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f95479c;

    /* renamed from: d  reason: collision with root package name */
    private int f95480d;

    protected a2(OutputStream outputStream) {
        super(outputStream);
    }

    public a2(OutputStream outputStream, int i10, boolean z10) {
        super(outputStream);
        this.f95479c = z10;
        this.f95480d = i10;
    }

    private void d(OutputStream outputStream, int i10) throws IOException {
        if (i10 > 127) {
            int i11 = i10;
            int i12 = 1;
            while (true) {
                i11 >>>= 8;
                if (i11 == 0) {
                    break;
                }
                i12++;
            }
            outputStream.write((byte) (i12 | 128));
            for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
                outputStream.write((byte) (i10 >> i13));
            }
            return;
        }
        outputStream.write((byte) i10);
    }

    /* access modifiers changed from: package-private */
    public void b(int i10, byte[] bArr) throws IOException {
        if (this.f95478b) {
            int i11 = this.f95480d;
            int i12 = i11 | 128;
            if (this.f95479c) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                c(byteArrayOutputStream, i10, bArr);
                c(this.f96704a, i11 | 32 | 128, byteArrayOutputStream.toByteArray());
            } else if ((i10 & 32) != 0) {
                c(this.f96704a, i12 | 32, bArr);
            } else {
                c(this.f96704a, i12, bArr);
            }
        } else {
            c(this.f96704a, i10, bArr);
        }
    }

    /* access modifiers changed from: package-private */
    public void c(OutputStream outputStream, int i10, byte[] bArr) throws IOException {
        outputStream.write(i10);
        d(outputStream, bArr.length);
        outputStream.write(bArr);
    }
}
