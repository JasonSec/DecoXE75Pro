package n2;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static final a f21696d = new a(0.0f, 0.0f, 0.0f);

    /* renamed from: e  reason: collision with root package name */
    public static final a f21697e = new a(1.0f, 0.0f, 0.0f);

    /* renamed from: f  reason: collision with root package name */
    public static final a f21698f = new a(0.0f, 1.0f, 0.0f);

    /* renamed from: g  reason: collision with root package name */
    public static final a f21699g = new a(0.0f, 0.0f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public float f21700a;

    /* renamed from: b  reason: collision with root package name */
    public float f21701b;

    /* renamed from: c  reason: collision with root package name */
    public float f21702c;

    public a() {
    }

    public a(float f10, float f11, float f12) {
        m(f10, f11, f12);
    }

    public a(a aVar) {
        n(aVar);
    }

    public a(float[] fArr) {
        m(fArr[0], fArr[1], fArr[2]);
    }

    public final void a(float f10, float f11, float f12) {
        this.f21700a += f10;
        this.f21701b += f11;
        this.f21702c += f12;
    }

    public final void b(a aVar) {
        this.f21700a += aVar.f21700a;
        this.f21701b += aVar.f21701b;
        this.f21702c += aVar.f21702c;
    }

    public final a c(a aVar) {
        float f10 = this.f21701b;
        float f11 = aVar.f21702c;
        float f12 = this.f21702c;
        float f13 = aVar.f21701b;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = aVar.f21700a;
        float f16 = this.f21700a;
        return new a(f14, (f12 * f15) - (f11 * f16), (f16 * f13) - (f10 * f15));
    }

    public final float d(a aVar) {
        float f10 = this.f21700a - aVar.f21700a;
        float f11 = this.f21701b - aVar.f21701b;
        float f12 = this.f21702c - aVar.f21702c;
        return (f10 * f10) + (f11 * f11) + (f12 * f12);
    }

    public final void e(float f10) {
        if (f10 != 0.0f) {
            this.f21700a /= f10;
            this.f21701b /= f10;
            this.f21702c /= f10;
        }
    }

    public final float f(a aVar) {
        return (this.f21700a * aVar.f21700a) + (this.f21701b * aVar.f21701b) + (this.f21702c * aVar.f21702c);
    }

    public final float g() {
        return (float) Math.sqrt((double) h());
    }

    public final float h() {
        float f10 = this.f21700a;
        float f11 = this.f21701b;
        float f12 = (f10 * f10) + (f11 * f11);
        float f13 = this.f21702c;
        return f12 + (f13 * f13);
    }

    public final void i(float f10) {
        this.f21700a *= f10;
        this.f21701b *= f10;
        this.f21702c *= f10;
    }

    public final void j(a aVar) {
        this.f21700a *= aVar.f21700a;
        this.f21701b *= aVar.f21701b;
        this.f21702c *= aVar.f21702c;
    }

    public final float k() {
        float g10 = g();
        if (g10 != 0.0f) {
            this.f21700a /= g10;
            this.f21701b /= g10;
            this.f21702c /= g10;
        }
        return g10;
    }

    public final boolean l(a aVar) {
        return f(aVar) > 0.0f;
    }

    public final void m(float f10, float f11, float f12) {
        this.f21700a = f10;
        this.f21701b = f11;
        this.f21702c = f12;
    }

    public final void n(a aVar) {
        this.f21700a = aVar.f21700a;
        this.f21701b = aVar.f21701b;
        this.f21702c = aVar.f21702c;
    }

    public final void o(a aVar) {
        this.f21700a -= aVar.f21700a;
        this.f21701b -= aVar.f21701b;
        this.f21702c -= aVar.f21702c;
    }

    public final void p(a aVar, float f10) {
        this.f21700a -= aVar.f21700a * f10;
        this.f21701b -= aVar.f21701b * f10;
        this.f21702c -= aVar.f21702c * f10;
    }

    public final void q() {
        m(0.0f, 0.0f, 0.0f);
    }
}
