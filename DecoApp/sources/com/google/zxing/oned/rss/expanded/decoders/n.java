package com.google.zxing.oned.rss.expanded.decoders;

final class n extends p {

    /* renamed from: b  reason: collision with root package name */
    private final String f27350b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27351c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f27352d;

    n(int i10, String str) {
        super(i10);
        this.f27350b = str;
        this.f27352d = false;
        this.f27351c = 0;
    }

    n(int i10, String str, int i11) {
        super(i10);
        this.f27352d = true;
        this.f27351c = i11;
        this.f27350b = str;
    }

    /* access modifiers changed from: package-private */
    public String b() {
        return this.f27350b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f27351c;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f27352d;
    }
}
