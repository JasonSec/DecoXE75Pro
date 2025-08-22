package okhttp3.internal.http2;

import java.util.Arrays;

public final class k {

    /* renamed from: c  reason: collision with root package name */
    static final int f93920c = 65535;

    /* renamed from: d  reason: collision with root package name */
    static final int f93921d = 1;

    /* renamed from: e  reason: collision with root package name */
    static final int f93922e = 2;

    /* renamed from: f  reason: collision with root package name */
    static final int f93923f = 4;

    /* renamed from: g  reason: collision with root package name */
    static final int f93924g = 5;

    /* renamed from: h  reason: collision with root package name */
    static final int f93925h = 6;

    /* renamed from: i  reason: collision with root package name */
    static final int f93926i = 7;

    /* renamed from: j  reason: collision with root package name */
    static final int f93927j = 10;

    /* renamed from: a  reason: collision with root package name */
    private int f93928a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f93929b = new int[10];

    /* access modifiers changed from: package-private */
    public void a() {
        this.f93928a = 0;
        Arrays.fill(this.f93929b, 0);
    }

    /* access modifiers changed from: package-private */
    public int b(int i10) {
        return this.f93929b[i10];
    }

    /* access modifiers changed from: package-private */
    public boolean c(boolean z10) {
        return ((this.f93928a & 4) != 0 ? this.f93929b[2] : z10 ? 1 : 0) == 1;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        if ((this.f93928a & 2) != 0) {
            return this.f93929b[1];
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        if ((this.f93928a & 128) != 0) {
            return this.f93929b[7];
        }
        return 65535;
    }

    /* access modifiers changed from: package-private */
    public int f(int i10) {
        return (this.f93928a & 16) != 0 ? this.f93929b[4] : i10;
    }

    /* access modifiers changed from: package-private */
    public int g(int i10) {
        return (this.f93928a & 32) != 0 ? this.f93929b[5] : i10;
    }

    /* access modifiers changed from: package-private */
    public int h(int i10) {
        return (this.f93928a & 64) != 0 ? this.f93929b[6] : i10;
    }

    /* access modifiers changed from: package-private */
    public boolean i(int i10) {
        return ((1 << i10) & this.f93928a) != 0;
    }

    /* access modifiers changed from: package-private */
    public void j(k kVar) {
        for (int i10 = 0; i10 < 10; i10++) {
            if (kVar.i(i10)) {
                k(i10, kVar.b(i10));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public k k(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f93929b;
            if (i10 < iArr.length) {
                this.f93928a = (1 << i10) | this.f93928a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return Integer.bitCount(this.f93928a);
    }
}
