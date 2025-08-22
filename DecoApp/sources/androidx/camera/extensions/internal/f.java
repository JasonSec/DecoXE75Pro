package androidx.camera.extensions.internal;

final class f extends o {

    /* renamed from: e  reason: collision with root package name */
    private final int f5026e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5027f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5028g;

    /* renamed from: h  reason: collision with root package name */
    private final String f5029h;

    f(int i10, int i11, int i12, String str) {
        this.f5026e = i10;
        this.f5027f = i11;
        this.f5028g = i12;
        if (str != null) {
            this.f5029h = str;
            return;
        }
        throw new NullPointerException("Null description");
    }

    /* access modifiers changed from: package-private */
    public String j() {
        return this.f5029h;
    }

    public int k() {
        return this.f5026e;
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f5027f;
    }

    /* access modifiers changed from: package-private */
    public int m() {
        return this.f5028g;
    }
}
