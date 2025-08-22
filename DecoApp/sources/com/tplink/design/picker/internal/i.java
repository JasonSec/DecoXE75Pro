package com.tplink.design.picker.internal;

import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.tplink.design.picker.TPDatePickerView;
import com.zyyoona7.picker.ex.WheelDayView;
import com.zyyoona7.picker.ex.WheelMonthView;
import com.zyyoona7.picker.ex.WheelYearView;
import com.zyyoona7.wheel.WheelView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.codec.language.l;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.g;
import vk.b;
import vk.c;

@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u0000 Þ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0013B4\u0012\b\u0010¿\u0001\u001a\u00030½\u0001\u0012\t\u0010Á\u0001\u001a\u0004\u0018\u00010L\u0012\t\u0010Ã\u0001\u001a\u0004\u0018\u00010N\u0012\t\u0010Æ\u0001\u001a\u0004\u0018\u00010P¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J \u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J$\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001e\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010!\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016J \u0010$\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0010\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\"H\u0016J\u0018\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016J\u0010\u0010+\u001a\u00020\n2\u0006\u0010.\u001a\u00020%H\u0016J\u0018\u0010+\u001a\u00020\n2\u0006\u0010.\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0016J\u0018\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"H\u0016J \u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016J\u0018\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020%2\u0006\u0010.\u001a\u00020%H\u0016J \u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020%2\u0006\u0010.\u001a\u00020%2\u0006\u0010-\u001a\u00020,H\u0016J\b\u00102\u001a\u00020\"H\u0016J\u0010\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00106\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00107\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016J\u0010\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016J\u0010\u0010;\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016J\u0010\u0010<\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016J\u0010\u0010=\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016J \u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u0002082\u0006\u0010?\u001a\u0002082\u0006\u0010@\u001a\u000208H\u0016J\b\u0010B\u001a\u00020AH\u0016J\b\u0010C\u001a\u00020\u0007H\u0016J\b\u0010D\u001a\u00020\u0007H\u0016J\b\u0010E\u001a\u00020\u0007H\u0016J\b\u0010G\u001a\u00020FH\u0016J\b\u0010I\u001a\u00020HH\u0016J\b\u0010K\u001a\u00020JH\u0016J\b\u0010M\u001a\u00020LH\u0016J\b\u0010O\u001a\u00020NH\u0016J\b\u0010Q\u001a\u00020PH\u0016J\u0010\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u0007H\u0016J\u0010\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u0007H\u0016J\u0010\u0010U\u001a\u00020\n2\u0006\u0010W\u001a\u00020VH\u0016J\u0010\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u000203H\u0016J\u0010\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\u0007H\u0016J\u0010\u0010[\u001a\u00020\n2\u0006\u0010\\\u001a\u00020VH\u0016J\u0010\u0010^\u001a\u00020\n2\u0006\u0010]\u001a\u000203H\u0016J\u0010\u0010`\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u0007H\u0016J\u0010\u0010`\u001a\u00020\n2\u0006\u0010a\u001a\u00020VH\u0016J\u0010\u0010d\u001a\u00020\n2\u0006\u0010c\u001a\u00020bH\u0016J\u0012\u0010f\u001a\u00020\n2\b\b\u0001\u0010e\u001a\u00020\u0007H\u0016J\u0012\u0010h\u001a\u00020\n2\b\b\u0001\u0010g\u001a\u00020\u0007H\u0016J\u0012\u0010i\u001a\u00020\n2\b\b\u0001\u0010e\u001a\u00020\u0007H\u0016J\u0012\u0010j\u001a\u00020\n2\b\b\u0001\u0010g\u001a\u00020\u0007H\u0016J\u0010\u0010l\u001a\u00020\n2\u0006\u0010k\u001a\u00020\u0007H\u0016J\u0010\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020VH\u0016J\u0010\u0010o\u001a\u00020\n2\u0006\u0010n\u001a\u00020\u0007H\u0016J\u0010\u0010o\u001a\u00020\n2\u0006\u0010p\u001a\u00020VH\u0016J\u0010\u0010r\u001a\u00020\n2\u0006\u0010q\u001a\u00020\u0007H\u0016J\u0010\u0010r\u001a\u00020\n2\u0006\u0010s\u001a\u00020VH\u0016J\u0010\u0010v\u001a\u00020\n2\u0006\u0010u\u001a\u00020tH\u0016J\u0018\u0010v\u001a\u00020\n2\u0006\u0010u\u001a\u00020t2\u0006\u0010w\u001a\u000203H\u0016J\u0010\u0010y\u001a\u00020\n2\u0006\u0010x\u001a\u000203H\u0016J\u0012\u0010{\u001a\u00020\n2\b\b\u0001\u0010z\u001a\u00020\u0007H\u0016J\u0012\u0010}\u001a\u00020\n2\b\b\u0001\u0010|\u001a\u00020\u0007H\u0016J\u0010\u0010\u001a\u00020\n2\u0006\u0010~\u001a\u00020\u0007H\u0016J\u0011\u0010\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020VH\u0016J\u0013\u0010\u0001\u001a\u00020\n2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010\u0001\u001a\u00020\n2\u0006\u0010k\u001a\u00020\u0007H\u0016J\u0011\u0010\u0001\u001a\u00020\n2\u0006\u0010m\u001a\u00020VH\u0016J\u0013\u0010\u0001\u001a\u00020\n2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020VH\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u000203H\u0016J\u0014\u0010\u0001\u001a\u00020\n2\t\b\u0001\u0010\u0001\u001a\u00020\u0007H\u0016J\u0014\u0010\u0001\u001a\u00020\n2\t\b\u0001\u0010\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u000203H\u0016J\u0013\u0010\u0001\u001a\u00020\n2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020VH\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020VH\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u000203H\u0016J\u0014\u0010\u0001\u001a\u00020\n2\t\b\u0001\u0010\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020VH\u0016J\u0012\u0010¡\u0001\u001a\u00020\n2\u0007\u0010 \u0001\u001a\u000203H\u0016J\u0013\u0010¤\u0001\u001a\u00020\n2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0016J'\u0010¤\u0001\u001a\u00020\n2\b\u0010¥\u0001\u001a\u00030¢\u00012\b\u0010¦\u0001\u001a\u00030¢\u00012\b\u0010§\u0001\u001a\u00030¢\u0001H\u0016J\u0013\u0010¨\u0001\u001a\u00020\n2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0016J'\u0010¨\u0001\u001a\u00020\n2\b\u0010©\u0001\u001a\u00030¢\u00012\b\u0010ª\u0001\u001a\u00030¢\u00012\b\u0010«\u0001\u001a\u00030¢\u0001H\u0016J\u0011\u0010¬\u0001\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\u0007H\u0016J\u0011\u0010¬\u0001\u001a\u00020\n2\u0006\u0010\\\u001a\u00020VH\u0016J\u0011\u0010­\u0001\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\u0007H\u0016J\u0011\u0010­\u0001\u001a\u00020\n2\u0006\u0010\\\u001a\u00020VH\u0016J\u0014\u0010¯\u0001\u001a\u00020\n2\t\b\u0001\u0010®\u0001\u001a\u00020\u0007H\u0016J\u0014\u0010±\u0001\u001a\u00020\n2\t\b\u0001\u0010°\u0001\u001a\u00020\u0007H\u0016J\u0014\u0010²\u0001\u001a\u00020\n2\t\b\u0001\u0010®\u0001\u001a\u00020\u0007H\u0016J\u0014\u0010³\u0001\u001a\u00020\n2\t\b\u0001\u0010°\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010µ\u0001\u001a\u00020\n2\u0007\u0010´\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010µ\u0001\u001a\u00020\n2\u0007\u0010¶\u0001\u001a\u00020VH\u0016J\u0012\u0010¸\u0001\u001a\u00020\n2\u0007\u0010·\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010¸\u0001\u001a\u00020\n2\u0007\u0010¹\u0001\u001a\u00020VH\u0016J\u0012\u0010»\u0001\u001a\u00020\n2\u0007\u0010º\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010¼\u0001\u001a\u00020\n2\u0007\u0010º\u0001\u001a\u00020\u0007H\u0016R\u0017\u0010¿\u0001\u001a\u00030½\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010¾\u0001R\u001a\u0010Á\u0001\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010À\u0001R\u001a\u0010Ã\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010Â\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010É\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010È\u0001R\u0018\u0010Ì\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010È\u0001R\u0019\u0010Î\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010È\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010È\u0001R\u0019\u0010Ò\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010È\u0001R\u0019\u0010Õ\u0001\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Û\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001¨\u0006ß\u0001"}, d2 = {"Lcom/tplink/design/picker/internal/i;", "Lvk/b;", "Lvk/c;", "Lcom/tplink/design/picker/internal/h;", "Ltk/g;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "c", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "position", "b", "scrollOffsetY", "a", "state", "g", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setYearTextFormatter", "setMonthTextFormatter", "setDayTextFormatter", "Luk/c;", "listener", "setOnDateSelectedListener", "setOnScrollChangedListener", "startYear", "endYear", "setYearRange", "Ljava/util/Date;", "date", "setSelectedDate", "Ljava/util/Calendar;", "calendar", "year", "month", "day", "maxDate", "setMaxSelectedDate", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "maxCalendar", "minDate", "setDateRange", "minCalendar", "getSelectedDate", "", "isShow", "setShowYear", "setShowMonth", "setShowDay", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setYearMaxTextWidthMeasureType", "setMonthMaxTextWidthMeasureType", "setDayMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "yearType", "monthType", "dayType", "", "getSelectedDateStr", "getSelectedYear", "getSelectedMonth", "getSelectedDay", "Lcom/zyyoona7/picker/ex/WheelYearView;", "getWheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "getWheelMonthView", "Lcom/zyyoona7/picker/ex/WheelDayView;", "getWheelDayView", "Lcom/tplink/design/picker/internal/TPWheelYearView;", "getTPWheelYearView", "Lcom/tplink/design/picker/internal/TPWheelMonthView;", "getTPWheelMonthView", "Lcom/tplink/design/picker/internal/TPWheelDayView;", "getTPWheelDayView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "yearLeft", "monthLeft", "dayLeft", "setRightText", "yearRight", "monthRight", "dayRight", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Lcom/tplink/design/picker/TPDatePickerView;", "Lcom/tplink/design/picker/TPDatePickerView;", "datePickerView", "Lcom/tplink/design/picker/internal/TPWheelYearView;", "wheelYearView", "Lcom/tplink/design/picker/internal/TPWheelMonthView;", "wheelMonthView", "d", "Lcom/tplink/design/picker/internal/TPWheelDayView;", "wheelDayView", "e", "I", "minYear", "f", "maxYear", "minMonth", "h", "maxMonth", "i", "minDay", "j", "maxDay", "k", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "mOverRangeMode", "l", "Luk/c;", "dateSelectedListener", "m", "Lvk/c;", "scrollChangedListener", "<init>", "(Lcom/tplink/design/picker/TPDatePickerView;Lcom/tplink/design/picker/internal/TPWheelYearView;Lcom/tplink/design/picker/internal/TPWheelMonthView;Lcom/tplink/design/picker/internal/TPWheelDayView;)V", "n", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class i implements b, c, h, g {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f46586n = new a((u) null);

    /* renamed from: o  reason: collision with root package name */
    private static final int f46587o = 1970;

    /* renamed from: p  reason: collision with root package name */
    private static final int f46588p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static final int f46589q = 1;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TPDatePickerView f46590a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TPWheelYearView f46591b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private TPWheelMonthView f46592c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TPWheelDayView f46593d;

    /* renamed from: e  reason: collision with root package name */
    private int f46594e = -1;

    /* renamed from: f  reason: collision with root package name */
    private int f46595f = -1;

    /* renamed from: g  reason: collision with root package name */
    private int f46596g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f46597h = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f46598i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f46599j = -1;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private WheelView.OverRangeMode f46600k = WheelView.OverRangeMode.NORMAL;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private uk.c f46601l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private c f46602m;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/design/picker/internal/i$a;", "", "", "DEFAULT_DAY", "I", "DEFAULT_MONTH", "DEFAULT_YEAR", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public i(@NotNull TPDatePickerView tPDatePickerView, @Nullable TPWheelYearView tPWheelYearView, @Nullable TPWheelMonthView tPWheelMonthView, @Nullable TPWheelDayView tPWheelDayView) {
        f0.p(tPDatePickerView, "datePickerView");
        this.f46590a = tPDatePickerView;
        this.f46591b = tPWheelYearView;
        this.f46592c = tPWheelMonthView;
        this.f46593d = tPWheelDayView;
        if (tPWheelYearView != null) {
            tPWheelYearView.setOnItemSelectedListener(this);
        }
        TPWheelMonthView tPWheelMonthView2 = this.f46592c;
        if (tPWheelMonthView2 != null) {
            tPWheelMonthView2.setOnItemSelectedListener(this);
        }
        TPWheelDayView tPWheelDayView2 = this.f46593d;
        if (tPWheelDayView2 != null) {
            tPWheelDayView2.setOnItemSelectedListener(this);
        }
        TPWheelYearView tPWheelYearView2 = this.f46591b;
        if (tPWheelYearView2 != null) {
            tPWheelYearView2.setOnScrollChangedListener(this);
        }
        TPWheelMonthView tPWheelMonthView3 = this.f46592c;
        if (tPWheelMonthView3 != null) {
            tPWheelMonthView3.setOnScrollChangedListener(this);
        }
        TPWheelDayView tPWheelDayView3 = this.f46593d;
        if (tPWheelDayView3 != null) {
            tPWheelDayView3.setOnScrollChangedListener(this);
        }
    }

    public void a(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f46602m;
        if (cVar != null) {
            cVar.a(wheelView, i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005c, code lost:
        if (r4 != null) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0062, code lost:
        if (r4 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x007f, code lost:
        if (r4 != null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0085, code lost:
        if (r4 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0092, code lost:
        if (r4 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00d2, code lost:
        if (r4 != null) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00ea, code lost:
        if (r4 != null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00ec, code lost:
        r4.setSelectedDayRange(1, r3.f46599j, r3.f46600k);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00f6, code lost:
        if (r4 != null) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00f8, code lost:
        r4.setSelectedDayRange(-1, -1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull com.zyyoona7.wheel.WheelView r4, @org.jetbrains.annotations.NotNull com.zyyoona7.wheel.adapter.a<?> r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "wheelView"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.design.picker.internal.TPWheelYearView r5 = r3.f46591b
            r0 = -1
            if (r5 == 0) goto L_0x0014
            int r5 = r5.getId()
            goto L_0x0015
        L_0x0014:
            r5 = r0
        L_0x0015:
            com.tplink.design.picker.internal.TPWheelMonthView r1 = r3.f46592c
            if (r1 == 0) goto L_0x001e
            int r1 = r1.getId()
            goto L_0x001f
        L_0x001e:
            r1 = r0
        L_0x001f:
            int r4 = r4.getId()
            r2 = 1
            if (r4 != r5) goto L_0x0096
            com.tplink.design.picker.internal.TPWheelYearView r4 = r3.f46591b
            if (r4 == 0) goto L_0x0037
            java.lang.Object r4 = r4.getItem(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L_0x0037
            int r4 = r4.intValue()
            goto L_0x0039
        L_0x0037:
            r4 = 1970(0x7b2, float:2.76E-42)
        L_0x0039:
            com.tplink.design.picker.internal.TPWheelDayView r5 = r3.f46593d
            if (r5 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r5.setYear(r4)
        L_0x0041:
            int r5 = r3.f46594e
            if (r4 != r5) goto L_0x0066
            com.tplink.design.picker.internal.TPWheelMonthView r4 = r3.f46592c
            if (r4 == 0) goto L_0x0052
            int r5 = r3.f46596g
            r6 = 12
            com.zyyoona7.wheel.WheelView$OverRangeMode r1 = r3.f46600k
            r4.setSelectedMonthRange(r5, r6, r1)
        L_0x0052:
            int r4 = r3.getSelectedMonth()
            int r5 = r3.f46596g
            if (r4 != r5) goto L_0x0060
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
            goto L_0x00d4
        L_0x0060:
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
            goto L_0x00f8
        L_0x0066:
            int r5 = r3.f46595f
            if (r4 != r5) goto L_0x0089
            com.tplink.design.picker.internal.TPWheelMonthView r4 = r3.f46592c
            if (r4 == 0) goto L_0x0075
            int r5 = r3.f46597h
            com.zyyoona7.wheel.WheelView$OverRangeMode r6 = r3.f46600k
            r4.setSelectedMonthRange(r2, r5, r6)
        L_0x0075:
            int r4 = r3.getSelectedMonth()
            int r5 = r3.f46597h
            if (r4 != r5) goto L_0x0083
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
            goto L_0x00ec
        L_0x0083:
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
            goto L_0x00f8
        L_0x0089:
            com.tplink.design.picker.internal.TPWheelMonthView r4 = r3.f46592c
            if (r4 == 0) goto L_0x0090
            r4.setSelectedMonthRange((int) r0, (int) r0)
        L_0x0090:
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
            goto L_0x00f8
        L_0x0096:
            if (r4 != r1) goto L_0x00fb
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 != 0) goto L_0x009d
            goto L_0x00b2
        L_0x009d:
            com.tplink.design.picker.internal.TPWheelMonthView r5 = r3.f46592c
            if (r5 == 0) goto L_0x00ae
            java.lang.Object r5 = r5.getItem(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x00ae
            int r5 = r5.intValue()
            goto L_0x00af
        L_0x00ae:
            r5 = r2
        L_0x00af:
            r4.setMonth(r5)
        L_0x00b2:
            int r4 = r3.getSelectedYear()
            com.tplink.design.picker.internal.TPWheelMonthView r5 = r3.f46592c
            if (r5 == 0) goto L_0x00c7
            java.lang.Object r5 = r5.getItem(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x00c7
            int r5 = r5.intValue()
            goto L_0x00c8
        L_0x00c7:
            r5 = r2
        L_0x00c8:
            int r6 = r3.f46596g
            if (r5 != r6) goto L_0x00e0
            int r6 = r3.f46594e
            if (r4 != r6) goto L_0x00e0
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
        L_0x00d4:
            int r5 = r3.f46598i
            int r6 = r4.getMaxDay()
            com.zyyoona7.wheel.WheelView$OverRangeMode r0 = r3.f46600k
            r4.setSelectedDayRange(r5, r6, r0)
            goto L_0x00fb
        L_0x00e0:
            int r6 = r3.f46597h
            if (r5 != r6) goto L_0x00f4
            int r5 = r3.f46595f
            if (r4 != r5) goto L_0x00f4
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
        L_0x00ec:
            int r5 = r3.f46599j
            com.zyyoona7.wheel.WheelView$OverRangeMode r6 = r3.f46600k
            r4.setSelectedDayRange(r2, r5, r6)
            goto L_0x00fb
        L_0x00f4:
            com.tplink.design.picker.internal.TPWheelDayView r4 = r3.f46593d
            if (r4 == 0) goto L_0x00fb
        L_0x00f8:
            r4.setSelectedDayRange((int) r0, (int) r0)
        L_0x00fb:
            uk.c r4 = r3.f46601l
            if (r4 == 0) goto L_0x0112
            int r5 = r3.getSelectedYear()
            int r6 = r3.getSelectedMonth()
            int r0 = r3.getSelectedDay()
            java.util.Date r1 = r3.getSelectedDate()
            r4.a(r5, r6, r0, r1)
        L_0x0112:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.picker.internal.i.b(com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    public final void c(@Nullable AttributeSet attributeSet, int i10, int i11) {
        TypedArray obtainStyledAttributes = this.f46590a.getContext().obtainStyledAttributes(attributeSet, b.q.DatePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "datePickerView.context.o…efStyleAttr, defStyleRes)");
        this.f46590a.setWidthWeightMode$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_widthWeightMode, false));
        this.f46590a.setYearWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_yearWeight, 1.0f));
        this.f46590a.setMonthWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_monthWeight, 1.0f));
        this.f46590a.setDayWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.DatePickerView_dpv_dayWeight, 1.0f));
        this.f46590a.setShowYear$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showYear, true));
        this.f46590a.setShowMonth$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showMonth, true));
        this.f46590a.setSHowDay$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.DatePickerView_dpv_showDay, true));
        int i12 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_startYear, -1);
        int i13 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_endYear, -1);
        if (i12 > 0 && i13 > 0 && i13 >= i12) {
            setYearRange(i12, i13);
        }
        int i14 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedYear, -1);
        int i15 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedMonth, -1);
        int i16 = obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_selectedDay, -1);
        if (i14 > 0 && i15 > 0 && i16 > 0) {
            setSelectedDate(i14, i15, i16);
        }
        setVisibleItems(obtainStyledAttributes.getInt(b.q.DatePickerView_dpv_visibleItems, 5));
        int i17 = b.q.DatePickerView_dpv_lineSpacing;
        WheelView.a aVar = WheelView.Companion;
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(i17, aVar.h()));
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

    public void g(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f46602m;
        if (cVar != null) {
            cVar.g(wheelView, i10);
        }
    }

    @NotNull
    public Date getSelectedDate() {
        try {
            Date parse = new SimpleDateFormat("yyyy-M-d", Locale.getDefault()).parse(getSelectedDateStr());
            return parse == null ? new Date() : parse;
        } catch (ParseException unused) {
            return new Date();
        }
    }

    @NotNull
    public String getSelectedDateStr() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getSelectedYear());
        sb2.append(l.f94698d);
        sb2.append(getSelectedMonth());
        sb2.append(l.f94698d);
        sb2.append(getSelectedDay());
        return sb2.toString();
    }

    public int getSelectedDay() {
        Integer num = (Integer) getTPWheelDayView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int getSelectedMonth() {
        Integer num = (Integer) getTPWheelMonthView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int getSelectedYear() {
        Integer num = (Integer) getTPWheelYearView().getSelectedItem();
        return num != null ? num.intValue() : f46587o;
    }

    @NotNull
    public TPWheelDayView getTPWheelDayView() {
        if (this.f46591b != null) {
            TPWheelDayView tPWheelDayView = this.f46593d;
            f0.m(tPWheelDayView);
            return tPWheelDayView;
        }
        throw new IllegalArgumentException("WheelDayView is null.".toString());
    }

    @NotNull
    public TPWheelMonthView getTPWheelMonthView() {
        if (this.f46591b != null) {
            TPWheelMonthView tPWheelMonthView = this.f46592c;
            f0.m(tPWheelMonthView);
            return tPWheelMonthView;
        }
        throw new IllegalArgumentException("WheelMonthView is null.".toString());
    }

    @NotNull
    public TPWheelYearView getTPWheelYearView() {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            f0.m(tPWheelYearView);
            return tPWheelYearView;
        }
        throw new IllegalArgumentException("WheelYearView is null.".toString());
    }

    @NotNull
    public WheelDayView getWheelDayView() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public WheelMonthView getWheelMonthView() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public WheelYearView getWheelYearView() {
        throw new UnsupportedOperationException();
    }

    public void setAutoFitTextSize(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setAutoFitTextSize(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setAutoFitTextSize(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setAutoFitTextSize(z10);
        }
    }

    public void setCurtainColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCurtainColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCurtainColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCurtainColor(i10);
        }
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCurtainColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCurtainColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCurtainColorRes(i10);
        }
    }

    public void setCurved(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCurved(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCurved(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCurved(z10);
        }
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCurvedArcDirection(curvedArcDirection);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCurvedArcDirection(curvedArcDirection);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCurvedArcDirection(curvedArcDirection);
        }
    }

    public void setCurvedArcDirectionFactor(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCurvedArcDirectionFactor(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCurvedArcDirectionFactor(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCurvedArcDirectionFactor(f10);
        }
    }

    public void setCyclic(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setCyclic(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setCyclic(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setCyclic(z10);
        }
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        setDateRange(calendar, calendar2, WheelView.OverRangeMode.NORMAL);
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        this.f46594e = calendar.get(1);
        this.f46595f = calendar2.get(1);
        this.f46596g = calendar.get(2) + 1;
        this.f46597h = calendar2.get(2) + 1;
        this.f46598i = calendar.get(5);
        this.f46599j = calendar2.get(5);
        this.f46600k = overRangeMode;
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSelectedYearRange(this.f46594e, this.f46595f, overRangeMode);
        }
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        f0.o(instance, "minCalendar");
        f0.o(instance2, "maxCalendar");
        setDateRange(instance, instance2, WheelView.OverRangeMode.NORMAL);
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        f0.o(instance, "minCalendar");
        f0.o(instance2, "maxCalendar");
        setDateRange(instance, instance2, overRangeMode);
    }

    public void setDayMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setDayTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerCap(cap);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerCap(cap);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerCap(cap);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerColor(i10);
        }
    }

    public void setDividerColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerColorRes(i10);
        }
    }

    public void setDividerHeight(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerHeight(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerHeight(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerHeight(f10);
        }
    }

    public void setDividerHeight(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerHeight(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerHeight(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerHeight(i10);
        }
    }

    public void setDividerOffsetY(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerOffsetY(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerOffsetY(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerOffsetY(f10);
        }
    }

    public void setDividerOffsetY(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerOffsetY(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerOffsetY(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerOffsetY(i10);
        }
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerType(dividerType);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerType(dividerType);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerType(dividerType);
        }
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        setLeftText(charSequence, charSequence, charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearLeft");
        f0.p(charSequence2, "monthLeft");
        f0.p(charSequence3, "dayLeft");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftText(charSequence);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftText(charSequence2);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftText(charSequence3);
        }
    }

    public void setLeftTextColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextColor(i10);
        }
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextColorRes(i10);
        }
    }

    public void setLeftTextGravity(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextGravity(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextGravity(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextGravity(i10);
        }
    }

    public void setLeftTextMarginRight(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextMarginRight(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextMarginRight(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextMarginRight(f10);
        }
    }

    public void setLeftTextMarginRight(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextMarginRight(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextMarginRight(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextMarginRight(i10);
        }
    }

    public void setLeftTextSize(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextSize(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextSize(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextSize(f10);
        }
    }

    public void setLeftTextSize(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLeftTextSize(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLeftTextSize(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLeftTextSize(i10);
        }
    }

    public void setLineSpacing(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLineSpacing(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLineSpacing(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLineSpacing(f10);
        }
    }

    public void setLineSpacing(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setLineSpacing(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setLineSpacing(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setLineSpacing(i10);
        }
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "maxCalendar");
        setMaxSelectedDate(calendar, WheelView.OverRangeMode.NORMAL);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        Integer num = (Integer) getTPWheelYearView().getItem(0);
        this.f46594e = num != null ? num.intValue() : f46587o;
        this.f46595f = calendar.get(1);
        this.f46596g = 1;
        this.f46597h = calendar.get(2) + 1;
        this.f46598i = 1;
        this.f46599j = calendar.get(5);
        this.f46600k = overRangeMode;
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            TPWheelYearView.setSelectedYearRange$default(tPWheelYearView, 0, this.f46595f, overRangeMode, 1, (Object) null);
        }
    }

    public void setMaxSelectedDate(@NotNull Date date) {
        f0.p(date, "maxDate");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        f0.o(instance, "maxCalendar");
        setMaxSelectedDate(instance, WheelView.OverRangeMode.NORMAL);
    }

    public void setMaxSelectedDate(@NotNull Date date, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        f0.o(instance, "maxCalendar");
        setMaxSelectedDate(instance, overRangeMode);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        setMaxTextWidthMeasureType(measureType, measureType, measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3) {
        f0.p(measureType, "yearType");
        f0.p(measureType2, "monthType");
        f0.p(measureType3, "dayType");
        setYearMaxTextWidthMeasureType(measureType);
        setMonthMaxTextWidthMeasureType(measureType2);
        setDayMaxTextWidthMeasureType(measureType3);
    }

    public void setMinTextSize(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setMinTextSize(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setMinTextSize(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setMinTextSize(f10);
        }
    }

    public void setMinTextSize(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setMinTextSize(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setMinTextSize(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setMinTextSize(i10);
        }
    }

    public void setMonthMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setMonthTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setNormalTextColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setNormalTextColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setNormalTextColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setNormalTextColor(i10);
        }
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setNormalTextColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setNormalTextColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setNormalTextColorRes(i10);
        }
    }

    public void setOnDateSelectedListener(@Nullable uk.c cVar) {
        this.f46601l = cVar;
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f46602m = cVar;
    }

    public void setRefractRatio(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRefractRatio(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRefractRatio(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRefractRatio(f10);
        }
    }

    public void setResetSelectedPosition(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setResetSelectedPosition(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setResetSelectedPosition(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setResetSelectedPosition(z10);
        }
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        setRightText(charSequence, charSequence, charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearRight");
        f0.p(charSequence2, "monthRight");
        f0.p(charSequence3, "dayRight");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightText(charSequence);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightText(charSequence2);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightText(charSequence3);
        }
    }

    public void setRightTextColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextColor(i10);
        }
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextColorRes(i10);
        }
    }

    public void setRightTextGravity(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextGravity(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextGravity(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextGravity(i10);
        }
    }

    public void setRightTextMarginLeft(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextMarginLeft(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextMarginLeft(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextMarginLeft(f10);
        }
    }

    public void setRightTextMarginLeft(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextMarginLeft(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextMarginLeft(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextMarginLeft(i10);
        }
    }

    public void setRightTextSize(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextSize(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextSize(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextSize(f10);
        }
    }

    public void setRightTextSize(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setRightTextSize(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setRightTextSize(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setRightTextSize(i10);
        }
    }

    public void setSelectedDate(int i10, int i11, int i12) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        Integer num = null;
        if (tPWheelYearView != null) {
            f0.m(tPWheelYearView);
            if (tPWheelYearView.getAdapter() != null) {
                TPWheelYearView tPWheelYearView2 = this.f46591b;
                if ((tPWheelYearView2 != null ? Integer.valueOf(tPWheelYearView2.getSelectedPosition()) : null) != null) {
                    TPWheelYearView tPWheelYearView3 = this.f46591b;
                    Integer valueOf = tPWheelYearView3 != null ? Integer.valueOf(WheelView.indexOf$default(tPWheelYearView3, Integer.valueOf(i10), false, 2, (Object) null)) : null;
                    TPWheelYearView tPWheelYearView4 = this.f46591b;
                    if (f0.g(valueOf, tPWheelYearView4 != null ? Integer.valueOf(tPWheelYearView4.getSelectedPosition()) : null)) {
                        TPWheelYearView tPWheelYearView5 = this.f46591b;
                        f0.m(tPWheelYearView5);
                        TPWheelYearView tPWheelYearView6 = this.f46591b;
                        com.zyyoona7.wheel.adapter.a<?> adapter = tPWheelYearView6 != null ? tPWheelYearView6.getAdapter() : null;
                        f0.m(adapter);
                        TPWheelYearView tPWheelYearView7 = this.f46591b;
                        Integer valueOf2 = tPWheelYearView7 != null ? Integer.valueOf(tPWheelYearView7.getSelectedPosition()) : null;
                        f0.m(valueOf2);
                        b(tPWheelYearView5, adapter, valueOf2.intValue());
                    }
                }
            }
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            f0.m(tPWheelMonthView);
            if (tPWheelMonthView.getAdapter() != null) {
                TPWheelMonthView tPWheelMonthView2 = this.f46592c;
                if ((tPWheelMonthView2 != null ? Integer.valueOf(tPWheelMonthView2.getSelectedPosition()) : null) != null) {
                    TPWheelMonthView tPWheelMonthView3 = this.f46592c;
                    Integer valueOf3 = tPWheelMonthView3 != null ? Integer.valueOf(WheelView.indexOf$default(tPWheelMonthView3, Integer.valueOf(i11), false, 2, (Object) null)) : null;
                    TPWheelMonthView tPWheelMonthView4 = this.f46592c;
                    if (f0.g(valueOf3, tPWheelMonthView4 != null ? Integer.valueOf(tPWheelMonthView4.getSelectedPosition()) : null)) {
                        TPWheelMonthView tPWheelMonthView5 = this.f46592c;
                        f0.m(tPWheelMonthView5);
                        TPWheelMonthView tPWheelMonthView6 = this.f46592c;
                        com.zyyoona7.wheel.adapter.a<?> adapter2 = tPWheelMonthView6 != null ? tPWheelMonthView6.getAdapter() : null;
                        f0.m(adapter2);
                        TPWheelMonthView tPWheelMonthView7 = this.f46592c;
                        Integer valueOf4 = tPWheelMonthView7 != null ? Integer.valueOf(tPWheelMonthView7.getSelectedPosition()) : null;
                        f0.m(valueOf4);
                        b(tPWheelMonthView5, adapter2, valueOf4.intValue());
                    }
                }
            }
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            f0.m(tPWheelDayView);
            if (tPWheelDayView.getAdapter() != null) {
                TPWheelDayView tPWheelDayView2 = this.f46593d;
                if ((tPWheelDayView2 != null ? Integer.valueOf(tPWheelDayView2.getSelectedPosition()) : null) != null) {
                    TPWheelDayView tPWheelDayView3 = this.f46593d;
                    Integer valueOf5 = tPWheelDayView3 != null ? Integer.valueOf(WheelView.indexOf$default(tPWheelDayView3, Integer.valueOf(i12), false, 2, (Object) null)) : null;
                    TPWheelDayView tPWheelDayView4 = this.f46593d;
                    if (f0.g(valueOf5, tPWheelDayView4 != null ? Integer.valueOf(tPWheelDayView4.getSelectedPosition()) : null)) {
                        TPWheelDayView tPWheelDayView5 = this.f46593d;
                        f0.m(tPWheelDayView5);
                        TPWheelDayView tPWheelDayView6 = this.f46593d;
                        com.zyyoona7.wheel.adapter.a<?> adapter3 = tPWheelDayView6 != null ? tPWheelDayView6.getAdapter() : null;
                        f0.m(adapter3);
                        TPWheelDayView tPWheelDayView7 = this.f46593d;
                        if (tPWheelDayView7 != null) {
                            num = Integer.valueOf(tPWheelDayView7.getSelectedPosition());
                        }
                        f0.m(num);
                        b(tPWheelDayView5, adapter3, num.intValue());
                    }
                }
            }
        }
        TPWheelYearView tPWheelYearView8 = this.f46591b;
        if (tPWheelYearView8 != null) {
            TPWheelYearView.setSelectedYear$default(tPWheelYearView8, i10, false, 0, 6, (Object) null);
        }
        TPWheelMonthView tPWheelMonthView8 = this.f46592c;
        if (tPWheelMonthView8 != null) {
            TPWheelMonthView.setSelectedMonth$default(tPWheelMonthView8, i11, false, 0, 6, (Object) null);
        }
        TPWheelDayView tPWheelDayView8 = this.f46593d;
        if (tPWheelDayView8 != null) {
            TPWheelDayView.setSelectedDay$default(tPWheelDayView8, i12, false, 0, 6, (Object) null);
        }
    }

    public void setSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "calendar");
        setSelectedDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    public void setSelectedDate(@NotNull Date date) {
        f0.p(date, "date");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        f0.o(instance, "calendar");
        setSelectedDate(instance);
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSelectedTextColor(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setSelectedTextColor(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSelectedTextColorRes(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setSelectedTextColorRes(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setSelectedTextColorRes(i10);
        }
    }

    public void setShowCurtain(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setShowCurtain(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setShowCurtain(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setShowCurtain(z10);
        }
    }

    public void setShowDay(boolean z10) {
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowDivider(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setShowDivider(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setShowDivider(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setShowDivider(z10);
        }
    }

    public void setShowMonth(boolean z10) {
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowYear(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setSoundEffect(boolean z10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSoundEffect(z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setSoundEffect(z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setSoundEffect(z10);
        }
    }

    public void setSoundResource(@RawRes int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSoundResource(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setSoundResource(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setSoundResource(i10);
        }
    }

    public void setSoundVolume(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setSoundVolume(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setSoundVolume(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setSoundVolume(f10);
        }
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextAlign(align);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextAlign(align);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextAlign(align);
        }
    }

    public void setTextPadding(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPadding(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPadding(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPadding(f10);
        }
    }

    public void setTextPadding(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPaddingLeft(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPaddingLeft(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPaddingLeft(i10);
        }
        TPWheelYearView tPWheelYearView2 = this.f46591b;
        if (tPWheelYearView2 != null) {
            tPWheelYearView2.setTextPaddingRight(i10);
        }
        TPWheelMonthView tPWheelMonthView2 = this.f46592c;
        if (tPWheelMonthView2 != null) {
            tPWheelMonthView2.setTextPaddingRight(i10);
        }
        TPWheelDayView tPWheelDayView2 = this.f46593d;
        if (tPWheelDayView2 != null) {
            tPWheelDayView2.setTextPaddingRight(i10);
        }
    }

    public void setTextPaddingLeft(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPaddingLeft(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPaddingLeft(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPaddingLeft(f10);
        }
    }

    public void setTextPaddingLeft(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPaddingLeft(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPaddingLeft(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPaddingLeft(i10);
        }
    }

    public void setTextPaddingRight(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPaddingRight(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPaddingRight(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPaddingRight(f10);
        }
    }

    public void setTextPaddingRight(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextPaddingRight(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextPaddingRight(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextPaddingRight(i10);
        }
    }

    public void setTextSize(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextSize(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextSize(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextSize(f10);
        }
    }

    public void setTextSize(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextSize(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTextSize(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTextSize(i10);
        }
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTypeface(typeface, false);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTypeface(typeface, false);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTypeface(typeface, false);
        }
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTypeface(typeface, z10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setTypeface(typeface, z10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setTypeface(typeface, z10);
        }
    }

    public void setVisibleItems(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setVisibleItems(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setVisibleItems(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setVisibleItems(i10);
        }
    }

    public void setWheelDividerPadding(float f10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerPadding(f10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerPadding(f10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerPadding(f10);
        }
    }

    public void setWheelDividerPadding(int i10) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setDividerPadding(i10);
        }
        TPWheelMonthView tPWheelMonthView = this.f46592c;
        if (tPWheelMonthView != null) {
            tPWheelMonthView.setDividerPadding(i10);
        }
        TPWheelDayView tPWheelDayView = this.f46593d;
        if (tPWheelDayView != null) {
            tPWheelDayView.setDividerPadding(i10);
        }
    }

    public void setYearMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setYearRange(int i10, int i11) {
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setYearRange(i10, i11);
        }
    }

    public void setYearTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        TPWheelYearView tPWheelYearView = this.f46591b;
        if (tPWheelYearView != null) {
            tPWheelYearView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }
}
