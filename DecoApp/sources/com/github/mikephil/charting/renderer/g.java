package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import m2.e;

public abstract class g extends o {

    /* renamed from: b  reason: collision with root package name */
    protected a f20746b;

    /* renamed from: c  reason: collision with root package name */
    protected Paint f20747c;

    /* renamed from: d  reason: collision with root package name */
    protected Paint f20748d;

    /* renamed from: e  reason: collision with root package name */
    protected Paint f20749e = new Paint(4);

    /* renamed from: f  reason: collision with root package name */
    protected Paint f20750f;

    public g(a aVar, l lVar) {
        super(lVar);
        this.f20746b = aVar;
        Paint paint = new Paint(1);
        this.f20747c = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f20750f = paint2;
        paint2.setColor(Color.rgb(63, 63, 63));
        this.f20750f.setTextAlign(Paint.Align.CENTER);
        this.f20750f.setTextSize(k.e(9.0f));
        Paint paint3 = new Paint(1);
        this.f20748d = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f20748d.setStrokeWidth(2.0f);
        this.f20748d.setColor(Color.rgb(255, tj.a.B, 115));
    }

    /* access modifiers changed from: protected */
    public void a(e eVar) {
        this.f20750f.setTypeface(eVar.B());
        this.f20750f.setTextSize(eVar.y0());
    }

    public abstract void b(Canvas canvas);

    public abstract void c(Canvas canvas);

    public abstract void d(Canvas canvas, d[] dVarArr);

    public abstract void e(Canvas canvas, String str, float f10, float f11, int i10);

    public abstract void f(Canvas canvas);

    public Paint g() {
        return this.f20748d;
    }

    public Paint h() {
        return this.f20747c;
    }

    public Paint i() {
        return this.f20750f;
    }

    public abstract void j();

    /* access modifiers changed from: protected */
    public boolean k(l2.e eVar) {
        return ((float) eVar.getData().r()) < ((float) eVar.getMaxVisibleCount()) * this.f20800a.w();
    }
}
