package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class c implements f {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50667a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50668b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50669c;

    /* renamed from: d  reason: collision with root package name */
    private int f50670d;

    /* renamed from: e  reason: collision with root package name */
    private f f50671e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50672f;

    public c(f fVar) {
        this.f50671e = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50670d = blockSize;
        this.f50667a = new byte[blockSize];
        this.f50668b = new byte[blockSize];
        this.f50669c = new byte[blockSize];
    }

    private int c(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12 = this.f50670d;
        if (i10 + i12 <= bArr.length) {
            System.arraycopy(bArr, i10, this.f50669c, 0, i12);
            int d10 = this.f50671e.d(bArr, i10, bArr2, i11);
            for (int i13 = 0; i13 < this.f50670d; i13++) {
                int i14 = i11 + i13;
                bArr2[i14] = (byte) (bArr2[i14] ^ this.f50668b[i13]);
            }
            byte[] bArr3 = this.f50668b;
            this.f50668b = this.f50669c;
            this.f50669c = bArr3;
            return d10;
        }
        throw new DataLengthException("input buffer too short");
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f50670d + i10 <= bArr.length) {
            for (int i12 = 0; i12 < this.f50670d; i12++) {
                byte[] bArr3 = this.f50668b;
                bArr3[i12] = (byte) (bArr3[i12] ^ bArr[i10 + i12]);
            }
            int d10 = this.f50671e.d(this.f50668b, 0, bArr2, i11);
            byte[] bArr4 = this.f50668b;
            System.arraycopy(bArr2, i11, bArr4, 0, bArr4.length);
            return d10;
        }
        throw new DataLengthException("input buffer too short");
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        boolean z11 = this.f50672f;
        this.f50672f = z10;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10.length == this.f50670d) {
                System.arraycopy(a10, 0, this.f50667a, 0, a10.length);
                reset();
                if (v1Var.b() != null) {
                    fVar = this.f50671e;
                    kVar = v1Var.b();
                } else if (z11 != z10) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                } else {
                    return;
                }
            } else {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
        } else {
            reset();
            if (kVar != null) {
                fVar = this.f50671e;
            } else if (z11 != z10) {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            } else {
                return;
            }
        }
        fVar.a(z10, kVar);
    }

    public String b() {
        return this.f50671e.b() + "/CBC";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        return this.f50672f ? e(bArr, i10, bArr2, i11) : c(bArr, i10, bArr2, i11);
    }

    public f f() {
        return this.f50671e;
    }

    public int getBlockSize() {
        return this.f50671e.getBlockSize();
    }

    public void reset() {
        byte[] bArr = this.f50667a;
        System.arraycopy(bArr, 0, this.f50668b, 0, bArr.length);
        a.d0(this.f50669c, (byte) 0);
        this.f50671e.reset();
    }
}
