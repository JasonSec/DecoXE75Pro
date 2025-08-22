package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.res.q;
import androidx.core.graphics.a2;
import org.xmlpull.v1.XmlPullParser;

public class b0 extends z {

    /* renamed from: a  reason: collision with root package name */
    private Path f14509a;

    /* renamed from: b  reason: collision with root package name */
    private final Path f14510b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f14511c;

    public b0() {
        Path path = new Path();
        this.f14510b = path;
        this.f14511c = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.f14509a = path;
    }

    @SuppressLint({"RestrictedApi"})
    public b0(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this.f14510b = new Path();
        this.f14511c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14582k);
        try {
            String m10 = q.m(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (m10 != null) {
                d(a2.e(m10));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public b0(Path path) {
        this.f14510b = new Path();
        this.f14511c = new Matrix();
        d(path);
    }

    private static float b(float f10, float f11) {
        return (float) Math.sqrt((double) ((f10 * f10) + (f11 * f11)));
    }

    @NonNull
    public Path a(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float b10 = b(f14, f15);
        double atan2 = Math.atan2((double) f15, (double) f14);
        this.f14511c.setScale(b10, b10);
        this.f14511c.postRotate((float) Math.toDegrees(atan2));
        this.f14511c.postTranslate(f10, f11);
        Path path = new Path();
        this.f14510b.transform(this.f14511c, path);
        return path;
    }

    public Path c() {
        return this.f14509a;
    }

    public void d(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, (float[]) null);
        float f10 = fArr[0];
        float f11 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, (float[]) null);
        float f12 = fArr[0];
        float f13 = fArr[1];
        if (f12 == f10 && f13 == f11) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f14511c.setTranslate(-f12, -f13);
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float b10 = 1.0f / b(f14, f15);
        this.f14511c.postScale(b10, b10);
        this.f14511c.postRotate((float) Math.toDegrees(-Math.atan2((double) f15, (double) f14)));
        path.transform(this.f14511c, this.f14510b);
        this.f14509a = path;
    }
}
