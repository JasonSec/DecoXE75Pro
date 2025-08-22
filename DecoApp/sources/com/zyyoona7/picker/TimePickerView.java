package com.zyyoona7.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.zyyoona7.picker.ex.WheelAmPmView;
import com.zyyoona7.picker.ex.WheelHourView;
import com.zyyoona7.picker.ex.WheelMinuteView;
import com.zyyoona7.picker.ex.WheelSecondView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.formatter.a;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.e;
import tk.f;
import tk.g;
import vk.c;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B*\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\t\b\u0002\u0010Á\u0001\u001a\u00020%¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J(\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001f\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016J0\u0010$\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010#\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"H\u0016J \u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0016J(\u0010+\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\"H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\"H\u0016J\u0010\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020\"H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020\"H\u0016J\u0010\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00104\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016J(\u00106\u001a\u00020\b2\u0006\u00107\u001a\u0002002\u0006\u00108\u001a\u0002002\u0006\u00109\u001a\u0002002\u0006\u0010:\u001a\u000200H\u0016J(\u0010@\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020;H\u0016J(\u0010A\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020;H\u0016J\b\u0010B\u001a\u00020\nH\u0016J\b\u0010C\u001a\u00020\fH\u0016J\b\u0010D\u001a\u00020\u000eH\u0016J\b\u0010E\u001a\u00020\u0010H\u0016J\u0010\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020%H\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020%H\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0016J\u0010\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\"H\u0016J\u0010\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020%H\u0016J\u0010\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0010\u0010R\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\"H\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020%H\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020JH\u0016J\u0010\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016J\u0012\u0010Z\u001a\u00020\b2\b\b\u0001\u0010Y\u001a\u00020%H\u0016J\u0012\u0010\\\u001a\u00020\b2\b\b\u0001\u0010[\u001a\u00020%H\u0016J\u0012\u0010]\u001a\u00020\b2\b\b\u0001\u0010Y\u001a\u00020%H\u0016J\u0012\u0010^\u001a\u00020\b2\b\b\u0001\u0010[\u001a\u00020%H\u0016J\u0010\u0010`\u001a\u00020\b2\u0006\u0010_\u001a\u00020%H\u0016J\u0010\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020JH\u0016J\u0010\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020%H\u0016J\u0010\u0010c\u001a\u00020\b2\u0006\u0010d\u001a\u00020JH\u0016J\u0010\u0010f\u001a\u00020\b2\u0006\u0010e\u001a\u00020%H\u0016J\u0010\u0010f\u001a\u00020\b2\u0006\u0010g\u001a\u00020JH\u0016J\u0010\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020hH\u0016J\u0018\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020\"H\u0016J\u0010\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\"H\u0016J\u0012\u0010o\u001a\u00020\b2\b\b\u0001\u0010n\u001a\u00020%H\u0016J\u0012\u0010q\u001a\u00020\b2\b\b\u0001\u0010p\u001a\u00020%H\u0016J\u0010\u0010s\u001a\u00020\b2\u0006\u0010r\u001a\u00020%H\u0016J\u0010\u0010s\u001a\u00020\b2\u0006\u0010t\u001a\u00020JH\u0016J\u0010\u0010w\u001a\u00020\b2\u0006\u0010v\u001a\u00020uH\u0016J\u0010\u0010x\u001a\u00020\b2\u0006\u0010_\u001a\u00020%H\u0016J\u0010\u0010x\u001a\u00020\b2\u0006\u0010a\u001a\u00020JH\u0016J\u0010\u0010{\u001a\u00020\b2\u0006\u0010z\u001a\u00020yH\u0016J\u0010\u0010}\u001a\u00020\b2\u0006\u0010|\u001a\u00020%H\u0016J\u0010\u0010}\u001a\u00020\b2\u0006\u0010~\u001a\u00020JH\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010\u001a\u00020\"H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\"H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\"H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\"H\u0016J\u0011\u0010@\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020;H\u0016J\u0011\u0010A\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020;H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010N\u001a\u00020%H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010N\u001a\u00020%H\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020%H\u0016J\u0012\u0010 \u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020%H\u0016J\u0012\u0010 \u0001\u001a\u00020\b2\u0007\u0010¡\u0001\u001a\u00020JH\u0016J\u0012\u0010£\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020%H\u0016J\u0012\u0010£\u0001\u001a\u00020\b2\u0007\u0010¤\u0001\u001a\u00020JH\u0016J\u0012\u0010¦\u0001\u001a\u00020\b2\u0007\u0010¥\u0001\u001a\u00020%H\u0016J\u0012\u0010§\u0001\u001a\u00020\b2\u0007\u0010¥\u0001\u001a\u00020%H\u0016J\u0011\u0010¨\u0001\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016J\t\u0010©\u0001\u001a\u00020\"H\u0016J\t\u0010ª\u0001\u001a\u00020\"H\u0016J\t\u0010«\u0001\u001a\u00020%H\u0016J\t\u0010¬\u0001\u001a\u00020%H\u0016J\t\u0010­\u0001\u001a\u00020%H\u0016R\u0017\u0010°\u0001\u001a\u00030®\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010¯\u0001R\u0018\u0010²\u0001\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\t\u0010±\u0001R\u0019\u0010µ\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u0019\u0010¸\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010´\u0001R\u0019\u0010¹\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010´\u0001R\u0018\u0010#\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010±\u0001R\u0019\u0010¼\u0001\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010±\u0001R\u0019\u0010¾\u0001\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010±\u0001R\u0019\u0010À\u0001\u001a\u00020\"8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010±\u0001¨\u0006Ä\u0001"}, d2 = {"Lcom/zyyoona7/picker/TimePickerView;", "Landroid/widget/LinearLayout;", "Ltk/e;", "Ltk/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "b", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "amPmView", "Lcom/zyyoona7/picker/ex/WheelHourView;", "hourView", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "minuteView", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "secondView", "a", "Luk/a;", "textHandler", "setAmPmTextHandler", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setHourTextFormatter", "setMinuteTextFormatter", "setSecondTextFormatter", "Lvk/c;", "listener", "setOnScrollChangedListener", "Luk/g;", "setOnTimeSelectedListener", "Ljava/util/Calendar;", "calendar", "", "is24Hour", "setTime", "", "hour", "minute", "second", "isAm", "setTimeFor24", "setTimeFor12", "isShow", "setShowHour", "setShowMinute", "setShowSecond", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setAmPmMaxTextWidthMeasureType", "setHourMaxTextWidthMeasureType", "setMinuteMaxTextWidthMeasureType", "setSecondMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "amPmType", "hourType", "minuteType", "secondType", "", "amPmText", "hourText", "minuteText", "secondText", "setLeftText", "setRightText", "getWheelAmPmView", "getWheelHourView", "getWheelMinuteView", "getWheelSecondView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "text", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "set24Hour", "f", "e", "getSelectedHour", "getSelectedMinute", "getSelectedSecond", "Ltk/f;", "Ltk/f;", "timePickerHelper", "Z", "widthWeightMode", "c", "F", "amPmWeight", "d", "hourWeight", "minuteWeight", "secondWeight", "g", "h", "isShowHour", "i", "isShowMinute", "j", "isShowSecond", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TimePickerView extends LinearLayout implements e, g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f80175a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f80176b;

    /* renamed from: c  reason: collision with root package name */
    private float f80177c;

    /* renamed from: d  reason: collision with root package name */
    private float f80178d;

    /* renamed from: e  reason: collision with root package name */
    private float f80179e;

    /* renamed from: f  reason: collision with root package name */
    private float f80180f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f80181g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f80182h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f80183i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f80184j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2 = context;
        f0.p(context, "context");
        this.f80177c = 1.0f;
        this.f80178d = 1.0f;
        this.f80179e = 1.0f;
        this.f80180f = 1.0f;
        this.f80182h = true;
        this.f80183i = true;
        this.f80184j = true;
        Context context3 = context;
        WheelAmPmView wheelAmPmView = new WheelAmPmView(context3, (AttributeSet) null, 0, 6, (u) null);
        WheelHourView wheelHourView = new WheelHourView(context3, (AttributeSet) null, 0, 6, (u) null);
        WheelMinuteView wheelMinuteView = new WheelMinuteView(context3, (AttributeSet) null, 0, 6, (u) null);
        WheelSecondView wheelSecondView = new WheelSecondView(context3, (AttributeSet) null, 0, 6, (u) null);
        wheelAmPmView.setId(b.h.wheel_am_pm);
        wheelHourView.setId(b.h.wheel_hour);
        wheelMinuteView.setId(b.h.wheel_minute);
        wheelSecondView.setId(b.h.wheel_second);
        this.f80175a = new f(wheelAmPmView, wheelHourView, wheelMinuteView, wheelSecondView);
        if (attributeSet != null) {
            b(context, attributeSet);
        }
        a(wheelAmPmView, wheelHourView, wheelMinuteView, wheelSecondView);
        setShowHour(this.f80182h);
        setShowMinute(this.f80183i);
        setShowSecond(this.f80184j);
        set24Hour(this.f80181g);
        setMinuteTextFormatter(new a((String) null, 1, (u) null));
        setSecondTextFormatter(new a((String) null, 1, (u) null));
        WheelView.MeasureType measureType = WheelView.MeasureType.MAX_LENGTH;
        WheelView.MeasureType measureType2 = WheelView.MeasureType.MAX_LENGTH_WITH_NUM;
        WheelView.MeasureType measureType3 = WheelView.MeasureType.SAME_WIDTH_WITH_NUM;
        setMaxTextWidthMeasureType(measureType, measureType2, measureType3, measureType3);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TimePickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void a(WheelAmPmView wheelAmPmView, WheelHourView wheelHourView, WheelMinuteView wheelMinuteView, WheelSecondView wheelSecondView) {
        int i10 = 0;
        setOrientation(0);
        if (!this.f80176b) {
            i10 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i10, -2);
        layoutParams.gravity = 16;
        layoutParams2.gravity = 16;
        layoutParams3.gravity = 16;
        layoutParams4.gravity = 16;
        if (this.f80176b) {
            layoutParams.weight = this.f80177c;
            layoutParams2.weight = this.f80178d;
            layoutParams3.weight = this.f80179e;
            layoutParams4.weight = this.f80180f;
        }
        addView(wheelAmPmView, layoutParams);
        addView(wheelHourView, layoutParams2);
        addView(wheelMinuteView, layoutParams3);
        addView(wheelSecondView, layoutParams4);
    }

    private final void b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TimePickerView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…styleable.TimePickerView)");
        this.f80181g = obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_is24Hour, f.f87447h.a(context));
        this.f80176b = obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_widthWeightMode, false);
        this.f80177c = obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_amPmWeight, 1.0f);
        this.f80178d = obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_hourWeight, 1.0f);
        this.f80179e = obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_minuteWeight, 1.0f);
        this.f80180f = obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_secondWeight, 1.0f);
        this.f80182h = obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showHour, true);
        this.f80183i = obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showMinute, true);
        this.f80184j = obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showSecond, true);
        setVisibleItems(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_visibleItems, 5));
        int i10 = b.q.TimePickerView_tpv_lineSpacing;
        WheelView.a aVar = WheelView.Companion;
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(i10, aVar.h()));
        setCyclic(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_cyclic, true));
        setTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_textSize, aVar.k()));
        setTextAlign(aVar.d(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_textAlign, 1)));
        setTextPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_textPadding, aVar.j()));
        CharSequence text = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_amPmLeftText);
        CharSequence charSequence = "";
        if (text == null) {
            text = charSequence;
        }
        CharSequence text2 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_hourLeftText);
        if (text2 == null) {
            text2 = charSequence;
        }
        CharSequence text3 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_minuteLeftText);
        if (text3 == null) {
            text3 = charSequence;
        }
        CharSequence text4 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_secondLeftText);
        if (text4 == null) {
            text4 = charSequence;
        }
        setLeftText(text, text2, text3, text4);
        CharSequence text5 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_amPmRightText);
        if (text5 == null) {
            text5 = charSequence;
        }
        CharSequence text6 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_hourRightText);
        if (text6 == null) {
            text6 = charSequence;
        }
        CharSequence text7 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_minuteRightText);
        if (text7 == null) {
            text7 = charSequence;
        }
        CharSequence text8 = obtainStyledAttributes.getText(b.q.TimePickerView_tpv_secondRightText);
        if (text8 != null) {
            charSequence = text8;
        }
        setRightText(text5, text6, text7, charSequence);
        setLeftTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_leftTextSize, aVar.k()));
        setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextSize, aVar.k()));
        setLeftTextMarginRight(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_leftTextMarginRight, aVar.j()));
        setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextMarginLeft, aVar.j()));
        setLeftTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_leftTextColor, -16777216));
        setRightTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_rightTextColor, -16777216));
        setLeftTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_leftTextGravity, 0)));
        setRightTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_rightTextGravity, 0)));
        setNormalTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_normalTextColor, WheelView.DEFAULT_NORMAL_TEXT_COLOR));
        setSelectedTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_selectedTextColor, -16777216));
        setShowDivider(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showDivider, false));
        setDividerType(aVar.c(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_dividerType, 0)));
        setDividerColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_dividerColor, -16777216));
        setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerHeight, aVar.g()));
        setWheelDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerPadding, aVar.j()));
        setDividerOffsetY(obtainStyledAttributes.getDimensionPixelOffset(b.q.TimePickerView_tpv_dividerOffsetY, 0));
        setCurved(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_curved, true));
        setCurvedArcDirection(aVar.b(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_curvedArcDirectionFactor, 0.75f));
        setShowCurtain(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showCurtain, false));
        setCurtainColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_curtainColor, 0));
        obtainStyledAttributes.recycle();
    }

    public boolean e() {
        return this.f80175a.e();
    }

    public boolean f() {
        return this.f80175a.f();
    }

    public int getSelectedHour() {
        return this.f80175a.getSelectedHour();
    }

    public int getSelectedMinute() {
        return this.f80175a.getSelectedMinute();
    }

    public int getSelectedSecond() {
        return this.f80175a.getSelectedSecond();
    }

    @NotNull
    public WheelAmPmView getWheelAmPmView() {
        return this.f80175a.getWheelAmPmView();
    }

    @NotNull
    public WheelHourView getWheelHourView() {
        return this.f80175a.getWheelHourView();
    }

    @NotNull
    public WheelMinuteView getWheelMinuteView() {
        return this.f80175a.getWheelMinuteView();
    }

    @NotNull
    public WheelSecondView getWheelSecondView() {
        return this.f80175a.getWheelSecondView();
    }

    public void set24Hour(boolean z10) {
        this.f80175a.set24Hour(z10);
    }

    public void setAmPmMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80175a.setAmPmMaxTextWidthMeasureType(measureType);
    }

    public void setAmPmTextHandler(@NotNull uk.a aVar) {
        f0.p(aVar, "textHandler");
        this.f80175a.setAmPmTextHandler(aVar);
    }

    public void setAutoFitTextSize(boolean z10) {
        this.f80175a.setAutoFitTextSize(z10);
    }

    public void setCurtainColor(@ColorInt int i10) {
        this.f80175a.setCurtainColor(i10);
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        this.f80175a.setCurtainColorRes(i10);
    }

    public void setCurved(boolean z10) {
        this.f80175a.setCurved(z10);
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        this.f80175a.setCurvedArcDirection(curvedArcDirection);
    }

    public void setCurvedArcDirectionFactor(float f10) {
        this.f80175a.setCurvedArcDirectionFactor(f10);
    }

    public void setCyclic(boolean z10) {
        this.f80175a.setCyclic(z10);
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f80175a.setDividerCap(cap);
    }

    public void setDividerColor(@ColorInt int i10) {
        this.f80175a.setDividerColor(i10);
    }

    public void setDividerColorRes(@ColorRes int i10) {
        this.f80175a.setDividerColorRes(i10);
    }

    public void setDividerHeight(float f10) {
        this.f80175a.setDividerHeight(f10);
    }

    public void setDividerHeight(int i10) {
        this.f80175a.setDividerHeight(i10);
    }

    public void setDividerOffsetY(float f10) {
        this.f80175a.setDividerOffsetY(f10);
    }

    public void setDividerOffsetY(int i10) {
        this.f80175a.setDividerOffsetY(i10);
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f80175a.setDividerType(dividerType);
    }

    public void setHourMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80175a.setHourMaxTextWidthMeasureType(measureType);
    }

    public void setHourTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80175a.setHourTextFormatter(aVar);
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        this.f80175a.setLeftText(charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        this.f80175a.setLeftText(charSequence, charSequence2, charSequence3, charSequence4);
    }

    public void setLeftTextColor(@ColorInt int i10) {
        this.f80175a.setLeftTextColor(i10);
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        this.f80175a.setLeftTextColorRes(i10);
    }

    public void setLeftTextGravity(int i10) {
        this.f80175a.setLeftTextGravity(i10);
    }

    public void setLeftTextMarginRight(float f10) {
        this.f80175a.setLeftTextMarginRight(f10);
    }

    public void setLeftTextMarginRight(int i10) {
        this.f80175a.setLeftTextMarginRight(i10);
    }

    public void setLeftTextSize(float f10) {
        this.f80175a.setLeftTextSize(f10);
    }

    public void setLeftTextSize(int i10) {
        this.f80175a.setLeftTextSize(i10);
    }

    public void setLineSpacing(float f10) {
        this.f80175a.setLineSpacing(f10);
    }

    public void setLineSpacing(int i10) {
        this.f80175a.setLineSpacing(i10);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80175a.setMaxTextWidthMeasureType(measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3, @NotNull WheelView.MeasureType measureType4) {
        f0.p(measureType, "amPmType");
        f0.p(measureType2, "hourType");
        f0.p(measureType3, "minuteType");
        f0.p(measureType4, "secondType");
        this.f80175a.setMaxTextWidthMeasureType(measureType, measureType2, measureType3, measureType4);
    }

    public void setMinTextSize(float f10) {
        this.f80175a.setMinTextSize(f10);
    }

    public void setMinTextSize(int i10) {
        this.f80175a.setMinTextSize(i10);
    }

    public void setMinuteMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80175a.setMinuteMaxTextWidthMeasureType(measureType);
    }

    public void setMinuteTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80175a.setMinuteTextFormatter(aVar);
    }

    public void setNormalTextColor(@ColorInt int i10) {
        this.f80175a.setNormalTextColor(i10);
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        this.f80175a.setNormalTextColorRes(i10);
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f80175a.setOnScrollChangedListener(cVar);
    }

    public void setOnTimeSelectedListener(@Nullable uk.g gVar) {
        this.f80175a.setOnTimeSelectedListener(gVar);
    }

    public void setRefractRatio(float f10) {
        this.f80175a.setRefractRatio(f10);
    }

    public void setResetSelectedPosition(boolean z10) {
        this.f80175a.setResetSelectedPosition(z10);
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, org.bouncycastle.i18n.e.f16351i);
        this.f80175a.setRightText(charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        this.f80175a.setRightText(charSequence, charSequence2, charSequence3, charSequence4);
    }

    public void setRightTextColor(@ColorInt int i10) {
        this.f80175a.setRightTextColor(i10);
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        this.f80175a.setRightTextColorRes(i10);
    }

    public void setRightTextGravity(int i10) {
        this.f80175a.setRightTextGravity(i10);
    }

    public void setRightTextMarginLeft(float f10) {
        this.f80175a.setRightTextMarginLeft(f10);
    }

    public void setRightTextMarginLeft(int i10) {
        this.f80175a.setRightTextMarginLeft(i10);
    }

    public void setRightTextSize(float f10) {
        this.f80175a.setRightTextSize(f10);
    }

    public void setRightTextSize(int i10) {
        this.f80175a.setRightTextSize(i10);
    }

    public void setSecondMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80175a.setSecondMaxTextWidthMeasureType(measureType);
    }

    public void setSecondTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80175a.setSecondTextFormatter(aVar);
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        this.f80175a.setSelectedTextColor(i10);
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        this.f80175a.setSelectedTextColorRes(i10);
    }

    public void setShowCurtain(boolean z10) {
        this.f80175a.setShowCurtain(z10);
    }

    public void setShowDivider(boolean z10) {
        this.f80175a.setShowDivider(z10);
    }

    public void setShowHour(boolean z10) {
        this.f80175a.setShowHour(z10);
    }

    public void setShowMinute(boolean z10) {
        this.f80175a.setShowMinute(z10);
    }

    public void setShowSecond(boolean z10) {
        this.f80175a.setShowSecond(z10);
    }

    public void setSoundEffect(boolean z10) {
        this.f80175a.setSoundEffect(z10);
    }

    public void setSoundResource(@RawRes int i10) {
        this.f80175a.setSoundResource(i10);
    }

    public void setSoundVolume(float f10) {
        this.f80175a.setSoundVolume(f10);
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        this.f80175a.setTextAlign(align);
    }

    public void setTextPadding(float f10) {
        this.f80175a.setTextPadding(f10);
    }

    public void setTextPadding(int i10) {
        this.f80175a.setTextPadding(i10);
    }

    public void setTextPaddingLeft(float f10) {
        this.f80175a.setTextPaddingLeft(f10);
    }

    public void setTextPaddingLeft(int i10) {
        this.f80175a.setTextPaddingLeft(i10);
    }

    public void setTextPaddingRight(float f10) {
        this.f80175a.setTextPaddingRight(f10);
    }

    public void setTextPaddingRight(int i10) {
        this.f80175a.setTextPaddingRight(i10);
    }

    public void setTextSize(float f10) {
        this.f80175a.setTextSize(f10);
    }

    public void setTextSize(int i10) {
        this.f80175a.setTextSize(i10);
    }

    public void setTime(int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f80175a.setTime(i10, i11, i12, z10, z11);
    }

    public void setTime(@NotNull Calendar calendar, boolean z10) {
        f0.p(calendar, "calendar");
        this.f80175a.setTime(calendar, z10);
    }

    public void setTimeFor12(int i10, int i11, int i12, boolean z10) {
        this.f80175a.setTimeFor12(i10, i11, i12, z10);
    }

    public void setTimeFor24(int i10, int i11, int i12) {
        this.f80175a.setTimeFor24(i10, i11, i12);
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        this.f80175a.setTypeface(typeface);
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        this.f80175a.setTypeface(typeface, z10);
    }

    public void setVisibleItems(int i10) {
        this.f80175a.setVisibleItems(i10);
    }

    public void setWheelDividerPadding(float f10) {
        this.f80175a.setWheelDividerPadding(f10);
    }

    public void setWheelDividerPadding(int i10) {
        this.f80175a.setWheelDividerPadding(i10);
    }
}
