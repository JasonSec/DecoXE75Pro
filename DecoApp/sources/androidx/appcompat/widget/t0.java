package androidx.appcompat.widget;

class t0 {

    /* renamed from: i  reason: collision with root package name */
    public static final int f1623i = Integer.MIN_VALUE;

    /* renamed from: a  reason: collision with root package name */
    private int f1624a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1625b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1626c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f1627d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f1628e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1629f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1630g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1631h = false;

    t0() {
    }

    public int a() {
        return this.f1630g ? this.f1624a : this.f1625b;
    }

    public int b() {
        return this.f1624a;
    }

    public int c() {
        return this.f1625b;
    }

    public int d() {
        return this.f1630g ? this.f1625b : this.f1624a;
    }

    public void e(int i10, int i11) {
        this.f1631h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1628e = i10;
            this.f1624a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1629f = i11;
            this.f1625b = i11;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        if (r2 != Integer.MIN_VALUE) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r2 != Integer.MIN_VALUE) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.f1630g
            if (r2 != r0) goto L_0x0005
            return
        L_0x0005:
            r1.f1630g = r2
            boolean r0 = r1.f1631h
            if (r0 == 0) goto L_0x002b
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == 0) goto L_0x001d
            int r2 = r1.f1627d
            if (r2 == r0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            int r2 = r1.f1628e
        L_0x0016:
            r1.f1624a = r2
            int r2 = r1.f1626c
            if (r2 == r0) goto L_0x002f
            goto L_0x0031
        L_0x001d:
            int r2 = r1.f1626c
            if (r2 == r0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            int r2 = r1.f1628e
        L_0x0024:
            r1.f1624a = r2
            int r2 = r1.f1627d
            if (r2 == r0) goto L_0x002f
            goto L_0x0031
        L_0x002b:
            int r2 = r1.f1628e
            r1.f1624a = r2
        L_0x002f:
            int r2 = r1.f1629f
        L_0x0031:
            r1.f1625b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.t0.f(boolean):void");
    }

    public void g(int i10, int i11) {
        this.f1626c = i10;
        this.f1627d = i11;
        this.f1631h = true;
        if (this.f1630g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1624a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1625b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1624a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1625b = i11;
        }
    }
}
