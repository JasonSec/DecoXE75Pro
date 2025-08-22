package com.google.zxing.common.reedsolomon;

import io.netty.util.internal.StringUtil;

public final class a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f27040h = new a(4201, 4096, 1);

    /* renamed from: i  reason: collision with root package name */
    public static final a f27041i = new a(1033, 1024, 1);

    /* renamed from: j  reason: collision with root package name */
    public static final a f27042j;

    /* renamed from: k  reason: collision with root package name */
    public static final a f27043k = new a(19, 16, 1);

    /* renamed from: l  reason: collision with root package name */
    public static final a f27044l = new a(285, 256, 0);

    /* renamed from: m  reason: collision with root package name */
    public static final a f27045m;

    /* renamed from: n  reason: collision with root package name */
    public static final a f27046n;

    /* renamed from: o  reason: collision with root package name */
    public static final a f27047o;

    /* renamed from: a  reason: collision with root package name */
    private final int[] f27048a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27049b;

    /* renamed from: c  reason: collision with root package name */
    private final b f27050c;

    /* renamed from: d  reason: collision with root package name */
    private final b f27051d;

    /* renamed from: e  reason: collision with root package name */
    private final int f27052e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27053f;

    /* renamed from: g  reason: collision with root package name */
    private final int f27054g;

    static {
        a aVar = new a(67, 64, 1);
        f27042j = aVar;
        a aVar2 = new a(301, 256, 1);
        f27045m = aVar2;
        f27046n = aVar2;
        f27047o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f27053f = i10;
        this.f27052e = i11;
        this.f27054g = i12;
        this.f27048a = new int[i11];
        this.f27049b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f27048a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f27049b[this.f27048a[i15]] = i15;
        }
        this.f27050c = new b(this, new int[]{0});
        this.f27051d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* access modifiers changed from: package-private */
    public b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        } else if (i11 == 0) {
            return this.f27050c;
        } else {
            int[] iArr = new int[(i10 + 1)];
            iArr[0] = i11;
            return new b(this, iArr);
        }
    }

    /* access modifiers changed from: package-private */
    public int c(int i10) {
        return this.f27048a[i10];
    }

    public int d() {
        return this.f27054g;
    }

    /* access modifiers changed from: package-private */
    public b e() {
        return this.f27051d;
    }

    public int f() {
        return this.f27052e;
    }

    /* access modifiers changed from: package-private */
    public b g() {
        return this.f27050c;
    }

    /* access modifiers changed from: package-private */
    public int h(int i10) {
        if (i10 != 0) {
            return this.f27048a[(this.f27052e - this.f27049b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* access modifiers changed from: package-private */
    public int i(int i10) {
        if (i10 != 0) {
            return this.f27049b[i10];
        }
        throw new IllegalArgumentException();
    }

    /* access modifiers changed from: package-private */
    public int j(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f27048a;
        int[] iArr2 = this.f27049b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f27052e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f27053f) + StringUtil.COMMA + this.f27052e + ')';
    }
}
