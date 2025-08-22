package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;

final class zbtm extends zbtp {
    private final byte[] zbc;
    private final int zbd;
    private int zbe;

    zbtm(byte[] bArr, int i10, int i11) {
        super((zbto) null);
        if (bArr != null) {
            int length = bArr.length;
            if (((length - i11) | i11) >= 0) {
                this.zbc = bArr;
                this.zbe = 0;
                this.zbd = i11;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i11)}));
        }
        throw new NullPointerException("buffer");
    }

    public final int zba() {
        return this.zbd - this.zbe;
    }

    public final void zbb(byte b10) throws IOException {
        try {
            byte[] bArr = this.zbc;
            int i10 = this.zbe;
            this.zbe = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), 1}), e10);
        }
    }

    public final void zbc(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zbc, this.zbe, i11);
            this.zbe += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), Integer.valueOf(i11)}), e10);
        }
    }

    public final void zbd(int i10, boolean z10) throws IOException {
        zbs(i10 << 3);
        zbb(z10 ? (byte) 1 : 0);
    }

    public final void zbe(int i10, zbth zbth) throws IOException {
        zbs((i10 << 3) | 2);
        zbf(zbth);
    }

    public final void zbf(zbth zbth) throws IOException {
        zbs(zbth.zbd());
        zbth.zbh(this);
    }

    public final void zbg(int i10, int i11) throws IOException {
        zbs((i10 << 3) | 5);
        zbh(i11);
    }

    public final void zbh(int i10) throws IOException {
        try {
            byte[] bArr = this.zbc;
            int i11 = this.zbe;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.zbe = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), 1}), e10);
        }
    }

    public final void zbi(int i10, long j10) throws IOException {
        zbs((i10 << 3) | 1);
        zbj(j10);
    }

    public final void zbj(long j10) throws IOException {
        try {
            byte[] bArr = this.zbc;
            int i10 = this.zbe;
            int i11 = i10 + 1;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i11 + 1;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.zbe = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), 1}), e10);
        }
    }

    public final void zbk(int i10, int i11) throws IOException {
        zbs(i10 << 3);
        zbl(i11);
    }

    public final void zbl(int i10) throws IOException {
        if (i10 >= 0) {
            zbs(i10);
        } else {
            zbu((long) i10);
        }
    }

    public final void zbm(byte[] bArr, int i10, int i11) throws IOException {
        zbc(bArr, 0, i11);
    }

    public final void zbn(zbvx zbvx) throws IOException {
        zbs(zbvx.zbo());
        zbvx.zbL(this);
    }

    public final void zbo(int i10, String str) throws IOException {
        zbs((i10 << 3) | 2);
        zbp(str);
    }

    public final void zbp(String str) throws IOException {
        int i10 = this.zbe;
        try {
            int zbA = zbtp.zbA(str.length() * 3);
            int zbA2 = zbtp.zbA(str.length());
            if (zbA2 == zbA) {
                int i11 = i10 + zbA2;
                this.zbe = i11;
                int zbb = zbxp.zbb(str, this.zbc, i11, this.zbd - i11);
                this.zbe = i10;
                zbs((zbb - i10) - zbA2);
                this.zbe = zbb;
                return;
            }
            zbs(zbxp.zbc(str));
            byte[] bArr = this.zbc;
            int i12 = this.zbe;
            this.zbe = zbxp.zbb(str, bArr, i12, this.zbd - i12);
        } catch (zbxo e10) {
            this.zbe = i10;
            zbE(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new zbtn(e11);
        }
    }

    public final void zbq(int i10, int i11) throws IOException {
        zbs((i10 << 3) | i11);
    }

    public final void zbr(int i10, int i11) throws IOException {
        zbs(i10 << 3);
        zbs(i11);
    }

    public final void zbs(int i10) throws IOException {
        while ((i10 & -128) != 0) {
            byte[] bArr = this.zbc;
            int i11 = this.zbe;
            this.zbe = i11 + 1;
            bArr[i11] = (byte) ((i10 & 127) | 128);
            i10 >>>= 7;
        }
        try {
            byte[] bArr2 = this.zbc;
            int i12 = this.zbe;
            this.zbe = i12 + 1;
            bArr2[i12] = (byte) i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), 1}), e10);
        }
    }

    public final void zbt(int i10, long j10) throws IOException {
        zbs(i10 << 3);
        zbu(j10);
    }

    public final void zbu(long j10) throws IOException {
        if (!zbtp.zbd || this.zbd - this.zbe < 10) {
            while ((j10 & -128) != 0) {
                byte[] bArr = this.zbc;
                int i10 = this.zbe;
                this.zbe = i10 + 1;
                bArr[i10] = (byte) ((((int) j10) & 127) | 128);
                j10 >>>= 7;
            }
            try {
                byte[] bArr2 = this.zbc;
                int i11 = this.zbe;
                this.zbe = i11 + 1;
                bArr2[i11] = (byte) ((int) j10);
            } catch (IndexOutOfBoundsException e10) {
                throw new zbtn(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.zbe), Integer.valueOf(this.zbd), 1}), e10);
            }
        } else {
            while ((j10 & -128) != 0) {
                byte[] bArr3 = this.zbc;
                int i12 = this.zbe;
                this.zbe = i12 + 1;
                zbxk.zbn(bArr3, (long) i12, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.zbc;
            int i13 = this.zbe;
            this.zbe = i13 + 1;
            zbxk.zbn(bArr4, (long) i13, (byte) ((int) j10));
        }
    }
}
