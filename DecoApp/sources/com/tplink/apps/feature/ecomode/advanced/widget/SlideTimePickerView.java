package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.extensions.talkback.f;
import com.tplink.apps.feature.advanced.ecomode.c;
import gm.p;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.codec.language.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00012\u00020\u0001:\u0004?\n\u0001B,\b\u0007\u0012\u0006\u0010A\u001a\u00020>\u0012\f\b\u0002\u0010\u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\b\u0002\u0010\u0001\u001a\u00020\r¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J(\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\rH\u0002J \u0010%\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u0005H\u0002J\u001c\u0010\u0015\u001a\u00020\r2\n\u0010)\u001a\u00060'R\u00020(2\u0006\u0010*\u001a\u00020\rH\u0002J\u0010\u0010-\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010+J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\rJ\u0010\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0014J\u0010\u00105\u001a\u0002032\u0006\u00102\u001a\u000201H\u0016J\u0018\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0014J\u0010\u00109\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u001a\u0010=\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010\u0017R\u0014\u0010A\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010BR\u0014\u0010D\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010CR\u0014\u0010E\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0018\u0010L\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010FR\u0018\u0010N\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010FR\u0014\u0010O\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010CR\u0014\u0010Q\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010PR\u0014\u0010R\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR\u0014\u0010S\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010CR\u0014\u0010T\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010CR\u0014\u0010U\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010PR\u0014\u0010X\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010PR\u0014\u0010Z\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010CR\u0014\u0010\\\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010PR\u0014\u0010^\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010CR\u0014\u0010_\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010PR\u0016\u0010`\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010PR\u0016\u0010b\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010PR\u0016\u0010e\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010CR\u0016\u0010m\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010PR\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010PR\u0018\u0010r\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010qR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\b0s8\u0002X\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010{\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010CR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010d¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView;", "Landroid/view/View;", "", "selectTime", "d", "Lkotlin/d1;", "p", "r", "Lcom/tplink/apps/extensions/talkback/f;", "childView", "b", "Landroid/graphics/Canvas;", "canvas", "", "partIndex", "", "leftPoint", "topPoint", "f", "partNo", "g", "i", "pickerNo", "", "j", "e", "x", "y", "m", "n", "index", "o", "l", "k", "hour", "min", "skeleton", "h", "q", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "attrResId", "Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$b;", "onTimeSelectListener", "setOnTimeSelectListener", "setSelectTime", "selectedAreaColor", "setSelectedAreaColor", "Landroid/view/MotionEvent;", "event", "", "dispatchHoverEvent", "dispatchTouchEvent", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Landroid/graphics/Paint;", "paint", "demoText", "c", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$b;", "F", "DEFAULT_PADDING", "INNER_PADDING", "Landroid/graphics/Paint;", "ampmPaint", "borderPaint", "timeTextPaint", "selectAreaPaint", "bubbleBgPaint", "displayBubbleBgPaint", "bubbleTextPaint", "displayBubbleTextPaint", "ampmTextSize", "I", "ampmTextColor", "borderColor", "borderThick", "borderCornerRadius", "innerAreaHeight", "s", "t", "timeTextColor", "u", "timeTextSize", "v", "bubbleBgColor", "w", "bubbleTextSize", "bubbleTextColor", "touchingPart", "z", "pressDownIndexInPart", "A", "Z", "isTouchToSelect", "Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$TouchStatus;", "B", "Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$TouchStatus;", "touchStatus", "C", "bubbleAlphaPercent", "D", "touchMinIndex", "E", "touchMaxIndex", "Lcom/tplink/apps/extensions/talkback/c;", "Lcom/tplink/apps/extensions/talkback/c;", "touchHelper", "", "G", "Ljava/util/List;", "children", "", "H", "[F", "partsTop", "clockLineMargin", "J", "[Z", "K", "isRtl", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "L", "TouchStatus", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class SlideTimePickerView extends View {
    public static final int E3 = 10;
    public static final int E4 = 100;
    @NotNull
    public static final a L = new a((u) null);
    public static final int M = 4;
    public static final int M3 = 0;
    public static final float O2 = 5.0f;
    public static final int P = 48;
    public static final float Q = 16.0f;
    public static final float S = 3.0f;
    public static final int V1 = 24;
    public static final float V2 = 0.05f;
    public static final float W = 4.0f;

    /* renamed from: b1  reason: collision with root package name */
    public static final float f31037b1 = 34.0f;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f31038b2 = 30;

    /* renamed from: i1  reason: collision with root package name */
    public static final float f31039i1 = 12.0f;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f31040i2 = 2;

    /* renamed from: v1  reason: collision with root package name */
    public static final float f31041v1 = 20.0f;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f31042v2 = 3;

    /* renamed from: w2  reason: collision with root package name */
    public static final float f31043w2 = 90.0f;

    /* renamed from: w3  reason: collision with root package name */
    public static final float f31044w3 = 0.5f;

    /* renamed from: x1  reason: collision with root package name */
    public static final float f31045x1 = 10.0f;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f31046x2 = 10;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f31047y1 = 12;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f31048y2 = 11;
    private boolean A;
    @NotNull
    private TouchStatus B;
    private float C;
    private int D;
    private int E;
    @Nullable
    private com.tplink.apps.extensions.talkback.c F;
    @NotNull
    private final List<f> G;
    @NotNull
    private final float[] H;
    private float I;
    @NotNull
    private boolean[] J;
    private final boolean K;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f31049a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f31050b;

    /* renamed from: c  reason: collision with root package name */
    private final float f31051c;

    /* renamed from: d  reason: collision with root package name */
    private final float f31052d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Paint f31053e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Paint f31054f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Paint f31055g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Paint f31056h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Paint f31057i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Paint f31058j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Paint f31059k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private Paint f31060l;

    /* renamed from: m  reason: collision with root package name */
    private final float f31061m;

    /* renamed from: n  reason: collision with root package name */
    private final int f31062n;

    /* renamed from: o  reason: collision with root package name */
    private final int f31063o;

    /* renamed from: p  reason: collision with root package name */
    private final float f31064p;

    /* renamed from: q  reason: collision with root package name */
    private final float f31065q;

    /* renamed from: r  reason: collision with root package name */
    private final float f31066r;

    /* renamed from: s  reason: collision with root package name */
    private int f31067s;

    /* renamed from: t  reason: collision with root package name */
    private final int f31068t;

    /* renamed from: u  reason: collision with root package name */
    private final float f31069u;

    /* renamed from: v  reason: collision with root package name */
    private final int f31070v;

    /* renamed from: w  reason: collision with root package name */
    private final float f31071w;

    /* renamed from: x  reason: collision with root package name */
    private final int f31072x;

    /* renamed from: y  reason: collision with root package name */
    private int f31073y;

    /* renamed from: z  reason: collision with root package name */
    private int f31074z;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$TouchStatus;", "", "(Ljava/lang/String;I)V", "DOWN", "MOVE", "UP", "ecomode_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private enum TouchStatus {
        DOWN,
        MOVE,
        UP
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\tR\u0014\u0010\u001b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0014\u0010\u001c\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$a;", "", "", "AM_PM_VIRTUAL_VIEW_PADDING", "I", "AM_TEXT_START_ID", "NUM_10", "", "NUM_10F", "F", "NUM_11", "NUM_12", "NUM_12F", "NUM_16F", "NUM_2", "NUM_20F", "NUM_24", "NUM_3", "NUM_30", "NUM_34F", "NUM_3F", "NUM_4", "NUM_48", "NUM_4F", "NUM_5F", "NUM_90F", "PERCENT_50F", "PERCENT_5F", "PM_TEXT_START_ID", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/SlideTimePickerView$b;", "", "", "selectTime", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable boolean[] zArr);
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f31075a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView$TouchStatus[] r0 = com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView.TouchStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView.TouchStatus.DOWN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView.TouchStatus.MOVE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView.TouchStatus.UP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f31075a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.SlideTimePickerView.c.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlideTimePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlideTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SlideTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f31049a = context;
        this.f31073y = -1;
        this.f31074z = -1;
        this.A = true;
        this.B = TouchStatus.UP;
        this.D = -1;
        this.E = -1;
        this.G = new ArrayList();
        this.H = new float[4];
        this.J = new boolean[48];
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.j.SlideTimePickerView, i10, 0);
        f0.o(obtainStyledAttributes, "context.theme.obtainStyl…defStyleAttr, 0\n        )");
        this.f31061m = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_ampmTextSize, (float) com.tplink.libtputility.platform.a.b(context, 16.0f));
        int i11 = c.j.SlideTimePickerView_ampmTextColor;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        f0.o(theme, "context.theme");
        this.f31062n = obtainStyledAttributes.getColor(i11, resources.getColor(i(theme, 16842806), context.getTheme()));
        int i12 = c.j.SlideTimePickerView_borderColor;
        Resources resources2 = context.getResources();
        Resources.Theme theme2 = context.getTheme();
        f0.o(theme2, "context.theme");
        this.f31063o = obtainStyledAttributes.getColor(i12, resources2.getColor(i(theme2, 16842808), context.getTheme()));
        this.f31064p = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_borderThick, (float) com.tplink.libtputility.platform.a.b(context, 1.0f));
        this.f31065q = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_borderCornerRadius, (float) com.tplink.libtputility.platform.a.b(context, 4.0f));
        this.f31066r = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_innerAreaHeight, (float) com.tplink.libtputility.platform.a.b(context, 34.0f));
        int i13 = c.j.SlideTimePickerView_selectedAreaColor;
        Resources resources3 = context.getResources();
        Resources.Theme theme3 = context.getTheme();
        f0.o(theme3, "context.theme");
        this.f31067s = obtainStyledAttributes.getColor(i13, resources3.getColor(i(theme3, 16843827), context.getTheme()));
        int i14 = c.j.SlideTimePickerView_timeTextColor;
        Resources resources4 = context.getResources();
        Resources.Theme theme4 = context.getTheme();
        f0.o(theme4, "context.theme");
        this.f31068t = obtainStyledAttributes.getColor(i14, resources4.getColor(i(theme4, 16842806), context.getTheme()));
        this.f31069u = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_timeTextSize, (float) com.tplink.libtputility.platform.a.b(context, 12.0f));
        this.f31070v = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_bubbleBgColor, -16777216);
        this.f31071w = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_bubbleTextSize, (float) com.tplink.libtputility.platform.a.b(context, 12.0f));
        this.f31072x = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_bubbleTextColor, -1);
        obtainStyledAttributes.recycle();
        this.K = com.tplink.libtputility.platform.a.o(context);
        p();
        this.f31051c = (float) com.tplink.libtputility.platform.a.b(context, 20.0f);
        this.f31052d = (float) com.tplink.libtputility.platform.a.b(context, 10.0f);
        invalidate();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SlideTimePickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void b(f fVar) {
        Iterator<f> it2 = this.G.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            f next = it2.next();
            if (next.i() == fVar.i()) {
                this.G.remove(next);
                break;
            }
        }
        this.G.add(fVar);
    }

    private final boolean[] d(boolean[] zArr) {
        if (!this.K) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        int length = zArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            zArr2[i10] = zArr[((((i10 / 12) + 1) * 12) - 1) - (i10 % 12)];
        }
        return zArr2;
    }

    private final void e(Canvas canvas) {
        Canvas canvas2 = canvas;
        if (this.f31073y >= 0 && this.A) {
            int i10 = c.f31075a[this.B.ordinal()];
            if (i10 == 1 || i10 == 2) {
                this.C = 1.0f;
            } else if (i10 == 3) {
                this.C -= 0.05f;
            }
            if (this.C > 1.0f) {
                this.C = 1.0f;
            }
            if (this.C < 0.0f) {
                this.C = 0.0f;
            }
            String str = k(this.D) + l.f94698d + k(this.E + 1);
            Paint paint = this.f31060l;
            f0.m(paint);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float f10 = this.f31051c + this.f31064p + ((((float) this.f31074z) + 0.5f) * this.I);
            float f11 = (float) 2;
            float c10 = ((float) c(this.f31059k, str)) / f11;
            float f12 = f10 - c10;
            float f13 = this.f31052d;
            float f14 = f12 - f13;
            float f15 = c10 + f10 + f13;
            float f16 = (fontMetrics.descent - fontMetrics.ascent) + f13;
            float b10 = (float) com.tplink.libtputility.platform.a.b(this.f31049a, 5.0f);
            Paint paint2 = this.f31058j;
            f0.m(paint2);
            Paint paint3 = this.f31057i;
            f0.m(paint3);
            paint2.setAlpha((int) (((float) paint3.getAlpha()) * this.C));
            Paint paint4 = this.f31060l;
            f0.m(paint4);
            Paint paint5 = this.f31059k;
            f0.m(paint5);
            paint4.setAlpha((int) (((float) paint5.getAlpha()) * this.C));
            float f17 = this.f31052d;
            float right = f14 - f17 < 0.0f ? (-f14) + f17 : f17 + f15 > ((float) getRight()) ? (((float) getRight()) - f15) - this.f31052d : 0.0f;
            String str2 = str;
            RectF rectF = new RectF(f14 + right, ((this.H[this.f31073y] - b10) - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f))) - f16, f15 + right, (this.H[this.f31073y] - b10) - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f)));
            float f18 = this.f31065q;
            Paint paint6 = this.f31058j;
            f0.m(paint6);
            canvas2.drawRoundRect(rectF, f18, f18, paint6);
            Path path = new Path();
            path.moveTo(f10, this.H[this.f31073y] - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f)));
            path.lineTo(f10 - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 4.0f)), (this.H[this.f31073y] - b10) - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f)));
            path.lineTo(f10 + ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 4.0f)), (this.H[this.f31073y] - b10) - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f)));
            path.close();
            Paint paint7 = this.f31058j;
            f0.m(paint7);
            canvas2.drawPath(path, paint7);
            float f19 = fontMetrics.descent;
            Paint paint8 = this.f31060l;
            f0.m(paint8);
            canvas2.drawText(str2, f12 + right, ((((this.H[this.f31073y] - b10) - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 3.0f))) - (f16 / f11)) + ((f19 - fontMetrics.ascent) / f11)) - f19, paint8);
            float f20 = this.C;
            if (f20 > 0.0f && f20 < 1.0f) {
                postInvalidateDelayed(20);
            } else if (f20 <= 0.0f) {
                q();
            }
        }
    }

    private final float f(Canvas canvas, int i10, float f10, float f11) {
        float f12 = (float) 2;
        float f13 = f11 + this.f31066r + (this.f31064p * f12);
        float f14 = this.f31051c;
        float right = ((float) getRight()) - f14;
        boolean z10 = this.K;
        if (!z10) {
            f14 = right;
        }
        float f15 = this.f31064p / f12;
        float f16 = z10 ? f15 + f14 : f10 + f15;
        float f17 = this.f31064p;
        float f18 = f11 + (f17 / f12);
        float f19 = z10 ? f10 - (f17 / f12) : f14 - (f17 / f12);
        float f20 = f13 - (f17 / f12);
        this.I = (Math.abs(f14 - f10) - (this.f31064p * f12)) / ((float) 12);
        float f21 = (f11 + f13) / f12;
        g(canvas, i10);
        float f22 = this.f31065q;
        RectF rectF = new RectF(f16, f18, (f22 * f12) + f16, (f22 * f12) + f18);
        Paint paint = this.f31054f;
        f0.m(paint);
        canvas.drawArc(rectF, 180.0f, 90.0f, false, paint);
        float f23 = this.f31065q;
        RectF rectF2 = new RectF(f19 - (f23 * f12), f18, f19, (f23 * f12) + f18);
        Paint paint2 = this.f31054f;
        f0.m(paint2);
        canvas.drawArc(rectF2, 270.0f, 90.0f, false, paint2);
        float f24 = this.f31065q;
        RectF rectF3 = new RectF(f19 - (f24 * f12), f20 - (f24 * f12), f19, f20);
        Paint paint3 = this.f31054f;
        f0.m(paint3);
        canvas.drawArc(rectF3, 0.0f, 90.0f, false, paint3);
        float f25 = this.f31065q;
        RectF rectF4 = new RectF(f16, f20 - (f25 * f12), (f25 * f12) + f16, f20);
        Paint paint4 = this.f31054f;
        f0.m(paint4);
        canvas.drawArc(rectF4, 90.0f, 90.0f, false, paint4);
        float f26 = this.f31065q;
        Paint paint5 = this.f31054f;
        f0.m(paint5);
        Canvas canvas2 = canvas;
        canvas2.drawLine(f16 + f26, f18, f19 - f26, f18, paint5);
        float f27 = this.f31065q;
        Paint paint6 = this.f31054f;
        f0.m(paint6);
        canvas2.drawLine(f19, f18 + f27, f19, f20 - f27, paint6);
        float f28 = this.f31065q;
        Paint paint7 = this.f31054f;
        f0.m(paint7);
        canvas2.drawLine(f19 - f28, f20, f16 + f28, f20, paint7);
        float f29 = this.f31065q;
        Paint paint8 = this.f31054f;
        f0.m(paint8);
        canvas.drawLine(f16, f20 - f29, f16, f18 + f29, paint8);
        Paint paint9 = this.f31055g;
        if (paint9 == null) {
            return f13;
        }
        f0.m(paint9);
        Paint.FontMetrics fontMetrics = paint9.getFontMetrics();
        for (int i11 = 0; i11 < 11; i11++) {
            boolean z11 = this.K;
            float f30 = this.f31064p;
            float f31 = (this.I * ((float) (i11 + 1))) + f30;
            float f32 = f30 / f12;
            float f33 = f10 + (z11 ? -(f31 + f32) : f32 + f31);
            float f34 = this.f31064p;
            float f35 = f13 - (f34 / f12);
            float f36 = z11 ? -((this.I * ((float) (i11 + 1))) + f34 + (f34 / f12)) : (this.I * ((float) (i11 + 1))) + f34 + (f34 / f12);
            Paint paint10 = this.f31054f;
            f0.m(paint10);
            canvas.drawLine(f33, f35, f10 + f36, f13 - ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 5.0f)), paint10);
            if (i11 % 2 == 0) {
                String l10 = l((i10 * 12) + i11);
                float b10 = this.K ? -(this.f31064p + (this.I * ((float) i11)) + ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 2.0f))) : this.f31064p + (this.I * ((float) i11)) + ((float) com.tplink.libtputility.platform.a.b(this.f31049a, 2.0f));
                float f37 = fontMetrics.descent;
                float f38 = (((f37 - fontMetrics.ascent) / f12) + f21) - f37;
                Paint paint11 = this.f31055g;
                f0.m(paint11);
                canvas.drawText(l10, f10 + b10, f38, paint11);
            } else {
                Canvas canvas3 = canvas;
            }
        }
        return f13;
    }

    private final void g(Canvas canvas, int i10) {
        float f10 = this.f31051c;
        float f11 = this.f31064p;
        float f12 = f10 + f11;
        float f13 = this.f31065q - f11;
        for (int i11 = 0; i11 < 12; i11++) {
            int i12 = i11 % 12;
            float f14 = (this.I * ((float) i12)) + f12;
            float f15 = this.H[i10] + this.f31064p;
            float f16 = this.f31066r + f15;
            int i13 = (12 * i10) + i11;
            f fVar = new f(i13 + 1, new Rect((int) f14, (int) f15, (int) (this.I + f14), (int) f16), j(i11, i10));
            b(fVar);
            if (this.J[i13]) {
                fVar.l(255);
                float f17 = ((float) 2) * f13;
                RectF rectF = new RectF(f14, f15, f14 + f17, f16);
                Paint paint = this.f31056h;
                f0.m(paint);
                if (i12 == 0) {
                    canvas.drawRoundRect(rectF, f13, f13, paint);
                } else {
                    canvas.drawRect(rectF, paint);
                }
                RectF rectF2 = new RectF(f14 + f13, f15, (this.I + f14) - f13, f16);
                Paint paint2 = this.f31056h;
                f0.m(paint2);
                canvas.drawRect(rectF2, paint2);
                float f18 = this.I;
                RectF rectF3 = new RectF((f14 + f18) - f17, f15, f14 + f18, f16);
                if (i12 == 11) {
                    Paint paint3 = this.f31056h;
                    f0.m(paint3);
                    canvas.drawRoundRect(rectF3, f13, f13, paint3);
                } else {
                    rectF3.right += (float) com.tplink.libtputility.platform.a.b(this.f31049a, 1.0f);
                    Paint paint4 = this.f31056h;
                    f0.m(paint4);
                    canvas.drawRect(rectF3, paint4);
                }
            }
        }
    }

    private final String h(int i10, int i11, String str) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10);
        instance.set(12, i11);
        instance.set(13, 0);
        String format = new SimpleDateFormat(str, Locale.getDefault()).format(instance.getTime());
        f0.o(format, "SimpleDateFormat(skeleto…()).format(calendar.time)");
        return format;
    }

    private final int i(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private final String j(int i10, int i11) {
        int i12 = (i11 * 12) + i10;
        String l10 = l(i12);
        String l11 = l(i12 + 1);
        return l10 + l.f94698d + l11;
    }

    private final String k(int i10) {
        if (this.K) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        return h(i10 / 2, i10 % 2 == 0 ? 0 : 30, "hh:mm a");
    }

    private final String l(int i10) {
        if (i10 > 24) {
            i10 -= 24;
        } else if (i10 == 0) {
            i10 = 24;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10 / 2);
        sb2.append(':');
        sb2.append(i10 % 2 == 0 ? "00" : "30");
        return sb2.toString();
    }

    private final int m(float f10, float f11) {
        int i10;
        int length = this.H.length;
        int i11 = 0;
        while (true) {
            int i12 = -1;
            if (i11 >= length) {
                return -1;
            }
            float f12 = this.H[i11];
            if (f11 < f12 || f11 > f12 + this.f31066r + (this.f31064p * ((float) 2))) {
                i10 = -1;
            } else {
                for (int i13 = 0; i13 < 12; i13++) {
                    float f13 = this.f31051c;
                    float f14 = this.f31064p;
                    float f15 = this.I;
                    if (f10 >= f13 + f14 + (((float) i13) * f15) && f10 <= f13 + f14 + (f15 * ((float) (i13 + 1)))) {
                        i12 = i13;
                    }
                    if (i12 >= 0) {
                        break;
                    }
                }
                i10 = i12;
                i12 = i11;
            }
            if (i12 >= 0 && i10 >= 0) {
                return (i12 * 12) + i10;
            }
            i11++;
        }
    }

    private final int n(float f10) {
        int i10 = -1;
        for (int i11 = 0; i11 < 12; i11++) {
            float f11 = this.f31051c;
            float f12 = this.f31064p;
            float f13 = this.I;
            if (f10 >= f11 + f12 + (((float) i11) * f13) && f10 <= f11 + f12 + (f13 * ((float) (i11 + 1)))) {
                i10 = i11;
            }
            if (i10 >= 0) {
                break;
            }
        }
        return i10;
    }

    private final void o(int i10) {
        if (i10 >= 0 && i10 < 48) {
            int i11 = this.f31074z + (this.f31073y * 12);
            int min = Math.min(i11, i10);
            int max = Math.max(i11, i10);
            if (min <= max) {
                while (true) {
                    this.J[min] = this.A;
                    if (min == max) {
                        break;
                    }
                    min++;
                }
            }
            com.tplink.apps.extensions.talkback.c cVar = this.F;
            f0.m(cVar);
            f x02 = cVar.x0(i10);
            if (x02 != null) {
                com.tplink.apps.extensions.talkback.c cVar2 = this.F;
                f0.m(cVar2);
                cVar2.z0(x02, this.A);
                com.tplink.apps.extensions.talkback.c cVar3 = this.F;
                f0.m(cVar3);
                cVar3.c0(x02.i());
            }
            b bVar = this.f31050b;
            if (bVar != null) {
                f0.m(bVar);
                bVar.a(d(this.J));
            }
            if (this.A) {
                if (this.D == -1) {
                    this.D = i10;
                }
                this.D = Math.min(this.D, i10);
                if (this.E == -1) {
                    this.E = i10;
                }
                this.E = Math.max(this.E, i10);
            }
        }
    }

    private final void p() {
        Paint paint;
        Paint paint2;
        setLayerType(1, (Paint) null);
        Paint paint3 = new Paint();
        this.f31053e = paint3;
        paint3.setColor(this.f31062n);
        Paint paint4 = this.f31053e;
        if (paint4 != null) {
            paint4.setTextSize(this.f31061m);
        }
        Paint paint5 = this.f31053e;
        if (paint5 != null) {
            paint5.setAntiAlias(true);
        }
        Paint paint6 = this.f31053e;
        if (paint6 != null) {
            paint6.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.K && (paint2 = this.f31053e) != null) {
            paint2.setTextAlign(Paint.Align.RIGHT);
        }
        Paint paint7 = new Paint();
        this.f31054f = paint7;
        paint7.setColor(this.f31063o);
        Paint paint8 = this.f31054f;
        if (paint8 != null) {
            paint8.setStrokeWidth(this.f31064p);
        }
        Paint paint9 = this.f31054f;
        if (paint9 != null) {
            paint9.setAntiAlias(true);
        }
        Paint paint10 = this.f31054f;
        if (paint10 != null) {
            paint10.setStyle(Paint.Style.STROKE);
        }
        Paint paint11 = new Paint();
        this.f31055g = paint11;
        paint11.setColor(this.f31068t);
        Paint paint12 = this.f31055g;
        if (paint12 != null) {
            paint12.setAntiAlias(true);
        }
        Paint paint13 = this.f31055g;
        if (paint13 != null) {
            paint13.setTextSize(this.f31069u);
        }
        if (this.K && (paint = this.f31055g) != null) {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
        Paint paint14 = new Paint();
        this.f31056h = paint14;
        paint14.setColor(this.f31067s);
        Paint paint15 = this.f31056h;
        if (paint15 != null) {
            paint15.setAntiAlias(true);
        }
        Paint paint16 = new Paint();
        this.f31057i = paint16;
        paint16.setColor(this.f31070v);
        Paint paint17 = this.f31057i;
        if (paint17 != null) {
            paint17.setAntiAlias(true);
        }
        Paint paint18 = this.f31057i;
        if (paint18 != null) {
            paint18.setStyle(Paint.Style.FILL);
        }
        Paint paint19 = new Paint();
        this.f31058j = paint19;
        paint19.setColor(this.f31070v);
        Paint paint20 = this.f31058j;
        if (paint20 != null) {
            paint20.setAntiAlias(true);
        }
        Paint paint21 = this.f31058j;
        if (paint21 != null) {
            paint21.setStyle(Paint.Style.FILL);
        }
        Paint paint22 = new Paint();
        this.f31059k = paint22;
        paint22.setColor(this.f31072x);
        Paint paint23 = this.f31059k;
        if (paint23 != null) {
            paint23.setAntiAlias(true);
        }
        Paint paint24 = this.f31059k;
        if (paint24 != null) {
            paint24.setTextSize(this.f31071w);
        }
        Paint paint25 = new Paint();
        this.f31060l = paint25;
        paint25.setColor(this.f31072x);
        Paint paint26 = this.f31060l;
        if (paint26 != null) {
            paint26.setAntiAlias(true);
        }
        Paint paint27 = this.f31060l;
        if (paint27 != null) {
            paint27.setTextSize(this.f31071w);
        }
    }

    private final void q() {
        this.D = -1;
        this.E = -1;
        this.f31073y = -1;
        this.f31074z = -1;
    }

    private final void r() {
        y.n0(this.G, new f(SlideTimePickerView$updateCustomTouchHelper$1.f31076a));
        com.tplink.apps.extensions.talkback.c cVar = this.F;
        if (cVar != null) {
            cVar.A0(this.G);
        }
    }

    /* access modifiers changed from: private */
    public static final int s(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    public final int c(@Nullable Paint paint, @Nullable String str) {
        f0.m(paint);
        return (int) paint.measureText(str);
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        Context context = getContext();
        f0.o(context, "getContext()");
        if (e.c(context)) {
            com.tplink.apps.extensions.talkback.c cVar = this.F;
            boolean z10 = false;
            if (cVar != null && cVar.R(motionEvent)) {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
        f0.p(motionEvent, NotificationCompat.f8192u0);
        float x10 = motionEvent.getX();
        int m10 = m(x10, motionEvent.getY());
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                com.tplink.apps.extensions.talkback.c cVar = this.F;
                f w02 = cVar != null ? cVar.w0(motionEvent.getX(), motionEvent.getY()) : null;
                if (w02 != null) {
                    com.tplink.apps.extensions.talkback.c cVar2 = this.F;
                    if (cVar2 != null) {
                        cVar2.y0(this, w02, 1);
                    }
                    com.tplink.apps.extensions.talkback.c cVar3 = this.F;
                    if (cVar3 != null) {
                        cVar3.c0(w02.i());
                    }
                }
                this.B = TouchStatus.UP;
            } else if (action == 2 && this.f31073y >= 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (n(x10) >= 0) {
                    this.B = TouchStatus.MOVE;
                    o((this.f31073y * 12) + n(x10));
                }
            }
        } else if (m10 >= 0) {
            float f10 = this.C;
            if (f10 > 0.0f && f10 < 1.0f) {
                q();
            }
            this.B = TouchStatus.DOWN;
            this.f31073y = m10 / 12;
            this.A = !this.J[m10];
            this.f31074z = m10 % 12;
            o(m10);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            q();
        }
        invalidate();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        float f10 = this.f31051c;
        float width = this.K ? ((float) getWidth()) - this.f31051c : f10;
        Paint paint = this.f31053e;
        if (paint != null) {
            float f11 = paint.getFontMetrics().descent - paint.getFontMetrics().ascent;
            float f12 = f11 - paint.getFontMetrics().bottom;
            String h10 = h(0, 0, "a");
            float f13 = f10 + f12;
            canvas.drawText(h(0, 0, "a"), width, f13, paint);
            float measureText = paint.measureText(h10);
            Rect rect = this.K ? new Rect((int) (width - measureText), (int) f10, (int) width, (int) f13) : new Rect((int) width, (int) f10, (int) (measureText + width), (int) f13);
            f fVar = new f(0, new Rect(rect.left - 10, rect.top - 10, rect.right + 10, rect.bottom + 10), h10);
            fVar.n(false);
            fVar.p(true);
            fVar.r(CollectionsKt__CollectionsKt.F());
            b(fVar);
            float[] fArr = this.H;
            float f14 = f10 + f11 + this.f31052d;
            fArr[0] = f14;
            fArr[1] = f(canvas, 0, width, f14) + this.f31052d;
            float[] fArr2 = this.H;
            fArr2[2] = f(canvas, 1, width, fArr2[1]) + this.f31051c;
            String h11 = h(12, 0, "a");
            canvas.drawText(h11, width, this.H[2] - paint.getFontMetrics().ascent, paint);
            float measureText2 = paint.measureText(h11);
            Rect rect2 = this.K ? new Rect((int) (width - measureText2), (int) f10, (int) width, (int) f13) : new Rect((int) width, (int) ((this.H[2] - paint.getFontMetrics().ascent) - f12), (int) (measureText2 + width), (int) (this.H[2] - paint.getFontMetrics().ascent));
            f fVar2 = new f(100, new Rect(rect2.left - 10, rect2.top - 10, rect2.right + 10, rect2.bottom + 10), h11);
            fVar2.n(false);
            fVar2.p(true);
            fVar2.r(CollectionsKt__CollectionsKt.F());
            b(fVar2);
            float[] fArr3 = this.H;
            float f15 = fArr3[2] + f11 + this.f31052d;
            fArr3[2] = f15;
            fArr3[3] = f(canvas, 2, width, f15) + this.f31052d + (paint.getFontMetrics().ascent - paint.getFontMetrics().ascent);
            f(canvas, 3, width, this.H[3]);
            r();
            e(canvas);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.F == null) {
            com.tplink.apps.extensions.talkback.c cVar = new com.tplink.apps.extensions.talkback.c(this, true);
            this.F = cVar;
            ViewCompat.B1(this, cVar);
            ViewCompat.R1(this, 1);
        }
    }

    public final void setOnTimeSelectListener(@Nullable b bVar) {
        this.f31050b = bVar;
    }

    public final void setSelectTime(@NotNull boolean[] zArr) {
        f0.p(zArr, "selectTime");
        this.J = d(zArr);
        invalidate();
    }

    public final void setSelectedAreaColor(int i10) {
        this.f31067s = i10;
        Paint paint = new Paint();
        this.f31056h = paint;
        f0.m(paint);
        paint.setColor(i10);
        Paint paint2 = this.f31056h;
        f0.m(paint2);
        paint2.setAntiAlias(true);
        postInvalidate();
    }
}
