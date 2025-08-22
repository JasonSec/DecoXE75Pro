package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;

public class c implements q {

    /* renamed from: a  reason: collision with root package name */
    private s f99657a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f99658b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f99659c;

    public c(s sVar) {
        this.f99657a = sVar;
    }

    public void a(r rVar) {
        if (rVar instanceof m1) {
            m1 m1Var = (m1) rVar;
            this.f99658b = m1Var.b();
            this.f99659c = m1Var.a();
            return;
        }
        throw new IllegalArgumentException("KDF parameters required for generator");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        if (bArr.length - i11 >= i10) {
            long j10 = ((long) i11) * 8;
            if (j10 <= ((long) this.f99657a.e()) * 8 * 2147483648L) {
                int e10 = (int) (j10 / ((long) this.f99657a.e()));
                int e11 = this.f99657a.e();
                byte[] bArr2 = new byte[e11];
                for (int i12 = 1; i12 <= e10; i12++) {
                    s sVar = this.f99657a;
                    byte[] bArr3 = this.f99658b;
                    sVar.update(bArr3, 0, bArr3.length);
                    this.f99657a.update((byte) (i12 & 255));
                    this.f99657a.update((byte) ((i12 >> 8) & 255));
                    this.f99657a.update((byte) ((i12 >> 16) & 255));
                    this.f99657a.update((byte) ((i12 >> 24) & 255));
                    s sVar2 = this.f99657a;
                    byte[] bArr4 = this.f99659c;
                    sVar2.update(bArr4, 0, bArr4.length);
                    this.f99657a.doFinal(bArr2, 0);
                    int i13 = i11 - i10;
                    if (i13 > e11) {
                        System.arraycopy(bArr2, 0, bArr, i10, e11);
                        i10 += e11;
                    } else {
                        System.arraycopy(bArr2, 0, bArr, i10, i13);
                    }
                }
                this.f99657a.reset();
                return i11;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    public s c() {
        return this.f99657a;
    }
}
