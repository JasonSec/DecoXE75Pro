package com.tplink.lib.networktoolsbox.common.utils.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

public class SingleLineZoomTextView extends AppCompatTextView {

    /* renamed from: h  reason: collision with root package name */
    private Paint f54128h;

    /* renamed from: i  reason: collision with root package name */
    private float f54129i;

    public SingleLineZoomTextView(Context context) {
        super(context);
    }

    public SingleLineZoomTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SingleLineZoomTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    private float v(float f10, String str) {
        this.f54128h.setTextSize(f10);
        return this.f54128h.measureText(str);
    }

    private void w(String str, int i10) {
        if (i10 > 0) {
            this.f54129i = getTextSize();
            Paint paint = new Paint();
            this.f54128h = paint;
            paint.set(getPaint());
            Drawable[] compoundDrawables = getCompoundDrawables();
            int i11 = 0;
            for (Drawable drawable : compoundDrawables) {
                if (drawable != null) {
                    i11 += drawable.getBounds().width();
                }
            }
            int paddingLeft = (((i10 - getPaddingLeft()) - getPaddingRight()) - getCompoundDrawablePadding()) - i11;
            while (v(this.f54129i, str) > ((float) paddingLeft)) {
                Paint paint2 = this.f54128h;
                float f10 = this.f54129i - 1.0f;
                this.f54129i = f10;
                paint2.setTextSize(f10);
            }
            setTextSize(0, this.f54129i);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        w(getText().toString(), getWidth());
    }
}
