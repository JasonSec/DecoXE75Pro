package org.apache.commons.net.telnet;

public class m extends k {

    /* renamed from: i  reason: collision with root package name */
    protected static final int f95376i = 24;

    /* renamed from: j  reason: collision with root package name */
    protected static final int f95377j = 1;

    /* renamed from: k  reason: collision with root package name */
    protected static final int f95378k = 0;

    /* renamed from: h  reason: collision with root package name */
    private final String f95379h;

    public m(String str) {
        super(24, false, false, false, false);
        this.f95379h = str;
    }

    public m(String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        super(24, z10, z11, z12, z13);
        this.f95379h = str;
    }

    public int[] a(int[] iArr, int i10) {
        String str;
        if (iArr == null || i10 <= 1 || (str = this.f95379h) == null) {
            return null;
        }
        if (iArr[0] != 24 || iArr[1] != 1) {
            return null;
        }
        int[] iArr2 = new int[(str.length() + 2)];
        iArr2[0] = 24;
        iArr2[1] = 0;
        for (int i11 = 0; i11 < this.f95379h.length(); i11++) {
            iArr2[i11 + 2] = this.f95379h.charAt(i11);
        }
        return iArr2;
    }
}
