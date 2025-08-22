package com.tplink.apps.feature.smart.management.widget;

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
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 c2\u00020\u0001:\u0002+.B'\b\u0007\u0012\u0006\u0010]\u001a\u00020\\\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^\u0012\b\b\u0002\u0010`\u001a\u00020\u0002¢\u0006\u0004\ba\u0010bJ2\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J0\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0014J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0017J\u0006\u0010\"\u001a\u00020\u0002J\u0018\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010%\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u0018\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010'\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(R\u0014\u0010-\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00101\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u00103\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u0010,R\u0014\u00105\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u0010,R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u00108R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010<R\u0014\u0010F\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u0014\u0010G\u001a\u00020\n8\u0002XD¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010H\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0012\u0010ER\u0014\u0010J\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\bI\u0010ER\u0016\u0010K\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010ER\u0016\u0010N\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010MR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010,R\u0016\u0010Q\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010,R\u0018\u0010T\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010VR\u0016\u0010Y\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010ER\u0018\u0010[\u001a\u00020\n*\u00020\u00028BX\u0004¢\u0006\u0006\u001a\u0004\bC\u0010Z¨\u0006d"}, d2 = {"Lcom/tplink/apps/feature/smart/management/widget/LightBrightnessController;", "Landroid/view/View;", "", "size", "measureSpec", "Lkotlin/Function2;", "atMostComp", "k", "Lkotlin/d1;", "l", "", "deltaPercent", "r", "q", "endPercent", "", "anim", "u", "m", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "changed", "left", "top", "right", "bottom", "onLayout", "Landroid/graphics/Canvas;", "canvas", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "getBrightness", "brightness", "setBrightness", "s", "o", "h", "Lcom/tplink/apps/feature/smart/management/widget/LightBrightnessController$b;", "listener", "setOnBrightnessChangeListener", "a", "F", "mMaxWidth", "b", "mMinHeight", "c", "mMaxHeight", "d", "mCornerRadius", "e", "intervalRadius", "Landroid/graphics/RectF;", "f", "Landroid/graphics/RectF;", "mBgRect", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "mContainerPaint", "mSliderPathRect", "Landroid/graphics/Path;", "i", "Landroid/graphics/Path;", "mSliderPath", "j", "mSliderIndicatorPaint", "I", "mSliderColor", "mMinPercent", "mMinBrightness", "n", "mMaxBrightness", "mBrightness", "p", "Z", "mIsClose", "mIsSliding", "mLastTouchY", "mSlidePercent", "t", "Lcom/tplink/apps/feature/smart/management/widget/LightBrightnessController$b;", "mListener", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "mAnimator", "v", "mStepValue", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "management_release"}, k = 1, mv = {1, 7, 1})
public final class LightBrightnessController extends View {
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final a f40772w = new a((u) null);

    /* renamed from: x  reason: collision with root package name */
    private static final int f40773x = 5;

    /* renamed from: y  reason: collision with root package name */
    private static final int f40774y = 1;

    /* renamed from: z  reason: collision with root package name */
    private static final int f40775z = 10;

    /* renamed from: a  reason: collision with root package name */
    private final float f40776a;

    /* renamed from: b  reason: collision with root package name */
    private final float f40777b;

    /* renamed from: c  reason: collision with root package name */
    private final float f40778c;

    /* renamed from: d  reason: collision with root package name */
    private final float f40779d;

    /* renamed from: e  reason: collision with root package name */
    private final float f40780e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final RectF f40781f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Paint f40782g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final RectF f40783h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Path f40784i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Paint f40785j;

    /* renamed from: k  reason: collision with root package name */
    private final int f40786k;

    /* renamed from: l  reason: collision with root package name */
    private final float f40787l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final int f40788m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final int f40789n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f40790o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f40791p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f40792q;

    /* renamed from: r  reason: collision with root package name */
    private float f40793r;

    /* renamed from: s  reason: collision with root package name */
    private float f40794s;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    public b f40795t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private ValueAnimator f40796u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public int f40797v;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/smart/management/widget/LightBrightnessController$a;", "", "", "ACCESSIBILITY_STEP_DEFAULT_VALUE", "I", "ACCESSIBILITY_STEP_VALUE1", "ACCESSIBILITY_STEP_VALUE10", "<init>", "()V", "management_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/smart/management/widget/LightBrightnessController$b;", "", "", "brightness", "Lkotlin/d1;", "c", "b", "a", "management_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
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
        l();
        this.f40776a = j(150);
        this.f40777b = j(240);
        this.f40778c = j(360);
        this.f40779d = j(18);
        this.f40780e = j(2);
        this.f40781f = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ContextCompat.getColor(context, c.C0345c.smart_light_controller_bg_color));
        this.f40782g = paint;
        this.f40783h = new RectF();
        this.f40784i = new Path();
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f40785j = paint2;
        this.f40786k = -1;
        this.f40787l = 0.01f;
        this.f40788m = 1;
        this.f40789n = 100;
        this.f40790o = 1;
        this.f40794s = 0.01f;
        this.f40797v = 5;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LightBrightnessController(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void i(LightBrightnessController lightBrightnessController, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        lightBrightnessController.h(z10);
    }

    private final float j(int i10) {
        return TypedValue.applyDimension(1, (float) i10, getContext().getResources().getDisplayMetrics());
    }

    private final int k(int i10, int i11, p<? super Integer, ? super Integer, Integer> pVar) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? i10 : size : pVar.invoke(Integer.valueOf(i10), Integer.valueOf(size)).intValue();
    }

    private final void l() {
        ViewCompat.R1(this, 1);
        d j10 = g.g(this).r(new LightBrightnessController$initAccessibility$1(this)).c(new LightBrightnessController$initAccessibility$2(this)).j(new LightBrightnessController$initAccessibility$3(this));
        int i10 = c.g.mp_iot_brightness_slide_step_action1;
        String string = getContext().getString(i10);
        f0.o(string, "context.getString(com.tp…tness_slide_step_action1)");
        d q10 = j10.q(i10, string, new LightBrightnessController$initAccessibility$4(this));
        int i11 = c.g.mp_iot_brightness_slide_step_action2;
        String string2 = getContext().getString(i11);
        f0.o(string2, "context.getString(com.tp…tness_slide_step_action2)");
        d q11 = q10.q(i11, string2, new LightBrightnessController$initAccessibility$5(this));
        int i12 = c.g.mp_iot_brightness_slide_step_action3;
        String string3 = getContext().getString(i12);
        f0.o(string3, "context.getString(com.tp…tness_slide_step_action3)");
        q11.q(i12, string3, new LightBrightnessController$initAccessibility$6(this)).h(new LightBrightnessController$initAccessibility$7(this));
    }

    private final void m() {
        if (this.f40796u == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300);
            valueAnimator.addUpdateListener(new a(this));
            this.f40796u = valueAnimator;
        }
    }

    /* access modifiers changed from: private */
    public static final void n(LightBrightnessController lightBrightnessController, ValueAnimator valueAnimator) {
        f0.p(lightBrightnessController, "this$0");
        f0.p(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lightBrightnessController.f40794s = ((Float) animatedValue).floatValue();
        lightBrightnessController.postInvalidateOnAnimation();
    }

    public static /* synthetic */ void p(LightBrightnessController lightBrightnessController, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        lightBrightnessController.o(i10, z10);
    }

    private final void q() {
        int i10 = this.f40790o;
        this.f40794s = i10 == this.f40788m ? this.f40787l : i10 == this.f40789n ? 1.0f : this.f40794s;
        invalidate();
    }

    private final void r(float f10) {
        float min = Math.min(Math.max(this.f40787l, this.f40794s + f10), 1.0f);
        this.f40794s = min;
        int i10 = (int) (min * ((float) this.f40789n));
        this.f40790o = i10;
        b bVar = this.f40795t;
        if (bVar != null) {
            bVar.c(i10);
        }
        invalidate();
    }

    public static /* synthetic */ void setBrightness$default(LightBrightnessController lightBrightnessController, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        lightBrightnessController.setBrightness(i10, z10);
    }

    public static /* synthetic */ void t(LightBrightnessController lightBrightnessController, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        lightBrightnessController.s(z10);
    }

    private final void u(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f40796u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z10) {
            m();
            ValueAnimator valueAnimator2 = this.f40796u;
            if (valueAnimator2 != null) {
                valueAnimator2.setFloatValues(new float[]{this.f40794s, f10});
                valueAnimator2.start();
                return;
            }
            return;
        }
        this.f40794s = f10;
        invalidate();
    }

    public final int getBrightness() {
        return this.f40790o;
    }

    public final void h(boolean z10) {
        setEnabled(false);
        this.f40791p = true;
        s(z10);
    }

    public final void o(int i10, boolean z10) {
        setBrightness(i10, z10);
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        this.f40781f.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        RectF rectF = this.f40781f;
        float f10 = this.f40779d;
        canvas.drawRoundRect(rectF, f10, f10, this.f40782g);
        this.f40785j.setColor(this.f40786k);
        this.f40785j.setStrokeWidth(0.0f);
        float height = ((float) getHeight()) * (1.0f - this.f40794s);
        canvas.clipPath(this.f40784i);
        canvas.drawRect(0.0f, height, (float) getWidth(), (float) getHeight(), this.f40785j);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        RectF rectF = this.f40783h;
        float f10 = this.f40780e;
        rectF.set(f10 + 0.0f, f10 + 0.0f, ((float) getWidth()) - this.f40780e, ((float) getHeight()) - this.f40780e);
        this.f40784i.reset();
        Path path = this.f40784i;
        RectF rectF2 = this.f40783h;
        float f11 = this.f40779d;
        path.addRoundRect(rectF2, f11, f11, Path.Direction.CW);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(k((int) this.f40776a, i10, LightBrightnessController$onMeasure$widthSize$1.f40799a), Math.min(k((int) this.f40777b, i11, LightBrightnessController$onMeasure$heightSize$1.f40798a), (int) this.f40778c));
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
            this.f40791p = false;
            this.f40792q = true;
            this.f40793r = motionEvent.getY();
            b bVar = this.f40795t;
            if (bVar != null) {
                bVar.b();
            }
        } else if (actionMasked == 1) {
            this.f40792q = false;
            this.f40793r = 0.0f;
            q();
            b bVar2 = this.f40795t;
            if (bVar2 != null) {
                bVar2.a();
            }
            Context context = getContext();
            f0.o(context, "context");
            if (g.q(context)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f40790o);
                sb2.append('%');
                announceForAccessibility(sb2.toString());
            }
        } else if (actionMasked == 2) {
            this.f40792q = true;
            r((this.f40793r - motionEvent.getY()) / ((float) getHeight()));
            this.f40793r = motionEvent.getY();
        } else if (actionMasked == 3) {
            this.f40792q = false;
            this.f40793r = 0.0f;
            q();
            b bVar3 = this.f40795t;
            if (bVar3 != null) {
                bVar3.a();
            }
        }
        return true;
    }

    public final void s(boolean z10) {
        this.f40790o = 0;
        u(0.0f, z10);
    }

    public final void setBrightness(int i10, boolean z10) {
        if (!this.f40792q) {
            int max = Math.max(this.f40788m, Math.min(i10, this.f40789n));
            this.f40790o = max;
            int i11 = this.f40788m;
            float max2 = Math.max(this.f40787l, Math.min(((float) (max - i11)) / ((float) (this.f40789n - i11)), 1.0f));
            setEnabled(true);
            this.f40791p = false;
            u(max2, z10);
        }
    }

    public final void setOnBrightnessChangeListener(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f40795t = bVar;
    }
}
