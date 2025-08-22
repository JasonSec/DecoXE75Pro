package org.bouncycastle.pqc.crypto.rainbow;

import org.bouncycastle.crypto.k;

public class e implements k {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f101759a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f101760b;

    public e() {
        int[] iArr = {6, 12, 17, 22, 33};
        this.f101759a = iArr;
        this.f101760b = iArr;
    }

    public e(int[] iArr) {
        this.f101759a = new int[]{6, 12, 17, 22, 33};
        this.f101760b = iArr;
        a();
    }

    private void a() {
        int[] iArr;
        int i10;
        int[] iArr2 = this.f101760b;
        if (iArr2 == null) {
            throw new IllegalArgumentException("no layers defined.");
        } else if (iArr2.length > 1) {
            int i11 = 0;
            do {
                iArr = this.f101760b;
                if (i11 < iArr.length - 1) {
                    i10 = iArr[i11];
                    i11++;
                } else {
                    return;
                }
            } while (i10 < iArr[i11]);
            throw new IllegalArgumentException("v[i] has to be smaller than v[i+1]");
        } else {
            throw new IllegalArgumentException("Rainbow needs at least 1 layer, such that v1 < v2.");
        }
    }

    public int b() {
        int[] iArr = this.f101760b;
        return iArr[iArr.length - 1] - iArr[0];
    }

    public int c() {
        return this.f101760b.length - 1;
    }

    public int[] d() {
        return this.f101760b;
    }
}
