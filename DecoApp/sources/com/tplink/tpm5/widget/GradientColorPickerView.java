package com.tplink.tpm5.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.e0;
import com.tplink.tpm5.d;

public class GradientColorPickerView extends View {

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f79668p = {v.a.f16446c, e0.f9840u, -16711936, -16711681, -16776961, -65281, v.a.f16446c};

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f79669q = {0, -1};

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f79670r = {0, -16777216};

    /* renamed from: a  reason: collision with root package name */
    private Shader f79671a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f79672b;

    /* renamed from: c  reason: collision with root package name */
    private Paint f79673c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f79674d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f79675e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private final float[] f79676f = {0.0f, 0.0f, 1.0f};

    /* renamed from: g  reason: collision with root package name */
    private float f79677g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    private int f79678h = 0;

    /* renamed from: i  reason: collision with root package name */
    private float f79679i;

    /* renamed from: j  reason: collision with root package name */
    private float f79680j;

    /* renamed from: k  reason: collision with root package name */
    private int f79681k;

    /* renamed from: l  reason: collision with root package name */
    private int f79682l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f79683m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f79684n = true;

    /* renamed from: o  reason: collision with root package name */
    private a f79685o;

    public interface a {
        void a(GradientColorPickerView gradientColorPickerView, int i10);
    }

    public GradientColorPickerView(Context context) {
        super(context);
        d((AttributeSet) null);
    }

