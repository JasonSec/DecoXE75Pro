package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.alibaba.android.arouter.utils.b;
import com.github.mikephil.charting.animation.a;
import com.github.mikephil.charting.utils.l;

public abstract class k extends l {
    public k(a aVar, l lVar) {
        super(aVar, lVar);
    }

    private boolean o() {
        return com.github.mikephil.charting.utils.k.C() >= 18;
    }

    /* access modifiers changed from: protected */
    public void p(Canvas canvas, Path path, int i10, int i11) {
        int i12 = (i10 & 16777215) | (i11 << 24);
        if (o()) {
            int save = canvas.save();
            canvas.clipPath(path);
            canvas.drawColor(i12);
            canvas.restoreToCount(save);
            return;
        }
        Paint.Style style = this.f20747c.getStyle();
        int color = this.f20747c.getColor();
        this.f20747c.setStyle(Paint.Style.FILL);
        this.f20747c.setColor(i12);
        canvas.drawPath(path, this.f20747c);
        this.f20747c.setColor(color);
        this.f20747c.setStyle(style);
    }

    /* access modifiers changed from: protected */
    public void q(Canvas canvas, Path path, Drawable drawable) {
        if (o()) {
            int save = canvas.save();
            canvas.clipPath(path);
            drawable.setBounds((int) this.f20800a.h(), (int) this.f20800a.j(), (int) this.f20800a.i(), (int) this.f20800a.f());
            drawable.draw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        throw new RuntimeException("Fill-drawables not (yet) supported below API level 18, this code was run on API level " + com.github.mikephil.charting.utils.k.C() + b.f17338h);
    }
}
