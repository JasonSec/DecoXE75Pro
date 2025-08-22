package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

public class h implements TypeEvaluator<Matrix> {

    /* renamed from: a  reason: collision with root package name */
    private final float[] f22521a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    private final float[] f22522b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f22523c = new Matrix();

    @NonNull
    /* renamed from: a */
    public Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f22521a);
        matrix2.getValues(this.f22522b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f22522b;
            float f11 = fArr[i10];
            float f12 = this.f22521a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f22523c.setValues(this.f22522b);
        return this.f22523c;
    }
}
