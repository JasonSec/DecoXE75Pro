package com.tplink.apps.design.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.libtputility.platform.a;
import pb.b;

public class NumberProgressView extends View {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f29666a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f29667b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f29668c;

    /* renamed from: d  reason: collision with root package name */
    private final Path f29669d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f29670e;

    /* renamed from: f  reason: collision with root package name */
    private String f29671f;

    /* renamed from: g  reason: collision with root package name */
    private int f29672g;

    /* renamed from: h  reason: collision with root package name */
    private int f29673h;

    /* renamed from: i  reason: collision with root package name */
    private int f29674i;

    /* renamed from: j  reason: collision with root package name */
    private float f29675j;

    /* renamed from: k  reason: collision with root package name */
    private float f29676k;

    /* renamed from: l  reason: collision with root package name */
    private int f29677l;

    /* renamed from: m  reason: collision with root package name */
    private float f29678m;

    /* renamed from: n  reason: collision with root package name */
    private int f29679n;

    public NumberProgressView(Context context) {
        this(context, (AttributeSet) null);
    }

    public NumberProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NumberProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f29666a = new Rect();
        this.f29669d = new Path();
        this.f29670e = new RectF();
        this.f29671f = "";
        Context context2 = getContext();
        int i11 = b.e.tpds_color_primary;
        this.f29672g = ContextCompat.getColor(context2, i11);
        this.f29673h = ContextCompat.getColor(getContext(), i11);
        this.f29674i = ContextCompat.getColor(getContext(), b.e.tpds_text_color_primary);
        this.f29677l = -1;
        this.f29678m = -1.0f;
        this.f29679n = 14;
        this.f29667b = getTextPaint();
        this.f29668c = getProgressPaint();
    }

    private Paint getProgressPaint() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(ContextCompat.getColor(getContext(), b.e.tpds_color_primary));
        paint.setAntiAlias(true);
        int i10 = this.f29677l;
        if (i10 == -1) {
            i10 = getHeight();
        }
        paint.setStrokeWidth((float) i10);
        return paint;
    }

    private Paint getTextPaint() {
        Paint paint = new Paint();
        paint.setColor(this.f29674i);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.defaultFromStyle(0));
        paint.setTextSize((float) a.y(getContext(), (float) this.f29679n));
        paint.setAntiAlias(true);
        return paint;
    }

    private void setProgressPaintShader(float f10) {
        Paint paint = this.f29668c;
        float height = ((float) getHeight()) / 2.0f;
        float f11 = height;
        float f12 = f10;
        paint.setShader(new LinearGradient(0.0f, f11, f12, ((float) getHeight()) / 2.0f, new int[]{this.f29672g, this.f29673h}, (float[]) null, Shader.TileMode.MIRROR));
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"DrawAllocation"})
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f29678m == -1.0f) {
            this.f29678m = ((float) getHeight()) / 2.0f;
        }
        float b10 = (float) a.b(getContext(), 4.0f);
        float width = (((((float) getWidth()) - this.f29667b.measureText(this.f29671f)) - b10) * this.f29676k) / this.f29675j;
        this.f29669d.reset();
        this.f29669d.moveTo(0.0f, ((float) getHeight()) / 2.0f);
        this.f29669d.lineTo(width, ((float) getHeight()) / 2.0f);
        int i10 = this.f29677l;
        if (i10 == -1) {
            i10 = getHeight();
        }
        float f10 = (float) i10;
        this.f29670e.set(0.0f, (((float) getHeight()) - f10) / 2.0f, width, (((float) getHeight()) + f10) / 2.0f);
        float f11 = this.f29678m;
        if (f11 > 0.0f) {
            this.f29669d.addRoundRect(this.f29670e, f11, f11, Path.Direction.CCW);
        }
        this.f29667b.setColor(this.f29674i);
        Paint paint = this.f29667b;
        String str = this.f29671f;
        paint.getTextBounds(str, 0, str.length(), this.f29666a);
        if (this.f29676k > 0.0f) {
            setProgressPaintShader(width);
            this.f29668c.setStrokeWidth(f10);
            canvas.drawPath(this.f29669d, this.f29668c);
            canvas.drawText(this.f29671f, width + b10, (((float) getHeight()) / 2.0f) + (((float) this.f29666a.height()) / 2.0f), this.f29667b);
        } else {
            canvas.drawText(this.f29671f, 0.0f, (((float) getHeight()) / 2.0f) + (((float) this.f29666a.height()) / 2.0f), this.f29667b);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int i12 = getContext().getResources().getDisplayMetrics().widthPixels;
        Paint.FontMetrics fontMetrics = this.f29667b.getFontMetrics();
        int max = (int) Math.max(fontMetrics.bottom - fontMetrics.top, (float) this.f29677l);
        if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
            setMeasuredDimension(i12, max);
        } else if (getLayoutParams().width == -2) {
            setMeasuredDimension(i12, size2);
        } else if (getLayoutParams().height == -2) {
            setMeasuredDimension(size, max);
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setCornerRadius(float f10) {
        this.f29678m = f10;
    }

    public void setMax(float f10) {
        this.f29675j = f10;
    }

    public void setProgress(float f10) {
        this.f29676k = f10;
    }

    public void setProgressEndColor(int i10) {
        this.f29673h = i10;
    }

    public void setProgressHeight(int i10) {
        this.f29677l = i10;
    }

    public void setProgressStartColor(int i10) {
        this.f29672g = i10;
    }

    public void setProgressText(String str) {
        this.f29671f = str;
    }

    public void setProgressTextColor(int i10) {
        this.f29674i = i10;
    }

    public void setProgressTextSize(int i10) {
        this.f29679n = i10;
    }
}
