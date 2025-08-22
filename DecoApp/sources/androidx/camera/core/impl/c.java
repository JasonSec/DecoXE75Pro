package androidx.camera.core.impl;

final class c extends n {

    /* renamed from: b  reason: collision with root package name */
    private final int f4187b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4188c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4189d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4190e;

    /* renamed from: f  reason: collision with root package name */
    private final int f4191f;

    /* renamed from: g  reason: collision with root package name */
    private final int f4192g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4193h;

    /* renamed from: i  reason: collision with root package name */
    private final int f4194i;

    /* renamed from: j  reason: collision with root package name */
    private final int f4195j;

    /* renamed from: k  reason: collision with root package name */
    private final int f4196k;

    /* renamed from: l  reason: collision with root package name */
    private final int f4197l;

    /* renamed from: m  reason: collision with root package name */
    private final int f4198m;

    c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this.f4187b = i10;
        this.f4188c = i11;
        this.f4189d = i12;
        this.f4190e = i13;
        this.f4191f = i14;
        this.f4192g = i15;
        this.f4193h = i16;
        this.f4194i = i17;
        this.f4195j = i18;
        this.f4196k = i19;
        this.f4197l = i20;
        this.f4198m = i21;
    }

    public int c() {
        return this.f4196k;
    }

    public int d() {
        return this.f4198m;
    }

    public int e() {
        return this.f4195j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f4187b == nVar.h() && this.f4188c == nVar.j() && this.f4189d == nVar.i() && this.f4190e == nVar.m() && this.f4191f == nVar.l() && this.f4192g == nVar.p() && this.f4193h == nVar.q() && this.f4194i == nVar.o() && this.f4195j == nVar.e() && this.f4196k == nVar.c() && this.f4197l == nVar.g() && this.f4198m == nVar.d();
    }

    public int g() {
        return this.f4197l;
    }

    public int h() {
        return this.f4187b;
    }

    public int hashCode() {
        return ((((((((((((((((((((((this.f4187b ^ 1000003) * 1000003) ^ this.f4188c) * 1000003) ^ this.f4189d) * 1000003) ^ this.f4190e) * 1000003) ^ this.f4191f) * 1000003) ^ this.f4192g) * 1000003) ^ this.f4193h) * 1000003) ^ this.f4194i) * 1000003) ^ this.f4195j) * 1000003) ^ this.f4196k) * 1000003) ^ this.f4197l) * 1000003) ^ this.f4198m;
    }

    public int i() {
        return this.f4189d;
    }

    public int j() {
        return this.f4188c;
    }

    public int l() {
        return this.f4191f;
    }

    public int m() {
        return this.f4190e;
    }

    public int o() {
        return this.f4194i;
    }

    public int p() {
        return this.f4192g;
    }

    public int q() {
        return this.f4193h;
    }

    public String toString() {
        return "CamcorderProfileProxy{duration=" + this.f4187b + ", quality=" + this.f4188c + ", fileFormat=" + this.f4189d + ", videoCodec=" + this.f4190e + ", videoBitRate=" + this.f4191f + ", videoFrameRate=" + this.f4192g + ", videoFrameWidth=" + this.f4193h + ", videoFrameHeight=" + this.f4194i + ", audioCodec=" + this.f4195j + ", audioBitRate=" + this.f4196k + ", audioSampleRate=" + this.f4197l + ", audioChannels=" + this.f4198m + "}";
    }
}
