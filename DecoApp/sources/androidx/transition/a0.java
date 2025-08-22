package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

class a0<T> extends Property<T, Float> {

    /* renamed from: a  reason: collision with root package name */
    private final Property<T, PointF> f14493a;

    /* renamed from: b  reason: collision with root package name */
    private final PathMeasure f14494b;

    /* renamed from: c  reason: collision with root package name */
    private final float f14495c;

    /* renamed from: d  reason: collision with root package name */
    private final float[] f14496d = new float[2];

    /* renamed from: e  reason: collision with root package name */
    private final PointF f14497e = new PointF();

    /* renamed from: f  reason: collision with root package name */
    private float f14498f;

    a0(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f14493a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f14494b = pathMeasure;
        this.f14495c = pathMeasure.getLength();
    }

    /* renamed from: a */
    public Float get(T t10) {
        return Float.valueOf(this.f14498f);
    }

    /* renamed from: b */
    public void set(T t10, Float f10) {
        this.f14498f = f10.floatValue();
        this.f14494b.getPosTan(this.f14495c * f10.floatValue(), this.f14496d, (float[]) null);
        PointF pointF = this.f14497e;
        float[] fArr = this.f14496d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f14493a.set(t10, pointF);
    }
}
