package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.tplink.apps.data.ecomode.advanced.model.d;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0003=\u0001B(\b\u0007\u0012\u0006\u0010?\u001a\u00020<\u0012\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|\u0012\b\b\u0002\u0010~\u001a\u00020\u001d¢\u0006\u0005\b\u0010\u0001J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J*\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0002J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J:\u0010\u0016\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J2\u0010\u0017\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0002J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H\u0002J2\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0018\u0010&\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u0012H\u0002J\u0018\u0010)\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH\u0002J@\u0010,\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0012H\u0002J0\u0010-\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002J@\u0010.\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0012H\u0002J0\u0010/\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002J,\u00102\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001dH\u0014J\u0010\u00106\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014J\u001e\u00109\u001a\u00020\t2\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010!2\u0006\u00108\u001a\u00020\u0012J\u000e\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001dR\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010@R\u0016\u0010B\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010@R\u0016\u0010D\u001a\u0004\u0018\u00010\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0016\u0010E\u001a\u0004\u0018\u00010\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010CR\u0016\u0010F\u001a\u0004\u0018\u00010\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010CR\u0016\u0010G\u001a\u0004\u0018\u00010\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u0010CR\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010@R\u0014\u0010H\u001a\u00020\u001d8\u0002XD¢\u0006\u0006\n\u0004\b&\u0010@R&\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u00020Ij\b\u0012\u0004\u0012\u00020\u0002`J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010KR\u0014\u0010M\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010@R\u0016\u0010O\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010NR\u0016\u0010P\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010NR\u0016\u0010Q\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010NR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010NR\u0014\u0010R\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010NR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u0010NR\u0014\u0010S\u001a\u00020\u001d8\u0002XD¢\u0006\u0006\n\u0004\b,\u0010@R\u0014\u0010U\u001a\u00020\u001d8\u0002XD¢\u0006\u0006\n\u0004\bT\u0010@R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000f0!8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010^\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010]R\u0014\u0010b\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010]R\u0014\u0010d\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\bc\u0010]R\u0014\u0010f\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010]R\u0014\u0010h\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010]R\u0014\u0010j\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010]R\u0014\u0010l\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010]R\u0014\u0010p\u001a\u00020m8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010w\u001a\u00020u8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010vR\u0014\u0010y\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010NR\u0016\u00108\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoModePowerSavedView;", "Landroid/view/View;", "", "left", "top", "right", "bottom", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "c", "pixelEachMinute", "circle", "backGroundHeight", "b", "Lcom/tplink/apps/data/ecomode/advanced/model/d;", "interval", "d", "", "isNowLast", "saveEndMin", "middlePosition", "f", "e", "isMiddleBeforeNow", "isL3", "Landroid/graphics/drawable/Drawable;", "j", "h", "", "time", "k", "(I)Ljava/lang/Boolean;", "", "", "getTimeScaleList", "currentTime", "is24Format", "i", "start", "end", "l", "isRightRound", "isLeftRound", "r", "p", "o", "q", "intervalLength", "drawable", "g", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "periodList", "isLevel3LeafIcon", "n", "current", "m", "Landroid/content/Context;", "a", "Landroid/content/Context;", "ecoModeContext", "I", "defaultHeight", "defaultWidth", "Landroid/graphics/drawable/Drawable;", "drawablePowerSaveIcon", "drawablePowerOffIcon", "drawableStandbySaveIcon", "drawableStandbyOffIcon", "granularity", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "savePowerPercentageList", "stickHeight", "F", "stickWidth", "stickAndBlankWidth", "iconBlankWidth", "textBottom", "stickCount", "s", "minuteCount", "t", "Ljava/util/List;", "list", "u", "scaleList", "Landroid/graphics/Paint;", "v", "Landroid/graphics/Paint;", "greenFrontStickPaint", "w", "greenBackStickPaint", "x", "greenBackPaint", "y", "greyFrontStickPaint", "z", "greyBackStickPaint", "A", "greyBackPaint", "B", "textPaint", "C", "textNowPaint", "Landroid/graphics/RectF;", "D", "Landroid/graphics/RectF;", "powerSavedRectF", "Landroid/graphics/Rect;", "E", "Landroid/graphics/Rect;", "textRect", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "path", "G", "dotInterval", "H", "Z", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "EcoModeV2Level", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoModePowerSavedView extends View {
    public static final float E3 = 270.0f;
    @NotNull
    public static final a I = new a((u) null);
    public static final float J = 66.0f;
    public static final float K = 311.0f;
    public static final int L = 500;
    public static final int M = 30;
    public static final int M3 = 439666521;
    public static final int O2 = 400;
    public static final float P = 0.25f;
    public static final float Q = 0.5f;
    public static final float S = 0.75f;
    public static final float V1 = 20.0f;
    public static final float V2 = 180.0f;
    public static final float W = 3.0f;

    /* renamed from: b1  reason: collision with root package name */
    public static final float f30952b1 = 6.0f;

    /* renamed from: b2  reason: collision with root package name */
    public static final float f30953b2 = 1.5f;

    /* renamed from: i1  reason: collision with root package name */
    public static final float f30954i1 = 12.0f;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f30955i2 = 3;

    /* renamed from: v1  reason: collision with root package name */
    public static final float f30956v1 = 40.0f;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f30957v2 = 7;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f30958w2 = 12;

    /* renamed from: w3  reason: collision with root package name */
    public static final float f30959w3 = 90.0f;

    /* renamed from: x1  reason: collision with root package name */
    public static final float f30960x1 = 9.0f;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f30961x2 = 24;

    /* renamed from: y1  reason: collision with root package name */
    public static final float f30962y1 = 8.0f;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f30963y2 = 60;
    @NotNull
    private final Paint A;
    @NotNull
    private final Paint B;
    @NotNull
    private final Paint C;
    @NotNull
    private final RectF D;
    @NotNull
    private final Rect E;
    @NotNull
    private final Path F;
    private final float G;
    private boolean H;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f30964a;

    /* renamed from: b  reason: collision with root package name */
    private int f30965b;

    /* renamed from: c  reason: collision with root package name */
    private int f30966c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Drawable f30967d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Drawable f30968e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final Drawable f30969f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final Drawable f30970g;

    /* renamed from: h  reason: collision with root package name */
    private int f30971h;

    /* renamed from: i  reason: collision with root package name */
    private final int f30972i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Float> f30973j;

    /* renamed from: k  reason: collision with root package name */
    private final int f30974k;

    /* renamed from: l  reason: collision with root package name */
    private float f30975l;

    /* renamed from: m  reason: collision with root package name */
    private float f30976m;

    /* renamed from: n  reason: collision with root package name */
    private float f30977n;

    /* renamed from: o  reason: collision with root package name */
    private final float f30978o;

    /* renamed from: p  reason: collision with root package name */
    private final float f30979p;

    /* renamed from: q  reason: collision with root package name */
    private final float f30980q;

    /* renamed from: r  reason: collision with root package name */
    private final int f30981r;

    /* renamed from: s  reason: collision with root package name */
    private final int f30982s;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final List<d> f30983t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final List<String> f30984u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final Paint f30985v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final Paint f30986w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final Paint f30987x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final Paint f30988y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final Paint f30989z;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoModePowerSavedView$EcoModeV2Level;", "", "Companion", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    @Retention(AnnotationRetention.SOURCE)
    @java.lang.annotation.Retention(RetentionPolicy.SOURCE)
    public @interface EcoModeV2Level {
        @NotNull
        public static final a Companion = a.f30990a;
        public static final int L0 = 0;
        public static final int L1 = 1;
        public static final int L2 = 2;
        public static final int L3 = 3;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoModePowerSavedView$EcoModeV2Level$a;", "", "", "b", "I", "L0", "c", "L1", "d", "L2", "e", "L3", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f30990a = new a();

            /* renamed from: b  reason: collision with root package name */
            public static final int f30991b = 0;

            /* renamed from: c  reason: collision with root package name */
            public static final int f30992c = 1;

            /* renamed from: d  reason: collision with root package name */
            public static final int f30993d = 2;

            /* renamed from: e  reason: collision with root package name */
            public static final int f30994e = 3;

            private a() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/EcoModePowerSavedView$a;", "", "", "BACK_GROUND_HEIGHT", "F", "CIRCLE_SIZE", "", "COLOR_GREEN_BACK", "I", "CURRENT_TIME", "DEFAULT_HEIGHT", "DEFAULT_WIDTH", "GRANULARITY", "ICON_BLANK_WIDTH", "NUM_12", "NUM_180F", "NUM_24", "NUM_270F", "NUM_3", "NUM_400", "NUM_60", "NUM_7", "NUM_90F", "PERCENTAGE_25", "PERCENTAGE_50", "PERCENTAGE_75", "SCALE_INDEX", "STICK_AND_BLANK_WIDTH", "STICK_WIDTH", "TEXT_BOTTOM", "TEXT_SIZE", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoModePowerSavedView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "ecoModeContext");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoModePowerSavedView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "ecoModeContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EcoModePowerSavedView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "ecoModeContext");
        this.f30964a = context;
        this.f30965b = com.tplink.libtputility.platform.a.b(context, 66.0f);
        this.f30966c = com.tplink.libtputility.platform.a.b(context, 311.0f);
        this.f30967d = e.a.b(getContext(), c.d.mp_ad_svg_eco_mode_on_leaf);
        this.f30968e = e.a.b(getContext(), c.d.mp_ad_svg_eco_mode_off_leaf);
        this.f30969f = e.a.b(getContext(), c.d.mp_ad_svg_eco_mode_standby_on);
        this.f30970g = e.a.b(getContext(), c.d.mp_ad_svg_eco_mode_standby_off);
        this.f30971h = 500;
        this.f30972i = 30;
        Float valueOf = Float.valueOf(0.0f);
        this.f30973j = CollectionsKt__CollectionsKt.s(valueOf, valueOf, Float.valueOf(0.5f), Float.valueOf(0.75f));
        this.f30974k = com.tplink.libtputility.platform.a.b(context, 8.0f);
        this.f30975l = (float) com.tplink.libtputility.platform.a.b(context, 3.0f);
        this.f30976m = (float) com.tplink.libtputility.platform.a.b(context, 6.0f);
        this.f30977n = (float) com.tplink.libtputility.platform.a.b(context, 12.0f);
        float b10 = (float) com.tplink.libtputility.platform.a.b(getContext(), 40.0f);
        this.f30978o = b10;
        this.f30979p = ((float) com.tplink.libtputility.platform.a.b(getContext(), 20.0f)) + b10;
        this.f30980q = (float) com.tplink.libtputility.platform.a.b(context, 2.0f);
        this.f30981r = 1440 / 30;
        this.f30982s = 1440;
        this.f30983t = CollectionsKt__CollectionsKt.Q(new d(0, 400, 3));
        this.f30984u = getTimeScaleList();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        Context context2 = getContext();
        int i11 = c.b.mp_ad_color_eco_green;
        paint.setColor(ContextCompat.getColor(context2, i11));
        paint.setAntiAlias(true);
        this.f30985v = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_color_eco_green_back_stick));
        paint2.setAntiAlias(true);
        this.f30986w = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_color_eco_green_back));
        paint3.setAntiAlias(true);
        this.f30987x = paint3;
        Paint paint4 = new Paint();
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_eco_mode_off_period_color));
        paint4.setAntiAlias(true);
        this.f30988y = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_eco_mode_off_stick_color));
        paint5.setAntiAlias(true);
        this.f30989z = paint5;
        Paint paint6 = new Paint();
        paint6.setStyle(Paint.Style.FILL);
        paint6.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_eco_mode_off_back_color));
        paint6.setAntiAlias(true);
        this.A = paint6;
        Paint paint7 = new Paint();
        paint7.setColor(ContextCompat.getColor(context, b.e.tpds_color_text_color_secondary));
        paint7.setTextSize((float) com.tplink.libtputility.platform.a.b(getContext(), 12.0f));
        this.B = paint7;
        Paint paint8 = new Paint();
        paint8.setColor(ContextCompat.getColor(getContext(), i11));
        paint8.setTextSize((float) com.tplink.libtputility.platform.a.b(getContext(), 9.0f));
        this.C = paint8;
        this.D = new RectF();
        this.E = new Rect();
        this.F = new Path();
        this.G = (float) com.tplink.libtputility.platform.a.b(context, 2.0f);
        g.g(this).r(new gm.a<String>(this) {
            final /* synthetic */ EcoModePowerSavedView this$0;

            {
                this.this$0 = r1;
            }

            @Nullable
            /* renamed from: a */
            public final String invoke() {
                int i10;
                Context context;
                String string = this.this$0.getContext().getString(c.h.mp_ad_eco_mode_accessibility_today_schedule);
                f0.o(string, "context.getString(R.stri…ssibility_today_schedule)");
                boolean z10 = false;
                for (d dVar : this.this$0.f30983t) {
                    if (dVar.g() != 0) {
                        int g10 = dVar.g();
                        if (g10 == 1) {
                            context = this.this$0.getContext();
                            i10 = c.h.mp_ad_eco_mode_v2_mode_balanced;
                        } else if (g10 != 2) {
                            context = this.this$0.getContext();
                            i10 = c.h.mp_ad_eco_mode_v2_mode_standby;
                        } else {
                            context = this.this$0.getContext();
                            i10 = c.h.mp_ad_eco_mode_v2_mode_efficient;
                        }
                        String string2 = context.getString(i10);
                        f0.o(string2, "when (bean.level) {\n    …tandby)\n                }");
                        String v10 = b7.b.v(this.this$0.getContext(), dVar.h());
                        String v11 = b7.b.v(this.this$0.getContext(), dVar.f());
                        string = g.u(new String[]{string, this.this$0.getContext().getString(c.h.mp_ad_eco_mode_accessibility_time_to_time, new Object[]{v10, v11}) + ' ' + string2}, (Boolean) null, 2, (Object) null);
                        z10 = true;
                    }
                }
                return z10 ? string : this.this$0.getContext().getString(c.h.mp_ad_eco_mode_accessibility_no_schedule_today);
            }
        });
        ViewCompat.R1(this, 1);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EcoModePowerSavedView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void b(float f10, float f11, Canvas canvas, float f12) {
        for (d next : this.f30983t) {
            if (next.g() != 0 && (next.g() != 1 || this.H)) {
                if (l(next.h(), next.f())) {
                    d(next, f10, canvas);
                } else {
                    h(next, f10, canvas, f11, f12);
                }
            }
        }
    }

    private final void c(float f10, float f11, float f12, float f13, Canvas canvas) {
        if (f11 < f13) {
            while (f11 < f13) {
                if (canvas != null) {
                    canvas.drawLine(f10, f11, f12, f11 + this.G, this.f30988y);
                }
                f11 += ((float) 2) * this.G;
            }
        }
    }

    private final void d(d dVar, float f10, Canvas canvas) {
        int i10 = this.f30971h;
        int i11 = this.f30972i;
        float f11 = (float) ((i10 / i11) * i11);
        boolean z10 = true;
        boolean z11 = ((float) i11) + f11 == ((float) dVar.f());
        float f12 = (((float) (dVar.f() - dVar.h())) * f10) - (this.f30976m - this.f30975l);
        float h10 = (((float) dVar.h()) * f10) + (f12 / ((float) 2));
        if (f12 > this.f30977n) {
            f(canvas, dVar, f10, z11, f11, h10);
        }
        e(canvas, dVar, f10, z11, f11);
        float h11 = ((float) dVar.h()) * f10;
        boolean z12 = h10 < (f11 + ((float) this.f30972i)) * f10;
        if (dVar.g() != 3) {
            z10 = false;
        }
        g(canvas, h11, f12, j(z12, z10));
    }

    private final void e(Canvas canvas, d dVar, float f10, boolean z10, float f11) {
        this.F.reset();
        float f12 = (float) 2;
        p(((float) dVar.h()) * f10, this.f30980q + (this.f30977n / f12), ((z10 ? (float) dVar.f() : ((float) this.f30972i) + f11) * f10) - (this.f30976m - this.f30975l), this.f30978o + (this.f30977n / f12), this.f30980q);
        if (canvas != null) {
            canvas.drawPath(this.F, this.f30987x);
        }
        if (!z10) {
            this.F.reset();
            q(((f11 + ((float) this.f30972i)) * f10) - (this.f30976m - this.f30975l), this.f30980q + (this.f30977n / f12), (((float) dVar.f()) * f10) - (this.f30976m - this.f30975l), this.f30978o + (this.f30977n / f12), this.f30980q);
            if (canvas != null) {
                canvas.drawPath(this.F, this.A);
            }
        }
    }

    private final void f(Canvas canvas, d dVar, float f10, boolean z10, float f11, float f12) {
        Canvas canvas2 = canvas;
        int i10 = this.f30972i;
        float f13 = ((f11 + ((float) i10)) * f10) - (this.f30976m - this.f30975l);
        if ((f11 + ((float) i10)) * f10 < f12) {
            this.F.reset();
            float h10 = ((float) dVar.h()) * f10;
            float f14 = this.f30977n;
            float f15 = (float) 2;
            float f16 = this.f30980q;
            r(h10, f14 / f15, f13, f16 + (f14 / f15), f16, false, true);
            if (canvas2 != null) {
                canvas.drawPath(this.F, this.f30985v);
            }
            this.F.reset();
            float f17 = this.f30977n;
            if (f12 - (f17 / f15) > f13) {
                float f18 = this.f30980q;
                r(f13, f17 / f15, f12 - (f17 / f15), f18 + (f17 / f15), f18, false, false);
                if (canvas2 != null) {
                    canvas.drawPath(this.F, this.f30988y);
                }
            }
            this.F.reset();
            float f19 = this.f30977n;
            float f20 = (((float) dVar.f()) * f10) - (this.f30976m - this.f30975l);
            float f21 = this.f30980q;
            r(f12 + (f19 / f15), f19 / f15, f20, f21 + (this.f30977n / f15), f21, true, false);
            if (canvas2 == null) {
                return;
            }
        } else {
            this.F.reset();
            float h11 = ((float) dVar.h()) * f10;
            float f22 = this.f30977n;
            float f23 = (float) 2;
            float f24 = this.f30980q;
            r(h11, f22 / f23, f12 - (f22 / f23), f24 + (f22 / f23), f24, false, true);
            if (canvas2 != null) {
                canvas.drawPath(this.F, this.f30985v);
            }
            this.F.reset();
            float f25 = this.f30977n;
            if (f13 > f12 + (f25 / f23)) {
                float f26 = this.f30980q;
                r(f12 + (f25 / f23), f25 / f23, f13, f26 + (f25 / f23), f26, z10, false);
                if (canvas2 != null) {
                    canvas.drawPath(this.F, this.f30985v);
                }
            }
            if (!z10) {
                this.F.reset();
                float f27 = this.f30977n;
                float f28 = f13 > f12 + (f27 / f23) ? f13 : f12 + (f27 / f23);
                float f29 = (((float) dVar.f()) * f10) - (this.f30976m - this.f30975l);
                float f30 = this.f30980q;
                r(f28, f27 / f23, f29, f30 + (this.f30977n / f23), f30, true, false);
                if (canvas2 == null) {
                    return;
                }
            } else {
                return;
            }
        }
        canvas.drawPath(this.F, this.f30988y);
    }

    private final void g(Canvas canvas, float f10, float f11, Drawable drawable) {
        if (canvas != null) {
            if (drawable != null) {
                float f12 = (float) 2;
                float f13 = f10 + (f11 / f12);
                drawable.setBounds((int) (f13 - ((float) (drawable.getIntrinsicWidth() / 2))), (int) ((this.f30977n / f12) - ((float) (drawable.getIntrinsicHeight() / 2))), (int) (f13 + ((float) (drawable.getIntrinsicWidth() / 2))), (int) ((this.f30977n / f12) + ((float) (drawable.getIntrinsicHeight() / 2))));
            }
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }
    }

    private final List<String> getTimeScaleList() {
        boolean h10 = PlatformUtils.h(this.f30964a);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            arrayList.add(i(i10 * 3, h10));
        }
        return arrayList;
    }

    private final void h(d dVar, float f10, Canvas canvas, float f11, float f12) {
        Drawable drawable;
        float f13;
        Canvas canvas2 = canvas;
        float f14 = f11;
        float f15 = (float) 2;
        this.D.set(((float) dVar.h()) * f10, (this.f30977n / f15) + f14, (((float) dVar.f()) * f10) - (this.f30976m - this.f30975l), f12 + (this.f30977n / f15));
        this.F.reset();
        float f16 = (((float) (dVar.f() - dVar.h())) * f10) - (this.f30976m - this.f30975l);
        if (dVar.f() <= this.f30971h) {
            if (canvas2 != null) {
                canvas2.drawRoundRect(this.D, f14, f14, this.f30987x);
            }
            if (f16 > this.f30977n) {
                float h10 = ((float) dVar.h()) * f10;
                float f17 = this.f30977n / f15;
                float f18 = f16 / f15;
                float f19 = this.f30977n;
                r(h10, f17, ((((float) dVar.h()) * f10) + f18) - (f19 / f15), f14 + (f19 / f15), f11, false, true);
                if (canvas2 != null) {
                    canvas2.drawPath(this.F, this.f30985v);
                }
                this.F.reset();
                float f20 = this.f30977n;
                r((f20 / f15) + (((float) dVar.h()) * f10) + f18, f20 / f15, (((float) dVar.h()) * f10) + f16, f14 + (this.f30977n / f15), f11, true, false);
                if (canvas2 != null) {
                    canvas2.drawPath(this.F, this.f30985v);
                }
            }
            f13 = ((float) dVar.h()) * f10;
            drawable = (!this.H ? dVar.g() != 3 : dVar.g() == 3) ? this.f30969f : this.f30967d;
        } else {
            if (canvas2 != null) {
                canvas2.drawRoundRect(this.D, f14, f14, this.A);
            }
            if (f16 > this.f30977n) {
                float h11 = ((float) dVar.h()) * f10;
                float f21 = this.f30977n / f15;
                float f22 = f16 / f15;
                float f23 = this.f30977n;
                o(h11, f21, ((((float) dVar.h()) * f10) + f22) - (f23 / f15), f14 + (f23 / f15), f11, true, false);
                if (canvas2 != null) {
                    canvas2.drawPath(this.F, this.f30988y);
                }
                this.F.reset();
                float f24 = this.f30977n;
                o((f24 / f15) + (((float) dVar.h()) * f10) + f22, f24 / f15, (((float) dVar.h()) * f10) + f16, f14 + (this.f30977n / f15), f11, false, true);
                if (canvas2 != null) {
                    canvas2.drawPath(this.F, this.f30988y);
                }
            }
            f13 = ((float) dVar.h()) * f10;
            drawable = (!this.H ? dVar.g() != 3 : dVar.g() == 3) ? this.f30970g : this.f30968e;
        }
        g(canvas2, f13, f16, drawable);
    }

    private final String i(int i10, boolean z10) {
        String string;
        if (i10 == 0) {
            if (z10) {
                return "0";
            }
            string = getContext().getString(c.h.mp_ad_am, new Object[]{"0"});
        } else if (i10 != 12) {
            if (i10 > 12 && !z10) {
                i10 -= 12;
            }
            return String.valueOf(i10);
        } else if (z10) {
            return "12";
        } else {
            string = getContext().getString(c.h.mp_ad_pm, new Object[]{"12"});
        }
        f0.o(string, "{\n                    co…ring())\n                }");
        return string;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        return r1.f30970g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return r1.f30968e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return r1.f30969f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        if (r2 != false) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        if (r2 != false) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        if (r2 != false) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0016, code lost:
        if (r2 != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.graphics.drawable.Drawable j(boolean r2, boolean r3) {
        /*
            r1 = this;
            boolean r0 = r1.H
            if (r0 == 0) goto L_0x000c
            if (r3 == 0) goto L_0x0009
            if (r2 == 0) goto L_0x001b
            goto L_0x0018
        L_0x0009:
            if (r2 == 0) goto L_0x0013
            goto L_0x0010
        L_0x000c:
            if (r3 == 0) goto L_0x0016
            if (r2 == 0) goto L_0x0013
        L_0x0010:
            android.graphics.drawable.Drawable r2 = r1.f30967d
            goto L_0x001d
        L_0x0013:
            android.graphics.drawable.Drawable r2 = r1.f30968e
            goto L_0x001d
        L_0x0016:
            if (r2 == 0) goto L_0x001b
        L_0x0018:
            android.graphics.drawable.Drawable r2 = r1.f30969f
            goto L_0x001d
        L_0x001b:
            android.graphics.drawable.Drawable r2 = r1.f30970g
        L_0x001d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView.j(boolean, boolean):android.graphics.drawable.Drawable");
    }

    private final Boolean k(int i10) {
        for (d next : this.f30983t) {
            if (i10 >= next.h() && i10 < next.f()) {
                return Boolean.valueOf(next.g() > 0);
            }
        }
        return null;
    }

    private final boolean l(int i10, int i11) {
        int i12 = this.f30971h;
        return i10 <= i12 && i12 < i11;
    }

    private final void o(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11) {
        Path path = this.F;
        if (z11) {
            float f15 = ((float) 2) * f14;
            this.D.set(f12 - f15, f11, f12, f15 + f11);
            path.addArc(this.D, 270.0f, 90.0f);
        } else {
            path.moveTo(f12, f11);
            path.lineTo(f12, f13);
        }
        path.lineTo(f10, f13);
        if (z10) {
            float f16 = ((float) 2) * f14;
            this.D.set(f10, f11, f10 + f16, f16 + f11);
            path.arcTo(this.D, 180.0f, 90.0f);
        } else {
            path.lineTo(f10, f11);
        }
        path.close();
    }

    private final void p(float f10, float f11, float f12, float f13, float f14) {
        Path path = this.F;
        float f15 = ((float) 2) * f14;
        this.D.set(f10, f13 - f15, f15 + f10, f13);
        path.addArc(this.D, 90.0f, 90.0f);
        path.lineTo(f10, f11);
        path.lineTo(f12, f11);
        path.lineTo(f12, f13);
        path.close();
    }

    private final void q(float f10, float f11, float f12, float f13, float f14) {
        Path path = this.F;
        float f15 = ((float) 2) * f14;
        this.D.set(f12 - f15, f13 - f15, f12, f13);
        path.addArc(this.D, 0.0f, 90.0f);
        path.lineTo(f10, f13);
        path.lineTo(f10, f11);
        path.lineTo(f12, f11);
        path.close();
    }

    private final void r(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11) {
        Path path = this.F;
        if (z11) {
            float f15 = ((float) 2) * f14;
            this.D.set(f10, f11, f10 + f15, f15 + f11);
            path.addArc(this.D, 180.0f, 90.0f);
        } else {
            path.moveTo(f10, f13);
            path.lineTo(f10, f11);
        }
        if (z10) {
            path.lineTo(f12 - f14, f11);
            float f16 = ((float) 2) * f14;
            this.D.set(f12 - f16, f11, f12, f16 + f11);
            path.arcTo(this.D, 270.0f, 90.0f);
        } else {
            path.lineTo(f12, f11);
            path.lineTo(f12, f13);
        }
        path.close();
    }

    public final void m(int i10) {
        this.f30971h = i10;
        requestLayout();
    }

    public final void n(@Nullable List<d> list, boolean z10) {
        ArrayList<Float> arrayList;
        if (list != null) {
            List<d> list2 = this.f30983t;
            list2.clear();
            list2.addAll(list);
            this.H = z10;
            if (z10) {
                arrayList = CollectionsKt__CollectionsKt.s(Float.valueOf(0.0f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f));
            } else {
                arrayList = CollectionsKt__CollectionsKt.s(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(0.75f));
            }
            this.f30973j = arrayList;
            requestLayout();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        Canvas canvas2 = canvas;
        f0.p(canvas2, "canvas");
        super.onDraw(canvas);
        this.f30976m = ((float) getWidth()) / ((float) this.f30981r);
        float width = ((float) getWidth()) / ((float) this.f30982s);
        float f10 = (float) 2;
        this.f30975l = (this.f30976m * 1.0f) / f10;
        b(width, this.f30980q, canvas2, this.f30978o);
        int i10 = this.f30981r;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int i12 = this.f30972i * i11;
                RectF rectF = this.D;
                float f11 = (float) i11;
                float f12 = this.f30976m;
                float f13 = this.f30978o;
                float f14 = this.f30977n;
                rectF.set(f11 * f12, ((f14 / f10) + f13) - ((float) this.f30974k), (f12 * f11) + this.f30975l, f13 + (f14 / f10));
                RectF rectF2 = this.D;
                float f15 = this.f30980q;
                canvas2.drawRoundRect(rectF2, f15 / f10, f15 / f10, i12 <= this.f30971h ? this.f30986w : this.f30989z);
                if (f0.g(k(i12), Boolean.TRUE)) {
                    RectF rectF3 = this.D;
                    float f16 = this.f30976m;
                    float f17 = this.f30978o;
                    float f18 = this.f30977n;
                    rectF3.set(f11 * f16, ((f18 / f10) + f17) - ((float) this.f30974k), (f11 * f16) + this.f30975l, f17 + (f18 / f10));
                    RectF rectF4 = this.D;
                    float f19 = this.f30980q;
                    canvas2.drawRoundRect(rectF4, f19 / f10, f19 / f10, i12 <= this.f30971h ? this.f30985v : this.f30988y);
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        float f20 = ((this.f30978o + (this.f30977n / f10)) - ((float) this.f30974k)) - (this.f30980q * f10);
        for (int i13 = 0; i13 < 8; i13++) {
            this.B.getTextBounds(this.f30984u.get(i13), 0, this.f30984u.get(i13).length(), this.E);
            canvas2.drawText(this.f30984u.get(i13), ((float) (getWidth() * i13)) / 8.0f, this.f30979p, this.B);
            c(((float) (getWidth() * i13)) / 8.0f, (this.f30978o + (this.f30977n / f10)) - ((float) this.f30974k), ((float) (getWidth() * i13)) / 8.0f, this.f30979p, canvas);
        }
        int i14 = this.f30971h;
        int i15 = this.f30972i;
        float f21 = ((float) ((i14 / i15) * i15)) * width;
        canvas2.drawCircle((this.f30975l / f10) + f21, f20, (float) com.tplink.libtputility.platform.a.b(getContext(), 1.5f), this.f30985v);
        String string = getContext().getString(c.h.mp_ad_common_now);
        f0.o(string, "context.getString(R.string.mp_ad_common_now)");
        this.C.getTextBounds(string, 0, string.length(), this.E);
        float width2 = (f21 + (this.f30975l / f10)) - ((float) (this.E.width() / 2));
        if (width2 <= 0.0f) {
            width2 = 0.0f;
        } else if (((float) getWidth()) - (((float) this.E.width()) + width2) <= 0.0f) {
            width2 = (float) (getWidth() - this.E.width());
        }
        canvas2.drawText(string, width2, (f20 - ((float) this.E.height())) - (this.f30980q / f10), this.C);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            size = this.f30966c;
        } else if (mode == Integer.MIN_VALUE) {
            this.f30965b = size2;
            size = this.f30966c;
            setMeasuredDimension(size, size2);
        } else if (mode2 == Integer.MIN_VALUE) {
            this.f30966c = size;
        } else {
            return;
        }
        size2 = this.f30965b;
        setMeasuredDimension(size, size2);
    }
}
