package com.skydoves.progressview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\r\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002º\u0001B\u0015\b\u0016\u0012\b\u0010´\u0001\u001a\u00030³\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001B\u001d\b\u0016\u0012\b\u0010´\u0001\u001a\u00030³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0006\bµ\u0001\u0010·\u0001B&\b\u0016\u0012\b\u0010´\u0001\u001a\u00030³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0007\u0010¸\u0001\u001a\u00020\u0004¢\u0006\u0006\bµ\u0001\u0010¹\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0002J\u0012\u0010\u0018\u001a\u00020\u00102\b\b\u0001\u0010\u0017\u001a\u00020\u0010H\u0002J\u0012\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0002J\u0012\u0010\u001a\u001a\u00020\u00102\b\b\u0001\u0010\u0017\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u0006H\u0014J(\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0014J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0014J\u0006\u0010(\u001a\u00020\u0006J\u0006\u0010*\u001a\u00020)J\u0006\u0010+\u001a\u00020)J\u000e\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,J\u001a\u0010.\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060/J\u000e\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201J\u001a\u00103\u001a\u00020\u00062\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00060/J\u000e\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204R\u0017\u00108\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010=\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010H\u001a\u00020)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bH\u0010J\"\u0004\bK\u0010LR\"\u0010\u001b\u001a\u00020)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010I\u001a\u0004\bM\u0010J\"\u0004\bN\u0010LR\"\u0010O\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR\u0016\u0010Y\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010PR*\u0010Z\u001a\u00020)2\u0006\u0010U\u001a\u00020)8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bZ\u0010I\u001a\u0004\b[\u0010J\"\u0004\b\\\u0010LR*\u0010]\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b]\u0010P\u001a\u0004\b^\u0010R\"\u0004\b_\u0010TR\"\u0010a\u001a\u00020`8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010h\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR*\u0010o\u001a\u00020n2\u0006\u0010U\u001a\u00020n8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR*\u0010u\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR*\u0010{\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0012\n\u0004\b{\u0010P\u001a\u0004\b|\u0010R\"\u0004\b}\u0010TR+\u0010~\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0013\n\u0004\b~\u0010v\u001a\u0004\b\u0010x\"\u0005\b\u0001\u0010zR.\u0010\u0001\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010x\"\u0005\b\u0001\u0010zR7\u0010\u0001\u001a\u0005\u0018\u00010\u00012\t\u0010U\u001a\u0005\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010P\u001a\u0005\b\u0001\u0010R\"\u0005\b\u0001\u0010TR.\u0010\u0001\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010x\"\u0005\b\u0001\u0010zR.\u0010\u0001\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010x\"\u0005\b\u0001\u0010zR.\u0010\u0001\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010x\"\u0005\b\u0001\u0010zR7\u0010\u0001\u001a\u0005\u0018\u00010\u00012\t\u0010U\u001a\u0005\u0018\u00010\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R3\u0010\u0001\u001a\u00030\u00012\u0007\u0010U\u001a\u00030\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R5\u0010¥\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010U\u001a\u0004\u0018\u00010\u00048\u0006@FX\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R.\u0010«\u0001\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00108\u0006@FX\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010P\u001a\u0005\b¬\u0001\u0010R\"\u0005\b­\u0001\u0010TR\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b-\u0010®\u0001R\u0019\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b2\u0010¯\u0001R\u0018\u0010±\u0001\u001a\u00030°\u00018\u0002X\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001¨\u0006»\u0001"}, d2 = {"Lcom/skydoves/progressview/ProgressView;", "Landroid/widget/FrameLayout;", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "Lkotlin/d1;", "getAttrs", "Landroid/content/res/TypedArray;", "a", "setTypeArray", "updateProgressView", "updateBackground", "updateOrientation", "updateHighlightView", "updateLabel", "", "position", "Lkotlin/Function0;", "action", "setLabelViewPosition", "progressValue", "getProgressSize", "progressRange", "getPreviousMergedProgressSize", "getLabelPosition", "getPreviousMergedLabelPosition", "autoAnimate", "Landroid/view/View;", "view", "getViewSize", "onFinishInflate", "w", "h", "oldw", "oldh", "onSizeChanged", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "progressAnimate", "", "isVertical", "isProgressedMax", "Lcom/skydoves/progressview/OnProgressChangeListener;", "onProgressChangeListener", "setOnProgressChangeListener", "Lkotlin/Function1;", "block", "Lcom/skydoves/progressview/OnProgressClickListener;", "onProgressClickListener", "setOnProgressClickListener", "Lcom/skydoves/progressview/TextForm;", "textForm", "applyTextForm", "Landroid/widget/TextView;", "labelView", "Landroid/widget/TextView;", "getLabelView", "()Landroid/widget/TextView;", "Lcom/skydoves/progressview/HighlightView;", "highlightView", "Lcom/skydoves/progressview/HighlightView;", "getHighlightView", "()Lcom/skydoves/progressview/HighlightView;", "", "duration", "J", "getDuration", "()J", "setDuration", "(J)V", "isAnimating", "Z", "()Z", "setAnimating", "(Z)V", "getAutoAnimate", "setAutoAnimate", "min", "F", "getMin", "()F", "setMin", "(F)V", "value", "max", "getMax", "setMax", "previousProgress", "progressFromPrevious", "getProgressFromPrevious", "setProgressFromPrevious", "progress", "getProgress", "setProgress", "Lcom/skydoves/progressview/ProgressViewAnimation;", "progressAnimation", "Lcom/skydoves/progressview/ProgressViewAnimation;", "getProgressAnimation", "()Lcom/skydoves/progressview/ProgressViewAnimation;", "setProgressAnimation", "(Lcom/skydoves/progressview/ProgressViewAnimation;)V", "Landroid/view/animation/Interpolator;", "interpolator", "Landroid/view/animation/Interpolator;", "getInterpolator", "()Landroid/view/animation/Interpolator;", "setInterpolator", "(Landroid/view/animation/Interpolator;)V", "Lcom/skydoves/progressview/ProgressViewOrientation;", "orientation", "Lcom/skydoves/progressview/ProgressViewOrientation;", "getOrientation", "()Lcom/skydoves/progressview/ProgressViewOrientation;", "setOrientation", "(Lcom/skydoves/progressview/ProgressViewOrientation;)V", "colorBackground", "I", "getColorBackground", "()I", "setColorBackground", "(I)V", "radius", "getRadius", "setRadius", "borderColor", "getBorderColor", "setBorderColor", "borderWidth", "getBorderWidth", "setBorderWidth", "", "labelText", "Ljava/lang/CharSequence;", "getLabelText", "()Ljava/lang/CharSequence;", "setLabelText", "(Ljava/lang/CharSequence;)V", "labelSize", "getLabelSize", "setLabelSize", "labelColorInner", "getLabelColorInner", "setLabelColorInner", "labelColorOuter", "getLabelColorOuter", "setLabelColorOuter", "labelTypeface", "getLabelTypeface", "setLabelTypeface", "Landroid/graphics/Typeface;", "labelTypefaceObject", "Landroid/graphics/Typeface;", "getLabelTypefaceObject", "()Landroid/graphics/Typeface;", "setLabelTypefaceObject", "(Landroid/graphics/Typeface;)V", "Lcom/skydoves/progressview/ProgressLabelConstraints;", "labelConstraints", "Lcom/skydoves/progressview/ProgressLabelConstraints;", "getLabelConstraints", "()Lcom/skydoves/progressview/ProgressLabelConstraints;", "setLabelConstraints", "(Lcom/skydoves/progressview/ProgressLabelConstraints;)V", "labelGravity", "Ljava/lang/Integer;", "getLabelGravity", "()Ljava/lang/Integer;", "setLabelGravity", "(Ljava/lang/Integer;)V", "labelSpace", "getLabelSpace", "setLabelSpace", "Lcom/skydoves/progressview/OnProgressChangeListener;", "Lcom/skydoves/progressview/OnProgressClickListener;", "Landroid/graphics/Path;", "path", "Landroid/graphics/Path;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Builder", "progressview_release"}, k = 1, mv = {1, 4, 0})
public final class ProgressView extends FrameLayout {
    private boolean autoAnimate;
    @ColorInt
    private int borderColor;
    @Px
    private int borderWidth;
    @ColorInt
    private int colorBackground;
    private long duration;
    @NotNull
    private final HighlightView highlightView;
    @Nullable
    private Interpolator interpolator;
    private boolean isAnimating;
    @ColorInt
    private int labelColorInner;
    @ColorInt
    private int labelColorOuter;
    @NotNull
    private ProgressLabelConstraints labelConstraints;
    @Nullable
    private Integer labelGravity;
    @Px
    private float labelSize;
    @Px
    private float labelSpace;
    @Nullable
    private CharSequence labelText;
    private int labelTypeface;
    @Nullable
    private Typeface labelTypefaceObject;
    @NotNull
    private final TextView labelView;
    private float max;
    private float min;
    /* access modifiers changed from: private */
    public OnProgressChangeListener onProgressChangeListener;
    /* access modifiers changed from: private */
    public OnProgressClickListener onProgressClickListener;
    @NotNull
    private ProgressViewOrientation orientation;
    private final Path path;
    private float previousProgress;
    private float progress;
    @NotNull
    private ProgressViewAnimation progressAnimation;
    private boolean progressFromPrevious;
    @Px
    private float radius;

