package com.google.zxing.oned.rss;

import com.google.zxing.l;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f27290a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f27291b;

    /* renamed from: c  reason: collision with root package name */
    private final l[] f27292c;

    public c(int i10, int[] iArr, int i11, int i12, int i13) {
        this.f27290a = i10;
        this.f27291b = iArr;
        float f10 = (float) i13;
        this.f27292c = new l[]{new l((float) i11, f10), new l((float) i12, f10)};
    }

    public l[] a() {
        return this.f27292c;
    }

    public int[] b() {
        return this.f27291b;
    }

    public int c() {
        return this.f27290a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f27290a == ((c) obj).f27290a;
    }

    public int hashCode() {
        return this.f27290a;
    }
}
