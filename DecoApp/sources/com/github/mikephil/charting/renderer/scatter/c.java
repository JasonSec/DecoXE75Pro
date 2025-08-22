package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class c implements e {
    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        float C = kVar.C();
        float f12 = C / 2.0f;
        float e10 = com.github.mikephil.charting.utils.k.e(kVar.p1());
        float f13 = (C - (e10 * 2.0f)) / 2.0f;
        float f14 = f13 / 2.0f;
        int M = kVar.M();
        if (((double) C) > 0.0d) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(f13);
            canvas.drawCircle(f10, f11, f14 + e10, paint);
            if (M != 1122867) {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(M);
                canvas.drawCircle(f10, f11, e10, paint);
                return;
            }
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(f10, f11, f12, paint);
    }
}
