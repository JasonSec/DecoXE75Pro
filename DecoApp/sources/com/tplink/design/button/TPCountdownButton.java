package com.tplink.design.button;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0001B7\b\u0007\u0012\u0006\u0010D\u001a\u00020A\u0012\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\b\u0002\u0010\u0001\u001a\u00020\u0004\u0012\t\b\u0002\u0010\u0001\u001a\u00020\u0004¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0014J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014J\b\u0010\u001a\u001a\u00020\u0002H\u0014J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u0012\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020#H\u0016J\u0006\u0010%\u001a\u00020\u0002J\u0006\u0010&\u001a\u00020\u0002J\u0006\u0010'\u001a\u00020\u0002J\u0010\u0010*\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0004J\u000e\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0004J\u0006\u0010/\u001a\u00020\u0004J\u0006\u00100\u001a\u00020\u0002J\u0012\u00102\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0004H\u0016J\u0012\u00104\u001a\u00020\u00022\b\b\u0001\u00103\u001a\u00020\u0004H\u0016J\u001c\u00107\u001a\u00020\u00022\b\b\u0001\u00105\u001a\u00020\u00042\b\b\u0001\u00106\u001a\u00020\u0004H\u0016J\u001c\u0010:\u001a\u00020\u00022\b\b\u0001\u00108\u001a\u00020\u00042\b\b\u0001\u00109\u001a\u00020\u0004H\u0016J\u001c\u0010;\u001a\u00020\u00022\b\b\u0001\u00105\u001a\u00020\u00042\b\b\u0001\u00106\u001a\u00020\u0004H\u0016J\u001c\u0010<\u001a\u00020\u00022\b\b\u0001\u00108\u001a\u00020\u00042\b\b\u0001\u00109\u001a\u00020\u0004H\u0016J\u0012\u0010=\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0004H\u0016J\u0012\u0010>\u001a\u00020\u00022\b\b\u0001\u00103\u001a\u00020\u0004H\u0016J\u0012\u0010?\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0004H\u0016J\u0012\u0010@\u001a\u00020\u00022\b\b\u0001\u00103\u001a\u00020\u0004H\u0016R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010N\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010BR\u0016\u0010R\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010BR\u0014\u0010S\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010GR\u0014\u0010V\u001a\u00020T8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0014\u0010X\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010MR\u0016\u0010Z\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010BR\u0016\u0010\\\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010BR\u0014\u0010^\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010GR\u0014\u0010`\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010GR\u0014\u0010d\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u0014\u0010h\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010cR\u0014\u0010j\u001a\u00020a8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010cR\u0016\u0010l\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010&R\u0016\u0010n\u001a\u00020K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010MR\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010BR\u0016\u0010q\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010BR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u0016\u0010~\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010BR\u0017\u0010\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010BR\u0018\u0010\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010BR\u0018\u0010\u0001\u001a\u00020K8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010M¨\u0006\u0001"}, d2 = {"Lcom/tplink/design/button/TPCountdownButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/d1;", "S", "", "initProgress", "V", "Y", "Q", "Landroid/animation/Animator;", "getHookAnimator", "getAlphaAnimator", "Landroid/graphics/Canvas;", "canvas", "a0", "Landroid/view/MotionEvent;", "motionEvent", "", "onTouchEvent", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "onDetachedFromWindow", "enabled", "setEnabled", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onInitializeAccessibilityEvent", "", "getAccessibilityClassName", "X", "Z", "R", "Lcom/tplink/design/button/TPCountdownButton$a;", "listener", "setOnProgressCompleteListener", "maxProgress", "setMaxProgressNumber", "progress", "setCurrentProgress", "getCurrentProgress", "T", "resId", "setOuterCircleColorResource", "color", "setOuterCircleColor", "startResId", "endResId", "setInnerCircleColorResource", "startColor", "endColor", "setInnerCircleColor", "setProgressColorResource", "setProgressColor", "setHookColorResource", "setHookColor", "setButtonTextColorResource", "setButtonTextColor", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Landroid/graphics/Paint;", "J", "Landroid/graphics/Paint;", "outerCirclePaint", "K", "innerCirclePaint", "", "L", "F", "innerCircleRadius", "M", "innerCircleColorStart", "P", "innerCircleColorEnd", "progressPaint", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "progressRectF", "W", "progressWidth", "b1", "progressColorStart", "i1", "progressColorEnd", "v1", "textPaint", "x1", "hookPaint", "Landroid/graphics/PointF;", "y1", "Landroid/graphics/PointF;", "hookCurrent", "V1", "hookPointOne", "b2", "hookPointTwo", "i2", "hookPointThree", "v2", "isHookSuccess", "w2", "hookFraction", "x2", "y2", "currentProgress", "Landroid/animation/ValueAnimator;", "O2", "Landroid/animation/ValueAnimator;", "progressAnimator", "V2", "Lcom/tplink/design/button/TPCountdownButton$a;", "w3", "Ljava/lang/CharSequence;", "buttonText", "E3", "drawText", "M3", "sweepAngle", "E4", "viewWidth", "M4", "viewHeight", "S4", "outerCircleRadius", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPCountdownButton extends ConstraintLayout {
    private static sb.c G5;
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence E3;
    private int E4;
    @NotNull
    private Context I;
    @NotNull
    private final Paint J;
    @NotNull
    private final Paint K;
    private final float L;
    @ColorInt
    private int M;
    private int M3;
    private int M4;
    @Nullable
    private ValueAnimator O2;
    @ColorInt
    private int P;
    @NotNull
    private final Paint Q;
    @NotNull
    private final RectF S;
    private float S4;
    @NotNull
    private final PointF V1;
    @Nullable
    private a V2;
    private final float W;
    @ColorInt

    /* renamed from: b1  reason: collision with root package name */
    private int f46116b1;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private final PointF f46117b2;
    @ColorInt

    /* renamed from: i1  reason: collision with root package name */
    private int f46118i1;
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private final PointF f46119i2;
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    private final Paint f46120v1;
    /* access modifiers changed from: private */

    /* renamed from: v2  reason: collision with root package name */
    public boolean f46121v2;

    /* renamed from: w2  reason: collision with root package name */
    private float f46122w2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    public CharSequence f46123w3;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x1  reason: collision with root package name */
    public final Paint f46124x1;

    /* renamed from: x2  reason: collision with root package name */
    private int f46125x2;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    private final PointF f46126y1;

    /* renamed from: y2  reason: collision with root package name */
    private int f46127y2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/design/button/TPCountdownButton$a;", "", "Landroid/view/View;", "view", "", "success", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull View view, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/design/button/TPCountdownButton$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "p0", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPCountdownButton f46128a;

        b(TPCountdownButton tPCountdownButton) {
            this.f46128a = tPCountdownButton;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "p0");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "p0");
            TPCountdownButton tPCountdownButton = this.f46128a;
            tPCountdownButton.E3 = tPCountdownButton.f46123w3;
            this.f46128a.f46121v2 = false;
            this.f46128a.f46124x1.setAlpha(255);
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "p0");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "p0");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/design/button/TPCountdownButton$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "p0", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPCountdownButton f46129a;

        c(TPCountdownButton tPCountdownButton) {
            this.f46129a = tPCountdownButton;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "p0");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "p0");
            this.f46129a.getAlphaAnimator().start();
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "p0");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "p0");
            this.f46129a.E3 = "";
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCountdownButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPCountdownButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(yb.b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.J = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setAntiAlias(true);
        this.K = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.Q = paint3;
        this.S = new RectF();
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setTypeface(Typeface.DEFAULT_BOLD);
        this.f46120v1 = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setAntiAlias(true);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        this.f46124x1 = paint5;
        this.f46126y1 = new PointF();
        this.V1 = new PointF();
        this.f46117b2 = new PointF();
        this.f46119i2 = new PointF();
        this.f46125x2 = 120;
        this.f46127y2 = 120;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPCountdownButton, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…    defStyleRes\n        )");
        paint.setColor(obtainStyledAttributes.getColor(b.q.TPCountdownButton_outerCircleColor, -16777216));
        this.L = obtainStyledAttributes.getDimension(b.q.TPCountdownButton_innerCircleRadius, TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics()));
        this.M = obtainStyledAttributes.getColor(b.q.TPCountdownButton_innerCircleColorStart, v.a.f16446c);
        this.P = obtainStyledAttributes.getColor(b.q.TPCountdownButton_innerCircleColorEnd, v.a.f16446c);
        float dimension = obtainStyledAttributes.getDimension(b.q.TPCountdownButton_progressWidth, TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()));
        this.W = dimension;
        paint3.setStrokeWidth(dimension);
        this.f46116b1 = obtainStyledAttributes.getColor(b.q.TPCountdownButton_progressColorStart, -1);
        this.f46118i1 = obtainStyledAttributes.getColor(b.q.TPCountdownButton_progressColorEnd, -1);
        CharSequence text = obtainStyledAttributes.getText(b.q.TPCountdownButton_android_text);
        this.f46123w3 = text;
        this.E3 = text;
        paint4.setColor(obtainStyledAttributes.getColor(b.q.TPCountdownButton_android_textColor, -1));
        paint4.setTextSize(obtainStyledAttributes.getDimension(b.q.TPCountdownButton_android_textSize, TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics())));
        paint5.setColor(obtainStyledAttributes.getColor(b.q.TPCountdownButton_hookColor, paint.getColor()));
        paint5.setStrokeWidth(obtainStyledAttributes.getDimension(b.q.TPCountdownButton_hookWidth, TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics())));
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPCountdownButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.countDownButtonStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Button_Countdown : i11);
    }

    /* access modifiers changed from: private */
    public static final void O(TPCountdownButton tPCountdownButton, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        f0.p(tPCountdownButton, "this$0");
        f0.p(valueAnimator2, "it");
        Paint paint = tPCountdownButton.f46124x1;
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        paint.setAlpha(((Integer) animatedValue).intValue());
        tPCountdownButton.postInvalidate();
    }

    /* access modifiers changed from: private */
    public static final void P(TPCountdownButton tPCountdownButton, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        f0.p(tPCountdownButton, "this$0");
        f0.p(valueAnimator2, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        tPCountdownButton.f46122w2 = ((Float) animatedValue).floatValue();
        tPCountdownButton.postInvalidate();
    }

    private final void Q() {
        this.E3 = this.f46123w3;
        this.f46127y2 = this.f46125x2;
        this.M3 = 0;
        setEnabled(true);
        a aVar = this.V2;
        if (aVar != null) {
            aVar.a(this, false);
        }
    }

    private final void S() {
        double d10 = (double) ((int) (this.L - 10.0f));
        double d11 = 0.5d * d10;
        float cos = (float) (Math.cos(Math.toRadians(10.0d)) * d11);
        float sin = (float) (d11 * Math.sin(Math.toRadians(10.0d)));
        double d12 = 0.45d * d10;
        float sin2 = (float) (Math.sin(Math.toRadians(16.0d)) * d12);
        double d13 = d10 * 0.7d;
        float cos2 = (float) (Math.cos(Math.toRadians(24.0d)) * d13);
        this.V1.set((((float) this.E4) / 2.0f) - cos, (((float) this.M4) / 2.0f) - sin);
        this.f46117b2.set((((float) this.E4) / 2.0f) - sin2, (((float) this.M4) / 2.0f) + ((float) (d12 * Math.cos(Math.toRadians(16.0d)))));
        this.f46119i2.set((((float) this.E4) / 2.0f) + cos2, (((float) this.M4) / 2.0f) - ((float) (d13 * Math.sin(Math.toRadians(24.0d)))));
        this.f46126y1.set((((float) this.E4) / 2.0f) - cos, (((float) this.M4) / 2.0f) - sin);
        Paint paint = this.K;
        int i10 = this.E4;
        paint.setShader(new LinearGradient(((float) i10) / 2.0f, 0.0f, ((float) i10) / 2.0f, (float) this.M4, this.M, this.P, Shader.TileMode.MIRROR));
        Paint paint2 = this.Q;
        int i11 = this.E4;
        paint2.setShader(new LinearGradient(((float) i11) / 2.0f, 0.0f, ((float) i11) / 2.0f, (float) this.M4, this.f46116b1, this.f46118i1, Shader.TileMode.MIRROR));
        RectF rectF = this.S;
        float f10 = this.W;
        rectF.set(f10, f10, ((float) this.E4) - f10, ((float) this.M4) - f10);
    }

    /* access modifiers changed from: private */
    public static final void U(TPCountdownButton tPCountdownButton, View.OnClickListener onClickListener, View view) {
        if (G5 == null) {
            G5 = new sb.c();
        }
        boolean z10 = true;
        if (!G5.b(d.b("com/tplink/design/button/TPCountdownButton", "setOnClickListener$lambda$5", new Object[]{view}))) {
            f0.p(tPCountdownButton, "this$0");
            ValueAnimator valueAnimator = tPCountdownButton.O2;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                z10 = false;
            }
            if (z10) {
                tPCountdownButton.Z();
            } else {
                tPCountdownButton.X();
            }
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    private final void V(int i10) {
        Y();
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i10, 0});
        this.O2 = ofInt;
        f0.m(ofInt);
        ofInt.setDuration(((long) (i10 - 0)) * 1000);
        ValueAnimator valueAnimator = this.O2;
        f0.m(valueAnimator);
        valueAnimator.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimator2 = this.O2;
        f0.m(valueAnimator2);
        valueAnimator2.addUpdateListener(new b(this));
        ValueAnimator valueAnimator3 = this.O2;
        f0.m(valueAnimator3);
        valueAnimator3.start();
    }

    /* access modifiers changed from: private */
    public static final void W(TPCountdownButton tPCountdownButton, ValueAnimator valueAnimator) {
        f0.p(tPCountdownButton, "this$0");
        f0.p(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        tPCountdownButton.f46127y2 = intValue;
        s0 s0Var = s0.f92571a;
        String format = String.format("%ds", Arrays.copyOf(new Object[]{Integer.valueOf(intValue)}, 1));
        f0.o(format, "format(format, *args)");
        tPCountdownButton.E3 = format;
        tPCountdownButton.M3 = (360 / tPCountdownButton.f46125x2) * tPCountdownButton.f46127y2;
        tPCountdownButton.postInvalidate();
        if (tPCountdownButton.f46127y2 <= 0) {
            tPCountdownButton.Q();
        }
    }

    private final void Y() {
        ValueAnimator valueAnimator = this.O2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.O2;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
    }

    private final void a0(Canvas canvas) {
        float f10 = this.f46122w2;
        if (f10 < 8.0f) {
            PointF pointF = this.V1;
            float f11 = pointF.x;
            PointF pointF2 = this.f46117b2;
            float f12 = pointF.y;
            canvas.drawLine(f11, f12, (float) ((int) ((((pointF2.x - f11) * f10) / 12.0f) + f11)), (float) ((int) ((((pointF2.y - f12) * f10) / 12.0f) + f12)), this.f46124x1);
            return;
        }
        PointF pointF3 = this.f46117b2;
        float f13 = pointF3.x;
        PointF pointF4 = this.f46119i2;
        float f14 = pointF3.y;
        canvas.drawLine(f13, f14, (float) ((int) ((((pointF4.x - f13) * (f10 - 8.0f)) / 12.0f) + f13)), (float) ((int) ((((pointF4.y - f14) * (f10 - 8.0f)) / 12.0f) + f14)), this.f46124x1);
        PointF pointF5 = this.V1;
        float f15 = pointF5.x;
        float f16 = pointF5.y;
        PointF pointF6 = this.f46117b2;
        canvas.drawLine(f15, f16, pointF6.x, pointF6.y, this.f46124x1);
    }

    /* access modifiers changed from: private */
    public final Animator getAlphaAnimator() {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{255, 0});
        ofInt.setDuration(500);
        ofInt.addUpdateListener(new e(this, ofInt));
        ofInt.addListener(new b(this));
        f0.o(ofInt, "alphaAnimation");
        return ofInt;
    }

    private final Animator getHookAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 20.0f});
        ofFloat.setDuration(1000);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new c(this, ofFloat));
        ofFloat.addListener(new c(this));
        f0.o(ofFloat, "hookAnimator");
        return ofFloat;
    }

    public final void R() {
        Y();
        this.f46127y2 = this.f46125x2;
        this.f46121v2 = true;
        this.M3 = 0;
        setEnabled(true);
        this.E3 = "";
        getHookAnimator().start();
        a aVar = this.V2;
        if (aVar != null) {
            aVar.a(this, true);
        }
    }

    public final void T() {
        Y();
        this.E3 = this.f46123w3;
        this.f46127y2 = this.f46125x2;
        this.M3 = 0;
        setEnabled(true);
    }

    public final void X() {
        V(this.f46125x2);
    }

    public final void Z() {
        Y();
        Q();
    }

    @NotNull
    public CharSequence getAccessibilityClassName() {
        String name = Button.class.getName();
        f0.o(name, "Button::class.java.name");
        return name;
    }

    public final int getCurrentProgress() {
        return this.f46127y2;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Y();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        Paint.FontMetrics fontMetrics = this.f46120v1.getFontMetrics();
        float f10 = fontMetrics.bottom;
        int i10 = this.M4;
        float f11 = (((float) i10) - ((((float) i10) - (f10 - fontMetrics.top)) / ((float) 2))) - f10;
        canvas.drawCircle(((float) this.E4) / 2.0f, ((float) i10) / 2.0f, this.S4, this.J);
        canvas.drawArc(this.S, -90.0f, (float) this.M3, false, this.Q);
        canvas.drawCircle(((float) this.E4) / 2.0f, ((float) this.M4) / 2.0f, this.L, this.K);
        CharSequence charSequence = this.E3;
        if (charSequence != null) {
            canvas.drawText(charSequence.toString(), ((float) this.E4) / 2.0f, f11, this.f46120v1);
        }
        if (this.f46121v2) {
            a0(canvas);
        }
    }

    public void onInitializeAccessibilityEvent(@Nullable AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent != null) {
            accessibilityEvent.setClassName(getAccessibilityClassName());
        }
    }

    public void onInitializeAccessibilityNodeInfo(@Nullable AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        }
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setClickable(isClickable());
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.E4 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.M4 = measuredHeight;
        this.S4 = ((float) Math.min(measuredHeight, this.E4)) / 2.0f;
        S();
    }

    public boolean onTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, "motionEvent");
        if (motionEvent.getAction() == 0) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.9f, 1.0f, 0.9f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(100);
            scaleAnimation.setFillAfter(true);
            startAnimation(scaleAnimation);
        }
        if (motionEvent.getAction() == 1) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.9f, 1.0f, 0.9f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(100);
            scaleAnimation2.setFillBefore(true);
            startAnimation(scaleAnimation2);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setButtonTextColor(@ColorInt int i10) {
        this.f46120v1.setColor(i10);
    }

    public void setButtonTextColorResource(@ColorRes int i10) {
        setButtonTextColor(ContextCompat.getColor(this.I, i10));
    }

    public final void setCurrentProgress(int i10) {
        this.f46127y2 = i10;
        V(i10);
    }

    public void setEnabled(boolean z10) {
        Paint paint = this.J;
        int i10 = z10 ? 255 : 102;
        paint.setAlpha(i10);
        this.K.setAlpha(i10);
        super.setEnabled(z10);
    }

    public void setHookColor(@ColorInt int i10) {
        this.f46124x1.setColor(i10);
    }

    public void setHookColorResource(@ColorRes int i10) {
        setHookColor(ContextCompat.getColor(this.I, i10));
    }

    public void setInnerCircleColor(@ColorInt int i10, @ColorInt int i11) {
        this.M = i10;
        this.P = i11;
        Paint paint = this.K;
        int i12 = this.E4;
        paint.setShader(new LinearGradient(((float) i12) / 2.0f, 0.0f, ((float) i12) / 2.0f, (float) this.M4, this.M, this.P, Shader.TileMode.MIRROR));
    }

    public void setInnerCircleColorResource(@ColorRes int i10, @ColorRes int i11) {
        setInnerCircleColor(ContextCompat.getColor(this.I, i10), ContextCompat.getColor(this.I, i11));
    }

    public final void setMaxProgressNumber(int i10) {
        this.f46125x2 = i10;
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(new d(this, onClickListener));
    }

    public final void setOnProgressCompleteListener(@Nullable a aVar) {
        this.V2 = aVar;
    }

    public void setOuterCircleColor(@ColorInt int i10) {
        this.J.setColor(i10);
    }

    public void setOuterCircleColorResource(@ColorRes int i10) {
        setOuterCircleColor(ContextCompat.getColor(this.I, i10));
    }

    public void setProgressColor(@ColorInt int i10, @ColorInt int i11) {
        this.f46116b1 = i10;
        this.f46118i1 = i11;
        Paint paint = this.Q;
        int i12 = this.E4;
        paint.setShader(new LinearGradient(((float) i12) / 2.0f, 0.0f, ((float) i12) / 2.0f, (float) this.M4, this.f46116b1, this.f46118i1, Shader.TileMode.MIRROR));
    }

    public void setProgressColorResource(@ColorRes int i10, @ColorRes int i11) {
        setProgressColor(ContextCompat.getColor(this.I, i10), ContextCompat.getColor(this.I, i11));
    }
}
