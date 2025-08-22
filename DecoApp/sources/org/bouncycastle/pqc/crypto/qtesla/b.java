package org.bouncycastle.pqc.crypto.qtesla;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f101657a;

    /* renamed from: b  reason: collision with root package name */
    private int f101658b;

    b(int[] iArr, int i10) {
        this.f101657a = iArr;
        this.f101658b = i10;
    }

    /* access modifiers changed from: package-private */
    public final int a(int i10) {
        return this.f101657a[this.f101658b + i10];
    }

    /* access modifiers changed from: package-private */
    public final int b(int i10, int i11) {
        this.f101657a[this.f101658b + i10] = i11;
        return i11;
    }

    /* access modifiers changed from: package-private */
    public final int c(int i10, long j10) {
        int[] iArr = this.f101657a;
        int i11 = this.f101658b + i10;
        int i12 = (int) j10;
        iArr[i11] = i12;
        return i12;
    }

    /* access modifiers changed from: package-private */
    public final b d() {
        return new b(this.f101657a, this.f101658b);
    }

    /* access modifiers changed from: package-private */
    public final b e(int i10) {
        return new b(this.f101657a, this.f101658b + i10);
    }

    /* access modifiers changed from: package-private */
    public final void f(int i10) {
        this.f101658b += i10;
    }
}
