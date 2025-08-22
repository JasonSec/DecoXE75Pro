package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.android.material.timepicker.ClockHandView;
import cq.b;
import java.lang.reflect.Field;
import skin.support.content.res.e;

public class SkinClockHandView extends ClockHandView {

    /* renamed from: w  reason: collision with root package name */
    private Paint f25380w;

    /* renamed from: x  reason: collision with root package name */
    private int f25381x;

    public SkinClockHandView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinClockHandView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.o.ClockHandView, i10, b.n.Widget_MaterialComponents_TimePicker_Clock);
        this.f25381x = obtainStyledAttributes.getResourceId(b.o.ClockHandView_clockHandColor, 0);
        obtainStyledAttributes.recycle();
    }

    public /* bridge */ /* synthetic */ void b(ClockHandView.c cVar) {
        super.b(cVar);
    }

    public /* bridge */ /* synthetic */ RectF getCurrentSelectorBox() {
        return super.getCurrentSelectorBox();
    }

    @FloatRange(from = 0.0d, to = 360.0d)
    public /* bridge */ /* synthetic */ float getHandRotation() {
        return super.getHandRotation();
    }

    public /* bridge */ /* synthetic */ int getSelectorRadius() {
        return super.getSelectorRadius();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        try {
            Field declaredField = ClockHandView.class.getDeclaredField("paint");
            declaredField.setAccessible(true);
            this.f25380w = (Paint) declaredField.get(this);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
        Paint paint = this.f25380w;
        if (!(paint == null || this.f25381x == 0)) {
            paint.setColor(e.e(getContext(), this.f25381x));
        }
        super.onDraw(canvas);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public /* bridge */ /* synthetic */ void setAnimateOnTouchUp(boolean z10) {
        super.setAnimateOnTouchUp(z10);
    }

    public /* bridge */ /* synthetic */ void setCircleRadius(@Dimension int i10) {
        super.setCircleRadius(i10);
    }

    public /* bridge */ /* synthetic */ void setHandRotation(@FloatRange(from = 0.0d, to = 360.0d) float f10) {
        super.setHandRotation(f10);
    }

    public /* bridge */ /* synthetic */ void setHandRotation(@FloatRange(from = 0.0d, to = 360.0d) float f10, boolean z10) {
        super.setHandRotation(f10, z10);
    }

    public /* bridge */ /* synthetic */ void setOnActionUpListener(ClockHandView.b bVar) {
        super.setOnActionUpListener(bVar);
    }
}
