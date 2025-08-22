package com.tplink.design.indicator;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b\u0001\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ¬\u00012\u00020\u0001:\u0004 %­\u0001B7\b\u0007\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\f\b\u0002\u0010§\u0001\u001a\u0005\u0018\u00010¦\u0001\u0012\t\b\u0002\u0010¨\u0001\u001a\u00020\u000e\u0012\t\b\u0002\u0010©\u0001\u001a\u00020\u000e¢\u0006\u0006\bª\u0001\u0010«\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J@\u0010\u0015\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0002H\u0014J\b\u0010\u0017\u001a\u00020\u0002H\u0014J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0014J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u0014\u0010*\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010+\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0014\u0010,\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010/\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u00102\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010.R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010?\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u00108R\u0016\u0010A\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00108R\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00108R\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u00108R\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u00108R\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u00108R\u0016\u0010K\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u00108R\u0016\u0010M\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u00108R\u0016\u0010O\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u00108R\u0016\u0010Q\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u00108R\u0016\u0010S\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u00108R\u0016\u0010U\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u00108R\u0016\u0010W\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u00108R\u0016\u0010Y\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u00108R\u0016\u0010[\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u00108R\u0016\u0010]\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u00106R\"\u0010c\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b^\u00108\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00108\u001a\u0004\bd\u0010`\"\u0004\be\u0010bR\"\u0010j\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bg\u00108\u001a\u0004\bh\u0010`\"\u0004\bi\u0010bR\"\u0010n\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u00108\u001a\u0004\bl\u0010`\"\u0004\bm\u0010bR(\u0010s\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b8\u00108\u0012\u0004\bq\u0010r\u001a\u0004\bo\u0010`\"\u0004\bp\u0010bR\"\u0010w\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bt\u00108\u001a\u0004\bu\u0010`\"\u0004\bv\u0010bR\"\u0010{\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bx\u00108\u001a\u0004\by\u0010`\"\u0004\bz\u0010bR\"\u0010\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b|\u00108\u001a\u0004\b}\u0010`\"\u0004\b~\u0010bR&\u0010\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u00108\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR-\u0010\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u001c\n\u0005\b\u0001\u00108\u0012\u0005\b\u0001\u0010r\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR/\u0010\u0001\u001a\u00020\u000e2\u0007\u0010\u0001\u001a\u00020\u000e8\u0006@FX\u000e¢\u0006\u0015\n\u0005\b\u0001\u00108\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR&\u0010\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u00108\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR\u0018\u0010\u0001\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u00106R\u0018\u0010\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u00108R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010&R&\u0010\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u00108\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR(\u0010¡\u0001\u001a\u00020\u000e2\u0007\u0010\u0001\u001a\u00020\u000e8F@FX\u000e¢\u0006\u000e\u001a\u0005\b\u0001\u0010`\"\u0005\b \u0001\u0010bR(\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006®\u0001"}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressView;", "Landroid/view/View;", "Lkotlin/d1;", "h", "", "progress", "setProgressInternal", "f", "Landroid/graphics/Canvas;", "canvas", "c", "d", "Landroid/graphics/Path;", "path", "", "cycle", "amplitude", "offsetY", "direction", "Landroid/graphics/Paint;", "paint", "e", "onAttachedToWindow", "onDetachedFromWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Lcom/tplink/design/indicator/TPWaveBallProgressView$b;", "l", "setOnProgressChangeListener", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "b", "Landroid/animation/ValueAnimator;", "waveAnimator", "Landroid/graphics/Paint;", "wave1Paint", "wave2Paint", "outerCirclePaint", "ballPaint", "g", "Landroid/graphics/Path;", "wave1Path", "wave2Path", "i", "outerCirclePath", "j", "innerCirclePath", "k", "F", "offsetFraction", "I", "containerWidth", "m", "containerHeight", "n", "containerStart", "o", "containerEnd", "p", "containerTop", "q", "containerBottom", "r", "outerCircleWidth", "s", "outerCircleHeight", "t", "outerCircleStart", "u", "outerCircleEnd", "v", "outerCircleTop", "w", "outerCircleBottom", "x", "innerCircleWidth", "y", "innerCircleHeight", "z", "innerCircleStart", "A", "innerCircleEnd", "B", "innerCircleTop", "C", "innerCircleBottom", "D", "ballRotateAngle", "E", "getWave1Cycle", "()I", "setWave1Cycle", "(I)V", "wave1Cycle", "getWave1Amplitude", "setWave1Amplitude", "wave1Amplitude", "G", "getWave1ColorStart", "setWave1ColorStart", "wave1ColorStart", "H", "getWave1ColorEnd", "setWave1ColorEnd", "wave1ColorEnd", "getWave1Direction", "setWave1Direction", "getWave1Direction$annotations", "()V", "wave1Direction", "J", "getWave2Cycle", "setWave2Cycle", "wave2Cycle", "K", "getWave2Amplitude", "setWave2Amplitude", "wave2Amplitude", "L", "getWave2ColorStart", "setWave2ColorStart", "wave2ColorStart", "M", "getWave2ColorEnd", "setWave2ColorEnd", "wave2ColorEnd", "P", "getWave2Direction", "setWave2Direction", "getWave2Direction$annotations", "wave2Direction", "value", "Q", "getOuterCircleColor", "setOuterCircleColor", "outerCircleColor", "S", "getBallRadius", "setBallRadius", "ballRadius", "W", "_progress", "b1", "_maxProgress", "i1", "Lcom/tplink/design/indicator/TPWaveBallProgressView$b;", "onProgressChangeListener", "v1", "progressAnimator", "x1", "getProgressAnimatorDuration", "setProgressAnimatorDuration", "progressAnimatorDuration", "getMaxProgress", "setMaxProgress", "maxProgress", "getProgress", "()F", "setProgress", "(F)V", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "y1", "WaveDirection", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPWaveBallProgressView extends View {
    public static final int V1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f46316b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f46317i2 = 1000;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f46318v2 = 30;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f46319w2 = 400;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f46320x2 = -16776961;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    public static final a f46321y1 = new a((u) null);

    /* renamed from: y2  reason: collision with root package name */
    private static final int f46322y2 = -65536;
    private int A;
    private int B;
    private int C;
    private float D;
    private int E;
    private int F;
    @ColorInt
    private int G;
    @ColorInt
    private int H;
    private int I;
    private int J;
    private int K;
    @ColorInt
    private int L;
    @ColorInt
    private int M;
    private int P;
    @ColorInt
    private int Q;
    private int S;
    private float W;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46323a;

    /* renamed from: b  reason: collision with root package name */
    private final ValueAnimator f46324b;

    /* renamed from: b1  reason: collision with root package name */
    private int f46325b1;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f46326c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Paint f46327d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Paint f46328e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Paint f46329f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Path f46330g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Path f46331h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Path f46332i;
    @Nullable

    /* renamed from: i1  reason: collision with root package name */
    private b f46333i1;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Path f46334j;

    /* renamed from: k  reason: collision with root package name */
    private float f46335k;

    /* renamed from: l  reason: collision with root package name */
    private int f46336l;

    /* renamed from: m  reason: collision with root package name */
    private int f46337m;

    /* renamed from: n  reason: collision with root package name */
    private int f46338n;

    /* renamed from: o  reason: collision with root package name */
    private int f46339o;

    /* renamed from: p  reason: collision with root package name */
    private int f46340p;

    /* renamed from: q  reason: collision with root package name */
    private int f46341q;

    /* renamed from: r  reason: collision with root package name */
    private int f46342r;

    /* renamed from: s  reason: collision with root package name */
    private int f46343s;

    /* renamed from: t  reason: collision with root package name */
    private int f46344t;

    /* renamed from: u  reason: collision with root package name */
    private int f46345u;

    /* renamed from: v  reason: collision with root package name */
    private int f46346v;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private ValueAnimator f46347v1;

    /* renamed from: w  reason: collision with root package name */
    private int f46348w;

    /* renamed from: x  reason: collision with root package name */
    private int f46349x;

    /* renamed from: x1  reason: collision with root package name */
    private int f46350x1;

    /* renamed from: y  reason: collision with root package name */
    private int f46351y;

    /* renamed from: z  reason: collision with root package name */
    private int f46352z;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressView$WaveDirection;", "", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface WaveDirection {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressView$a;", "", "", "DEFAULT_AMPLITUDE", "I", "DEFAULT_COLOR_END", "DEFAULT_COLOR_START", "DEFAULT_CYCLE", "DEFAULT_SIZE", "FORWARD", "REVERSE", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/design/indicator/TPWaveBallProgressView$b;", "", "Lcom/tplink/design/indicator/TPWaveBallProgressView;", "view", "", "progress", "Lkotlin/d1;", "d", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void d(@NotNull TPWaveBallProgressView tPWaveBallProgressView, float f10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWaveBallProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(yb.b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46323a = context;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(2000);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        ofFloat.addUpdateListener(new c(this));
        this.f46324b = ofFloat;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f46326c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.f46327d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.f46328e = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.FILL);
        this.f46329f = paint4;
        this.f46330g = new Path();
        this.f46331h = new Path();
        this.f46332i = new Path();
        this.f46334j = new Path();
        this.Q = -1;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46323a = context2;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPWaveBallProgressView, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…efStyleAttr, defStyleRes)");
        this.W = obtainStyledAttributes.getFloat(b.q.TPWaveBallProgressIndicator_waveProgress, 0.0f);
        this.f46325b1 = obtainStyledAttributes.getInteger(b.q.TPWaveBallProgressIndicator_waveMaxProgress, 100);
        this.G = obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_wave1ColorStart, f46320x2);
        this.H = obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_wave1ColorEnd, -65536);
        this.E = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_wave1Cycle, 400);
        this.F = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_wave1Amplitude, 30);
        this.I = obtainStyledAttributes.getInt(b.q.TPWaveBallProgressIndicator_wave1Direction, 1);
        this.L = obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_wave2ColorStart, f46320x2);
        this.M = obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_wave2ColorEnd, -65536);
        this.J = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_wave2Cycle, 400);
        this.K = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_wave2Amplitude, 30);
        this.P = obtainStyledAttributes.getInt(b.q.TPWaveBallProgressIndicator_wave2Direction, 0);
        setOuterCircleColor(obtainStyledAttributes.getColor(b.q.TPWaveBallProgressIndicator_outerCircleColor, -1));
        this.S = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPWaveBallProgressIndicator_ballRadius, 0);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWaveBallProgressView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final void c(Canvas canvas) {
        canvas.save();
        canvas.rotate(-this.D, (float) (this.f46338n + (this.f46336l / 2)), (float) (this.f46340p + (this.f46337m / 2)));
        float min = Math.min(((float) this.f46336l) / 2.0f, ((float) this.f46337m) / 2.0f);
        float f10 = ((float) this.f46338n) + (((float) this.f46336l) / 2.0f);
        int i10 = this.f46340p;
        int i11 = this.S;
        canvas.drawCircle(f10, (((float) (i10 + i11)) + (((float) this.f46337m) / 2.0f)) - min, (float) i11, this.f46329f);
        canvas.restore();
    }

    private final void d(Canvas canvas) {
        canvas.drawPath(this.f46332i, this.f46328e);
    }

    private final void e(Canvas canvas, Path path, int i10, int i11, int i12, int i13, Paint paint) {
        float f10;
        float f11;
        if (i13 == 1) {
            f10 = (float) i10;
            f11 = this.f46335k;
        } else {
            f10 = (float) i10;
            f11 = ((float) 1) - this.f46335k;
        }
        int i14 = (int) (f10 * f11);
        int i15 = i10 / 2;
        if (Math.abs(i14) < i15) {
            i11 = ~i11;
        }
        if (Math.abs(i14) >= i15) {
            i14 -= i15;
        }
        int i16 = this.f46352z - i14;
        int i17 = (int) (((float) this.B) + (((float) this.f46351y) * (((float) 1) - (this.W / ((float) this.f46325b1)))) + ((float) i12));
        path.reset();
        float f12 = (float) i17;
        path.moveTo((float) i16, f12);
        int i18 = i16 + i15;
        while (true) {
            path.quadTo((float) (i16 + (i15 / 2)), (float) (i17 + i11), (float) i18, f12);
            i11 = ~i11;
            int i19 = i18 + i15;
            int i20 = this.A;
            if (i18 >= i20) {
                path.lineTo((float) i20, (float) this.C);
                path.lineTo((float) this.f46352z, (float) this.C);
                path.lineTo((float) this.f46352z, f12);
                canvas.clipPath(this.f46334j);
                canvas.drawPath(path, paint);
                return;
            }
            int i21 = i19;
            i16 = i18;
            i18 = i21;
        }
    }

    private final void f() {
        this.f46326c.setShader(new LinearGradient((float) this.f46352z, (((float) this.f46351y) * (this.W / ((float) this.f46325b1))) + ((float) this.B), (float) this.A, (float) this.C, this.G, this.H, Shader.TileMode.CLAMP));
        this.f46327d.setShader(new LinearGradient((float) this.f46352z, (float) this.B, (float) this.A, (float) this.C, this.L, this.M, Shader.TileMode.CLAMP));
        this.f46329f.setShader(new LinearGradient((float) this.f46352z, (((float) this.f46351y) * (this.W / ((float) this.f46325b1))) + ((float) this.B), (float) this.A, (float) this.C, this.G, this.H, Shader.TileMode.CLAMP));
    }

    /* access modifiers changed from: private */
    public static final void g(TPWaveBallProgressView tPWaveBallProgressView, ValueAnimator valueAnimator) {
        f0.p(tPWaveBallProgressView, "this$0");
        f0.p(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        tPWaveBallProgressView.W = ((Float) animatedValue).floatValue();
        b bVar = tPWaveBallProgressView.f46333i1;
        if (bVar != null) {
            f0.m(bVar);
            bVar.d(tPWaveBallProgressView, tPWaveBallProgressView.W);
        }
        tPWaveBallProgressView.postInvalidate();
    }

    public static /* synthetic */ void getWave1Direction$annotations() {
    }

    public static /* synthetic */ void getWave2Direction$annotations() {
    }

    private final void h() {
        this.f46324b.cancel();
        this.f46324b.start();
    }

    /* access modifiers changed from: private */
    public static final void i(TPWaveBallProgressView tPWaveBallProgressView, ValueAnimator valueAnimator) {
        f0.p(tPWaveBallProgressView, "this$0");
        f0.p(valueAnimator, "animation");
        tPWaveBallProgressView.f46335k = valueAnimator.getAnimatedFraction();
        Object animatedValue = valueAnimator.getAnimatedValue();
        f0.n(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        tPWaveBallProgressView.D = ((float) 360) * ((Float) animatedValue).floatValue();
        tPWaveBallProgressView.postInvalidate();
    }

    private final void setProgressInternal(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > ((float) getMaxProgress())) {
            f10 = (float) getMaxProgress();
        }
        float f11 = this.W;
        if (!(f10 == f11)) {
            ValueAnimator valueAnimator = this.f46347v1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f11, f10});
            this.f46347v1 = ofFloat;
            if (ofFloat != null) {
                ofFloat.setDuration((long) this.f46350x1);
            }
            ValueAnimator valueAnimator2 = this.f46347v1;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(new LinearInterpolator());
            }
            ValueAnimator valueAnimator3 = this.f46347v1;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new b(this));
            }
            ValueAnimator valueAnimator4 = this.f46347v1;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
    }

    public final int getBallRadius() {
        return this.S;
    }

    public final int getMaxProgress() {
        return this.f46325b1;
    }

    public final int getOuterCircleColor() {
        return this.Q;
    }

    public final float getProgress() {
        return this.W;
    }

    public final int getProgressAnimatorDuration() {
        return this.f46350x1;
    }

    public final int getWave1Amplitude() {
        return this.F;
    }

    public final int getWave1ColorEnd() {
        return this.H;
    }

    public final int getWave1ColorStart() {
        return this.G;
    }

    public final int getWave1Cycle() {
        return this.E;
    }

    public final int getWave1Direction() {
        return this.I;
    }

    public final int getWave2Amplitude() {
        return this.K;
    }

    public final int getWave2ColorEnd() {
        return this.M;
    }

    public final int getWave2ColorStart() {
        return this.L;
    }

    public final int getWave2Cycle() {
        return this.J;
    }

    public final int getWave2Direction() {
        return this.P;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f46324b.cancel();
        ValueAnimator valueAnimator = this.f46347v1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        if (measuredHeight >= 0 && measuredWidth >= 0) {
            c(canvas);
            d(canvas);
            Canvas canvas2 = canvas;
            e(canvas2, this.f46331h, this.J, this.K, 0, this.P, this.f46327d);
            e(canvas2, this.f46330g, this.E, this.F, 0, this.I, this.f46326c);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = 1000;
        int size = View.MeasureSpec.getMode(i10) == 1073741824 ? View.MeasureSpec.getSize(i10) : getMinimumWidth() > 0 ? getMinimumWidth() : 1000;
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            i12 = View.MeasureSpec.getSize(i11);
        } else if (getMinimumHeight() > 0) {
            i12 = getMinimumHeight();
        }
        int min = Math.min(size, i12);
        setMeasuredDimension(min, min);
        this.f46336l = (size - getPaddingStart()) - getPaddingEnd();
        this.f46337m = (i12 - getPaddingTop()) - getPaddingBottom();
        this.f46338n = getPaddingStart();
        this.f46339o = size - getPaddingEnd();
        this.f46340p = getPaddingTop();
        int paddingBottom = i12 - getPaddingBottom();
        this.f46341q = paddingBottom;
        int i13 = this.f46336l;
        int i14 = (int) (((double) i13) * 0.6d);
        this.f46342r = i14;
        int i15 = this.f46337m;
        int i16 = (int) (((double) i15) * 0.6d);
        this.f46343s = i16;
        int i17 = (i13 - i14) / 2;
        int i18 = (i15 - i16) / 2;
        int i19 = this.f46338n + i17;
        this.f46344t = i19;
        int i20 = this.f46339o - i17;
        this.f46345u = i20;
        int i21 = this.f46340p + i18;
        this.f46346v = i21;
        int i22 = paddingBottom - i18;
        this.f46348w = i22;
        int i23 = (int) (((double) i14) * 0.8d);
        this.f46349x = i23;
        int i24 = (int) (((double) i16) * 0.8d);
        this.f46351y = i24;
        int i25 = (i14 - i23) / 2;
        int i26 = (i16 - i24) / 2;
        this.f46352z = i19 + i25;
        this.A = i20 - i25;
        this.B = i21 + i26;
        this.C = i22 - i26;
        this.f46334j.reset();
        Path path = this.f46334j;
        int i27 = this.f46352z;
        int i28 = this.f46349x;
        int i29 = this.B;
        int i30 = this.f46351y;
        path.addCircle((float) (i27 + (i28 / 2)), (float) (i29 + (i30 / 2)), (float) (Math.min(i28, i30) / 2), Path.Direction.CCW);
        this.f46332i.reset();
        Path path2 = this.f46332i;
        int i31 = this.f46344t;
        int i32 = this.f46342r;
        int i33 = this.f46346v;
        int i34 = this.f46343s;
        path2.addCircle((float) (i31 + (i32 / 2)), (float) (i33 + (i34 / 2)), (float) (Math.min(i34, i32) / 2), Path.Direction.CCW);
        f();
    }

    public final void setBallRadius(int i10) {
        this.S = i10;
    }

    public final void setMaxProgress(int i10) {
        if (i10 != this.f46325b1) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f46325b1 = i10;
            postInvalidate();
        }
    }

    public final void setOnProgressChangeListener(@Nullable b bVar) {
        this.f46333i1 = bVar;
    }

    public final void setOuterCircleColor(int i10) {
        this.Q = i10;
        this.f46328e.setColor(i10);
    }

    public final void setProgress(float f10) {
        setProgressInternal(f10);
    }

    public final void setProgressAnimatorDuration(int i10) {
        this.f46350x1 = i10;
    }

    public final void setWave1Amplitude(int i10) {
        this.F = i10;
    }

    public final void setWave1ColorEnd(int i10) {
        this.H = i10;
    }

    public final void setWave1ColorStart(int i10) {
        this.G = i10;
    }

    public final void setWave1Cycle(int i10) {
        this.E = i10;
    }

    public final void setWave1Direction(int i10) {
        this.I = i10;
    }

    public final void setWave2Amplitude(int i10) {
        this.K = i10;
    }

    public final void setWave2ColorEnd(int i10) {
        this.M = i10;
    }

    public final void setWave2ColorStart(int i10) {
        this.L = i10;
    }

    public final void setWave2Cycle(int i10) {
        this.J = i10;
    }

    public final void setWave2Direction(int i10) {
        this.P = i10;
    }
}
