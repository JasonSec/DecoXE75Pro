package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.l;
import com.airbnb.lottie.value.j;

public class f extends a {
    private final RectF B = new RectF();
    private final Paint C;
    private final float[] D;
    private final Path E;
    private final Layer F;
    @Nullable
    private a<ColorFilter, ColorFilter> G;

    f(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a();
        this.C = aVar;
        this.D = new float[8];
        this.E = new Path();
        this.F = layer;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(layer.m());
    }

    public <T> void c(T t10, @Nullable j<T> jVar) {
        super.c(t10, jVar);
        if (t10 == l.C) {
            this.G = jVar == null ? null : new p(jVar);
        }
    }

    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        this.B.set(0.0f, 0.0f, (float) this.F.o(), (float) this.F.n());
        this.f17053m.mapRect(this.B);
        rectF.set(this.B);
    }

    public void t(Canvas canvas, Matrix matrix, int i10) {
        int alpha = Color.alpha(this.F.m());
        if (alpha != 0) {
            int intValue = (int) ((((float) i10) / 255.0f) * (((((float) alpha) / 255.0f) * ((float) (this.f17062v.h() == null ? 100 : this.f17062v.h().h().intValue()))) / 100.0f) * 255.0f);
            this.C.setAlpha(intValue);
            a<ColorFilter, ColorFilter> aVar = this.G;
            if (aVar != null) {
                this.C.setColorFilter(aVar.h());
            }
            if (intValue > 0) {
                float[] fArr = this.D;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = (float) this.F.o();
                float[] fArr2 = this.D;
                fArr2[3] = 0.0f;
                fArr2[4] = (float) this.F.o();
                this.D[5] = (float) this.F.n();
                float[] fArr3 = this.D;
                fArr3[6] = 0.0f;
                fArr3[7] = (float) this.F.n();
                matrix.mapPoints(this.D);
                this.E.reset();
                Path path = this.E;
                float[] fArr4 = this.D;
                path.moveTo(fArr4[0], fArr4[1]);
                Path path2 = this.E;
                float[] fArr5 = this.D;
                path2.lineTo(fArr5[2], fArr5[3]);
                Path path3 = this.E;
                float[] fArr6 = this.D;
                path3.lineTo(fArr6[4], fArr6[5]);
                Path path4 = this.E;
                float[] fArr7 = this.D;
                path4.lineTo(fArr7[6], fArr7[7]);
                Path path5 = this.E;
                float[] fArr8 = this.D;
                path5.lineTo(fArr8[0], fArr8[1]);
                this.E.close();
                canvas.drawPath(this.E, this.C);
            }
        }
    }
}
