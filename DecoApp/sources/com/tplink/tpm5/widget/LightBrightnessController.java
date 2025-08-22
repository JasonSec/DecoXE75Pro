package com.tplink.tpm5.widget;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.tpm5.R;
import com.tplink.tpm5.util.talkback.b;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010[\u001a\u00020Z\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\\u0012\b\b\u0002\u0010^\u001a\u00020\u0002¢\u0006\u0004\b_\u0010`J2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\nH\u0002J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0014J0\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0014J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0017J\u0006\u0010!\u001a\u00020\u0002J\u0018\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010$\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u0018\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010&\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'R\u0014\u0010,\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010+R\u0014\u0010/\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010+R\u0014\u00101\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010+R\u0014\u00102\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u00105\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u00104R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0014\u0010A\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010B\u001a\u00020\b8\u0002XD¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010D\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\bC\u0010@R\u0014\u0010E\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0010\u0010@R\u0016\u0010G\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010@R\u0016\u0010J\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010N\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010+R\u0016\u0010P\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010+R\u0018\u0010S\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u00020\b*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\b0\u0010X¨\u0006a"}, d2 = {"Lcom/tplink/tpm5/widget/LightBrightnessController;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "e", "", "deltaPercent", "Lkotlin/d1;", "k", "j", "endPercent", "", "anim", "n", "f", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "changed", "left", "top", "right", "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "getBrightness", "brightness", "setBrightness", "l", "h", "b", "Lcom/tplink/tpm5/widget/LightBrightnessController$a;", "listener", "setOnBrightnessChangeListener", "a", "F", "mMaxWidth", "mMinHeight", "c", "mMaxHeight", "d", "mCornerRadius", "intervalRadius", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "mBgRect", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "mContainerPaint", "mSliderPathRect", "Landroid/graphics/Path;", "i", "Landroid/graphics/Path;", "mSliderPath", "mSliderIndicatorPaint", "I", "mSliderColor", "mMinPercent", "m", "mMinBrightness", "mMaxBrightness", "o", "mBrightness", "p", "Z", "mIsClose", "q", "mIsSliding", "r", "mLastTouchY", "s", "mSlidePercent", "t", "Lcom/tplink/tpm5/widget/LightBrightnessController$a;", "mListener", "Landroid/animation/ValueAnimator;", "u", "Landroid/animation/ValueAnimator;", "mAnimator", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class LightBrightnessController extends View {

    /* renamed from: a  reason: collision with root package name */
    private final float f79686a;

    /* renamed from: b  reason: collision with root package name */
    private final float f79687b;

    /* renamed from: c  reason: collision with root package name */
    private final float f79688c;

    /* renamed from: d  reason: collision with root package name */
    private final float f79689d;

    /* renamed from: e  reason: collision with root package name */
    private final float f79690e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final RectF f79691f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Paint f79692g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final RectF f79693h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Path f79694i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Paint f79695j;

    /* renamed from: k  reason: collision with root package name */
    private final int f79696k;

    /* renamed from: l  reason: collision with root package name */
    private final float f79697l;

    /* renamed from: m  reason: collision with root package name */
    private final int f79698m;

    /* renamed from: n  reason: collision with root package name */
    private final int f79699n;

    /* renamed from: o  reason: collision with root package name */
    private int f79700o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f79701p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f79702q;

    /* renamed from: r  reason: collision with root package name */
    private float f79703r;

    /* renamed from: s  reason: collision with root package name */
    private float f79704s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private a f79705t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private ValueAnimator f79706u;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/widget/LightBrightnessController$a;", "", "", "brightness", "Lkotlin/d1;", "c", "b", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();

        void c(int i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightBrightnessController(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightBrightnessController(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightBrightnessController(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f79686a = d(150);
        this.f79687b = d(240);
        this.f79688c = d(360);
        this.f79689d = d(18);
        this.f79690e = d(2);
        this.f79691f = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ContextCompat.getColor(context, R.color.smart_light_controller_bg_color));
        this.f79692g = paint;
        this.f79693h = new RectF();
        this.f79694i = new Path();
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f79695j = paint2;
        this.f79696k = -1;
        this.f79697l = 0.01f;
        this.f79698m = 1;
        this.f79699n = 100;
        this.f79700o = 1;
        this.f79704s = 0.5f;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LightBrightnessController(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void c(LightBrightnessController lightBrightnessController, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        lightBrightnessController.b(z10);
    }

    private final float d(int i10) {
        return TypedValue.applyDimension(1, (float) i10, getContext().getResources().getDisplayMetrics());
    }

    private final int e(int i10, int i11, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i10 : size : pVar.invoke(Integer.valueOf(i10), Integer.valueOf(size)).intValue();
    }

    private final void f() {
        if (this.f79706u == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300);
            valueAnimator.addUpdateListener(new d(this));
            this.f79706u = valueAnimator;
        }
    }

    /* access modifiers changed from: private */
    public static final void g(LightBrightnessController lightBrightnessController, ValueAnimator valueAnimator) {
        f0.p(lightBrightnessController, "this$0");
        f0.p(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lightBrightnessController.f79704s = ((Float) animatedValue).floatValue();
        lightBrightnessController.postInvalidateOnAnimation();
    }

    public static /* synthetic */ void i(LightBrightnessController lightBrightnessController, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        lightBrightnessController.h(i10, z10);
    }

    private final void j() {
        int i10 = this.f79700o;
        this.f79704s = i10 == this.f79698m ? this.f79697l : i10 == this.f79699n ? 1.0f : this.f79704s;
        invalidate();
    }

    private final void k(float f10) {
        float min = Math.min(Math.max(this.f79697l, this.f79704s + f10), 1.0f);
        this.f79704s = min;
        int i10 = (int) (min * ((float) this.f79699n));
        this.f79700o = i10;
        a aVar = this.f79705t;
        if (aVar != null) {
            aVar.c(i10);
        }
        invalidate();
    }

    public static /* synthetic */ void m(LightBrightnessController lightBrightnessController, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        lightBrightnessController.l(z10);
    }

    private final void n(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f79706u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z10) {
            f();
            ValueAnimator valueAnimator2 = this.f79706u;
            if (valueAnimator2 != null) {
                valueAnimator2.setFloatValues(new float[]{this.f79704s, f10});
                valueAnimator2.start();
                return;
            }
            return;
        }
        this.f79704s = f10;
        invalidate();
    }

    public static /* synthetic */ void setBrightness$default(LightBrightnessController lightBrightnessController, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        lightBrightnessController.setBrightness(i10, z10);
    }

    public final void b(boolean z10) {
        setEnabled(false);
        this.f79701p = true;
        l(z10);
    }

    public final int getBrightness() {
        return this.f79700o;
    }

    public final void h(int i10, boolean z10) {
        setBrightness(i10, z10);
    }

    public final void l(boolean z10) {
        this.f79700o = 0;
        n(0.0f, z10);
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        this.f79691f.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        RectF rectF = this.f79691f;
        float f10 = this.f79689d;
        canvas.drawRoundRect(rectF, f10, f10, this.f79692g);
        this.f79695j.setColor(this.f79696k);
        this.f79695j.setStrokeWidth(0.0f);
        float height = ((float) getHeight()) * (1.0f - this.f79704s);
        canvas.clipPath(this.f79694i);
        canvas.drawRect(0.0f, height, (float) getWidth(), (float) getHeight(), this.f79695j);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        RectF rectF = this.f79693h;
        float f10 = this.f79690e;
        rectF.set(f10 + 0.0f, f10 + 0.0f, ((float) getWidth()) - this.f79690e, ((float) getHeight()) - this.f79690e);
        this.f79694i.reset();
        Path path = this.f79694i;
        RectF rectF2 = this.f79693h;
        float f11 = this.f79689d;
        path.addRoundRect(rectF2, f11, f11, Path.Direction.CW);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(e((int) this.f79686a, i10, LightBrightnessController$onMeasure$widthSize$1.f79708a), Math.min(e((int) this.f79687b, i11, LightBrightnessController$onMeasure$heightSize$1.f79707a), (int) this.f79688c));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f79701p = false;
            this.f79702q = true;
            this.f79703r = motionEvent.getY();
            a aVar = this.f79705t;
            if (aVar != null) {
                aVar.b();
            }
        } else if (actionMasked == 1) {
            this.f79702q = false;
            this.f79703r = 0.0f;
            j();
            a aVar2 = this.f79705t;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (b.a(getContext())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f79700o);
                sb2.append('%');
                announceForAccessibility(sb2.toString());
            }
        } else if (actionMasked == 2) {
            this.f79702q = true;
            k((this.f79703r - motionEvent.getY()) / ((float) getHeight()));
            this.f79703r = motionEvent.getY();
        } else if (actionMasked == 3) {
            this.f79702q = false;
            this.f79703r = 0.0f;
            j();
            a aVar3 = this.f79705t;
            if (aVar3 != null) {
                aVar3.a();
            }
        }
        return true;
    }

    public final void setBrightness(int i10, boolean z10) {
        if (!this.f79702q) {
            int max = Math.max(this.f79698m, Math.min(i10, this.f79699n));
            this.f79700o = max;
            int i11 = this.f79698m;
            float max2 = Math.max(this.f79697l, Math.min(((float) (max - i11)) / ((float) (this.f79699n - i11)), 1.0f));
            setEnabled(true);
            this.f79701p = false;
            n(max2, z10);
        }
    }

    public final void setOnBrightnessChangeListener(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f79705t = aVar;
    }
}