    public GradientColorPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(attributeSet);
    }

    public GradientColorPickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d(attributeSet);
    }

    private void a() {
        RectF rectF = this.f79675e;
        float f10 = rectF.left;
        LinearGradient linearGradient = new LinearGradient(f10, rectF.top, f10 + (rectF.width() / 2.0f), this.f79675e.top, f79669q, (float[]) null, Shader.TileMode.CLAMP);
        RectF rectF2 = this.f79675e;
        float f11 = rectF2.right;
        LinearGradient linearGradient2 = new LinearGradient(f11, rectF2.top, f11, rectF2.bottom, f79668p, (float[]) null, Shader.TileMode.CLAMP);
        RectF rectF3 = this.f79675e;
        float width = rectF3.right - (rectF3.width() / 2.0f);
        RectF rectF4 = this.f79675e;
        float f12 = rectF4.top;
        ComposeShader composeShader = new ComposeShader(new ComposeShader(linearGradient2, linearGradient, PorterDuff.Mode.MULTIPLY), new LinearGradient(width, f12, rectF4.right, f12, f79670r, (float[]) null, Shader.TileMode.CLAMP), PorterDuff.Mode.SRC_OVER);
        this.f79671a = composeShader;
        this.f79673c.setShader(composeShader);
    }

    private void b(int i10) {
        a aVar = this.f79685o;
        if (aVar != null) {
            aVar.a(this, i10);
        }
    }

    private void c(Canvas canvas) {
        float f10;
        float f11;
        if (this.f79672b != null) {
            int i10 = this.f79682l;
            float f12 = (float) (i10 >> 1);
            float f13 = this.f79679i - f12;
            float f14 = (float) (this.f79681k >> 1);
            float f15 = this.f79680j - f14;
            if (this.f79683m) {
                RectF rectF = this.f79675e;
                f11 = Math.max(rectF.left, Math.min(f13, rectF.right - ((float) i10)));
                RectF rectF2 = this.f79675e;
                f10 = Math.max(rectF2.top, Math.min(f15, rectF2.bottom - ((float) this.f79681k)));
            } else {
                RectF rectF3 = this.f79675e;
                f11 = Math.max(rectF3.left - f12, Math.min(f13, rectF3.right - f12));
                RectF rectF4 = this.f79675e;
                f10 = Math.max(rectF4.top - f12, Math.min(f15, rectF4.bottom - f14));
            }
            canvas.translate(f11, f10);
            this.f79672b.draw(canvas);
            canvas.translate(-f11, -f10);
        }
    }

    private void d(AttributeSet attributeSet) {
        setClickable(true);
        this.f79673c = new Paint(1);
        Paint paint = new Paint(1);
        this.f79674d = paint;
        paint.setColor(-1);
        setLayerType(1, isInEditMode() ? null : this.f79673c);
        this.f79677g = TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.t.GradientColorPickerView);
            this.f79677g = (float) obtainStyledAttributes.getDimensionPixelSize(2, 10);
            this.f79672b = obtainStyledAttributes.getDrawable(1);
            this.f79683m = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        }
    }

    private void f() {
        if (this.f79675e.width() != 0.0f && this.f79675e.height() != 0.0f) {
            RectF rectF = this.f79675e;
            this.f79680j = rectF.top + ((this.f79676f[0] * rectF.height()) / 360.0f);
            float[] fArr = this.f79676f;
            if (fArr[1] >= 1.0f || fArr[2] >= 1.0f || Color.HSVToColor(fArr) == -1 || Color.HSVToColor(this.f79676f) == -16777216 || Color.HSVToColor(this.f79676f) == -65536) {
                this.f79684n = true;
                if (this.f79676f[1] != 1.0f) {
                    RectF rectF2 = this.f79675e;
                    this.f79679i = rectF2.left + ((rectF2.width() / 2.0f) * this.f79676f[1]);
                }
                if (this.f79676f[2] != 1.0f) {
                    RectF rectF3 = this.f79675e;
                    this.f79679i = rectF3.right - ((rectF3.width() / 2.0f) * this.f79676f[2]);
                }
                float[] fArr2 = this.f79676f;
                if (fArr2[1] == 1.0f && fArr2[2] == 1.0f) {
                    RectF rectF4 = this.f79675e;
                    this.f79679i = rectF4.left + (rectF4.width() / 2.0f);
                    return;
                }
                return;
            }
            this.f79684n = false;
        }
    }

    /* access modifiers changed from: protected */
    public void e(float f10, float f11) {
        RectF rectF = this.f79675e;
        float max = Math.max(rectF.left, Math.min(f10, rectF.right));
        RectF rectF2 = this.f79675e;
        float max2 = Math.max(rectF2.top, Math.min(f11, rectF2.bottom));
        RectF rectF3 = this.f79675e;
        this.f79676f[0] = ((max2 - rectF3.top) * 360.0f) / rectF3.height();
        RectF rectF4 = this.f79675e;
        if (max <= rectF4.left + (rectF4.width() / 2.0f)) {
            RectF rectF5 = this.f79675e;
            float width = (max - rectF5.left) / (rectF5.width() / 2.0f);
            float[] fArr = this.f79676f;
            fArr[1] = width;
            fArr[2] = 1.0f;
        } else {
            float width2 = this.f79675e.width() - max;
            RectF rectF6 = this.f79675e;
            float width3 = (width2 + rectF6.left) / (rectF6.width() / 2.0f);
            float[] fArr2 = this.f79676f;
            fArr2[2] = width3;
            fArr2[1] = 1.0f;
        }
        int HSVToColor = Color.HSVToColor(this.f79676f);
        this.f79678h = HSVToColor;
        b(HSVToColor);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f79671a != null) {
            RectF rectF = this.f79675e;
            float f10 = this.f79677g;
            canvas.drawRoundRect(rectF, f10, f10, this.f79674d);
            RectF rectF2 = this.f79675e;
            float f11 = this.f79677g;
            canvas.drawRoundRect(rectF2, f11, f11, this.f79673c);
        }
        if (this.f79684n) {
            c(canvas);
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f79675e.set((float) getPaddingLeft(), (float) getPaddingTop(), (float) ((i12 - i10) - getPaddingRight()), (float) ((i13 - i11) - getPaddingBottom()));
        if (z10) {
            a();
        }
        if (this.f79672b != null) {
            int height = (int) this.f79675e.height();
            int intrinsicHeight = this.f79672b.getIntrinsicHeight();
            int intrinsicWidth = this.f79672b.getIntrinsicWidth();
            this.f79681k = intrinsicHeight;
            this.f79682l = intrinsicWidth;
            if (height < intrinsicHeight) {
                this.f79681k = height;
                this.f79682l = (int) (((float) intrinsicWidth) * (((float) height) / ((float) intrinsicHeight)));
            }
            this.f79672b.setBounds(0, 0, this.f79682l, this.f79681k);
            f();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        Drawable drawable = this.f79672b;
        if (drawable != null) {
            i13 = drawable.getIntrinsicHeight();
            i12 = this.f79672b.getIntrinsicWidth();
        } else {
            i13 = 0;
            i12 = 0;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            i12 = size;
        } else if (mode == Integer.MIN_VALUE) {
            i12 = Math.min(i12, size);
        }
        if (mode2 == 1073741824) {
            i13 = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            i13 = Math.min(i13, size2);
        }
        setMeasuredDimension(i12, i13);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParent;
        this.f79679i = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.f79680j = y10;
        boolean z10 = true;
        this.f79684n = true;
        e(this.f79679i, y10);
        invalidate();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                viewParent = getParent();
                z10 = false;
            }
            return super.onTouchEvent(motionEvent);
        }
        viewParent = getParent();
        viewParent.requestDisallowInterceptTouchEvent(z10);
        return super.onTouchEvent(motionEvent);
    }

    public void setColor(int i10) {
        Color.colorToHSV(i10, this.f79676f);
        f();
        this.f79678h = i10;
        invalidate();
        b(this.f79678h);
    }

    public void setOnColorChangedListener(a aVar) {
        this.f79685o = aVar;
    }
}
