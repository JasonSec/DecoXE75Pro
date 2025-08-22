package com.github.mikephil.charting.renderer.scatter;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.github.mikephil.charting.utils.l;
import m2.k;

public class g implements e {

    /* renamed from: a  reason: collision with root package name */
    protected Path f20814a = new Path();

    public void a(Canvas canvas, k kVar, l lVar, float f10, float f11, Paint paint) {
        float C = kVar.C();
        float f12 = C / 2.0f;
        float e10 = (C - (com.github.mikephil.charting.utils.k.e(kVar.p1()) * 2.0f)) / 2.0f;
        int M = kVar.M();
        paint.setStyle(Paint.Style.FILL);
        Path path = this.f20814a;
        path.reset();
        float f13 = f11 - f12;
        path.moveTo(f10, f13);
        float f14 = f10 + f12;
        float f15 = f11 + f12;
        path.lineTo(f14, f15);
        float f16 = f10 - f12;
        path.lineTo(f16, f15);
        int i10 = (((double) C) > 0.0d ? 1 : (((double) C) == 0.0d ? 0 : -1));
        if (i10 > 0) {
            path.lineTo(f10, f13);
            float f17 = f16 + e10;
            float f18 = f15 - e10;
            path.moveTo(f17, f18);
            path.lineTo(f14 - e10, f18);
            path.lineTo(f10, f13 + e10);
            path.lineTo(f17, f18);
        }
        path.close();
        canvas.drawPath(path, paint);
        path.reset();
        if (i10 > 0 && M != 1122867) {
            paint.setColor(M);
            path.moveTo(f10, f13 + e10);
            float f19 = f15 - e10;
            path.lineTo(f14 - e10, f19);
            path.lineTo(f16 + e10, f19);
            path.close();
            canvas.drawPath(path, paint);
            path.reset();
        }
    }
}
