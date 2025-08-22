package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

final class o extends p {

    /* renamed from: d  reason: collision with root package name */
    static final int f27353d = 10;

    /* renamed from: b  reason: collision with root package name */
    private final int f27354b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27355c;

    o(int i10, int i11, int i12) throws FormatException {
        super(i10);
        if (i11 < 0 || i11 > 10 || i12 < 0 || i12 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f27354b = i11;
        this.f27355c = i12;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f27354b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f27355c;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return (this.f27354b * 10) + this.f27355c;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f27354b == 10 || this.f27355c == 10;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f27354b == 10;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return this.f27355c == 10;
    }
}
