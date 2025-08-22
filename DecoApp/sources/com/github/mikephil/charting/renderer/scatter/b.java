package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class b implements e {
    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.github.mikephil.charting.utils.k.e(1.0f));
        float C = (kVar.C() / 2.0f) * 2.0f;
        Canvas canvas2 = canvas;
        float f12 = f10;
        float f13 = f11 - C;
        float f14 = f11;
        Paint paint2 = paint;
        canvas2.drawLine(f12, f13, f10 + C, f14, paint2);
        canvas2.drawLine(f12, f13, f10 - C, f14, paint2);
    }
}
