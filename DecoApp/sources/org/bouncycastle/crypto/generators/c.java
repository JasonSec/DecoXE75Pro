package org.bouncycastle.crypto.generators;

import androidx.core.view.e0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.i1;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.t;
import org.bouncycastle.util.o;

public class c implements t {

    /* renamed from: a  reason: collision with root package name */
    private int f50367a;

    /* renamed from: b  reason: collision with root package name */
    private s f50368b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50369c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50370d;

    protected c(int i10, s sVar) {
        this.f50367a = i10;
        this.f50368b = sVar;
    }

    public void a(r rVar) {
        if (rVar instanceof m1) {
            m1 m1Var = (m1) rVar;
            this.f50369c = m1Var.b();
            this.f50370d = m1Var.a();
        } else if (rVar instanceof i1) {
            this.f50369c = ((i1) rVar).a();
            this.f50370d = null;
        } else {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        byte[] bArr2 = bArr;
        int i12 = i11;
        int i13 = i10;
        if (bArr2.length - i12 >= i13) {
            long j10 = (long) i12;
            int e10 = this.f50368b.e();
            if (j10 <= 8589934591L) {
                long j11 = (long) e10;
                int i14 = (int) (((j10 + j11) - 1) / j11);
                byte[] bArr3 = new byte[this.f50368b.e()];
                byte[] bArr4 = new byte[4];
                o.h(this.f50367a, bArr4, 0);
                int i15 = this.f50367a & e0.f9840u;
                for (int i16 = 0; i16 < i14; i16++) {
                    s sVar = this.f50368b;
                    byte[] bArr5 = this.f50369c;
                    sVar.update(bArr5, 0, bArr5.length);
                    this.f50368b.update(bArr4, 0, 4);
                    byte[] bArr6 = this.f50370d;
                    if (bArr6 != null) {
                        this.f50368b.update(bArr6, 0, bArr6.length);
                    }
                    this.f50368b.doFinal(bArr3, 0);
                    if (i12 > e10) {
                        System.arraycopy(bArr3, 0, bArr2, i13, e10);
                        i13 += e10;
                        i12 -= e10;
                    } else {
                        System.arraycopy(bArr3, 0, bArr2, i13, i12);
                    }
                    byte b10 = (byte) (bArr4[3] + 1);
                    bArr4[3] = b10;
                    if (b10 == 0) {
                        i15 += 256;
                        o.h(i15, bArr4, 0);
                    }
                }
                this.f50368b.reset();
                return (int) j10;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    public s c() {
        return this.f50368b;
    }
}
