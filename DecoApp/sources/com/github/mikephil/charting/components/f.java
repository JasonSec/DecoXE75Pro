package com.github.mikephil.charting.components;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.utils.c;
import com.github.mikephil.charting.utils.g;
import java.lang.ref.WeakReference;

public class f implements d {

    /* renamed from: a  reason: collision with root package name */
    private Context f20546a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f20547b;

    /* renamed from: c  reason: collision with root package name */
    private g f20548c = new g();

    /* renamed from: d  reason: collision with root package name */
    private g f20549d = new g();

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<Chart> f20550e;

    /* renamed from: f  reason: collision with root package name */
    private c f20551f = new c();

    /* renamed from: g  reason: collision with root package name */
    private Rect f20552g = new Rect();

    public f(Context context, int i10) {
        this.f20546a = context;
        this.f20547b = context.getResources().getDrawable(i10, (Resources.Theme) null);
    }

    public void a(Canvas canvas, float f10, float f11) {
        if (this.f20547b != null) {
            g b10 = b(f10, f11);
            c cVar = this.f20551f;
            float f12 = cVar.f20839c;
            float f13 = cVar.f20840d;
            if (f12 == 0.0f) {
                f12 = (float) this.f20547b.getIntrinsicWidth();
            }
            if (f13 == 0.0f) {
                f13 = (float) this.f20547b.getIntrinsicHeight();
            }
            this.f20547b.copyBounds(this.f20552g);
            Drawable drawable = this.f20547b;
            Rect rect = this.f20552g;
            int i10 = rect.left;
            int i11 = rect.top;
            drawable.setBounds(i10, i11, ((int) f12) + i10, ((int) f13) + i11);
            int save = canvas.save();
            canvas.translate(f10 + b10.f20847c, f11 + b10.f20848d);
            this.f20547b.draw(canvas);
            canvas.restoreToCount(save);
            this.f20547b.setBounds(this.f20552g);
        }
    }

    public g b(float f10, float f11) {
        Drawable drawable;
        Drawable drawable2;
        g offset = getOffset();
        g gVar = this.f20549d;
        gVar.f20847c = offset.f20847c;
        gVar.f20848d = offset.f20848d;
        Chart d10 = d();
        c cVar = this.f20551f;
        float f12 = cVar.f20839c;
        float f13 = cVar.f20840d;
        if (f12 == 0.0f && (drawable2 = this.f20547b) != null) {
            f12 = (float) drawable2.getIntrinsicWidth();
        }
        if (f13 == 0.0f && (drawable = this.f20547b) != null) {
            f13 = (float) drawable.getIntrinsicHeight();
        }
        g gVar2 = this.f20549d;
        float f14 = gVar2.f20847c;
        if (f10 + f14 < 0.0f) {
            gVar2.f20847c = -f10;
        } else if (d10 != null && f10 + f12 + f14 > ((float) d10.getWidth())) {
            this.f20549d.f20847c = (((float) d10.getWidth()) - f10) - f12;
        }
        g gVar3 = this.f20549d;
        float f15 = gVar3.f20848d;
        if (f11 + f15 < 0.0f) {
            gVar3.f20848d = -f11;
        } else if (d10 != null && f11 + f13 + f15 > ((float) d10.getHeight())) {
            this.f20549d.f20848d = (((float) d10.getHeight()) - f11) - f13;
        }
        return this.f20549d;
    }

    public void c(Entry entry, d dVar) {
    }

    public Chart d() {
        WeakReference<Chart> weakReference = this.f20550e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public c e() {
        return this.f20551f;
    }

    public void f(Chart chart) {
        this.f20550e = new WeakReference<>(chart);
    }

    public void g(float f10, float f11) {
        g gVar = this.f20548c;
        gVar.f20847c = f10;
        gVar.f20848d = f11;
    }

    public g getOffset() {
        return this.f20548c;
    }

    public void h(g gVar) {
        this.f20548c = gVar;
        if (gVar == null) {
            this.f20548c = new g();
        }
    }

    public void i(c cVar) {
        this.f20551f = cVar;
        if (cVar == null) {
            this.f20551f = new c();
        }
    }
}
