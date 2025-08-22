package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

public class u {

    /* renamed from: m  reason: collision with root package name */
    private static final int f6100m = 4;

    /* renamed from: n  reason: collision with root package name */
    private static final int f6101n = 10;

    /* renamed from: o  reason: collision with root package name */
    private static final int f6102o = 10;

    /* renamed from: p  reason: collision with root package name */
    private static final int f6103p = 5;

    /* renamed from: a  reason: collision with root package name */
    int[] f6104a = new int[10];

    /* renamed from: b  reason: collision with root package name */
    int[] f6105b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    int f6106c = 0;

    /* renamed from: d  reason: collision with root package name */
    int[] f6107d = new int[10];

    /* renamed from: e  reason: collision with root package name */
    float[] f6108e = new float[10];

    /* renamed from: f  reason: collision with root package name */
    int f6109f = 0;

    /* renamed from: g  reason: collision with root package name */
    int[] f6110g = new int[5];

    /* renamed from: h  reason: collision with root package name */
    String[] f6111h = new String[5];

    /* renamed from: i  reason: collision with root package name */
    int f6112i = 0;

    /* renamed from: j  reason: collision with root package name */
    int[] f6113j = new int[4];

    /* renamed from: k  reason: collision with root package name */
    boolean[] f6114k = new boolean[4];

    /* renamed from: l  reason: collision with root package name */
    int f6115l = 0;

    public void a(int i10, float f10) {
        int i11 = this.f6109f;
        int[] iArr = this.f6107d;
        if (i11 >= iArr.length) {
            this.f6107d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f6108e;
            this.f6108e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f6107d;
        int i12 = this.f6109f;
        iArr2[i12] = i10;
        float[] fArr2 = this.f6108e;
        this.f6109f = i12 + 1;
        fArr2[i12] = f10;
    }

    public void b(int i10, int i11) {
        int i12 = this.f6106c;
        int[] iArr = this.f6104a;
        if (i12 >= iArr.length) {
            this.f6104a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f6105b;
            this.f6105b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f6104a;
        int i13 = this.f6106c;
        iArr3[i13] = i10;
        int[] iArr4 = this.f6105b;
        this.f6106c = i13 + 1;
        iArr4[i13] = i11;
    }

    public void c(int i10, String str) {
        int i11 = this.f6112i;
        int[] iArr = this.f6110g;
        if (i11 >= iArr.length) {
            this.f6110g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f6111h;
            this.f6111h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f6110g;
        int i12 = this.f6112i;
        iArr2[i12] = i10;
        String[] strArr2 = this.f6111h;
        this.f6112i = i12 + 1;
        strArr2[i12] = str;
    }

    public void d(int i10, boolean z10) {
        int i11 = this.f6115l;
        int[] iArr = this.f6113j;
        if (i11 >= iArr.length) {
            this.f6113j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f6114k;
            this.f6114k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f6113j;
        int i12 = this.f6115l;
        iArr2[i12] = i10;
        boolean[] zArr2 = this.f6114k;
        this.f6115l = i12 + 1;
        zArr2[i12] = z10;
    }

    public void e(int i10, String str) {
        if (str != null) {
            c(i10, str);
        }
    }

    public void f(u uVar) {
        for (int i10 = 0; i10 < this.f6106c; i10++) {
            uVar.b(this.f6104a[i10], this.f6105b[i10]);
        }
        for (int i11 = 0; i11 < this.f6109f; i11++) {
            uVar.a(this.f6107d[i11], this.f6108e[i11]);
        }
        for (int i12 = 0; i12 < this.f6112i; i12++) {
            uVar.c(this.f6110g[i12], this.f6111h[i12]);
        }
        for (int i13 = 0; i13 < this.f6115l; i13++) {
            uVar.d(this.f6113j[i13], this.f6114k[i13]);
        }
    }

    public void g(v vVar) {
        for (int i10 = 0; i10 < this.f6106c; i10++) {
            vVar.setValue(this.f6104a[i10], this.f6105b[i10]);
        }
        for (int i11 = 0; i11 < this.f6109f; i11++) {
            vVar.b(this.f6107d[i11], this.f6108e[i11]);
        }
        for (int i12 = 0; i12 < this.f6112i; i12++) {
            vVar.d(this.f6110g[i12], this.f6111h[i12]);
        }
        for (int i13 = 0; i13 < this.f6115l; i13++) {
            vVar.c(this.f6113j[i13], this.f6114k[i13]);
        }
    }

    public void h() {
        this.f6115l = 0;
        this.f6112i = 0;
        this.f6109f = 0;
        this.f6106c = 0;
    }

    public int i(int i10) {
        for (int i11 = 0; i11 < this.f6106c; i11++) {
            if (this.f6104a[i11] == i10) {
                return this.f6105b[i11];
            }
        }
        return -1;
    }
}
