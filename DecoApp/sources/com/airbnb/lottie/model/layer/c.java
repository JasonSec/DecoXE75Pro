package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.a;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.l;
import com.airbnb.lottie.value.j;

public class c extends a {
    private final Paint B = new a(3);
    private final Rect C = new Rect();
    private final Rect D = new Rect();
    @Nullable
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> E;

    c(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
    }

    @Nullable
    private Bitmap J() {
        return this.f17054n.x(this.f17055o.k());
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        super.c(t10, jVar);
        if (t10 == l.C) {
            this.E = jVar == null ? null : new p(jVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        Bitmap J = J();
        if (J != null) {
            rectF.set(0.0f, 0.0f, ((float) J.getWidth()) * com.airbnb.lottie.utils.j.e(), ((float) J.getHeight()) * com.airbnb.lottie.utils.j.e());
            this.f17053m.mapRect(rectF);
        }
    }

    public void t(@NonNull Canvas canvas, Matrix matrix, int i10) {
        Bitmap J = J();
        if (J != null && !J.isRecycled()) {
            float e10 = com.airbnb.lottie.utils.j.e();
            this.B.setAlpha(i10);
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.E;
            if (aVar != null) {
                this.B.setColorFilter(aVar.h());
            }
            canvas.save();
            canvas.concat(matrix);
            this.C.set(0, 0, J.getWidth(), J.getHeight());
            this.D.set(0, 0, (int) (((float) J.getWidth()) * e10), (int) (((float) J.getHeight()) * e10));
            canvas.drawBitmap(J, this.C, this.D, this.B);
            canvas.restore();
        }
    }
}
