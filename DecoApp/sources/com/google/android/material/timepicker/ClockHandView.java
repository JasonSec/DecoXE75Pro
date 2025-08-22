package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.j0;
import java.util.ArrayList;
import java.util.List;
import v2.a;

class ClockHandView extends View {

    /* renamed from: v  reason: collision with root package name */
    private static final int f25316v = 200;

    /* renamed from: a  reason: collision with root package name */
    private final int f25317a;

    /* renamed from: b  reason: collision with root package name */
    private final TimeInterpolator f25318b;

    /* renamed from: c  reason: collision with root package name */
    private final ValueAnimator f25319c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25320d;

    /* renamed from: e  reason: collision with root package name */
    private float f25321e;

    /* renamed from: f  reason: collision with root package name */
    private float f25322f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f25323g;

    /* renamed from: h  reason: collision with root package name */
    private final int f25324h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f25325i;

    /* renamed from: j  reason: collision with root package name */
    private final List<c> f25326j;

    /* renamed from: k  reason: collision with root package name */
    private final int f25327k;

    /* renamed from: l  reason: collision with root package name */
    private final float f25328l;

    /* renamed from: m  reason: collision with root package name */
    private final Paint f25329m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f25330n;
    @Px

    /* renamed from: o  reason: collision with root package name */
    private final int f25331o;

    /* renamed from: p  reason: collision with root package name */
    private float f25332p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f25333q;

    /* renamed from: r  reason: collision with root package name */
    private b f25334r;

    /* renamed from: s  reason: collision with root package name */
    private double f25335s;

    /* renamed from: t  reason: collision with root package name */
    private int f25336t;

