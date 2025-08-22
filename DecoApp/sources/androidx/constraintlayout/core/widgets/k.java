package androidx.constraintlayout.core.widgets;

public class k {

    /* renamed from: a  reason: collision with root package name */
    public int f6775a;

    /* renamed from: b  reason: collision with root package name */
    public int f6776b;

    /* renamed from: c  reason: collision with root package name */
    public int f6777c;

    /* renamed from: d  reason: collision with root package name */
    public int f6778d;

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r3 = r2.f6776b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(int r3, int r4) {
        /*
            r2 = this;
            int r0 = r2.f6775a
            if (r3 < r0) goto L_0x0014
            int r1 = r2.f6777c
            int r0 = r0 + r1
            if (r3 >= r0) goto L_0x0014
            int r3 = r2.f6776b
            if (r4 < r3) goto L_0x0014
            int r0 = r2.f6778d
            int r3 = r3 + r0
            if (r4 >= r3) goto L_0x0014
            r3 = 1
            goto L_0x0015
        L_0x0014:
            r3 = 0
        L_0x0015:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.k.a(int, int):boolean");
    }

    public int b() {
        return (this.f6775a + this.f6777c) / 2;
    }

    public int c() {
        return (this.f6776b + this.f6778d) / 2;
    }

    /* access modifiers changed from: package-private */
    public void d(int i10, int i11) {
        this.f6775a -= i10;
        this.f6776b -= i11;
        this.f6777c += i10 * 2;
        this.f6778d += i11 * 2;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        r0 = r3.f6776b;
        r1 = r4.f6776b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(androidx.constraintlayout.core.widgets.k r4) {
        /*
            r3 = this;
            int r0 = r3.f6775a
            int r1 = r4.f6775a
            if (r0 < r1) goto L_0x0018
            int r2 = r4.f6777c
            int r1 = r1 + r2
            if (r0 >= r1) goto L_0x0018
            int r0 = r3.f6776b
            int r1 = r4.f6776b
            if (r0 < r1) goto L_0x0018
            int r4 = r4.f6778d
            int r1 = r1 + r4
            if (r0 >= r1) goto L_0x0018
            r4 = 1
            goto L_0x0019
        L_0x0018:
            r4 = 0
        L_0x0019:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.k.e(androidx.constraintlayout.core.widgets.k):boolean");
    }

    public void f(int i10, int i11, int i12, int i13) {
        this.f6775a = i10;
        this.f6776b = i11;
        this.f6777c = i12;
        this.f6778d = i13;
    }
}
