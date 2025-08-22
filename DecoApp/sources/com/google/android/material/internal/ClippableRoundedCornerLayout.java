package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ClippableRoundedCornerLayout extends FrameLayout {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Path f23979a;

    public ClippableRoundedCornerLayout(@NonNull Context context) {
        super(context);
    }

    public ClippableRoundedCornerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClippableRoundedCornerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void a() {
        this.f23979a = null;
        invalidate();
    }

    public void b(float f10, float f11, float f12, float f13, float f14) {
        d(new RectF(f10, f11, f12, f13), f14);
    }

    public void c(@NonNull Rect rect, float f10) {
        b((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f10);
    }

    public void d(@NonNull RectF rectF, float f10) {
        if (this.f23979a == null) {
            this.f23979a = new Path();
        }
        this.f23979a.reset();
        this.f23979a.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        this.f23979a.close();
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        if (this.f23979a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f23979a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }
}