    /* renamed from: u  reason: collision with root package name */
    private int f25337u;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void c(@FloatRange(from = 0.0d, to = 360.0d) float f10, boolean z10);
    }

    public interface c {
        void f(@FloatRange(from = 0.0d, to = 360.0d) float f10, boolean z10);
    }

    public ClockHandView(Context context) {
        this(context, (AttributeSet) null);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialClockStyle);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25319c = new ValueAnimator();
        this.f25326j = new ArrayList();
        Paint paint = new Paint();
        this.f25329m = paint;
        this.f25330n = new RectF();
        this.f25337u = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.ClockHandView, i10, a.n.Widget_MaterialComponents_TimePicker_Clock);
        this.f25317a = c3.a.f(context, a.c.motionDurationLong2, 200);
        this.f25318b = c3.a.g(context, a.c.motionEasingEmphasizedInterpolator, com.google.android.material.animation.b.f22512b);
        this.f25336t = obtainStyledAttributes.getDimensionPixelSize(a.o.ClockHandView_materialCircleRadius, 0);
        this.f25327k = obtainStyledAttributes.getDimensionPixelSize(a.o.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f25331o = resources.getDimensionPixelSize(a.f.material_clock_hand_stroke_width);
        this.f25328l = (float) resources.getDimensionPixelSize(a.f.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(a.o.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        setHandRotation(0.0f);
        this.f25324h = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.R1(this, 2);
        obtainStyledAttributes.recycle();
    }

    private void c(float f10, float f11) {
        int i10 = 2;
        if (b3.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) f(2)) + j0.g(getContext(), 12)) {
            i10 = 1;
        }
        this.f25337u = i10;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int f10 = f(this.f25337u);
        float f11 = (float) width;
        float f12 = (float) f10;
        float f13 = (float) height;
        this.f25329m.setStrokeWidth(0.0f);
        canvas.drawCircle((((float) Math.cos(this.f25335s)) * f12) + f11, (f12 * ((float) Math.sin(this.f25335s))) + f13, (float) this.f25327k, this.f25329m);
        double sin = Math.sin(this.f25335s);
        double cos = Math.cos(this.f25335s);
        double d10 = (double) ((float) (f10 - this.f25327k));
        float f14 = (float) (width + ((int) (cos * d10)));
        float f15 = (float) (height + ((int) (d10 * sin)));
        this.f25329m.setStrokeWidth((float) this.f25331o);
        canvas.drawLine(f11, f13, f14, f15, this.f25329m);
        canvas.drawCircle(f11, f13, this.f25328l, this.f25329m);
    }

    private int e(float f10, float f11) {
        int degrees = ((int) Math.toDegrees(Math.atan2((double) (f11 - ((float) (getHeight() / 2))), (double) (f10 - ((float) (getWidth() / 2)))))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    @Dimension
    private int f(int i10) {
        return i10 == 2 ? Math.round(((float) this.f25336t) * 0.66f) : this.f25336t;
    }

    private Pair<Float, Float> g(float f10) {
        float handRotation = getHandRotation();
        if (Math.abs(handRotation - f10) > 180.0f) {
            if (handRotation > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (handRotation < 180.0f && f10 > 180.0f) {
                handRotation += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(handRotation), Float.valueOf(f10));
    }

    private boolean h(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float e10 = (float) e(f10, f11);
        boolean z13 = false;
        boolean z14 = getHandRotation() != e10;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f25320d) {
            z13 = true;
        }
        setHandRotation(e10, z13);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(ValueAnimator valueAnimator) {
        j(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void j(@FloatRange(from = 0.0d, to = 360.0d) float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f25332p = f11;
        this.f25335s = Math.toRadians((double) (f11 - 90.0f));
        float f12 = (float) f(this.f25337u);
        float width = ((float) (getWidth() / 2)) + (((float) Math.cos(this.f25335s)) * f12);
        float height = ((float) (getHeight() / 2)) + (f12 * ((float) Math.sin(this.f25335s)));
        RectF rectF = this.f25330n;
        int i10 = this.f25327k;
        rectF.set(width - ((float) i10), height - ((float) i10), width + ((float) i10), height + ((float) i10));
        for (c f13 : this.f25326j) {
            f13.f(f11, z10);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f25326j.add(cVar);
    }

    /* access modifiers changed from: package-private */
    public int getCurrentLevel() {
        return this.f25337u;
    }

    public RectF getCurrentSelectorBox() {
        return this.f25330n;
    }

    @FloatRange(from = 0.0d, to = 360.0d)
    public float getHandRotation() {
        return this.f25332p;
    }

    public int getSelectorRadius() {
        return this.f25327k;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f25319c.isRunning()) {
            setHandRotation(getHandRotation());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f25321e = x10;
            this.f25322f = y10;
            this.f25323g = true;
            this.f25333q = false;
            z12 = false;
            z11 = false;
            z10 = true;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f25321e);
            int i11 = (int) (y10 - this.f25322f);
            this.f25323g = (i10 * i10) + (i11 * i11) > this.f25324h;
            boolean z13 = this.f25333q;
            z12 = actionMasked == 1;
            if (this.f25325i) {
                c(x10, y10);
            }
            z10 = false;
            z11 = z13;
        } else {
            z12 = false;
            z11 = false;
            z10 = false;
        }
        boolean h10 = h(x10, y10, z11, z10, z12) | this.f25333q;
        this.f25333q = h10;
        if (h10 && z12 && (bVar = this.f25334r) != null) {
            bVar.c((float) e(x10, y10), this.f25323g);
        }
        return true;
    }

    public void setAnimateOnTouchUp(boolean z10) {
        this.f25320d = z10;
    }

    public void setCircleRadius(@Dimension int i10) {
        this.f25336t = i10;
        invalidate();
    }

    /* access modifiers changed from: package-private */
    public void setCurrentLevel(int i10) {
        this.f25337u = i10;
        invalidate();
    }

    public void setHandRotation(@FloatRange(from = 0.0d, to = 360.0d) float f10) {
        setHandRotation(f10, false);
    }

    public void setHandRotation(@FloatRange(from = 0.0d, to = 360.0d) float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f25319c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            j(f10, false);
            return;
        }
        Pair<Float, Float> g10 = g(f10);
        this.f25319c.setFloatValues(new float[]{((Float) g10.first).floatValue(), ((Float) g10.second).floatValue()});
        this.f25319c.setDuration((long) this.f25317a);
        this.f25319c.setInterpolator(this.f25318b);
        this.f25319c.addUpdateListener(new b(this));
        this.f25319c.addListener(new a());
        this.f25319c.start();
    }

    /* access modifiers changed from: package-private */
    public void setMultiLevel(boolean z10) {
        if (this.f25325i && !z10) {
            this.f25337u = 1;
        }
        this.f25325i = z10;
        invalidate();
    }

    public void setOnActionUpListener(b bVar) {
        this.f25334r = bVar;
    }
}
