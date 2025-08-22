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
import com.zyyoona7.picker.ex.WheelDayView;
import com.zyyoona7.picker.ex.WheelMonthView;
import com.zyyoona7.picker.ex.WheelYearView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.formatter.c;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.a;
import tk.b;
import tk.g;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B*\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\t\b\u0002\u0010Ã\u0001\u001a\u00020\u001b¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016J \u0010!\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001bH\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u001fH\u0016J\u0018\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020)H\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010+\u001a\u00020\"H\u0016J\u0018\u0010(\u001a\u00020\b2\u0006\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0016J\u0018\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH\u0016J \u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020)H\u0016J\u0018\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"H\u0016J \u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\"2\u0006\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016J\u0010\u00107\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016J \u00109\u001a\u00020\b2\u0006\u0010:\u001a\u0002042\u0006\u0010;\u001a\u0002042\u0006\u0010<\u001a\u000204H\u0016J\b\u0010=\u001a\u00020\u001fH\u0016J\b\u0010?\u001a\u00020>H\u0016J\b\u0010@\u001a\u00020\u001bH\u0016J\b\u0010A\u001a\u00020\u001bH\u0016J\b\u0010B\u001a\u00020\u001bH\u0016J\b\u0010C\u001a\u00020\nH\u0016J\b\u0010D\u001a\u00020\fH\u0016J\b\u0010E\u001a\u00020\u000eH\u0016J\u0010\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u001bH\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u001bH\u0016J\u0010\u0010I\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0016J\u0010\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020/H\u0016J\u0010\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u001bH\u0016J\u0010\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0010\u0010R\u001a\u00020\b2\u0006\u0010Q\u001a\u00020/H\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u001bH\u0016J\u0010\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020JH\u0016J\u0010\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016J\u0012\u0010Z\u001a\u00020\b2\b\b\u0001\u0010Y\u001a\u00020\u001bH\u0016J\u0012\u0010\\\u001a\u00020\b2\b\b\u0001\u0010[\u001a\u00020\u001bH\u0016J\u0012\u0010]\u001a\u00020\b2\b\b\u0001\u0010Y\u001a\u00020\u001bH\u0016J\u0012\u0010^\u001a\u00020\b2\b\b\u0001\u0010[\u001a\u00020\u001bH\u0016J\u0010\u0010`\u001a\u00020\b2\u0006\u0010_\u001a\u00020\u001bH\u0016J\u0010\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020JH\u0016J\u0010\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020\u001bH\u0016J\u0010\u0010c\u001a\u00020\b2\u0006\u0010d\u001a\u00020JH\u0016J\u0010\u0010f\u001a\u00020\b2\u0006\u0010e\u001a\u00020\u001bH\u0016J\u0010\u0010f\u001a\u00020\b2\u0006\u0010g\u001a\u00020JH\u0016J\u0010\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020hH\u0016J\u0018\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020/H\u0016J\u0010\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020/H\u0016J\u0012\u0010o\u001a\u00020\b2\b\b\u0001\u0010n\u001a\u00020\u001bH\u0016J\u0012\u0010q\u001a\u00020\b2\b\b\u0001\u0010p\u001a\u00020\u001bH\u0016J\u0010\u0010s\u001a\u00020\b2\u0006\u0010r\u001a\u00020\u001bH\u0016J\u0010\u0010s\u001a\u00020\b2\u0006\u0010t\u001a\u00020JH\u0016J\u0010\u0010w\u001a\u00020\b2\u0006\u0010v\u001a\u00020uH\u0016J\u0010\u0010x\u001a\u00020\b2\u0006\u0010_\u001a\u00020\u001bH\u0016J\u0010\u0010x\u001a\u00020\b2\u0006\u0010a\u001a\u00020JH\u0016J\u0010\u0010{\u001a\u00020\b2\u0006\u0010z\u001a\u00020yH\u0016J\u0010\u0010}\u001a\u00020\b2\u0006\u0010|\u001a\u00020\u001bH\u0016J\u0010\u0010}\u001a\u00020\b2\u0006\u0010~\u001a\u00020JH\u0016J\u0011\u0010\u0001\u001a\u00020\b2\u0006\u0010\u001a\u00020/H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u001bH\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0014\u0010\u0001\u001a\u00020\b2\t\b\u0001\u0010\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020JH\u0016J\u0012\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020/H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010 \u0001\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u001bH\u0016J\u0011\u0010 \u0001\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0011\u0010¡\u0001\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u001bH\u0016J\u0011\u0010¡\u0001\u001a\u00020\b2\u0006\u0010P\u001a\u00020JH\u0016J\u0014\u0010£\u0001\u001a\u00020\b2\t\b\u0001\u0010¢\u0001\u001a\u00020\u001bH\u0016J\u0014\u0010¥\u0001\u001a\u00020\b2\t\b\u0001\u0010¤\u0001\u001a\u00020\u001bH\u0016J\u0014\u0010¦\u0001\u001a\u00020\b2\t\b\u0001\u0010¢\u0001\u001a\u00020\u001bH\u0016J\u0014\u0010§\u0001\u001a\u00020\b2\t\b\u0001\u0010¤\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010©\u0001\u001a\u00020\b2\u0007\u0010¨\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010©\u0001\u001a\u00020\b2\u0007\u0010ª\u0001\u001a\u00020JH\u0016J\u0012\u0010¬\u0001\u001a\u00020\b2\u0007\u0010«\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010¬\u0001\u001a\u00020\b2\u0007\u0010­\u0001\u001a\u00020JH\u0016J\u0012\u0010¯\u0001\u001a\u00020\b2\u0007\u0010®\u0001\u001a\u00020\u001bH\u0016J\u0012\u0010°\u0001\u001a\u00020\b2\u0007\u0010®\u0001\u001a\u00020\u001bH\u0016R\u0017\u0010³\u0001\u001a\u00030±\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010²\u0001R\u0018\u0010µ\u0001\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\t\u0010´\u0001R\u0019\u0010¸\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010º\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u0019\u0010¼\u0001\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010·\u0001R\u0019\u0010¾\u0001\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010´\u0001R\u0019\u0010À\u0001\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010´\u0001R\u0019\u0010Â\u0001\u001a\u00020/8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010´\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/zyyoona7/picker/DatePickerView;", "Landroid/widget/LinearLayout;", "Ltk/a;", "Ltk/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "b", "Lcom/zyyoona7/picker/ex/WheelYearView;", "wheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "wheelMonthView", "Lcom/zyyoona7/picker/ex/WheelDayView;", "wheelDayView", "a", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setYearTextFormatter", "setMonthTextFormatter", "setDayTextFormatter", "Luk/c;", "listener", "setOnDateSelectedListener", "Lvk/c;", "setOnScrollChangedListener", "", "startYear", "endYear", "setYearRange", "Ljava/util/Date;", "date", "setSelectedDate", "Ljava/util/Calendar;", "calendar", "year", "month", "day", "maxDate", "setMaxSelectedDate", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "maxCalendar", "minDate", "setDateRange", "minCalendar", "", "isShow", "setShowYear", "setShowMonth", "setShowDay", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setYearMaxTextWidthMeasureType", "setMonthMaxTextWidthMeasureType", "setDayMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "yearType", "monthType", "dayType", "getSelectedDate", "", "getSelectedDateStr", "getSelectedYear", "getSelectedMonth", "getSelectedDay", "getWheelYearView", "getWheelMonthView", "getWheelDayView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "yearLeft", "monthLeft", "dayLeft", "setRightText", "yearRight", "monthRight", "dayRight", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Ltk/b;", "Ltk/b;", "datePickerHelper", "Z", "widthWeightMode", "c", "F", "yearWeight", "d", "monthWeight", "e", "dayWeight", "f", "isShowYear", "g", "isShowMonth", "h", "isSHowDay", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class DatePickerView extends LinearLayout implements a, g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f80166a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f80167b;

    /* renamed from: c  reason: collision with root package name */
    private float f80168c;

    /* renamed from: d  reason: collision with root package name */
    private float f80169d;

    /* renamed from: e  reason: collision with root package name */
    private float f80170e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f80171f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f80172g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f80173h;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DatePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DatePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DatePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f80168c = 1.0f;
        this.f80169d = 1.0f;
        this.f80170e = 1.0f;
        this.f80171f = true;
        this.f80172g = true;
        this.f80173h = true;
        WheelYearView wheelYearView = new WheelYearView(context, (AttributeSet) null, 0, 6, (u) null);
        WheelMonthView wheelMonthView = new WheelMonthView(context, (AttributeSet) null, 0, 6, (u) null);
        WheelDayView wheelDayView = new WheelDayView(context, (AttributeSet) null, 0, 6, (u) null);
        wheelYearView.setId(b.h.wheel_year);
        wheelMonthView.setId(b.h.wheel_month);
        wheelDayView.setId(b.h.wheel_day);
        this.f80166a = new tk.b(wheelYearView, wheelMonthView, wheelDayView);
        if (attributeSet != null) {
            b(context, attributeSet);
        }
        a(wheelYearView, wheelMonthView, wheelDayView);
        setShowYear(this.f80171f);
        setShowMonth(this.f80172g);
        setShowDay(this.f80173h);
        wheelYearView.setTextFormatter((c) new com.zyyoona7.wheel.formatter.a("%04d"));
        wheelMonthView.setTextFormatter((c) new com.zyyoona7.wheel.formatter.a(TimeModel.f25382h));
        wheelDayView.setTextFormatter((c) new com.zyyoona7.wheel.formatter.a(TimeModel.f25382h));
        setMaxTextWidthMeasureType(WheelView.MeasureType.SAME_WIDTH_WITH_NUM);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DatePickerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void a(WheelYearView wheelYearView, WheelMonthView wheelMonthView, WheelDayView wheelDayView) {
        int i10 = 0;
        setOrientation(0);
        if (!this.f80167b) {
            i10 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i10, -2);
        layoutParams.gravity = 16;
        layoutParams2.gravity = 16;
        layoutParams3.gravity = 16;
        if (this.f80167b) {
            layoutParams.weight = this.f80168c;
            layoutParams2.weight = this.f80169d;
            layoutParams3.weight = this.f80170e;
        }
        addView(wheelYearView, layoutParams);
        addView(wheelMonthView, layoutParams2);
        addView(wheelDayView, layoutParams3);
    }

    private final void b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.DatePickerView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…styleable.DatePickerView)");
        this.f80167b = obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_widthWeightMode, false);
        this.f80168c = obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_yearWeight, 1.0f);
        this.f80169d = obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_monthWeight, 1.0f);
        this.f80170e = obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_dayWeight, 1.0f);
        this.f80171f = obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showYear, true);
        this.f80172g = obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showMonth, true);
        this.f80173h = obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showDay, true);
        int i10 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_startYear, -1);
        int i11 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_endYear, -1);
        if (i10 > 0 && i11 > 0 && i11 >= i10) {
            setYearRange(i10, i11);
        }
        int i12 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedYear, -1);
        int i13 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedMonth, -1);
        int i14 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedDay, -1);
        if (i12 > 0 && i13 > 0 && i14 > 0) {
            setSelectedDate(i12, i13, i14);
        }
        setVisibleItems(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_visibleItems, 5));
        int i15 = b.q.DatePickerView_dpv_lineSpacing;
        WheelView.a aVar = WheelView.Companion;
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(i15, aVar.h()));
        setCyclic(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_cyclic, false));
        setTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_textSize, aVar.k()));
        setTextAlign(aVar.d(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_textAlign, 1)));
        setTextPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_textPadding, aVar.j()));
        CharSequence text = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_yearLeftText);
        CharSequence charSequence = "";
        if (text == null) {
            text = charSequence;
        }
        CharSequence text2 = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_monthLeftText);
        if (text2 == null) {
            text2 = charSequence;
        }
        CharSequence text3 = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_dayLeftText);
        if (text3 == null) {
            text3 = charSequence;
        }
        setLeftText(text, text2, text3);
        CharSequence text4 = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_yearRightText);
        if (text4 == null) {
            text4 = charSequence;
        }
        CharSequence text5 = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_monthRightText);
        if (text5 == null) {
            text5 = charSequence;
        }
        CharSequence text6 = obtainStyledAttributes.getText(b.q.DatePickerView_dpv_dayRightText);
        if (text6 != null) {
            charSequence = text6;
        }
        setRightText(text4, text5, charSequence);
        setLeftTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_leftTextSize, aVar.k()));
        setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_rightTextSize, aVar.k()));
        setLeftTextMarginRight(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_leftTextMarginRight, aVar.j()));
        setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_rightTextMarginLeft, aVar.j()));
        setLeftTextColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_leftTextColor, -16777216));
        setRightTextColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_rightTextColor, -16777216));
        setLeftTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_leftTextGravity, 0)));
        setRightTextGravity(aVar.e(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_rightTextGravity, 0)));
        setNormalTextColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_normalTextColor, WheelView.DEFAULT_NORMAL_TEXT_COLOR));
        setSelectedTextColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_selectedTextColor, -16777216));
        setShowDivider(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showDivider, false));
        setDividerType(aVar.c(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_dividerType, 0)));
        setDividerColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_dividerColor, -16777216));
        setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_dividerHeight, aVar.g()));
        setWheelDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.DatePickerView_dpv_dividerPadding, aVar.j()));
        setDividerOffsetY(obtainStyledAttributes.getDimensionPixelOffset(b.q.DatePickerView_dpv_dividerOffsetY, 0));
        setCurved(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_curved, true));
        setCurvedArcDirection(aVar.b(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_curvedArcDirectionFactor, 0.75f));
        setShowCurtain(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showCurtain, false));
        setCurtainColor(obtainStyledAttributes.getColor(b.q.DatePickerView_dpv_curtainColor, 0));
        obtainStyledAttributes.recycle();
    }

    @NotNull
    public Date getSelectedDate() {
        return this.f80166a.getSelectedDate();
    }

    @NotNull
    public String getSelectedDateStr() {
        return this.f80166a.getSelectedDateStr();
    }

    public int getSelectedDay() {
        return this.f80166a.getSelectedDay();
    }

    public int getSelectedMonth() {
        return this.f80166a.getSelectedMonth();
    }

    public int getSelectedYear() {
        return this.f80166a.getSelectedYear();
    }

    @NotNull
    public WheelDayView getWheelDayView() {
        return this.f80166a.getWheelDayView();
    }

    @NotNull
    public WheelMonthView getWheelMonthView() {
        return this.f80166a.getWheelMonthView();
    }

    @NotNull
    public WheelYearView getWheelYearView() {
        return this.f80166a.getWheelYearView();
    }

    public void setAutoFitTextSize(boolean z10) {
        this.f80166a.setAutoFitTextSize(z10);
    }

    public void setCurtainColor(@ColorInt int i10) {
        this.f80166a.setCurtainColor(i10);
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        this.f80166a.setCurtainColorRes(i10);
    }

    public void setCurved(boolean z10) {
        this.f80166a.setCurved(z10);
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        this.f80166a.setCurvedArcDirection(curvedArcDirection);
    }

    public void setCurvedArcDirectionFactor(float f10) {
        this.f80166a.setCurvedArcDirectionFactor(f10);
    }

    public void setCyclic(boolean z10) {
        this.f80166a.setCyclic(z10);
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        this.f80166a.setDateRange(calendar, calendar2);
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        this.f80166a.setDateRange(calendar, calendar2, overRangeMode);
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        this.f80166a.setDateRange(date, date2);
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        this.f80166a.setDateRange(date, date2, overRangeMode);
    }

    public void setDayMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80166a.setDayMaxTextWidthMeasureType(measureType);
    }

    public void setDayTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80166a.setDayTextFormatter(aVar);
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f80166a.setDividerCap(cap);
    }

    public void setDividerColor(@ColorInt int i10) {
        this.f80166a.setDividerColor(i10);
    }

    public void setDividerColorRes(@ColorRes int i10) {
        this.f80166a.setDividerColorRes(i10);
    }

    public void setDividerHeight(float f10) {
        this.f80166a.setDividerHeight(f10);
    }

    public void setDividerHeight(int i10) {
        this.f80166a.setDividerHeight(i10);
    }

    public void setDividerOffsetY(float f10) {
        this.f80166a.setDividerOffsetY(f10);
    }

    public void setDividerOffsetY(int i10) {
        this.f80166a.setDividerOffsetY(i10);
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f80166a.setDividerType(dividerType);
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f80166a.setLeftText(charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearLeft");
        f0.p(charSequence2, "monthLeft");
        f0.p(charSequence3, "dayLeft");
        this.f80166a.setLeftText(charSequence, charSequence2, charSequence3);
    }

    public void setLeftTextColor(@ColorInt int i10) {
        this.f80166a.setLeftTextColor(i10);
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        this.f80166a.setLeftTextColorRes(i10);
    }

    public void setLeftTextGravity(int i10) {
        this.f80166a.setLeftTextGravity(i10);
    }

    public void setLeftTextMarginRight(float f10) {
        this.f80166a.setLeftTextMarginRight(f10);
    }

    public void setLeftTextMarginRight(int i10) {
        this.f80166a.setLeftTextMarginRight(i10);
    }

    public void setLeftTextSize(float f10) {
        this.f80166a.setLeftTextSize(f10);
    }

    public void setLeftTextSize(int i10) {
        this.f80166a.setLeftTextSize(i10);
    }

    public void setLineSpacing(float f10) {
        this.f80166a.setLineSpacing(f10);
    }

    public void setLineSpacing(int i10) {
        this.f80166a.setLineSpacing(i10);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "maxCalendar");
        this.f80166a.setMaxSelectedDate(calendar);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        this.f80166a.setMaxSelectedDate(calendar, overRangeMode);
    }

    public void setMaxSelectedDate(@NotNull Date date) {
        f0.p(date, "maxDate");
        this.f80166a.setMaxSelectedDate(date);
    }

    public void setMaxSelectedDate(@NotNull Date date, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        this.f80166a.setMaxSelectedDate(date, overRangeMode);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80166a.setMaxTextWidthMeasureType(measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3) {
        f0.p(measureType, "yearType");
        f0.p(measureType2, "monthType");
        f0.p(measureType3, "dayType");
        this.f80166a.setMaxTextWidthMeasureType(measureType, measureType2, measureType3);
    }

    public void setMinTextSize(float f10) {
        this.f80166a.setMinTextSize(f10);
    }

    public void setMinTextSize(int i10) {
        this.f80166a.setMinTextSize(i10);
    }

    public void setMonthMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80166a.setMonthMaxTextWidthMeasureType(measureType);
    }

    public void setMonthTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80166a.setMonthTextFormatter(aVar);
    }

    public void setNormalTextColor(@ColorInt int i10) {
        this.f80166a.setNormalTextColor(i10);
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        this.f80166a.setNormalTextColorRes(i10);
    }

    public void setOnDateSelectedListener(@Nullable uk.c cVar) {
        this.f80166a.setOnDateSelectedListener(cVar);
    }

    public void setOnScrollChangedListener(@Nullable vk.c cVar) {
        this.f80166a.setOnScrollChangedListener(cVar);
    }

    public void setRefractRatio(float f10) {
        this.f80166a.setRefractRatio(f10);
    }

    public void setResetSelectedPosition(boolean z10) {
        this.f80166a.setResetSelectedPosition(z10);
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f80166a.setRightText(charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearRight");
        f0.p(charSequence2, "monthRight");
        f0.p(charSequence3, "dayRight");
        this.f80166a.setRightText(charSequence, charSequence2, charSequence3);
    }

    public void setRightTextColor(@ColorInt int i10) {
        this.f80166a.setRightTextColor(i10);
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        this.f80166a.setRightTextColorRes(i10);
    }

    public void setRightTextGravity(int i10) {
        this.f80166a.setRightTextGravity(i10);
    }

    public void setRightTextMarginLeft(float f10) {
        this.f80166a.setRightTextMarginLeft(f10);
    }

    public void setRightTextMarginLeft(int i10) {
        this.f80166a.setRightTextMarginLeft(i10);
    }

    public void setRightTextSize(float f10) {
        this.f80166a.setRightTextSize(f10);
    }

    public void setRightTextSize(int i10) {
        this.f80166a.setRightTextSize(i10);
    }

    public void setSelectedDate(int i10, int i11, int i12) {
        this.f80166a.setSelectedDate(i10, i11, i12);
    }

    public void setSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "calendar");
        this.f80166a.setSelectedDate(calendar);
    }

    public void setSelectedDate(@NotNull Date date) {
        f0.p(date, "date");
        this.f80166a.setSelectedDate(date);
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        this.f80166a.setSelectedTextColor(i10);
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        this.f80166a.setSelectedTextColorRes(i10);
    }

    public void setShowCurtain(boolean z10) {
        this.f80166a.setShowCurtain(z10);
    }

    public void setShowDay(boolean z10) {
        this.f80166a.setShowDay(z10);
    }

    public void setShowDivider(boolean z10) {
        this.f80166a.setShowDivider(z10);
    }

    public void setShowMonth(boolean z10) {
        this.f80166a.setShowMonth(z10);
    }

    public void setShowYear(boolean z10) {
        this.f80166a.setShowYear(z10);
    }

    public void setSoundEffect(boolean z10) {
        this.f80166a.setSoundEffect(z10);
    }

    public void setSoundResource(@RawRes int i10) {
        this.f80166a.setSoundResource(i10);
    }

    public void setSoundVolume(float f10) {
        this.f80166a.setSoundVolume(f10);
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        this.f80166a.setTextAlign(align);
    }

    public void setTextPadding(float f10) {
        this.f80166a.setTextPadding(f10);
    }

    public void setTextPadding(int i10) {
        this.f80166a.setTextPadding(i10);
    }

    public void setTextPaddingLeft(float f10) {
        this.f80166a.setTextPaddingLeft(f10);
    }

    public void setTextPaddingLeft(int i10) {
        this.f80166a.setTextPaddingLeft(i10);
    }

    public void setTextPaddingRight(float f10) {
        this.f80166a.setTextPaddingRight(f10);
    }

    public void setTextPaddingRight(int i10) {
        this.f80166a.setTextPaddingRight(i10);
    }

    public void setTextSize(float f10) {
        this.f80166a.setTextSize(f10);
    }

    public void setTextSize(int i10) {
        this.f80166a.setTextSize(i10);
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        this.f80166a.setTypeface(typeface);
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        this.f80166a.setTypeface(typeface, z10);
    }

    public void setVisibleItems(int i10) {
        this.f80166a.setVisibleItems(i10);
    }

    public void setWheelDividerPadding(float f10) {
        this.f80166a.setWheelDividerPadding(f10);
    }

    public void setWheelDividerPadding(int i10) {
        this.f80166a.setWheelDividerPadding(i10);
    }

    public void setYearMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f80166a.setYearMaxTextWidthMeasureType(measureType);
    }

    public void setYearRange(int i10, int i11) {
        this.f80166a.setYearRange(i10, i11);
    }

    public void setYearTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f80166a.setYearTextFormatter(aVar);
    }
}
