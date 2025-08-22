package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.f;

public class a<T> {

    /* renamed from: o  reason: collision with root package name */
    private static final float f17226o = -3987645.8f;

    /* renamed from: p  reason: collision with root package name */
    private static final int f17227p = 784923401;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final f f17228a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final T f17229b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public T f17230c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final Interpolator f17231d;

    /* renamed from: e  reason: collision with root package name */
    public final float f17232e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Float f17233f;

    /* renamed from: g  reason: collision with root package name */
    private float f17234g;

    /* renamed from: h  reason: collision with root package name */
    private float f17235h;

    /* renamed from: i  reason: collision with root package name */
    private int f17236i;

    /* renamed from: j  reason: collision with root package name */
    private int f17237j;

    /* renamed from: k  reason: collision with root package name */
    private float f17238k;

    /* renamed from: l  reason: collision with root package name */
    private float f17239l;

    /* renamed from: m  reason: collision with root package name */
    public PointF f17240m;

    /* renamed from: n  reason: collision with root package name */
    public PointF f17241n;

    public a(f fVar, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, float f10, @Nullable Float f11) {
        this.f17234g = f17226o;
        this.f17235h = f17226o;
        this.f17236i = f17227p;
        this.f17237j = f17227p;
        this.f17238k = Float.MIN_VALUE;
        this.f17239l = Float.MIN_VALUE;
        this.f17240m = null;
        this.f17241n = null;
        this.f17228a = fVar;
        this.f17229b = t10;
        this.f17230c = t11;
        this.f17231d = interpolator;
        this.f17232e = f10;
        this.f17233f = f11;
    }

    public a(T t10) {
        this.f17234g = f17226o;
        this.f17235h = f17226o;
        this.f17236i = f17227p;
        this.f17237j = f17227p;
        this.f17238k = Float.MIN_VALUE;
        this.f17239l = Float.MIN_VALUE;
        this.f17240m = null;
        this.f17241n = null;
        this.f17228a = null;
        this.f17229b = t10;
        this.f17230c = t10;
        this.f17231d = null;
        this.f17232e = Float.MIN_VALUE;
        this.f17233f = Float.valueOf(Float.MAX_VALUE);
    }

    public boolean a(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return f10 >= e() && f10 < b();
    }

    public float b() {
        if (this.f17228a == null) {
            return 1.0f;
        }
        if (this.f17239l == Float.MIN_VALUE) {
            if (this.f17233f == null) {
                this.f17239l = 1.0f;
            } else {
                this.f17239l = e() + ((this.f17233f.floatValue() - this.f17232e) / this.f17228a.e());
            }
        }
        return this.f17239l;
    }

    public float c() {
        if (this.f17235h == f17226o) {
            this.f17235h = ((Float) this.f17230c).floatValue();
        }
        return this.f17235h;
    }

    public int d() {
        if (this.f17237j == f17227p) {
            this.f17237j = ((Integer) this.f17230c).intValue();
        }
        return this.f17237j;
    }

    public float e() {
        f fVar = this.f17228a;
        if (fVar == null) {
            return 0.0f;
        }
        if (this.f17238k == Float.MIN_VALUE) {
            this.f17238k = (this.f17232e - fVar.p()) / this.f17228a.e();
        }
        return this.f17238k;
    }

    public float f() {
        if (this.f17234g == f17226o) {
            this.f17234g = ((Float) this.f17229b).floatValue();
        }
        return this.f17234g;
    }

    public int g() {
        if (this.f17236i == f17227p) {
            this.f17236i = ((Integer) this.f17229b).intValue();
        }
        return this.f17236i;
    }

    public boolean h() {
        return this.f17231d == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f17229b + ", endValue=" + this.f17230c + ", startFrame=" + this.f17232e + ", endFrame=" + this.f17233f + ", interpolator=" + this.f17231d + '}';
    }
}
