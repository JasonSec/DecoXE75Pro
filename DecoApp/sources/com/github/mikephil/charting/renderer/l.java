package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import com.github.mikephil.charting.animation.a;
import m2.h;

public abstract class l extends c {

    /* renamed from: h  reason: collision with root package name */
    private Path f20777h = new Path();

    public l(a aVar, com.github.mikephil.charting.utils.l lVar) {
        super(aVar, lVar);
    }

    /* access modifiers changed from: protected */
    public void n(Canvas canvas, float f10, float f11, h hVar) {
        this.f20748d.setColor(hVar.d1());
        this.f20748d.setStrokeWidth(hVar.t0());
        this.f20748d.setPathEffect(hVar.P0());
        if (hVar.Y()) {
            this.f20777h.reset();
            this.f20777h.moveTo(f10, this.f20800a.j());
            this.f20777h.lineTo(f10, this.f20800a.f());
            canvas.drawPath(this.f20777h, this.f20748d);
        }
        if (hVar.m1()) {
            this.f20777h.reset();
            this.f20777h.moveTo(this.f20800a.h(), f11);
            this.f20777h.lineTo(this.f20800a.i(), f11);
            canvas.drawPath(this.f20777h, this.f20748d);
        }
    }
}
