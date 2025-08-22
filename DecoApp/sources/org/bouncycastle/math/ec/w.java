package org.bouncycastle.math.ec;

public class w extends a {

    /* renamed from: a  reason: collision with root package name */
    private final i[] f100403a;

    public w(i[] iVarArr, int i10, int i11) {
        this.f100403a = d(iVarArr, i10, i11);
    }

    private static i[] d(i[] iVarArr, int i10, int i11) {
        i[] iVarArr2 = new i[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iVarArr2[i12] = iVarArr[i10 + i12];
        }
        return iVarArr2;
    }

    public int a() {
        return this.f100403a.length;
    }

    public i b(int i10) {
        throw new UnsupportedOperationException("Constant-time lookup not supported");
    }

    public i c(int i10) {
        return this.f100403a[i10];
    }
}
