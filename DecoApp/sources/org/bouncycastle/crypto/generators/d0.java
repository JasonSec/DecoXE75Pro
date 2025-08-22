package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.o1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;

public class d0 implements q {

    /* renamed from: a  reason: collision with root package name */
    private s f50384a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50385b;

    /* renamed from: c  reason: collision with root package name */
    private int f50386c;

    public d0(s sVar) {
        this.f50384a = sVar;
        this.f50386c = sVar.e();
    }

    private void d(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) (i10 >>> 0);
    }

    public void a(r rVar) {
        if (rVar instanceof o1) {
            this.f50385b = ((o1) rVar).a();
            return;
        }
        throw new IllegalArgumentException("MGF parameters required for MGF1Generator");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12;
        if (bArr.length - i11 >= i10) {
            byte[] bArr2 = new byte[this.f50386c];
            byte[] bArr3 = new byte[4];
            this.f50384a.reset();
            if (i11 > this.f50386c) {
                i12 = 0;
                do {
                    d(i12, bArr3);
                    s sVar = this.f50384a;
                    byte[] bArr4 = this.f50385b;
                    sVar.update(bArr4, 0, bArr4.length);
                    this.f50384a.update(bArr3, 0, 4);
                    this.f50384a.doFinal(bArr2, 0);
                    int i13 = this.f50386c;
                    System.arraycopy(bArr2, 0, bArr, (i12 * i13) + i10, i13);
                    i12++;
                } while (i12 < i11 / this.f50386c);
            } else {
                i12 = 0;
            }
            if (this.f50386c * i12 < i11) {
                d(i12, bArr3);
                s sVar2 = this.f50384a;
                byte[] bArr5 = this.f50385b;
                sVar2.update(bArr5, 0, bArr5.length);
                this.f50384a.update(bArr3, 0, 4);
                this.f50384a.doFinal(bArr2, 0);
                int i14 = this.f50386c;
                System.arraycopy(bArr2, 0, bArr, i10 + (i12 * i14), i11 - (i12 * i14));
            }
            return i11;
        }
        throw new OutputLengthException("output buffer too small");
    }

    public s c() {
        return this.f50384a;
    }
}