    @ProgressViewDSL
    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u001a\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fJ\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\fJ\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001dJ\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\fJ\u0010\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u0010\u0010!\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\"\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u0010\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\fJ\u0010\u0010$\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\nJ\u0010\u0010&\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0002J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020'J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020+J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-J\u000e\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020/J\u001a\u0010(\u001a\u00020\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020201J\u001a\u0010.\u001a\u00020\u00002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020201J\u0006\u00105\u001a\u000204R\u0014\u00106\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006<"}, d2 = {"Lcom/skydoves/progressview/ProgressView$Builder;", "", "", "width", "height", "setSize", "value", "setHeight", "", "setDuration", "", "setAutoAnimate", "", "setMin", "setMax", "setProgress", "Lcom/skydoves/progressview/ProgressViewOrientation;", "setOrientation", "setColorBackground", "setRadius", "", "setLabelText", "setLabelSize", "setLabelSpace", "setLabelColorInner", "setLabelColorOuter", "setLabelTypeface", "Landroid/graphics/Typeface;", "setLabelGravity", "Lcom/skydoves/progressview/ProgressLabelConstraints;", "setLabelConstraints", "setProgressbarAlpha", "setProgressbarColor", "setProgressbarColorGradientStart", "setProgressbarColorGradientEnd", "setProgressbarRadius", "setHighlightColor", "setHighlighting", "setHighlightThickness", "Lcom/skydoves/progressview/OnProgressChangeListener;", "setOnProgressChangeListener", "Lcom/skydoves/progressview/ProgressViewAnimation;", "setProgressViewAnimation", "Landroid/view/animation/Interpolator;", "setInterpolator", "Lcom/skydoves/progressview/OnProgressClickListener;", "setOnProgressClickListener", "Lcom/skydoves/progressview/TextForm;", "setTextForm", "Lkotlin/Function1;", "Lkotlin/d1;", "block", "Lcom/skydoves/progressview/ProgressView;", "build", "progressView", "Lcom/skydoves/progressview/ProgressView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "progressview_release"}, k = 1, mv = {1, 4, 0})
    public static final class Builder {
        private final ProgressView progressView;

        public Builder(@NotNull Context context) {
            f0.q(context, "context");
            this.progressView = new ProgressView(context);
        }

        @NotNull
        public final ProgressView build() {
            return this.progressView;
        }

        @NotNull
        public final Builder setAutoAnimate(boolean z10) {
            this.progressView.setAutoAnimate(z10);
            return this;
        }

        @NotNull
        public final Builder setColorBackground(@ColorInt int i10) {
            this.progressView.setColorBackground(i10);
            return this;
        }

        @NotNull
        public final Builder setDuration(long j10) {
            this.progressView.setDuration(j10);
            return this;
        }

        @NotNull
        public final Builder setHeight(@Px int i10) {
            this.progressView.getLayoutParams().height = i10;
            return this;
        }

        @NotNull
        public final Builder setHighlightColor(@ColorInt int i10) {
            this.progressView.getHighlightView().setHighlightColor(i10);
            return this;
        }

        @NotNull
        public final Builder setHighlightThickness(@Px int i10) {
            this.progressView.getHighlightView().setHighlightThickness(i10);
            return this;
        }

        @NotNull
        public final Builder setHighlighting(boolean z10) {
            this.progressView.getHighlightView().setHighlighting(z10);
            return this;
        }

        @NotNull
        public final Builder setInterpolator(@NotNull Interpolator interpolator) {
            f0.q(interpolator, "value");
            this.progressView.setInterpolator(interpolator);
            return this;
        }

        @NotNull
        public final Builder setLabelColorInner(@ColorInt int i10) {
            this.progressView.setLabelColorInner(i10);
            return this;
        }

        @NotNull
        public final Builder setLabelColorOuter(@ColorInt int i10) {
            this.progressView.setLabelColorOuter(i10);
            return this;
        }

        @NotNull
        public final Builder setLabelConstraints(@NotNull ProgressLabelConstraints progressLabelConstraints) {
            f0.q(progressLabelConstraints, "value");
            this.progressView.setLabelConstraints(progressLabelConstraints);
            return this;
        }

        @NotNull
        public final Builder setLabelGravity(int i10) {
            this.progressView.setLabelGravity(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder setLabelSize(float f10) {
            ProgressView progressView2 = this.progressView;
            progressView2.setLabelSize(ViewExtensionKt.sp2Px(progressView2, f10));
            return this;
        }

        @NotNull
        public final Builder setLabelSpace(@Px float f10) {
            this.progressView.setLabelSpace(f10);
            return this;
        }

        @NotNull
        public final Builder setLabelText(@NotNull CharSequence charSequence) {
            f0.q(charSequence, "value");
            this.progressView.setLabelText(charSequence);
            return this;
        }

        @NotNull
        public final Builder setLabelTypeface(int i10) {
            this.progressView.setLabelTypeface(i10);
            return this;
        }

        @NotNull
        public final Builder setLabelTypeface(@NotNull Typeface typeface) {
            f0.q(typeface, "value");
            this.progressView.setLabelTypefaceObject(typeface);
            return this;
        }

        @NotNull
        public final Builder setMax(float f10) {
            this.progressView.setMax(f10);
            return this;
        }

        @NotNull
        public final Builder setMin(float f10) {
            this.progressView.setMin(f10);
            return this;
        }

        @NotNull
        public final Builder setOnProgressChangeListener(@NotNull OnProgressChangeListener onProgressChangeListener) {
            f0.q(onProgressChangeListener, "value");
            this.progressView.onProgressChangeListener = onProgressChangeListener;
            return this;
        }

        @NotNull
        public final Builder setOnProgressChangeListener(@NotNull l<? super Float, d1> lVar) {
            f0.q(lVar, "block");
            this.progressView.onProgressChangeListener = new ProgressView$Builder$setOnProgressChangeListener$$inlined$apply$lambda$1(lVar);
            return this;
        }

        @NotNull
        public final Builder setOnProgressClickListener(@NotNull OnProgressClickListener onProgressClickListener) {
            f0.q(onProgressClickListener, "value");
            this.progressView.onProgressClickListener = onProgressClickListener;
            return this;
        }

        @NotNull
        public final Builder setOnProgressClickListener(@NotNull l<? super Boolean, d1> lVar) {
            f0.q(lVar, "block");
            this.progressView.onProgressClickListener = new ProgressView$Builder$setOnProgressClickListener$$inlined$apply$lambda$1(lVar);
            return this;
        }

        @NotNull
        public final Builder setOrientation(@NotNull ProgressViewOrientation progressViewOrientation) {
            f0.q(progressViewOrientation, "value");
            this.progressView.setOrientation(progressViewOrientation);
            return this;
        }

        @NotNull
        public final Builder setProgress(float f10) {
            this.progressView.setProgress(f10);
            return this;
        }

        @NotNull
        public final Builder setProgressViewAnimation(@NotNull ProgressViewAnimation progressViewAnimation) {
            f0.q(progressViewAnimation, "value");
            this.progressView.setProgressAnimation(progressViewAnimation);
            return this;
        }

        @NotNull
        public final Builder setProgressbarAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
            this.progressView.getHighlightView().setAlpha(f10);
            return this;
        }

        @NotNull
        public final Builder setProgressbarColor(@ColorInt int i10) {
            this.progressView.getHighlightView().setColor(i10);
            return this;
        }

        @NotNull
        public final Builder setProgressbarColorGradientEnd(@ColorInt int i10) {
            this.progressView.getHighlightView().setColorGradientEnd(i10);
            return this;
        }

        @NotNull
        public final Builder setProgressbarColorGradientStart(@ColorInt int i10) {
            this.progressView.getHighlightView().setColorGradientStart(i10);
            return this;
        }

        @NotNull
        public final Builder setProgressbarRadius(@Px float f10) {
            this.progressView.getHighlightView().setRadius(f10);
            return this;
        }

        @NotNull
        public final Builder setRadius(@Px float f10) {
            this.progressView.setRadius(f10);
            return this;
        }

        @NotNull
        public final Builder setSize(@Px int i10, @Px int i11) {
            this.progressView.setLayoutParams(new FrameLayout.LayoutParams(ViewExtensionKt.dp2Px(this.progressView, i10), ViewExtensionKt.dp2Px(this.progressView, i11)));
            return this;
        }

        @NotNull
        public final Builder setTextForm(@NotNull TextForm textForm) {
            f0.q(textForm, "value");
            TextViewExtensionKt.applyTextForm(this.progressView.getLabelView(), textForm);
            return this;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressView(@NotNull Context context) {
        super(context);
        f0.q(context, "context");
        this.labelView = new TextView(getContext());
        Context context2 = getContext();
        f0.h(context2, "context");
        this.highlightView = new HighlightView(context2, (AttributeSet) null, 2, (u) null);
        this.duration = 1000;
        this.autoAnimate = true;
        this.max = 100.0f;
        this.progressAnimation = ProgressViewAnimation.NORMAL;
        this.orientation = ProgressViewOrientation.HORIZONTAL;
        this.colorBackground = -1;
        this.radius = (float) ViewExtensionKt.dp2Px(this, 5);
        this.borderColor = this.colorBackground;
        this.borderWidth = ViewExtensionKt.dp2Px(this, 0);
        this.labelText = "";
        this.labelSize = 12.0f;
        this.labelColorInner = -1;
        this.labelColorOuter = -16777216;
        this.labelConstraints = ProgressLabelConstraints.ALIGN_PROGRESS;
        this.labelSpace = (float) ViewExtensionKt.dp2Px(this, 8);
        this.path = new Path();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ProgressView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f0.q(context, "context");
        f0.q(attributeSet, "attributeSet");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProgressView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.q(context, "context");
        f0.q(attributeSet, "attributeSet");
        this.labelView = new TextView(getContext());
        Context context2 = getContext();
        f0.h(context2, "context");
        this.highlightView = new HighlightView(context2, (AttributeSet) null, 2, (u) null);
        this.duration = 1000;
        this.autoAnimate = true;
        this.max = 100.0f;
        this.progressAnimation = ProgressViewAnimation.NORMAL;
        this.orientation = ProgressViewOrientation.HORIZONTAL;
        this.colorBackground = -1;
        this.radius = (float) ViewExtensionKt.dp2Px(this, 5);
        this.borderColor = this.colorBackground;
        this.borderWidth = ViewExtensionKt.dp2Px(this, 0);
        this.labelText = "";
        this.labelSize = 12.0f;
        this.labelColorInner = -1;
        this.labelColorOuter = -16777216;
        this.labelConstraints = ProgressLabelConstraints.ALIGN_PROGRESS;
        this.labelSpace = (float) ViewExtensionKt.dp2Px(this, 8);
        this.path = new Path();
        getAttrs(attributeSet, i10);
    }

    /* access modifiers changed from: private */
    public final void autoAnimate() {
        if (this.autoAnimate) {
            progressAnimate();
        }
    }

    private final void getAttrs(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ProgressView, i10, 0);
        try {
            f0.h(obtainStyledAttributes, "typedArray");
            setTypeArray(obtainStyledAttributes);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private final float getLabelPosition(float f10) {
        int i10 = ((((float) this.labelView.getWidth()) + this.labelSpace) > getProgressSize(f10) ? 1 : ((((float) this.labelView.getWidth()) + this.labelSpace) == getProgressSize(f10) ? 0 : -1));
        float progressSize = getProgressSize(f10);
        return i10 < 0 ? (progressSize - ((float) this.labelView.getWidth())) - this.labelSpace : progressSize + this.labelSpace;
    }

    static /* synthetic */ float getLabelPosition$default(ProgressView progressView, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = progressView.progress;
        }
        return progressView.getLabelPosition(f10);
    }

    /* access modifiers changed from: private */
    public final float getPreviousMergedLabelPosition(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return getLabelPosition(this.previousProgress) + (getLabelPosition$default(this, 0.0f, 1, (Object) null) * f10) <= getLabelPosition$default(this, 0.0f, 1, (Object) null) ? getLabelPosition(this.previousProgress) + (getLabelPosition$default(this, 0.0f, 1, (Object) null) * f10) : getLabelPosition$default(this, 0.0f, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public final float getPreviousMergedProgressSize(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return getProgressSize(this.previousProgress) + (getProgressSize$default(this, 0.0f, 1, (Object) null) * f10) <= getProgressSize$default(this, 0.0f, 1, (Object) null) ? getProgressSize(this.previousProgress) + (getProgressSize$default(this, 0.0f, 1, (Object) null) * f10) : getProgressSize$default(this, 0.0f, 1, (Object) null);
    }

    private final float getProgressSize(float f10) {
        return (((float) getViewSize(this)) / this.max) * f10;
    }

    static /* synthetic */ float getProgressSize$default(ProgressView progressView, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = progressView.progress;
        }
        return progressView.getProgressSize(f10);
    }

    private final int getViewSize(View view) {
        return isVertical() ? view.getHeight() : view.getWidth();
    }

    /* access modifiers changed from: private */
    public final void setLabelViewPosition(float f10, a<d1> aVar) {
        if (this.labelConstraints == ProgressLabelConstraints.ALIGN_PROGRESS) {
            aVar.invoke();
            if (isVertical()) {
                this.labelView.setY(f10);
            } else {
                this.labelView.setX(f10);
            }
        }
    }

    static /* synthetic */ void setLabelViewPosition$default(ProgressView progressView, float f10, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = ProgressView$setLabelViewPosition$1.INSTANCE;
        }
        progressView.setLabelViewPosition(f10, aVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a9, code lost:
        if (r0 == r3.getValue()) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void setTypeArray(android.content.res.TypedArray r6) {
        /*
            r5 = this;
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelText
            java.lang.String r0 = r6.getString(r0)
            r5.setLabelText(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelSize
            float r1 = r5.labelSize
            float r0 = r6.getDimension(r0, r1)
            float r0 = com.skydoves.progressview.ViewExtensionKt.px2Sp(r5, r0)
            r5.setLabelSize(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelSpace
            float r1 = r5.labelSpace
            float r0 = r6.getDimension(r0, r1)
            r5.setLabelSpace(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelColorInner
            int r1 = r5.labelColorInner
            int r0 = r6.getColor(r0, r1)
            r5.setLabelColorInner(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelColorOuter
            int r1 = r5.labelColorOuter
            int r0 = r6.getColor(r0, r1)
            r5.setLabelColorOuter(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelTypeface
            r1 = 0
            int r0 = r6.getInt(r0, r1)
            r2 = 1
            if (r0 == r2) goto L_0x0048
            r3 = 2
            if (r0 == r3) goto L_0x0049
            r3 = r1
            goto L_0x0049
        L_0x0048:
            r3 = r2
        L_0x0049:
            r5.setLabelTypeface(r3)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_labelConstraints
            com.skydoves.progressview.ProgressLabelConstraints r3 = com.skydoves.progressview.ProgressLabelConstraints.ALIGN_PROGRESS
            int r4 = r3.ordinal()
            int r0 = r6.getInt(r0, r4)
            if (r0 == r2) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            com.skydoves.progressview.ProgressLabelConstraints r3 = com.skydoves.progressview.ProgressLabelConstraints.ALIGN_CONTAINER
        L_0x005d:
            r5.setLabelConstraints(r3)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_orientation
            com.skydoves.progressview.ProgressViewOrientation r3 = com.skydoves.progressview.ProgressViewOrientation.HORIZONTAL
            int r4 = r3.getValue()
            int r0 = r6.getInt(r0, r4)
            if (r0 == 0) goto L_0x0077
            if (r0 == r2) goto L_0x0071
            goto L_0x007a
        L_0x0071:
            com.skydoves.progressview.ProgressViewOrientation r0 = com.skydoves.progressview.ProgressViewOrientation.VERTICAL
            r5.setOrientation(r0)
            goto L_0x007a
        L_0x0077:
            r5.setOrientation(r3)
        L_0x007a:
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_animation
            com.skydoves.progressview.ProgressViewAnimation r3 = r5.progressAnimation
            int r3 = r3.getValue()
            int r0 = r6.getInt(r0, r3)
            com.skydoves.progressview.ProgressViewAnimation r3 = com.skydoves.progressview.ProgressViewAnimation.NORMAL
            int r4 = r3.getValue()
            if (r0 != r4) goto L_0x0091
        L_0x008e:
            r5.progressAnimation = r3
            goto L_0x00ac
        L_0x0091:
            com.skydoves.progressview.ProgressViewAnimation r3 = com.skydoves.progressview.ProgressViewAnimation.BOUNCE
            int r4 = r3.getValue()
            if (r0 != r4) goto L_0x009a
            goto L_0x008e
        L_0x009a:
            com.skydoves.progressview.ProgressViewAnimation r3 = com.skydoves.progressview.ProgressViewAnimation.DECELERATE
            int r4 = r3.getValue()
            if (r0 != r4) goto L_0x00a3
            goto L_0x008e
        L_0x00a3:
            com.skydoves.progressview.ProgressViewAnimation r3 = com.skydoves.progressview.ProgressViewAnimation.ACCELERATEDECELERATE
            int r4 = r3.getValue()
            if (r0 != r4) goto L_0x00ac
            goto L_0x008e
        L_0x00ac:
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_min
            float r3 = r5.min
            float r0 = r6.getFloat(r0, r3)
            r5.min = r0
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_max
            float r3 = r5.max
            float r0 = r6.getFloat(r0, r3)
            r5.setMax(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_progress
            float r3 = r5.progress
            float r0 = r6.getFloat(r0, r3)
            r5.setProgress(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_radius
            float r3 = r5.radius
            float r0 = r6.getDimension(r0, r3)
            r5.setRadius(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_duration
            long r3 = r5.duration
            int r3 = (int) r3
            int r0 = r6.getInteger(r0, r3)
            long r3 = (long) r0
            r5.duration = r3
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_colorBackground
            int r3 = r5.colorBackground
            int r0 = r6.getColor(r0, r3)
            r5.setColorBackground(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_borderColor
            int r3 = r5.borderColor
            int r0 = r6.getColor(r0, r3)
            r5.setBorderColor(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_borderWidth
            int r3 = r5.borderWidth
            int r0 = r6.getDimensionPixelSize(r0, r3)
            r5.setBorderWidth(r0)
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_autoAnimate
            boolean r3 = r5.autoAnimate
            boolean r0 = r6.getBoolean(r0, r3)
            r5.autoAnimate = r0
            com.skydoves.progressview.HighlightView r0 = r5.highlightView
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_highlightAlpha
            float r4 = r0.getHighlightAlpha()
            float r3 = r6.getFloat(r3, r4)
            r0.setAlpha(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_colorProgress
            int r4 = r0.getColor()
            int r3 = r6.getColor(r3, r4)
            r0.setColor(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_colorGradientStart
            r4 = 65555(0x10013, float:9.1862E-41)
            int r3 = r6.getColor(r3, r4)
            r0.setColorGradientStart(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_colorGradientEnd
            int r3 = r6.getColor(r3, r4)
            r0.setColorGradientEnd(r3)
            float r3 = r5.radius
            r0.setRadius(r3)
            int r3 = r5.borderWidth
            r0.setPadding(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_highlightColor
            int r4 = r0.getHighlightColor()
            int r3 = r6.getColor(r3, r4)
            r0.setHighlightColor(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_highlightWidth
            int r4 = r0.getHighlightThickness()
            float r4 = (float) r4
            float r3 = r6.getDimension(r3, r4)
            int r3 = (int) r3
            r0.setHighlightThickness(r3)
            int r3 = com.skydoves.progressview.R.styleable.ProgressView_progressView_highlighting
            boolean r4 = r0.getHighlighting()
            r2 = r2 ^ r4
            boolean r2 = r6.getBoolean(r3, r2)
            if (r2 != 0) goto L_0x0175
            r0.setHighlightThickness(r1)
        L_0x0175:
            int r0 = com.skydoves.progressview.R.styleable.ProgressView_progressView_progressFromPrevious
            boolean r1 = r5.progressFromPrevious
            boolean r6 = r6.getBoolean(r0, r1)
            r5.setProgressFromPrevious(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.skydoves.progressview.ProgressView.setTypeArray(android.content.res.TypedArray):void");
    }

    private final void updateBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.radius);
        gradientDrawable.setColor(this.colorBackground);
        gradientDrawable.setStroke(this.borderWidth, this.borderColor);
        setBackground(gradientDrawable);
    }

    /* access modifiers changed from: private */
    public final void updateHighlightView() {
        int i10;
        int i11;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (this.max <= this.progress) {
            if (isVertical()) {
                i11 = getViewSize(this);
            } else {
                i10 = getViewSize(this);
                layoutParams.width = i10;
                this.highlightView.setLayoutParams(layoutParams);
                this.highlightView.updateHighlightView();
                removeView(this.highlightView);
                addView(this.highlightView);
            }
        } else if (isVertical()) {
            i11 = (int) getProgressSize$default(this, 0.0f, 1, (Object) null);
        } else {
            i10 = (int) getProgressSize$default(this, 0.0f, 1, (Object) null);
            layoutParams.width = i10;
            this.highlightView.setLayoutParams(layoutParams);
            this.highlightView.updateHighlightView();
            removeView(this.highlightView);
            addView(this.highlightView);
        }
        layoutParams.height = i11;
        this.highlightView.setLayoutParams(layoutParams);
        this.highlightView.updateHighlightView();
        removeView(this.highlightView);
        addView(this.highlightView);
    }

    /* access modifiers changed from: private */
    public final void updateLabel() {
        int i10;
        TextView textView;
        if (this.labelGravity != null) {
            this.labelView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            textView = this.labelView;
            Integer num = this.labelGravity;
            if (num != null) {
                i10 = num.intValue();
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else if (!isVertical()) {
            this.labelView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
            textView = this.labelView;
            i10 = 16;
        } else {
            this.labelView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView = this.labelView;
            i10 = 81;
        }
        textView.setGravity(i10);
        Context context = getContext();
        f0.h(context, "context");
        applyTextForm(TextFormKt.textForm(context, new ProgressView$updateLabel$1(this)));
        removeView(this.labelView);
        addView(this.labelView);
        post(new ProgressView$updateLabel$2(this));
    }

    private final void updateOrientation() {
        if (this.orientation == ProgressViewOrientation.VERTICAL) {
            setRotation(180.0f);
            this.labelView.setRotation(180.0f);
        }
    }

    private final void updateProgressView() {
        updateBackground();
        updateOrientation();
        post(new ProgressView$updateProgressView$1(this));
    }

    public final void applyTextForm(@NotNull TextForm textForm) {
        f0.q(textForm, "textForm");
        TextViewExtensionKt.applyTextForm(this.labelView, textForm);
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(@NotNull Canvas canvas) {
        f0.q(canvas, "canvas");
        canvas.clipPath(this.path);
        super.dispatchDraw(canvas);
    }

    public final boolean getAutoAnimate() {
        return this.autoAnimate;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final int getBorderWidth() {
        return this.borderWidth;
    }

    public final int getColorBackground() {
        return this.colorBackground;
    }

    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    public final HighlightView getHighlightView() {
        return this.highlightView;
    }

    @Nullable
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final int getLabelColorInner() {
        return this.labelColorInner;
    }

    public final int getLabelColorOuter() {
        return this.labelColorOuter;
    }

    @NotNull
    public final ProgressLabelConstraints getLabelConstraints() {
        return this.labelConstraints;
    }

    @Nullable
    public final Integer getLabelGravity() {
        return this.labelGravity;
    }

    public final float getLabelSize() {
        return this.labelSize;
    }

    public final float getLabelSpace() {
        return this.labelSpace;
    }

    @Nullable
    public final CharSequence getLabelText() {
        return this.labelText;
    }

    public final int getLabelTypeface() {
        return this.labelTypeface;
    }

    @Nullable
    public final Typeface getLabelTypefaceObject() {
        return this.labelTypefaceObject;
    }

    @NotNull
    public final TextView getLabelView() {
        return this.labelView;
    }

    public final float getMax() {
        return this.max;
    }

    public final float getMin() {
        return this.min;
    }

    @NotNull
    public final ProgressViewOrientation getOrientation() {
        return this.orientation;
    }

    public final float getProgress() {
        return this.progress;
    }

    @NotNull
    public final ProgressViewAnimation getProgressAnimation() {
        return this.progressAnimation;
    }

    public final boolean getProgressFromPrevious() {
        return this.progressFromPrevious;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    public final boolean isProgressedMax() {
        return this.progress == this.max;
    }

    public final boolean isVertical() {
        return this.orientation == ProgressViewOrientation.VERTICAL;
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        updateProgressView();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Path path2 = this.path;
        path2.reset();
        RectF rectF = new RectF(0.0f, 0.0f, (float) i10, (float) i11);
        float f10 = this.radius;
        path2.addRoundRect(rectF, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, Path.Direction.CCW);
    }

    public final void progressAnimate() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        Interpolator interpolator2 = this.interpolator;
        if (interpolator2 == null) {
            interpolator2 = this.progressAnimation.getInterpolator();
        }
        ofFloat.setInterpolator(interpolator2);
        ofFloat.setDuration(this.duration);
        ofFloat.addUpdateListener(new ProgressView$progressAnimate$$inlined$apply$lambda$1(this));
        AnimatorExtensionKt.doStartAndFinish(ofFloat, new ProgressView$progressAnimate$$inlined$apply$lambda$2(this), new ProgressView$progressAnimate$$inlined$apply$lambda$3(this));
        ofFloat.start();
    }

    public final void setAnimating(boolean z10) {
        this.isAnimating = z10;
    }

    public final void setAutoAnimate(boolean z10) {
        this.autoAnimate = z10;
    }

    public final void setBorderColor(int i10) {
        this.borderColor = i10;
        updateProgressView();
    }

    public final void setBorderWidth(int i10) {
        this.borderWidth = i10;
        updateProgressView();
    }

    public final void setColorBackground(int i10) {
        this.colorBackground = i10;
        updateProgressView();
    }

    public final void setDuration(long j10) {
        this.duration = j10;
    }

    public final void setInterpolator(@Nullable Interpolator interpolator2) {
        this.interpolator = interpolator2;
    }

    public final void setLabelColorInner(int i10) {
        this.labelColorInner = i10;
        updateProgressView();
    }

    public final void setLabelColorOuter(int i10) {
        this.labelColorOuter = i10;
        updateProgressView();
    }

    public final void setLabelConstraints(@NotNull ProgressLabelConstraints progressLabelConstraints) {
        f0.q(progressLabelConstraints, "value");
        this.labelConstraints = progressLabelConstraints;
        updateProgressView();
    }

    public final void setLabelGravity(@Nullable Integer num) {
        this.labelGravity = num;
        updateProgressView();
    }

    public final void setLabelSize(float f10) {
        this.labelSize = f10;
        updateProgressView();
    }

    public final void setLabelSpace(float f10) {
        this.labelSpace = f10;
        updateProgressView();
    }

    public final void setLabelText(@Nullable CharSequence charSequence) {
        this.labelText = charSequence;
        updateProgressView();
    }

    public final void setLabelTypeface(int i10) {
        this.labelTypeface = i10;
        updateProgressView();
    }

    public final void setLabelTypefaceObject(@Nullable Typeface typeface) {
        this.labelTypefaceObject = typeface;
        updateProgressView();
    }

    public final void setMax(float f10) {
        this.max = f10;
        updateProgressView();
    }

    public final void setMin(float f10) {
        this.min = f10;
    }

    public final void setOnProgressChangeListener(@NotNull OnProgressChangeListener onProgressChangeListener2) {
        f0.q(onProgressChangeListener2, "onProgressChangeListener");
        this.onProgressChangeListener = onProgressChangeListener2;
    }

    public final void setOnProgressChangeListener(@NotNull l<? super Float, d1> lVar) {
        f0.q(lVar, "block");
        this.onProgressChangeListener = new ProgressView$setOnProgressChangeListener$1(lVar);
    }

    public final void setOnProgressClickListener(@NotNull OnProgressClickListener onProgressClickListener2) {
        f0.q(onProgressClickListener2, "onProgressClickListener");
        this.onProgressClickListener = onProgressClickListener2;
        this.highlightView.setOnProgressClickListener(onProgressClickListener2);
    }

    public final void setOnProgressClickListener(@NotNull l<? super Boolean, d1> lVar) {
        f0.q(lVar, "block");
        ProgressView$setOnProgressClickListener$1 progressView$setOnProgressClickListener$1 = new ProgressView$setOnProgressClickListener$1(lVar);
        this.onProgressClickListener = progressView$setOnProgressClickListener$1;
        this.highlightView.setOnProgressClickListener(progressView$setOnProgressClickListener$1);
    }

    public final void setOrientation(@NotNull ProgressViewOrientation progressViewOrientation) {
        f0.q(progressViewOrientation, "value");
        this.orientation = progressViewOrientation;
        this.highlightView.setOrientation(progressViewOrientation);
        updateProgressView();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        if (r3 <= r0) goto L_0x000e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setProgress(float r3) {
        /*
            r2 = this;
            boolean r0 = r2.progressFromPrevious
            if (r0 == 0) goto L_0x0008
            float r0 = r2.progress
            r2.previousProgress = r0
        L_0x0008:
            float r0 = r2.max
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L_0x0010
        L_0x000e:
            r3 = r0
            goto L_0x0017
        L_0x0010:
            float r0 = r2.min
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto L_0x0017
            goto L_0x000e
        L_0x0017:
            r2.progress = r3
            r2.updateProgressView()
            com.skydoves.progressview.OnProgressChangeListener r3 = r2.onProgressChangeListener
            if (r3 == 0) goto L_0x0025
            float r0 = r2.progress
            r3.onChange(r0)
        L_0x0025:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.skydoves.progressview.ProgressView.setProgress(float):void");
    }

    public final void setProgressAnimation(@NotNull ProgressViewAnimation progressViewAnimation) {
        f0.q(progressViewAnimation, "<set-?>");
        this.progressAnimation = progressViewAnimation;
    }

    public final void setProgressFromPrevious(boolean z10) {
        this.progressFromPrevious = z10;
        this.previousProgress = 0.0f;
    }

    public final void setRadius(float f10) {
        this.radius = f10;
        updateProgressView();
    }
}
