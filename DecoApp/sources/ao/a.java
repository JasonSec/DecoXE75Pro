package ao;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;

public class a implements q {

    /* renamed from: a  reason: collision with root package name */
    private s f22397a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f22398b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f22399c;

    /* renamed from: d  reason: collision with root package name */
    private int f22400d;

    public a(s sVar) {
        this.f22397a = sVar;
        this.f22400d = sVar.e();
    }

    private void d(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) (i10 >>> 0);
    }

    public void a(r rVar) {
        if (rVar instanceof m1) {
            m1 m1Var = (m1) rVar;
            this.f22398b = m1Var.b();
            this.f22399c = m1Var.a();
            return;
        }
        throw new IllegalArgumentException("KDF parameters required for generator");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12;
        int i13;
        if (bArr.length - i11 >= i10) {
            byte[] bArr2 = new byte[this.f22400d];
            byte[] bArr3 = new byte[4];
            this.f22397a.reset();
            int i14 = 1;
            if (i11 > this.f22400d) {
                i12 = 0;
                while (true) {
                    d(i14, bArr3);
                    this.f22397a.update(bArr3, 0, 4);
                    s sVar = this.f22397a;
                    byte[] bArr4 = this.f22398b;
                    sVar.update(bArr4, 0, bArr4.length);
                    s sVar2 = this.f22397a;
                    byte[] bArr5 = this.f22399c;
                    sVar2.update(bArr5, 0, bArr5.length);
                    this.f22397a.doFinal(bArr2, 0);
                    System.arraycopy(bArr2, 0, bArr, i10 + i12, this.f22400d);
                    int i15 = this.f22400d;
                    i12 += i15;
                    i13 = i14 + 1;
                    if (i14 >= i11 / i15) {
                        break;
                    }
                    i14 = i13;
                }
                i14 = i13;
            } else {
                i12 = 0;
            }
            if (i12 < i11) {
                d(i14, bArr3);
                this.f22397a.update(bArr3, 0, 4);
                s sVar3 = this.f22397a;
                byte[] bArr6 = this.f22398b;
                sVar3.update(bArr6, 0, bArr6.length);
                s sVar4 = this.f22397a;
                byte[] bArr7 = this.f22399c;
                sVar4.update(bArr7, 0, bArr7.length);
                this.f22397a.doFinal(bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i10 + i12, i11 - i12);
            }
            return i11;
        }
        throw new OutputLengthException("output buffer too small");
    }

    public s c() {
        return this.f22397a;
    }
}
