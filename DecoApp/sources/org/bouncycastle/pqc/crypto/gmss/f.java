package org.bouncycastle.pqc.crypto.gmss;

import org.bouncycastle.util.a;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private int f101327a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f101328b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f101329c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f101330d;

    public f(int i10) throws IllegalArgumentException {
        if (i10 <= 10) {
            e(1, new int[]{10}, new int[]{3}, new int[]{2});
        } else if (i10 <= 20) {
            e(2, new int[]{10, 10}, new int[]{5, 4}, new int[]{2, 2});
        } else {
            e(4, new int[]{10, 10, 10, 10}, new int[]{9, 9, 9, 3}, new int[]{2, 2, 2, 2});
        }
    }

    public f(int i10, int[] iArr, int[] iArr2, int[] iArr3) throws IllegalArgumentException {
        e(i10, iArr, iArr2, iArr3);
    }

    private void e(int i10, int[] iArr, int[] iArr2, int[] iArr3) throws IllegalArgumentException {
        boolean z10;
        String str;
        this.f101327a = i10;
        if (i10 == iArr2.length && i10 == iArr.length && i10 == iArr3.length) {
            z10 = true;
            str = "";
        } else {
            str = "Unexpected parameterset format";
            z10 = false;
        }
        for (int i11 = 0; i11 < this.f101327a; i11++) {
            int i12 = iArr3[i11];
            if (i12 < 2 || (iArr[i11] - i12) % 2 != 0) {
                str = "Wrong parameter K (K >= 2 and H-K even required)!";
                z10 = false;
            }
            if (iArr[i11] < 4 || iArr2[i11] < 2) {
                str = "Wrong parameter H or w (H > 3 and w > 1 required)!";
                z10 = false;
            }
        }
        if (z10) {
            this.f101328b = a.s(iArr);
            this.f101329c = a.s(iArr2);
            this.f101330d = a.s(iArr3);
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public int[] a() {
        return a.s(this.f101328b);
    }

    public int[] b() {
        return a.s(this.f101330d);
    }

    public int c() {
        return this.f101327a;
    }

    public int[] d() {
        return a.s(this.f101329c);
    }
}
