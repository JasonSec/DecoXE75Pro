package org.bouncycastle.crypto.fpe;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.y0;
import org.bouncycastle.util.o;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final f f50295a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f50296b;

    /* renamed from: c  reason: collision with root package name */
    protected y0 f50297c;

    protected a(f fVar) {
        this.f50295a = fVar;
    }

    protected static byte[] f(short[] sArr) {
        byte[] bArr = new byte[(sArr.length * 2)];
        for (int i10 = 0; i10 != sArr.length; i10++) {
            o.K(sArr[i10], bArr, i10 * 2);
        }
        return bArr;
    }

    protected static short[] g(byte[] bArr) {
        if ((bArr.length & 1) == 0) {
            int length = bArr.length / 2;
            short[] sArr = new short[length];
            for (int i10 = 0; i10 != length; i10++) {
                sArr[i10] = o.g(bArr, i10 * 2);
            }
            return sArr;
        }
        throw new IllegalArgumentException("data must be an even number of bytes for a wide radix");
    }

    /* access modifiers changed from: protected */
    public abstract int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    /* access modifiers changed from: protected */
    public abstract int b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12);

    public abstract String c();

    public abstract void d(boolean z10, k kVar);

    public int e(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (this.f50297c == null) {
            throw new IllegalStateException("FPE engine not initialized");
        } else if (i11 < 0) {
            throw new IllegalArgumentException("input length cannot be negative");
        } else if (bArr == null || bArr2 == null) {
            throw new NullPointerException("buffer value is null");
        } else if (bArr.length < i10 + i11) {
            throw new DataLengthException("input buffer too short");
        } else if (bArr2.length >= i12 + i11) {
            return this.f50296b ? b(bArr, i10, i11, bArr2, i12) : a(bArr, i10, i11, bArr2, i12);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }
}
