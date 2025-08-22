package androidx.constraintlayout.core.motion.utils;

public class s implements r {

    /* renamed from: p  reason: collision with root package name */
    private static final float f6059p = 1.0E-5f;

    /* renamed from: a  reason: collision with root package name */
    private float f6060a;

    /* renamed from: b  reason: collision with root package name */
    private float f6061b;

    /* renamed from: c  reason: collision with root package name */
    private float f6062c;

    /* renamed from: d  reason: collision with root package name */
    private float f6063d;

    /* renamed from: e  reason: collision with root package name */
    private float f6064e;

    /* renamed from: f  reason: collision with root package name */
    private float f6065f;

    /* renamed from: g  reason: collision with root package name */
    private float f6066g;

    /* renamed from: h  reason: collision with root package name */
    private float f6067h;

    /* renamed from: i  reason: collision with root package name */
    private float f6068i;

    /* renamed from: j  reason: collision with root package name */
    private int f6069j;

    /* renamed from: k  reason: collision with root package name */
    private String f6070k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6071l = false;

    /* renamed from: m  reason: collision with root package name */
    private float f6072m;

    /* renamed from: n  reason: collision with root package name */
    private float f6073n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f6074o = false;

    private float e(float f10) {
        this.f6074o = false;
        float f11 = this.f6063d;
        if (f10 <= f11) {
            float f12 = this.f6060a;
            return (f12 * f10) + ((((this.f6061b - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.f6069j;
        if (i10 == 1) {
            return this.f6066g;
        }
        float f13 = f10 - f11;
        float f14 = this.f6064e;
        if (f13 < f14) {
            float f15 = this.f6066g;
            float f16 = this.f6061b;
            return f15 + (f16 * f13) + ((((this.f6062c - f16) * f13) * f13) / (f14 * 2.0f));
        } else if (i10 == 2) {
            return this.f6067h;
        } else {
            float f17 = f13 - f14;
            float f18 = this.f6065f;
            if (f17 <= f18) {
                float f19 = this.f6067h;
                float f20 = this.f6062c;
                return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
            }
            this.f6074o = true;
            return this.f6068i;
        }
    }

    private void g(float f10, float f11, float f12, float f13, float f14) {
        this.f6074o = false;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        this.f6060a = f10;
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float sqrt = (float) Math.sqrt((double) ((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12));
            if (sqrt < f13) {
                this.f6070k = "backward accelerate, decelerate";
                this.f6069j = 2;
                this.f6060a = f10;
                this.f6061b = sqrt;
                this.f6062c = 0.0f;
                float f17 = (sqrt - f10) / f12;
                this.f6063d = f17;
                this.f6064e = sqrt / f12;
                this.f6066g = ((f10 + sqrt) * f17) / 2.0f;
                this.f6067h = f11;
                this.f6068i = f11;
                return;
            }
            this.f6070k = "backward accelerate cruse decelerate";
            this.f6069j = 3;
            this.f6060a = f10;
            this.f6061b = f13;
            this.f6062c = f13;
            float f18 = (f13 - f10) / f12;
            this.f6063d = f18;
            float f19 = f13 / f12;
            this.f6065f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f6064e = ((f11 - f20) - f21) / f13;
            this.f6066g = f20;
            this.f6067h = f11 - f21;
            this.f6068i = f11;
        } else if (f16 >= f11) {
            this.f6070k = "hard stop";
            this.f6069j = 1;
            this.f6060a = f10;
            this.f6061b = 0.0f;
            this.f6066g = f11;
            this.f6063d = (2.0f * f11) / f10;
        } else {
            float f22 = f11 - f16;
            float f23 = f22 / f10;
            if (f23 + f15 < f14) {
                this.f6070k = "cruse decelerate";
                this.f6069j = 2;
                this.f6060a = f10;
                this.f6061b = f10;
                this.f6062c = 0.0f;
                this.f6066g = f22;
                this.f6067h = f11;
                this.f6063d = f23;
                this.f6064e = f15;
                return;
            }
            float sqrt2 = (float) Math.sqrt((double) ((f12 * f11) + ((f10 * f10) / 2.0f)));
            float f24 = (sqrt2 - f10) / f12;
            this.f6063d = f24;
            float f25 = sqrt2 / f12;
            this.f6064e = f25;
            if (sqrt2 < f13) {
                this.f6070k = "accelerate decelerate";
                this.f6069j = 2;
                this.f6060a = f10;
                this.f6061b = sqrt2;
                this.f6062c = 0.0f;
                this.f6063d = f24;
                this.f6064e = f25;
                this.f6066g = ((f10 + sqrt2) * f24) / 2.0f;
                this.f6067h = f11;
                return;
            }
            this.f6070k = "accelerate cruse decelerate";
            this.f6069j = 3;
            this.f6060a = f10;
            this.f6061b = f13;
            this.f6062c = f13;
            float f26 = (f13 - f10) / f12;
            this.f6063d = f26;
            float f27 = f13 / f12;
            this.f6065f = f27;
            float f28 = ((f10 + f13) * f26) / 2.0f;
            float f29 = (f27 * f13) / 2.0f;
            this.f6064e = ((f11 - f28) - f29) / f13;
            this.f6066g = f28;
            this.f6067h = f11 - f29;
            this.f6068i = f11;
        }
    }

    public float a() {
        return this.f6071l ? -b(this.f6073n) : b(this.f6073n);
    }

    public float b(float f10) {
        float f11 = this.f6063d;
        if (f10 <= f11) {
            float f12 = this.f6060a;
            return f12 + (((this.f6061b - f12) * f10) / f11);
        }
        int i10 = this.f6069j;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.f6064e;
        if (f13 < f14) {
            float f15 = this.f6061b;
            return f15 + (((this.f6062c - f15) * f13) / f14);
        } else if (i10 == 2) {
            return this.f6067h;
        } else {
            float f16 = f13 - f14;
            float f17 = this.f6065f;
            if (f16 >= f17) {
                return this.f6068i;
            }
            float f18 = this.f6062c;
            return f18 - ((f16 * f18) / f17);
        }
    }

    public String c(String str, float f10) {
        StringBuilder sb2;
        String str2;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str + " ===== " + this.f6070k + "\n");
        sb3.append(str);
        sb3.append(this.f6071l ? "backwards" : "forward ");
        sb3.append(" time = ");
        sb3.append(f10);
        sb3.append("  stages ");
        sb3.append(this.f6069j);
        sb3.append("\n");
        String str3 = sb3.toString() + str + " dur " + this.f6063d + " vel " + this.f6060a + " pos " + this.f6066g + "\n";
        if (this.f6069j > 1) {
            str3 = str3 + str + " dur " + this.f6064e + " vel " + this.f6061b + " pos " + this.f6067h + "\n";
        }
        if (this.f6069j > 2) {
            str3 = str3 + str + " dur " + this.f6065f + " vel " + this.f6062c + " pos " + this.f6068i + "\n";
        }
        float f11 = this.f6063d;
        if (f10 <= f11) {
            sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(str);
            str2 = "stage 0\n";
        } else {
            int i10 = this.f6069j;
            if (i10 == 1) {
                sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(str);
                str2 = "end stage 0\n";
            } else {
                float f12 = f10 - f11;
                float f13 = this.f6064e;
                if (f12 < f13) {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append(str);
                    str2 = " stage 1\n";
                } else if (i10 == 2) {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append(str);
                    str2 = "end stage 1\n";
                } else if (f12 - f13 < this.f6065f) {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append(str);
                    str2 = " stage 2\n";
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append(str);
                    str2 = " end stage 2\n";
                }
            }
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public boolean d() {
        return a() < f6059p && Math.abs(this.f6068i - this.f6073n) < f6059p;
    }

    public void f(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16;
        float f17;
        s sVar;
        boolean z10 = false;
        this.f6074o = false;
        this.f6072m = f10;
        if (f10 > f11) {
            z10 = true;
        }
        this.f6071l = z10;
        if (z10) {
            f17 = -f12;
            f16 = f10 - f11;
            sVar = this;
        } else {
            f16 = f11 - f10;
            sVar = this;
            f17 = f12;
        }
        sVar.g(f17, f16, f14, f15, f13);
    }

    public float getInterpolation(float f10) {
        float e10 = e(f10);
        this.f6073n = f10;
        return this.f6071l ? this.f6072m - e10 : this.f6072m + e10;
    }
}
