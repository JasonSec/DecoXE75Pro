package org.bouncycastle.crypto;

public abstract class j0 implements f, k0 {

    /* renamed from: a  reason: collision with root package name */
    private final f f34654a;

    protected j0(f fVar) {
        this.f34654a = fVar;
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        } else if (i12 + i11 <= bArr2.length) {
            while (i10 < i13) {
                bArr2[i12] = f(bArr[i10]);
                i12++;
                i10++;
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public final byte e(byte b10) {
        return f(b10);
    }

    /* access modifiers changed from: protected */
    public abstract byte f(byte b10);

    public f g() {
        return this.f34654a;
    }
}
