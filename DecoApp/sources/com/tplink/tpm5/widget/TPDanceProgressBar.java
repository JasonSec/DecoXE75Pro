package com.tplink.tpm5.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.tplink.tpm5.R;
import com.tplink.tpm5.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u00018B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010Z\u0012\b\b\u0002\u0010\\\u001a\u00020\t¢\u0006\u0004\b]\u0010^J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0002H\u0002J!\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\tH\u0002J\b\u0010\u001e\u001a\u00020\tH\u0002J0\u0010#\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0014J\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\u0019J\u0006\u0010'\u001a\u00020\tJ\u000e\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\tJ\u0006\u0010*\u001a\u00020\tJ\u000e\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\tJ\u0006\u0010-\u001a\u00020\tJ'\u0010/\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010.\u001a\u00020\u0019¢\u0006\u0004\b/\u00100J\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\u0002J\u0006\u00101\u001a\u00020\u0002J\u0006\u00102\u001a\u00020\u0002J\u0016\u00103\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000eJ\u000e\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u000204R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u00109R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010BR\u0016\u0010G\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010BR\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010=R\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010=R\u0016\u0010J\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0016\u0010L\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010KR\u0016\u0010M\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010KR\u0016\u0010O\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010NR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010QR>\u0010W\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0T0Sj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0T`U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010X¨\u0006_"}, d2 = {"Lcom/tplink/tpm5/widget/TPDanceProgressBar;", "Landroid/widget/FrameLayout;", "Lkotlin/d1;", "o", "Landroid/content/Context;", "context", "l", "Landroid/graphics/drawable/Drawable;", "i", "", "color", "k", "startYPosition", "endYPosition", "", "translateDuration", "Landroid/view/animation/Animation;", "j", "m", "v", "w", "progress", "duration", "n", "(ILjava/lang/Long;)V", "", "retainIncomplete", "", "s", "getSurfaceColor", "getProgressVariantColor", "changed", "t", "r", "b", "onLayout", "getBackgroundColor", "getProgressColor", "p", "getProgressSpeedDuration", "speedDuration", "setProgressSpeedDuration", "getProgressMaxValue", "maxValue", "setProgressMaxValue", "getProgress", "forceUpdate", "u", "(ILjava/lang/Long;Z)V", "q", "h", "g", "Lcom/tplink/tpm5/widget/b;", "listener", "setDanceProgressListener", "", "a", "F", "mPointSize", "mCornerSize", "c", "I", "mBackgroundColor", "d", "mIndicatorColor", "e", "D", "mProgressValue", "f", "mOldProgressValue", "mProgressPositionX", "mOldProgressPositionX", "mHeight", "mSpeedDuration", "mProgressMaxValue", "Z", "mProgressUpdating", "mPauseProgressUpdatingFlag", "J", "mProgressUpdatingStamp", "Landroid/view/animation/TranslateAnimation;", "Landroid/view/animation/TranslateAnimation;", "mTranslateProgress", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mWaitingProgressTask", "Lcom/tplink/tpm5/widget/b;", "mProgressChangeListener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TPDanceProgressBar extends FrameLayout {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f79755r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final int f79756s = 0;

    /* renamed from: t  reason: collision with root package name */
    private static final int f79757t = 1;

    /* renamed from: u  reason: collision with root package name */
    private static final int f79758u = 2;

    /* renamed from: v  reason: collision with root package name */
    private static final int f79759v = 100;

    /* renamed from: w  reason: collision with root package name */
    private static final int f79760w = 100;

    /* renamed from: a  reason: collision with root package name */
    private float f79761a;

    /* renamed from: b  reason: collision with root package name */
    private float f79762b;

    /* renamed from: c  reason: collision with root package name */
    private int f79763c;

    /* renamed from: d  reason: collision with root package name */
    private int f79764d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public double f79765e;

    /* renamed from: f  reason: collision with root package name */
    private double f79766f;

    /* renamed from: g  reason: collision with root package name */
    private double f79767g;

    /* renamed from: h  reason: collision with root package name */
    private double f79768h;

    /* renamed from: i  reason: collision with root package name */
    private int f79769i;

    /* renamed from: j  reason: collision with root package name */
    private int f79770j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f79771k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f79772l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f79773m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public long f79774n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private TranslateAnimation f79775o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private ArrayList<Pair<Integer, Long>> f79776p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public b f79777q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/widget/TPDanceProgressBar$a;", "", "", "BACKGROUND_COLOR", "I", "PROGRESS_COLOR", "PROGRESS_MAX_DEFAULT", "PROGRESS_VARIANT_COLOR", "SPEED_DURATION_DEFAULT", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/tpm5/widget/TPDanceProgressBar$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPDanceProgressBar f79778a;

        b(TPDanceProgressBar tPDanceProgressBar) {
            this.f79778a = tPDanceProgressBar;
        }

        public void onAnimationEnd(@Nullable Animation animation) {
            boolean z10 = false;
            this.f79778a.f79772l = false;
            b a10 = this.f79778a.f79777q;
            if (a10 != null) {
                int c10 = (int) this.f79778a.f79765e;
                if (((int) this.f79778a.f79765e) == this.f79778a.f79771k) {
                    z10 = true;
                }
                a10.a(c10, z10);
            }
            this.f79778a.w();
        }

        public void onAnimationRepeat(@Nullable Animation animation) {
        }

        public void onAnimationStart(@Nullable Animation animation) {
            this.f79778a.f79774n = System.currentTimeMillis();
            boolean z10 = true;
            this.f79778a.f79772l = true;
            if (animation == null || animation.getDuration() != 0) {
                z10 = false;
            }
            if (z10) {
                onAnimationEnd(animation);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDanceProgressBar(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDanceProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDanceProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f79770j = 100;
        this.f79771k = 100;
        this.f79776p = new ArrayList<>();
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        int[] iArr = d.t.TPDanceProgressBar;
        f0.o(iArr, "TPDanceProgressBar");
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, d.s.Widget_Mesh_TPDanceProgressBar);
        f0.o(obtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        ViewCompat.z1(this, getContext(), iArr, attributeSet, obtainStyledAttributes, i10, 0);
        this.f79765e = (double) obtainStyledAttributes.getInt(2, 0);
        this.f79764d = obtainStyledAttributes.getResourceId(4, 0);
        this.f79761a = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f79762b = obtainStyledAttributes.getDimension(3, 0.0f);
        this.f79763c = obtainStyledAttributes.getResourceId(0, 0);
        this.f79769i = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f79770j = obtainStyledAttributes.getInt(7, 100);
        this.f79771k = obtainStyledAttributes.getInt(6, 100);
        obtainStyledAttributes.recycle();
        setClipToOutline(true);
        this.f79775o = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
        Context context3 = getContext();
        f0.o(context3, "getContext()");
        l(context3);
        o();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPDanceProgressBar(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R.attr.danceProgressBarStyle : i10);
    }

    private final int getProgressVariantColor() {
        Object evaluate = new ArgbEvaluator().evaluate(0.4f, Integer.valueOf(getProgressColor()), Integer.valueOf(getSurfaceColor()));
        f0.n(evaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) evaluate).intValue();
    }

    private final int getSurfaceColor() {
        return ContextCompat.getColor(getContext(), R.color.tpds_color_on_primary);
    }

    private final Drawable i() {
        int[] iArr = {getBackgroundColor(), ContextCompat.getColor(getContext(), R.color.progress_background_color_variant)};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setShape(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColors(iArr);
        gradientDrawable.setCornerRadius(0.0f);
        return gradientDrawable;
    }

    private final Animation j(int i10, int i11, long j10) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) i10, (float) i11);
        translateAnimation.setDuration(j10);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(2);
        translateAnimation.setFillAfter(true);
        translateAnimation.setInterpolator(new LinearInterpolator());
        return translateAnimation;
    }

    private final Drawable k(int i10) {
        n m10 = new n().v().q(0, 1000.0f).m();
        f0.o(m10, "ShapeAppearanceModel()\n …00f)\n            .build()");
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(m10);
        materialShapeDrawable.o0(ColorStateList.valueOf(i10));
        return materialShapeDrawable;
    }

    private final void l(Context context) {
        Context context2 = context;
        FrameLayout frameLayout = new FrameLayout(context2);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(getSurfaceColor());
        View view = new View(context2);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setTag(0);
        frameLayout.addView(view);
        int i10 = (int) this.f79761a;
        int i11 = i10 / 2;
        int i12 = i10 - 1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i12);
        layoutParams.setMarginStart(i11);
        View view2 = new View(context2);
        view2.setTag(1);
        view2.startAnimation(j(this.f79769i - i12, 0, 800));
        frameLayout.addView(view2, layoutParams);
        int i13 = (i10 * 3) / 4;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i13, i13);
        layoutParams2.setMarginStart(i11 + i13);
        View view3 = new View(context2);
        view3.setTag(2);
        view3.startAnimation(j(i11, (this.f79769i - i13) - i11, 700));
        frameLayout.addView(view3, layoutParams2);
        int i14 = (i10 * 4) / 5;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i14, i14);
        int i15 = i11 + i10;
        int i16 = i15 + i11;
        layoutParams3.setMarginStart(i16);
        View view4 = new View(context2);
        view4.setTag(1);
        view4.startAnimation(j(i11, (this.f79769i - i14) - i11, 1200));
        frameLayout.addView(view4, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i11, i11);
        layoutParams4.setMarginStart(i16 + i10);
        View view5 = new View(context2);
        view5.setTag(1);
        view5.startAnimation(j((this.f79769i - i11) - 2, 0, 600));
        frameLayout.addView(view5, layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(i13, i13);
        int i17 = i15 + i10 + i10;
        layoutParams5.setMarginStart(i17);
        View view6 = new View(context2);
        view6.setTag(2);
        view6.startAnimation(j(this.f79769i - i13, 0, 800));
        frameLayout.addView(view6, layoutParams5);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i11, i11);
        int i18 = i17 + i10;
        layoutParams6.setMarginStart(i18);
        View view7 = new View(context2);
        view7.setTag(2);
        view7.startAnimation(j((this.f79769i * 3) / 4, 0, 650));
        frameLayout.addView(view7, layoutParams6);
        int i19 = i10 / 3;
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(i19, i19);
        layoutParams7.setMarginStart(i18 + i11);
        View view8 = new View(context2);
        view8.setTag(2);
        int i20 = this.f79769i;
        int i21 = i20 - (i20 / 4);
        view8.startAnimation(j(i21, i21 / 2, 750));
        frameLayout.addView(view8, layoutParams7);
        addView(frameLayout);
    }

    private final Drawable m() {
        int progressColor = getProgressColor();
        Object evaluate = new ArgbEvaluator().evaluate(0.6f, Integer.valueOf(progressColor), Integer.valueOf(getSurfaceColor()));
        f0.n(evaluate, "null cannot be cast to non-null type kotlin.Int");
        int[] iArr = {progressColor, ((Integer) evaluate).intValue()};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setShape(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColors(iArr);
        gradientDrawable.setCornerRadius(this.f79762b);
        return gradientDrawable;
    }

    private final void n(int i10, Long l10) {
        double s10 = s(false);
        this.f79766f = s10;
        double d10 = (double) i10;
        this.f79765e = d10;
        v(l10 != null ? l10.longValue() : (long) (Math.abs(d10 - s10) * ((double) this.f79770j)));
    }

    private final void o() {
        int progressVariantColor;
        Drawable k10;
        setBackground(m());
        View childAt = getChildAt(0);
        if (childAt instanceof FrameLayout) {
            for (View next : ViewGroupKt.e((ViewGroup) childAt)) {
                Object tag = next.getTag();
                if (f0.g(tag, 0)) {
                    k10 = i();
                } else {
                    if (f0.g(tag, 1)) {
                        progressVariantColor = getProgressColor();
                    } else if (f0.g(tag, 2)) {
                        progressVariantColor = getProgressVariantColor();
                    }
                    k10 = k(progressVariantColor);
                }
                next.setBackground(k10);
            }
        }
    }

    private final double s(boolean z10) {
        if (!p()) {
            return this.f79765e;
        }
        double d10 = this.f79765e;
        double currentTimeMillis = ((double) (System.currentTimeMillis() - this.f79774n)) / ((double) this.f79775o.getDuration());
        double d11 = this.f79765e;
        double d12 = this.f79766f;
        double d13 = ((d11 - d12) * currentTimeMillis) + d12;
        this.f79765e = d13;
        int i10 = this.f79771k;
        if (d13 > ((double) i10)) {
            this.f79765e = (double) i10;
        }
        this.f79767g = ((((double) getWidth()) * this.f79765e) * ((double) 1.0f)) / ((double) this.f79771k);
        if (z10) {
            this.f79776p.add(0, new Pair(Integer.valueOf((int) d10), Long.valueOf((long) (((double) this.f79775o.getDuration()) * (((double) 1) - currentTimeMillis)))));
        }
        v(0);
        return this.f79765e;
    }

    private final void v(long j10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.f79768h = this.f79767g;
            this.f79767g = ((((double) getWidth()) * this.f79765e) * ((double) 1.0f)) / ((double) this.f79771k);
            TranslateAnimation translateAnimation = new TranslateAnimation((float) this.f79768h, (float) this.f79767g, 0.0f, 0.0f);
            this.f79775o = translateAnimation;
            translateAnimation.setDuration(j10);
            this.f79775o.setRepeatCount(0);
            this.f79775o.setInterpolator(new LinearInterpolator());
            this.f79775o.setFillAfter(true);
            this.f79775o.setAnimationListener(new b(this));
            childAt.startAnimation(this.f79775o);
        }
    }

    /* access modifiers changed from: private */
    public final void w() {
        if (this.f79776p.size() > 0 && !this.f79773m) {
            Pair<Integer, Long> pair = this.f79776p.get(0);
            f0.o(pair, "mWaitingProgressTask[0]");
            Pair pair2 = pair;
            this.f79776p.remove(0);
            this.f79766f = this.f79765e;
            this.f79765e = (double) ((Number) pair2.getFirst()).intValue();
            v(((Number) pair2.getSecond()).longValue());
        }
    }

    public final void g(int i10, long j10) {
        this.f79776p.add(new Pair(Integer.valueOf(i10), Long.valueOf(j10)));
    }

    public final int getBackgroundColor() {
        return ContextCompat.getColor(getContext(), this.f79763c);
    }

    public final int getProgress() {
        if (!p()) {
            return (int) this.f79765e;
        }
        double currentTimeMillis = ((double) (System.currentTimeMillis() - this.f79774n)) / ((double) this.f79775o.getDuration());
        double d10 = this.f79765e;
        double d11 = this.f79766f;
        double d12 = ((d10 - d11) * currentTimeMillis) + d11;
        int i10 = this.f79771k;
        return d12 >= ((double) i10) ? i10 : (int) d12;
    }

    public final int getProgressColor() {
        return ContextCompat.getColor(getContext(), this.f79764d);
    }

    public final int getProgressMaxValue() {
        return this.f79771k;
    }

    public final int getProgressSpeedDuration() {
        return this.f79770j;
    }

    public final void h() {
        this.f79776p.clear();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f79774n != 0 && p()) {
            long duration = this.f79775o.getDuration() - (System.currentTimeMillis() - this.f79774n);
            if (duration >= 0) {
                u((int) this.f79765e, Long.valueOf(duration), true);
            }
        }
    }

    public final boolean p() {
        return this.f79772l;
    }

    public final void q() {
        h();
        u(0, 0L, true);
    }

    public final void r() {
        this.f79773m = false;
        if (!p()) {
            w();
        }
    }

    public final void setDanceProgressListener(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f79777q = bVar;
    }

    public final void setProgressMaxValue(int i10) {
        this.f79771k = i10;
    }

    public final void setProgressSpeedDuration(int i10) {
        this.f79770j = i10;
    }

    public final int t() {
        this.f79773m = true;
        return (int) (p() ? s(true) : this.f79765e);
    }

    public final void u(int i10, @Nullable Long l10, boolean z10) {
        if (i10 <= this.f79771k) {
            if (!p()) {
                double d10 = this.f79765e;
                this.f79766f = d10;
                double d11 = (double) i10;
                this.f79765e = d11;
                v(l10 != null ? l10.longValue() : (long) (Math.abs(d11 - d10) * ((double) this.f79770j)));
            } else if (z10) {
                n(i10, l10);
            } else {
                this.f79776p.add(new Pair(Integer.valueOf(i10), Long.valueOf(l10 != null ? l10.longValue() : (long) (Math.abs(this.f79765e - ((double) i10)) * ((double) this.f79770j)))));
            }
        }
    }
}
