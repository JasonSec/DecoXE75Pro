package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;

public class p implements r {

    /* renamed from: l  reason: collision with root package name */
    private static final double f6045l = Double.MAX_VALUE;

    /* renamed from: a  reason: collision with root package name */
    double f6046a = 0.5d;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6047b = false;

    /* renamed from: c  reason: collision with root package name */
    private double f6048c;

    /* renamed from: d  reason: collision with root package name */
    private double f6049d;

    /* renamed from: e  reason: collision with root package name */
    private double f6050e;

    /* renamed from: f  reason: collision with root package name */
    private float f6051f;

    /* renamed from: g  reason: collision with root package name */
    private float f6052g;

    /* renamed from: h  reason: collision with root package name */
    private float f6053h;

    /* renamed from: i  reason: collision with root package name */
    private float f6054i;

    /* renamed from: j  reason: collision with root package name */
    private float f6055j;

    /* renamed from: k  reason: collision with root package name */
    private int f6056k = 0;

    private void e(double d10) {
        double d11 = this.f6048c;
        double d12 = this.f6046a;
        int sqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f6054i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) sqrt);
        int i10 = 0;
        while (i10 < sqrt) {
            float f10 = this.f6052g;
            double d14 = this.f6049d;
            float f11 = this.f6053h;
            double d15 = d11;
            float f12 = this.f6054i;
            double d16 = d12;
            double d17 = ((double) f11) + ((((((-d11) * (((double) f10) - d14)) - (((double) f11) * d12)) / ((double) f12)) * d13) / 2.0d);
            double d18 = ((((-((((double) f10) + ((d13 * d17) / 2.0d)) - d14)) * d15) - (d17 * d16)) / ((double) f12)) * d13;
            float f13 = (float) (((double) f11) + d18);
            this.f6053h = f13;
            float f14 = (float) (((double) f10) + ((((double) f11) + (d18 / 2.0d)) * d13));
            this.f6052g = f14;
            int i11 = this.f6056k;
            if (i11 > 0) {
                if (f14 < 0.0f && (i11 & 1) == 1) {
                    this.f6052g = -f14;
                    this.f6053h = -f13;
                }
                float f15 = this.f6052g;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.f6052g = 2.0f - f15;
                    this.f6053h = -this.f6053h;
                }
            }
            i10++;
            d11 = d15;
            d12 = d16;
        }
    }

    public float a() {
        return 0.0f;
    }

    public float b(float f10) {
        return this.f6053h;
    }

    public String c(String str, float f10) {
        return null;
    }

    public boolean d() {
        double d10 = ((double) this.f6052g) - this.f6049d;
        double d11 = this.f6048c;
        double d12 = (double) this.f6053h;
        return Math.sqrt((((d12 * d12) * ((double) this.f6054i)) + ((d11 * d10) * d10)) / d11) <= ((double) this.f6055j);
    }

    public float f() {
        double d10 = this.f6048c;
        return ((float) (((-d10) * (((double) this.f6052g) - this.f6049d)) - (this.f6046a * ((double) this.f6053h)))) / this.f6054i;
    }

    /* access modifiers changed from: package-private */
    public void g(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        PrintStream printStream = System.out;
        printStream.println((".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ") + str);
    }

    public float getInterpolation(float f10) {
        e((double) (f10 - this.f6051f));
        this.f6051f = f10;
        return this.f6052g;
    }

    public void h(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.f6049d = (double) f11;
        this.f6046a = (double) f15;
        this.f6047b = false;
        this.f6052g = f10;
        this.f6050e = (double) f12;
        this.f6048c = (double) f14;
        this.f6054i = f13;
        this.f6055j = f16;
        this.f6056k = i10;
        this.f6051f = 0.0f;
    }
}
