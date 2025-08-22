package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class d implements e {
    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        float C = kVar.C() / 2.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.github.mikephil.charting.utils.k.e(1.0f));
        Canvas canvas2 = canvas;
        Paint paint2 = paint;
        canvas2.drawLine(f10 - C, f11, f10 + C, f11, paint2);
        canvas2.drawLine(f10, f11 - C, f10, f11 + C, paint2);
    }
}
