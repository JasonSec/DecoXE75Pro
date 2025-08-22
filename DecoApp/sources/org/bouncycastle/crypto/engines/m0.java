package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;

public class m0 implements f {

    /* renamed from: c  reason: collision with root package name */
    protected static final int f50078c = 1;

    /* renamed from: a  reason: collision with root package name */
    private boolean f50079a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50080b;

    public m0() {
        this(1);
    }

    public m0(int i10) {
        this.f50080b = i10;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        this.f50079a = true;
    }

    public String b() {
        return "Null";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f50079a) {
            int i12 = this.f50080b;
            if (i10 + i12 > bArr.length) {
                throw new DataLengthException("input buffer too short");
            } else if (i12 + i11 <= bArr2.length) {
                int i13 = 0;
                while (true) {
                    int i14 = this.f50080b;
                    if (i13 >= i14) {
                        return i14;
                    }
                    bArr2[i11 + i13] = bArr[i10 + i13];
                    i13++;
                }
            } else {
                throw new OutputLengthException("output buffer too short");
            }
        } else {
            throw new IllegalStateException("Null engine not initialised");
        }
    }

    public int getBlockSize() {
        return this.f50080b;
    }

    public void reset() {
    }
}
