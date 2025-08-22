package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class h implements e {
    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        float C = kVar.C() / 2.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.github.mikephil.charting.utils.k.e(1.0f));
        float f12 = f10 - C;
        float f13 = f10 + C;
        Canvas canvas2 = canvas;
        float f14 = f11 - C;
        float f15 = C + f11;
        Paint paint2 = paint;
        canvas2.drawLine(f12, f14, f13, f15, paint2);
        canvas2.drawLine(f13, f14, f12, f15, paint2);
    }
}
