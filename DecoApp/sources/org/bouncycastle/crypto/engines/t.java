package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class t extends s {

    /* renamed from: t  reason: collision with root package name */
    protected static final int f50179t = 8;

    /* renamed from: p  reason: collision with root package name */
    private int[] f50180p = null;

    /* renamed from: q  reason: collision with root package name */
    private int[] f50181q = null;

    /* renamed from: r  reason: collision with root package name */
    private int[] f50182r = null;

    /* renamed from: s  reason: collision with root package name */
    private boolean f50183s;

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            if (a10.length == 24 || a10.length == 16) {
                this.f50183s = z10;
                byte[] bArr = new byte[8];
                System.arraycopy(a10, 0, bArr, 0, 8);
                this.f50180p = e(z10, bArr);
                byte[] bArr2 = new byte[8];
                System.arraycopy(a10, 8, bArr2, 0, 8);
                this.f50181q = e(!z10, bArr2);
                if (a10.length == 24) {
                    byte[] bArr3 = new byte[8];
                    System.arraycopy(a10, 16, bArr3, 0, 8);
                    this.f50182r = e(z10, bArr3);
                    return;
                }
                this.f50182r = this.f50180p;
                return;
            }
            throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
        }
        throw new IllegalArgumentException("invalid parameter passed to DESede init - " + kVar.getClass().getName());
    }

    public String b() {
        return "DESede";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.f50180p;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 <= bArr2.length) {
            byte[] bArr3 = new byte[8];
            if (this.f50183s) {
                byte[] bArr4 = bArr3;
                c(iArr, bArr, i10, bArr4, 0);
                byte[] bArr5 = bArr3;
                c(this.f50181q, bArr5, 0, bArr4, 0);
                c(this.f50182r, bArr5, 0, bArr2, i11);
            } else {
                byte[] bArr6 = bArr3;
                c(this.f50182r, bArr, i10, bArr6, 0);
                byte[] bArr7 = bArr3;
                c(this.f50181q, bArr7, 0, bArr6, 0);
                c(this.f50180p, bArr7, 0, bArr2, i11);
            }
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
