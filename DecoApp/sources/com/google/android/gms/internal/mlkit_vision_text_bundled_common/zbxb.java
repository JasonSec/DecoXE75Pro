package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Arrays;

public final class zbxb {
    private static final zbxb zba = new zbxb(0, new int[0], new Object[0], false);
    private int zbb;
    private int[] zbc;
    private Object[] zbd;
    private int zbe;
    private boolean zbf;

    private zbxb() {
        this(0, new int[8], new Object[8], true);
    }

    private zbxb(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zbe = -1;
        this.zbb = i10;
        this.zbc = iArr;
        this.zbd = objArr;
        this.zbf = z10;
    }

    public static zbxb zbc() {
        return zba;
    }

    static zbxb zbe(zbxb zbxb, zbxb zbxb2) {
        int i10 = zbxb.zbb + zbxb2.zbb;
        int[] copyOf = Arrays.copyOf(zbxb.zbc, i10);
        System.arraycopy(zbxb2.zbc, 0, copyOf, zbxb.zbb, zbxb2.zbb);
        Object[] copyOf2 = Arrays.copyOf(zbxb.zbd, i10);
        System.arraycopy(zbxb2.zbd, 0, copyOf2, zbxb.zbb, zbxb2.zbb);
        return new zbxb(i10, copyOf, copyOf2, true);
    }

    static zbxb zbf() {
        return new zbxb(0, new int[8], new Object[8], true);
    }

    private final void zbm(int i10) {
        int[] iArr = this.zbc;
        if (i10 > iArr.length) {
            int i11 = this.zbb;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.zbc = Arrays.copyOf(iArr, i10);
            this.zbd = Arrays.copyOf(this.zbd, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zbxb)) {
            return false;
        }
        zbxb zbxb = (zbxb) obj;
        int i10 = this.zbb;
        if (i10 == zbxb.zbb) {
            int[] iArr = this.zbc;
            int[] iArr2 = zbxb.zbc;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.zbd;
                    Object[] objArr2 = zbxb.zbd;
                    int i12 = this.zbb;
                    int i13 = 0;
                    while (i13 < i12) {
                        if (objArr[i13].equals(objArr2[i13])) {
                            i13++;
                        }
                    }
                    return true;
                } else if (iArr[i11] != iArr2[i11]) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zbb;
        int i11 = i10 + 527;
        int[] iArr = this.zbc;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 * 31) + i13;
        Object[] objArr = this.zbd;
        int i16 = this.zbb;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return (i15 * 31) + i12;
    }

    public final int zba() {
        int i10;
        int i11;
        int i12;
        int i13 = this.zbe;
        if (i13 != -1) {
            return i13;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < this.zbb; i15++) {
            int i16 = this.zbc[i15];
            int i17 = i16 >>> 3;
            int i18 = i16 & 7;
            if (i18 != 0) {
                if (i18 == 1) {
                    ((Long) this.zbd[i15]).longValue();
                    i10 = zbtp.zbA(i17 << 3) + 8;
                } else if (i18 == 2) {
                    int i19 = zbtp.zbb;
                    int zbd2 = ((zbth) this.zbd[i15]).zbd();
                    i10 = zbtp.zbA(i17 << 3) + zbtp.zbA(zbd2) + zbd2;
                } else if (i18 == 3) {
                    int i20 = i17 << 3;
                    int i21 = zbtp.zbb;
                    i11 = ((zbxb) this.zbd[i15]).zba();
                    int zbA = zbtp.zbA(i20);
                    i12 = zbA + zbA;
                } else if (i18 == 5) {
                    ((Integer) this.zbd[i15]).intValue();
                    i10 = zbtp.zbA(i17 << 3) + 4;
                } else {
                    throw new IllegalStateException(zbuw.zba());
                }
                i14 += i10;
            } else {
                int i22 = i17 << 3;
                i11 = zbtp.zbB(((Long) this.zbd[i15]).longValue());
                i12 = zbtp.zbA(i22);
            }
            i10 = i12 + i11;
            i14 += i10;
        }
        this.zbe = i14;
        return i14;
    }

    public final int zbb() {
        int i10 = this.zbe;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.zbb; i12++) {
            int i13 = zbtp.zbb;
            int zbd2 = ((zbth) this.zbd[i12]).zbd();
            int zbA = zbtp.zbA(zbd2) + zbd2;
            int zbA2 = zbtp.zbA(16);
            int zbA3 = zbtp.zbA(this.zbc[i12] >>> 3);
            int zbA4 = zbtp.zbA(8);
            i11 += zbA4 + zbA4 + zbA2 + zbA3 + zbtp.zbA(24) + zbA;
        }
        this.zbe = i11;
        return i11;
    }

    /* access modifiers changed from: package-private */
    public final zbxb zbd(zbxb zbxb) {
        if (zbxb.equals(zba)) {
            return this;
        }
        zbg();
        int i10 = this.zbb + zbxb.zbb;
        zbm(i10);
        System.arraycopy(zbxb.zbc, 0, this.zbc, this.zbb, zbxb.zbb);
        System.arraycopy(zbxb.zbd, 0, this.zbd, this.zbb, zbxb.zbb);
        this.zbb = i10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public final void zbg() {
        if (!this.zbf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zbh() {
        if (this.zbf) {
            this.zbf = false;
        }
    }

    /* access modifiers changed from: package-private */
    public final void zbi(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zbb; i11++) {
            zbvz.zbb(sb2, i10, String.valueOf(this.zbc[i11] >>> 3), this.zbd[i11]);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zbj(int i10, Object obj) {
        zbg();
        zbm(this.zbb + 1);
        int[] iArr = this.zbc;
        int i11 = this.zbb;
        iArr[i11] = i10;
        this.zbd[i11] = obj;
        this.zbb = i11 + 1;
    }

    /* access modifiers changed from: package-private */
    public final void zbk(zbxs zbxs) throws IOException {
        for (int i10 = 0; i10 < this.zbb; i10++) {
            zbxs.zbx(this.zbc[i10] >>> 3, this.zbd[i10]);
        }
    }

    public final void zbl(zbxs zbxs) throws IOException {
        if (this.zbb != 0) {
            for (int i10 = 0; i10 < this.zbb; i10++) {
                int i11 = this.zbc[i10];
                Object obj = this.zbd[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    zbxs.zbt(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    zbxs.zbm(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    zbxs.zbd(i13, (zbth) obj);
                } else if (i12 == 3) {
                    zbxs.zbG(i13);
                    ((zbxb) obj).zbl(zbxs);
                    zbxs.zbh(i13);
                } else if (i12 == 5) {
                    zbxs.zbk(i13, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(zbuw.zba());
                }
            }
        }
    }
}
