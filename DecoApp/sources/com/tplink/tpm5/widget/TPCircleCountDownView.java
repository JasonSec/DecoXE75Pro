package com.tplink.tpm5.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;

public class TPCircleCountDownView extends View {

    /* renamed from: p  reason: collision with root package name */
    private static final int f79736p = Color.parseColor("#f9f9fa");

    /* renamed from: q  reason: collision with root package name */
    private static final int f79737q = Color.parseColor("#eeefef");

    /* renamed from: r  reason: collision with root package name */
    private static final int f79738r = Color.parseColor("#4acbd6");

    /* renamed from: s  reason: collision with root package name */
    private static final int f79739s = Color.parseColor("#F3F5F5");

    /* renamed from: a  reason: collision with root package name */
    private Paint f79740a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f79741b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f79742c;

    /* renamed from: d  reason: collision with root package name */
    private int f79743d;

    /* renamed from: e  reason: collision with root package name */
    private int f79744e;

    /* renamed from: f  reason: collision with root package name */
    private int f79745f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f79746g;

    /* renamed from: h  reason: collision with root package name */
    private float f79747h;

    /* renamed from: i  reason: collision with root package name */
    private float f79748i;

    /* renamed from: j  reason: collision with root package name */
    private int f79749j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f79750k;

    /* renamed from: l  reason: collision with root package name */
    private final RectF f79751l;

    /* renamed from: m  reason: collision with root package name */
    private ValueAnimator f79752m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f79753n;

    /* renamed from: o  reason: collision with root package name */
    private a f79754o;

    public interface a {
        void a();
    }

    public TPCircleCountDownView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPCircleCountDownView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPCircleCountDownView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79743d = f79736p;
        this.f79744e = f79737q;
        this.f79745f = f79738r;
        this.f79750k = false;
        this.f79751l = new RectF();
        this.f79753n = new RectF();
        c(context, attributeSet);
    }

    private void b(Canvas canvas, int i10, int i11, int i12) {
        RectF rectF = this.f79751l;
        float f10 = (float) (i11 - i12);
        rectF.top = f10;
        float f11 = (float) (i11 + i12);
        rectF.bottom = f11;
        float f12 = (float) (i10 - i12);
        rectF.left = f12;
        float f13 = (float) (i10 + i12);
        rectF.right = f13;
        canvas.save();
        this.f79753n.set(f12, f10, f13, f11);
        canvas.drawArc(this.f79753n, 270.0f, (float) this.f79749j, false, this.f79746g);
        canvas.restore();
    }

    private void c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.t.TPCircleCountDownView);
            this.f79743d = obtainStyledAttributes.getColor(1, f79736p);
            this.f79744e = obtainStyledAttributes.getColor(0, f79737q);
            this.f79745f = obtainStyledAttributes.getColor(2, f79738r);
            obtainStyledAttributes.recycle();
        }
        this.f79747h = (float) com.tplink.libtputility.platform.a.b(context, 8.0f);
        this.f79748i = (float) com.tplink.libtputility.platform.a.b(context, 5.0f);
        Paint paint = new Paint();
        this.f79740a = paint;
        paint.setColor(this.f79743d);
        this.f79740a.setAntiAlias(true);
        this.f79740a.setStyle(Paint.Style.STROKE);
        this.f79740a.setStrokeWidth(this.f79747h);
        Paint paint2 = new Paint();
        this.f79741b = paint2;
        paint2.setColor(this.f79744e);
        this.f79741b.setAntiAlias(true);
        this.f79741b.setStyle(Paint.Style.STROKE);
        this.f79741b.setStrokeWidth(this.f79747h);
        Paint paint3 = new Paint();
        this.f79742c = paint3;
        paint3.setColor(f79739s);
        this.f79742c.setAntiAlias(true);
        this.f79742c.setStyle(Paint.Style.STROKE);
        this.f79742c.setStrokeWidth(this.f79748i);
        Paint paint4 = new Paint();
        this.f79746g = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.f79746g.setStrokeWidth(this.f79747h);
        this.f79746g.setColor(this.f79745f);
        this.f79746g.setStrokeCap(Paint.Cap.ROUND);
        this.f79746g.setAntiAlias(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(TextView textView, Context context, ValueAnimator valueAnimator) {
        a aVar;
        this.f79749j = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        invalidate();
        int i10 = this.f79749j;
        if (i10 != 360) {
            textView.setText(context.getString(R.string.common_percent_format, new Object[]{Integer.valueOf((i10 * 100) / 360)}));
        }
        if (this.f79749j == 360 && (aVar = this.f79754o) != null) {
            aVar.a();
        }
    }

    public void e(Context context, TextView textView, int i10) {
        this.f79750k = true;
        if (this.f79752m == null) {
            ValueAnimator duration = ValueAnimator.ofInt(new int[]{0, 360}).setDuration(((long) i10) * 1000);
            this.f79752m = duration;
            duration.addUpdateListener(new f(this, textView, context));
            this.f79752m.setInterpolator(new LinearInterpolator());
        }
        this.f79752m.start();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int min = (Math.min((getWidth() - getPaddingStart()) - getPaddingEnd(), (getHeight() - getPaddingTop()) - getPaddingBottom()) / 2) - ((int) this.f79747h);
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingLeft()) - getPaddingRight()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2);
        float f10 = (float) paddingLeft;
        float f11 = (float) paddingTop;
        float f12 = (float) min;
        canvas.drawCircle(f10, f11, f12, this.f79741b);
        canvas.drawCircle(f10, f11, f12 - ((this.f79747h * 2.0f) / 2.0f), this.f79740a);
        canvas.drawCircle(f10, f11, f12 - ((((this.f79747h * 2.0f) + this.f79748i) + 2.0f) / 2.0f), this.f79742c);
        if (this.f79750k) {
            b(canvas, paddingLeft, paddingTop, min);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int b10 = com.tplink.libtputility.platform.a.b(getContext(), 200.0f);
        if (getLayoutParams().width == -2 && getLayoutParams().height == -2) {
            setMeasuredDimension(b10, b10);
        } else if (getLayoutParams().width == -2) {
            setMeasuredDimension(b10, i11);
        } else if (getLayoutParams().height == -2) {
            setMeasuredDimension(i10, b10);
        }
    }

    public void setCircleProgressColor(int i10) {
        this.f79745f = i10;
        this.f79746g.setColor(i10);
        postInvalidate();
    }

    public void setCountDownCallBack(a aVar) {
        this.f79754o = aVar;
    }

    public void setInnerCircleColor(int i10) {
        this.f79744e = i10;
        this.f79741b.setColor(i10);
        postInvalidate();
    }

    public void setOuterCircleColor(int i10) {
        this.f79743d = i10;
        this.f79740a.setColor(i10);
        postInvalidate();
    }
}
