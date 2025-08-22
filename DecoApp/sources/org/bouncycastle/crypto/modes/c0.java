package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h0;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class c0 extends j0 implements h0 {

    /* renamed from: b  reason: collision with root package name */
    private final f f50673b;

    /* renamed from: c  reason: collision with root package name */
    private final int f50674c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50675d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50676e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50677f;

    /* renamed from: g  reason: collision with root package name */
    private int f50678g = 0;

    public c0(f fVar) {
        super(fVar);
        this.f50673b = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50674c = blockSize;
        this.f50675d = new byte[blockSize];
        this.f50676e = new byte[blockSize];
        this.f50677f = new byte[blockSize];
    }

    private void h(long j10) {
        int i10 = 5;
        if (j10 >= 0) {
            long j11 = (((long) this.f50678g) + j10) / ((long) this.f50674c);
            long j12 = j11;
            if (j11 > 255) {
                while (i10 >= 1) {
                    long j13 = 1 << (i10 * 8);
                    while (j12 >= j13) {
                        l(i10);
                        j12 -= j13;
                    }
                    i10--;
                }
            }
            k((int) j12);
            this.f50678g = (int) ((j10 + ((long) this.f50678g)) - (((long) this.f50674c) * j11));
            return;
        }
        long j14 = ((-j10) - ((long) this.f50678g)) / ((long) this.f50674c);
        long j15 = j14;
        if (j14 > 255) {
            while (i10 >= 1) {
                long j16 = 1 << (i10 * 8);
                while (j15 > j16) {
                    j(i10);
                    j15 -= j16;
                }
                i10--;
            }
        }
        for (long j17 = 0; j17 != j15; j17++) {
            j(0);
        }
        int i11 = (int) (((long) this.f50678g) + j10 + (((long) this.f50674c) * j14));
        if (i11 >= 0) {
            this.f50678g = 0;
            return;
        }
        j(0);
        this.f50678g = this.f50674c + i11;
    }

    private void i() {
        if (this.f50675d.length < this.f50674c) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f50675d;
                if (i10 == bArr.length) {
                    return;
                }
                if (this.f50676e[i10] == bArr[i10]) {
                    i10++;
                } else {
                    throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                }
            }
        }
    }

    private void j(int i10) {
        byte b10;
        int length = this.f50676e.length - i10;
        do {
            length--;
            if (length >= 0) {
                byte[] bArr = this.f50676e;
                b10 = (byte) (bArr[length] - 1);
                bArr[length] = b10;
            } else {
                return;
            }
        } while (b10 == -1);
    }

    private void k(int i10) {
        byte[] bArr = this.f50676e;
        byte b10 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i10);
        if (b10 != 0 && bArr[bArr.length - 1] < b10) {
            l(1);
        }
    }

    private void l(int i10) {
        byte b10;
        int length = this.f50676e.length - i10;
        do {
            length--;
            if (length >= 0) {
                byte[] bArr = this.f50676e;
                b10 = (byte) (bArr[length] + 1);
                bArr[length] = b10;
            } else {
                return;
            }
        } while (b10 == 0);
    }

    private void m() {
        byte b10;
        int length = this.f50676e.length;
        do {
            length--;
            if (length < 0) {
                break;
            }
            byte[] bArr = this.f50676e;
            b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
        } while (b10 == 0);
        byte[] bArr2 = this.f50675d;
        if (length < bArr2.length && bArr2.length < this.f50674c) {
            throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] p10 = a.p(v1Var.a());
            this.f50675d = p10;
            int i10 = this.f50674c;
            if (i10 >= p10.length) {
                int i11 = 8;
                if (8 > i10 / 2) {
                    i11 = i10 / 2;
                }
                if (i10 - p10.length <= i11) {
                    if (v1Var.b() != null) {
                        this.f50673b.a(true, v1Var.b());
                    }
                    reset();
                    return;
                }
                throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.f50674c - i11) + " bytes.");
            }
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.f50674c + " bytes.");
        }
        throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
    }

    public String b() {
        return this.f50673b.b() + "/SIC";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        byte b10;
        if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f50678g;
                if (i14 == 0) {
                    this.f50673b.d(this.f50676e, 0, this.f50677f, 0);
                    byte b11 = bArr[i10 + i13];
                    byte[] bArr3 = this.f50677f;
                    int i15 = this.f50678g;
                    this.f50678g = i15 + 1;
                    b10 = (byte) (b11 ^ bArr3[i15]);
                } else {
                    byte b12 = bArr[i10 + i13];
                    byte[] bArr4 = this.f50677f;
                    int i16 = i14 + 1;
                    this.f50678g = i16;
                    b10 = (byte) (bArr4[i14] ^ b12);
                    if (i16 == this.f50676e.length) {
                        this.f50678g = 0;
                        m();
                    }
                }
                bArr2[i12 + i13] = b10;
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f50678g != 0) {
            c(bArr, i10, this.f50674c, bArr2, i11);
        } else {
            int i12 = this.f50674c;
            if (i10 + i12 > bArr.length) {
                throw new DataLengthException("input buffer too small");
            } else if (i12 + i11 <= bArr2.length) {
                this.f50673b.d(this.f50676e, 0, this.f50677f, 0);
                for (int i13 = 0; i13 < this.f50674c; i13++) {
                    bArr2[i11 + i13] = (byte) (bArr[i10 + i13] ^ this.f50677f[i13]);
                }
                m();
            } else {
                throw new OutputLengthException("output buffer too short");
            }
        }
        return this.f50674c;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) throws DataLengthException, IllegalStateException {
        int i10 = this.f50678g;
        if (i10 == 0) {
            this.f50673b.d(this.f50676e, 0, this.f50677f, 0);
            byte[] bArr = this.f50677f;
            int i11 = this.f50678g;
            this.f50678g = i11 + 1;
            return (byte) (b10 ^ bArr[i11]);
        }
        byte[] bArr2 = this.f50677f;
        int i12 = i10 + 1;
        this.f50678g = i12;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        if (i12 == this.f50676e.length) {
            this.f50678g = 0;
            m();
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50673b.getBlockSize();
    }

    public long getPosition() {
        byte[] bArr = this.f50676e;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i10 = length - 1;
        while (i10 >= 1) {
            byte[] bArr3 = this.f50675d;
            int i11 = i10 < bArr3.length ? (bArr2[i10] & 255) - (bArr3[i10] & 255) : bArr2[i10] & 255;
            if (i11 < 0) {
                int i12 = i10 - 1;
                bArr2[i12] = (byte) (bArr2[i12] - 1);
                i11 += 256;
            }
            bArr2[i10] = (byte) i11;
            i10--;
        }
        return (o.d(bArr2, length - 8) * ((long) this.f50674c)) + ((long) this.f50678g);
    }

    public void reset() {
        a.d0(this.f50676e, (byte) 0);
        byte[] bArr = this.f50675d;
        System.arraycopy(bArr, 0, this.f50676e, 0, bArr.length);
        this.f50673b.reset();
        this.f50678g = 0;
    }

    public long seekTo(long j10) {
        reset();
        return skip(j10);
    }

    public long skip(long j10) {
        h(j10);
        i();
        this.f50673b.d(this.f50676e, 0, this.f50677f, 0);
        return j10;
    }
}
