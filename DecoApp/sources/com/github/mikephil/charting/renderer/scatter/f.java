package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class f implements e {
    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        float f12;
        float f13;
        float f14;
        float f15;
        Canvas canvas2;
        Paint paint2 = paint;
        float C = kVar.C();
        float f16 = C / 2.0f;
        float e10 = com.github.mikephil.charting.utils.k.e(kVar.p1());
        float f17 = (C - (e10 * 2.0f)) / 2.0f;
        float f18 = f17 / 2.0f;
        int M = kVar.M();
        if (((double) C) > 0.0d) {
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(f17);
            float f19 = f10 - e10;
            float f20 = f11 - e10;
            float f21 = f10 + e10;
            float f22 = f11 + e10;
            canvas.drawRect(f19 - f18, f20 - f18, f21 + f18, f22 + f18, paint);
            if (M != 1122867) {
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(M);
                canvas2 = canvas;
                f15 = f19;
                f14 = f20;
                f13 = f21;
                f12 = f22;
            } else {
                return;
            }
        } else {
            paint2.setStyle(Paint.Style.FILL);
            f15 = f10 - f16;
            float f23 = f10 + f16;
            float f24 = f11 + f16;
            canvas2 = canvas;
            f14 = f11 - f16;
            f13 = f23;
            f12 = f24;
        }
        canvas2.drawRect(f15, f14, f13, f12, paint);
    }
}
