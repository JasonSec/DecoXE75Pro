package tk;

import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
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
import vk.c;

@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b:\u0018\u0000 Ð\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u000eB*\u0012\t\u0010³\u0001\u001a\u0004\u0018\u00010A\u0012\t\u0010µ\u0001\u001a\u0004\u0018\u00010C\u0012\t\u0010¸\u0001\u001a\u0004\u0018\u00010E¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016J \u0010\u001f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0016J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'H\u0016J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020 H\u0016J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0016J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0016J \u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020'H\u0016J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020 2\u0006\u0010)\u001a\u00020 H\u0016J \u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020\u001dH\u0016J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00101\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00102\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016J\u0010\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00106\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00107\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016J\u0010\u00108\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016J \u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u0002032\u0006\u0010:\u001a\u0002032\u0006\u0010;\u001a\u000203H\u0016J\b\u0010=\u001a\u00020<H\u0016J\b\u0010>\u001a\u00020\tH\u0016J\b\u0010?\u001a\u00020\tH\u0016J\b\u0010@\u001a\u00020\tH\u0016J\b\u0010B\u001a\u00020AH\u0016J\b\u0010D\u001a\u00020CH\u0016J\b\u0010F\u001a\u00020EH\u0016J\u0010\u0010H\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\tH\u0016J\u0010\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\tH\u0016J\u0010\u0010J\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020KH\u0016J\u0010\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020.H\u0016J\u0010\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\tH\u0016J\u0010\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020KH\u0016J\u0010\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020.H\u0016J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\tH\u0016J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020KH\u0016J\u0010\u0010Y\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020WH\u0016J\u0012\u0010[\u001a\u00020\u000b2\b\b\u0001\u0010Z\u001a\u00020\tH\u0016J\u0012\u0010]\u001a\u00020\u000b2\b\b\u0001\u0010\\\u001a\u00020\tH\u0016J\u0012\u0010^\u001a\u00020\u000b2\b\b\u0001\u0010Z\u001a\u00020\tH\u0016J\u0012\u0010_\u001a\u00020\u000b2\b\b\u0001\u0010\\\u001a\u00020\tH\u0016J\u0010\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\tH\u0016J\u0010\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020KH\u0016J\u0010\u0010d\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\tH\u0016J\u0010\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020KH\u0016J\u0010\u0010g\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020\tH\u0016J\u0010\u0010g\u001a\u00020\u000b2\u0006\u0010h\u001a\u00020KH\u0016J\u0010\u0010k\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020iH\u0016J\u0018\u0010k\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020i2\u0006\u0010l\u001a\u00020.H\u0016J\u0010\u0010n\u001a\u00020\u000b2\u0006\u0010m\u001a\u00020.H\u0016J\u0012\u0010p\u001a\u00020\u000b2\b\b\u0001\u0010o\u001a\u00020\tH\u0016J\u0012\u0010r\u001a\u00020\u000b2\b\b\u0001\u0010q\u001a\u00020\tH\u0016J\u0010\u0010t\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\tH\u0016J\u0010\u0010t\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020KH\u0016J\u0010\u0010x\u001a\u00020\u000b2\u0006\u0010w\u001a\u00020vH\u0016J\u0010\u0010y\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\tH\u0016J\u0010\u0010y\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020KH\u0016J\u0010\u0010|\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020zH\u0016J\u0010\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\tH\u0016J\u0010\u0010~\u001a\u00020\u000b2\u0006\u0010\u001a\u00020KH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020.H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020.H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020KH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020KH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020.H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\tH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020KH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020.H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J'\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010 \u0001\u001a\u00030\u0001H\u0016J\u0011\u0010¡\u0001\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\tH\u0016J\u0011\u0010¡\u0001\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020KH\u0016J\u0011\u0010¢\u0001\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\tH\u0016J\u0011\u0010¢\u0001\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020KH\u0016J\u0014\u0010¤\u0001\u001a\u00020\u000b2\t\b\u0001\u0010£\u0001\u001a\u00020\tH\u0016J\u0014\u0010¦\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¥\u0001\u001a\u00020\tH\u0016J\u0014\u0010§\u0001\u001a\u00020\u000b2\t\b\u0001\u0010£\u0001\u001a\u00020\tH\u0016J\u0014\u0010¨\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¥\u0001\u001a\u00020\tH\u0016J\u0012\u0010ª\u0001\u001a\u00020\u000b2\u0007\u0010©\u0001\u001a\u00020\tH\u0016J\u0012\u0010ª\u0001\u001a\u00020\u000b2\u0007\u0010«\u0001\u001a\u00020KH\u0016J\u0012\u0010­\u0001\u001a\u00020\u000b2\u0007\u0010¬\u0001\u001a\u00020\tH\u0016J\u0012\u0010­\u0001\u001a\u00020\u000b2\u0007\u0010®\u0001\u001a\u00020KH\u0016J\u0012\u0010°\u0001\u001a\u00020\u000b2\u0007\u0010¯\u0001\u001a\u00020\tH\u0016J\u0012\u0010±\u0001\u001a\u00020\u000b2\u0007\u0010¯\u0001\u001a\u00020\tH\u0016R\u001a\u0010³\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\f\u0010´\u0001R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010»\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010½\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010º\u0001R\u0019\u0010¿\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010º\u0001R\u0018\u0010À\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010º\u0001R\u0019\u0010Â\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010º\u0001R\u0019\u0010Ä\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010º\u0001R\u0019\u0010Ç\u0001\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001b\u0010Ê\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001¨\u0006Ñ\u0001"}, d2 = {"Ltk/b;", "Lvk/b;", "Lvk/c;", "Ltk/a;", "Ltk/g;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "scrollOffsetY", "a", "state", "g", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setYearTextFormatter", "setMonthTextFormatter", "setDayTextFormatter", "Luk/c;", "listener", "setOnDateSelectedListener", "setOnScrollChangedListener", "startYear", "endYear", "setYearRange", "Ljava/util/Date;", "date", "setSelectedDate", "Ljava/util/Calendar;", "calendar", "year", "month", "day", "maxDate", "setMaxSelectedDate", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "maxCalendar", "minDate", "setDateRange", "minCalendar", "getSelectedDate", "", "isShow", "setShowYear", "setShowMonth", "setShowDay", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setYearMaxTextWidthMeasureType", "setMonthMaxTextWidthMeasureType", "setDayMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "yearType", "monthType", "dayType", "", "getSelectedDateStr", "getSelectedYear", "getSelectedMonth", "getSelectedDay", "Lcom/zyyoona7/picker/ex/WheelYearView;", "getWheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "getWheelMonthView", "Lcom/zyyoona7/picker/ex/WheelDayView;", "getWheelDayView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "yearLeft", "monthLeft", "dayLeft", "setRightText", "yearRight", "monthRight", "dayRight", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Lcom/zyyoona7/picker/ex/WheelYearView;", "wheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "wheelMonthView", "c", "Lcom/zyyoona7/picker/ex/WheelDayView;", "wheelDayView", "d", "I", "minYear", "e", "maxYear", "f", "minMonth", "maxMonth", "h", "minDay", "i", "maxDay", "j", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "mOverRangeMode", "k", "Luk/c;", "dateSelectedListener", "l", "Lvk/c;", "scrollChangedListener", "<init>", "(Lcom/zyyoona7/picker/ex/WheelYearView;Lcom/zyyoona7/picker/ex/WheelMonthView;Lcom/zyyoona7/picker/ex/WheelDayView;)V", "m", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class b implements vk.b, c, a, g {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f87424m = new a((u) null);

    /* renamed from: n  reason: collision with root package name */
    private static final int f87425n = 1970;

    /* renamed from: o  reason: collision with root package name */
    private static final int f87426o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f87427p = 1;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private WheelYearView f87428a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private WheelMonthView f87429b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private WheelDayView f87430c;

    /* renamed from: d  reason: collision with root package name */
    private int f87431d = -1;

    /* renamed from: e  reason: collision with root package name */
    private int f87432e = -1;

    /* renamed from: f  reason: collision with root package name */
    private int f87433f = -1;

    /* renamed from: g  reason: collision with root package name */
    private int f87434g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f87435h = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f87436i = -1;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private WheelView.OverRangeMode f87437j = WheelView.OverRangeMode.NORMAL;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private uk.c f87438k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private c f87439l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Ltk/b$a;", "", "", "DEFAULT_DAY", "I", "DEFAULT_MONTH", "DEFAULT_YEAR", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public b(@Nullable WheelYearView wheelYearView, @Nullable WheelMonthView wheelMonthView, @Nullable WheelDayView wheelDayView) {
        this.f87428a = wheelYearView;
        this.f87429b = wheelMonthView;
        this.f87430c = wheelDayView;
        if (wheelYearView != null) {
            wheelYearView.setOnItemSelectedListener(this);
        }
        WheelMonthView wheelMonthView2 = this.f87429b;
        if (wheelMonthView2 != null) {
            wheelMonthView2.setOnItemSelectedListener(this);
        }
        WheelDayView wheelDayView2 = this.f87430c;
        if (wheelDayView2 != null) {
            wheelDayView2.setOnItemSelectedListener(this);
        }
        WheelYearView wheelYearView2 = this.f87428a;
        if (wheelYearView2 != null) {
            wheelYearView2.setOnScrollChangedListener(this);
        }
        WheelMonthView wheelMonthView3 = this.f87429b;
        if (wheelMonthView3 != null) {
            wheelMonthView3.setOnScrollChangedListener(this);
        }
        WheelDayView wheelDayView3 = this.f87430c;
        if (wheelDayView3 != null) {
            wheelDayView3.setOnScrollChangedListener(this);
        }
    }

    public void a(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87439l;
        if (cVar != null) {
            cVar.a(wheelView, i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0064, code lost:
        if (r4 != null) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006a, code lost:
        if (r4 != null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008f, code lost:
        if (r4 != null) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0095, code lost:
        if (r4 != null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ae, code lost:
        if (r4 != null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00ee, code lost:
        if (r4 != null) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0106, code lost:
        if (r4 != null) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0108, code lost:
        r4.setSelectedDayRange(1, r3.f87436i, r3.f87437j);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0112, code lost:
        if (r4 != null) goto L_0x0114;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0114, code lost:
        r4.setSelectedDayRange(-1, -1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull com.zyyoona7.wheel.WheelView r4, @org.jetbrains.annotations.NotNull com.zyyoona7.wheel.adapter.a<?> r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "wheelView"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.zyyoona7.picker.ex.WheelYearView r5 = r3.f87428a
            r0 = -1
            if (r5 == 0) goto L_0x0014
            int r5 = r5.getId()
            goto L_0x0015
        L_0x0014:
            r5 = r0
        L_0x0015:
            com.zyyoona7.picker.ex.WheelMonthView r1 = r3.f87429b
            if (r1 == 0) goto L_0x001e
            int r1 = r1.getId()
            goto L_0x001f
        L_0x001e:
            r1 = r0
        L_0x001f:
            int r4 = r4.getId()
            r2 = 1
            if (r4 != r5) goto L_0x00b2
            com.zyyoona7.picker.ex.WheelYearView r4 = r3.f87428a
            if (r4 == 0) goto L_0x0037
            java.lang.Object r4 = r4.getItem(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L_0x0037
            int r4 = r4.intValue()
            goto L_0x0039
        L_0x0037:
            r4 = 1970(0x7b2, float:2.76E-42)
        L_0x0039:
            com.zyyoona7.picker.ex.WheelDayView r5 = r3.f87430c
            if (r5 != 0) goto L_0x003e
            goto L_0x0041
        L_0x003e:
            r5.setYear(r4)
        L_0x0041:
            int r5 = r3.f87431d
            if (r4 != r5) goto L_0x006e
            com.zyyoona7.picker.ex.WheelMonthView r4 = r3.f87429b
            if (r4 == 0) goto L_0x0052
            int r5 = r3.f87433f
            r6 = 12
            com.zyyoona7.wheel.WheelView$OverRangeMode r1 = r3.f87437j
            r4.setSelectedMonthRange(r5, r6, r1)
        L_0x0052:
            int r4 = r3.getSelectedMonth()
            com.zyyoona7.picker.ex.WheelDayView r5 = r3.f87430c
            if (r5 != 0) goto L_0x005b
            goto L_0x005e
        L_0x005b:
            r5.setMonth(r4)
        L_0x005e:
            int r5 = r3.f87433f
            if (r4 != r5) goto L_0x0068
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
            goto L_0x00f0
        L_0x0068:
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
            goto L_0x0114
        L_0x006e:
            int r5 = r3.f87432e
            if (r4 != r5) goto L_0x0099
            com.zyyoona7.picker.ex.WheelMonthView r4 = r3.f87429b
            if (r4 == 0) goto L_0x007d
            int r5 = r3.f87434g
            com.zyyoona7.wheel.WheelView$OverRangeMode r6 = r3.f87437j
            r4.setSelectedMonthRange(r2, r5, r6)
        L_0x007d:
            int r4 = r3.getSelectedMonth()
            com.zyyoona7.picker.ex.WheelDayView r5 = r3.f87430c
            if (r5 != 0) goto L_0x0086
            goto L_0x0089
        L_0x0086:
            r5.setMonth(r4)
        L_0x0089:
            int r5 = r3.f87434g
            if (r4 != r5) goto L_0x0093
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
            goto L_0x0108
        L_0x0093:
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
            goto L_0x0114
        L_0x0099:
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 != 0) goto L_0x009e
            goto L_0x00a5
        L_0x009e:
            int r5 = r3.getSelectedMonth()
            r4.setMonth(r5)
        L_0x00a5:
            com.zyyoona7.picker.ex.WheelMonthView r4 = r3.f87429b
            if (r4 == 0) goto L_0x00ac
            r4.setSelectedMonthRange((int) r0, (int) r0)
        L_0x00ac:
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
            goto L_0x0114
        L_0x00b2:
            if (r4 != r1) goto L_0x0117
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 != 0) goto L_0x00b9
            goto L_0x00ce
        L_0x00b9:
            com.zyyoona7.picker.ex.WheelMonthView r5 = r3.f87429b
            if (r5 == 0) goto L_0x00ca
            java.lang.Object r5 = r5.getItem(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x00ca
            int r5 = r5.intValue()
            goto L_0x00cb
        L_0x00ca:
            r5 = r2
        L_0x00cb:
            r4.setMonth(r5)
        L_0x00ce:
            int r4 = r3.getSelectedYear()
            com.zyyoona7.picker.ex.WheelMonthView r5 = r3.f87429b
            if (r5 == 0) goto L_0x00e3
            java.lang.Object r5 = r5.getItem(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x00e3
            int r5 = r5.intValue()
            goto L_0x00e4
        L_0x00e3:
            r5 = r2
        L_0x00e4:
            int r6 = r3.f87433f
            if (r5 != r6) goto L_0x00fc
            int r6 = r3.f87431d
            if (r4 != r6) goto L_0x00fc
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
        L_0x00f0:
            int r5 = r3.f87435h
            int r6 = r4.getMaxDay()
            com.zyyoona7.wheel.WheelView$OverRangeMode r0 = r3.f87437j
            r4.setSelectedDayRange(r5, r6, r0)
            goto L_0x0117
        L_0x00fc:
            int r6 = r3.f87434g
            if (r5 != r6) goto L_0x0110
            int r5 = r3.f87432e
            if (r4 != r5) goto L_0x0110
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
        L_0x0108:
            int r5 = r3.f87436i
            com.zyyoona7.wheel.WheelView$OverRangeMode r6 = r3.f87437j
            r4.setSelectedDayRange(r2, r5, r6)
            goto L_0x0117
        L_0x0110:
            com.zyyoona7.picker.ex.WheelDayView r4 = r3.f87430c
            if (r4 == 0) goto L_0x0117
        L_0x0114:
            r4.setSelectedDayRange((int) r0, (int) r0)
        L_0x0117:
            uk.c r4 = r3.f87438k
            if (r4 == 0) goto L_0x012e
            int r5 = r3.getSelectedYear()
            int r6 = r3.getSelectedMonth()
            int r0 = r3.getSelectedDay()
            java.util.Date r1 = r3.getSelectedDate()
            r4.a(r5, r6, r0, r1)
        L_0x012e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tk.b.b(com.zyyoona7.wheel.WheelView, com.zyyoona7.wheel.adapter.a, int):void");
    }

    public void g(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87439l;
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
        Integer num = (Integer) getWheelDayView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int getSelectedMonth() {
        Integer num = (Integer) getWheelMonthView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int getSelectedYear() {
        Integer num = (Integer) getWheelYearView().getSelectedItem();
        return num != null ? num.intValue() : f87425n;
    }

    @NotNull
    public WheelDayView getWheelDayView() {
        if (this.f87428a != null) {
            WheelDayView wheelDayView = this.f87430c;
            f0.m(wheelDayView);
            return wheelDayView;
        }
        throw new IllegalArgumentException("WheelDayView is null.".toString());
    }

    @NotNull
    public WheelMonthView getWheelMonthView() {
        if (this.f87428a != null) {
            WheelMonthView wheelMonthView = this.f87429b;
            f0.m(wheelMonthView);
            return wheelMonthView;
        }
        throw new IllegalArgumentException("WheelMonthView is null.".toString());
    }

    @NotNull
    public WheelYearView getWheelYearView() {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            f0.m(wheelYearView);
            return wheelYearView;
        }
        throw new IllegalArgumentException("WheelYearView is null.".toString());
    }

    public void setAutoFitTextSize(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setAutoFitTextSize(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setAutoFitTextSize(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setAutoFitTextSize(z10);
        }
    }

    public void setCurtainColor(@ColorInt int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCurtainColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCurtainColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCurtainColor(i10);
        }
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCurtainColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCurtainColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCurtainColorRes(i10);
        }
    }

    public void setCurved(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCurved(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCurved(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCurved(z10);
        }
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCurvedArcDirection(curvedArcDirection);
        }
    }

    public void setCurvedArcDirectionFactor(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCurvedArcDirectionFactor(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCurvedArcDirectionFactor(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCurvedArcDirectionFactor(f10);
        }
    }

    public void setCyclic(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setCyclic(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setCyclic(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setCyclic(z10);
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
        this.f87431d = calendar.get(1);
        this.f87432e = calendar2.get(1);
        this.f87433f = calendar.get(2) + 1;
        this.f87434g = calendar2.get(2) + 1;
        this.f87435h = calendar.get(5);
        this.f87436i = calendar2.get(5);
        this.f87437j = overRangeMode;
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSelectedYearRange(this.f87431d, this.f87432e, overRangeMode);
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
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setDayTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerCap(cap);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerCap(cap);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerCap(cap);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerColor(i10);
        }
    }

    public void setDividerColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerColorRes(i10);
        }
    }

    public void setDividerHeight(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerHeight(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerHeight(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerHeight(f10);
        }
    }

    public void setDividerHeight(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerHeight(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerHeight(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerHeight(i10);
        }
    }

    public void setDividerOffsetY(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerOffsetY(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerOffsetY(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerOffsetY(f10);
        }
    }

    public void setDividerOffsetY(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerOffsetY(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerOffsetY(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerOffsetY(i10);
        }
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerType(dividerType);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerType(dividerType);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerType(dividerType);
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
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftText(charSequence);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftText(charSequence2);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftText(charSequence3);
        }
    }

    public void setLeftTextColor(@ColorInt int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextColor(i10);
        }
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextColorRes(i10);
        }
    }

    public void setLeftTextGravity(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextGravity(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextGravity(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextGravity(i10);
        }
    }

    public void setLeftTextMarginRight(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextMarginRight(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextMarginRight(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextMarginRight(f10);
        }
    }

    public void setLeftTextMarginRight(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextMarginRight(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextMarginRight(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextMarginRight(i10);
        }
    }

    public void setLeftTextSize(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextSize(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextSize(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextSize(f10);
        }
    }

    public void setLeftTextSize(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLeftTextSize(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLeftTextSize(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLeftTextSize(i10);
        }
    }

    public void setLineSpacing(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLineSpacing(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLineSpacing(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLineSpacing(f10);
        }
    }

    public void setLineSpacing(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setLineSpacing(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setLineSpacing(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setLineSpacing(i10);
        }
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "maxCalendar");
        setMaxSelectedDate(calendar, WheelView.OverRangeMode.NORMAL);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        Integer num = (Integer) getWheelYearView().getItem(0);
        this.f87431d = num != null ? num.intValue() : f87425n;
        this.f87432e = calendar.get(1);
        this.f87433f = 1;
        this.f87434g = calendar.get(2) + 1;
        this.f87435h = 1;
        this.f87436i = calendar.get(5);
        this.f87437j = overRangeMode;
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            WheelYearView.setSelectedYearRange$default(wheelYearView, 0, this.f87432e, overRangeMode, 1, (Object) null);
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
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setMinTextSize(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setMinTextSize(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setMinTextSize(f10);
        }
    }

    public void setMinTextSize(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setMinTextSize(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setMinTextSize(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setMinTextSize(i10);
        }
    }

    public void setMonthMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setMonthTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setNormalTextColor(@ColorInt int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setNormalTextColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setNormalTextColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setNormalTextColor(i10);
        }
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setNormalTextColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setNormalTextColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setNormalTextColorRes(i10);
        }
    }

    public void setOnDateSelectedListener(@Nullable uk.c cVar) {
        this.f87438k = cVar;
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f87439l = cVar;
    }

    public void setRefractRatio(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRefractRatio(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRefractRatio(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRefractRatio(f10);
        }
    }

    public void setResetSelectedPosition(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setResetSelectedPosition(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setResetSelectedPosition(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setResetSelectedPosition(z10);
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
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightText(charSequence);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightText(charSequence2);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightText(charSequence3);
        }
    }

    public void setRightTextColor(@ColorInt int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextColor(i10);
        }
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextColorRes(i10);
        }
    }

    public void setRightTextGravity(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextGravity(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextGravity(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextGravity(i10);
        }
    }

    public void setRightTextMarginLeft(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextMarginLeft(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextMarginLeft(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextMarginLeft(f10);
        }
    }

    public void setRightTextMarginLeft(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextMarginLeft(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextMarginLeft(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextMarginLeft(i10);
        }
    }

    public void setRightTextSize(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextSize(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextSize(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextSize(f10);
        }
    }

    public void setRightTextSize(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setRightTextSize(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setRightTextSize(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setRightTextSize(i10);
        }
    }

    public void setSelectedDate(int i10, int i11, int i12) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            WheelYearView.setSelectedYear$default(wheelYearView, i10, false, 0, 6, (Object) null);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            WheelMonthView.setSelectedMonth$default(wheelMonthView, i11, false, 0, 6, (Object) null);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            WheelDayView.setSelectedDay$default(wheelDayView, i12, false, 0, 6, (Object) null);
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
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSelectedTextColor(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setSelectedTextColor(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSelectedTextColorRes(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setSelectedTextColorRes(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setSelectedTextColorRes(i10);
        }
    }

    public void setShowCurtain(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setShowCurtain(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setShowCurtain(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setShowCurtain(z10);
        }
    }

    public void setShowDay(boolean z10) {
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowDivider(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setShowDivider(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setShowDivider(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setShowDivider(z10);
        }
    }

    public void setShowMonth(boolean z10) {
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowYear(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setSoundEffect(boolean z10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSoundEffect(z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setSoundEffect(z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setSoundEffect(z10);
        }
    }

    public void setSoundResource(@RawRes int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSoundResource(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setSoundResource(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setSoundResource(i10);
        }
    }

    public void setSoundVolume(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setSoundVolume(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setSoundVolume(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setSoundVolume(f10);
        }
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextAlign(align);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextAlign(align);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextAlign(align);
        }
    }

    public void setTextPadding(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPadding(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPadding(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPadding(f10);
        }
    }

    public void setTextPadding(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPaddingLeft(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPaddingLeft(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPaddingLeft(i10);
        }
        WheelYearView wheelYearView2 = this.f87428a;
        if (wheelYearView2 != null) {
            wheelYearView2.setTextPaddingRight(i10);
        }
        WheelMonthView wheelMonthView2 = this.f87429b;
        if (wheelMonthView2 != null) {
            wheelMonthView2.setTextPaddingRight(i10);
        }
        WheelDayView wheelDayView2 = this.f87430c;
        if (wheelDayView2 != null) {
            wheelDayView2.setTextPaddingRight(i10);
        }
    }

    public void setTextPaddingLeft(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPaddingLeft(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPaddingLeft(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPaddingLeft(f10);
        }
    }

    public void setTextPaddingLeft(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPaddingLeft(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPaddingLeft(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPaddingLeft(i10);
        }
    }

    public void setTextPaddingRight(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPaddingRight(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPaddingRight(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPaddingRight(f10);
        }
    }

    public void setTextPaddingRight(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextPaddingRight(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextPaddingRight(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextPaddingRight(i10);
        }
    }

    public void setTextSize(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextSize(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextSize(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextSize(f10);
        }
    }

    public void setTextSize(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextSize(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTextSize(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTextSize(i10);
        }
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTypeface(typeface, false);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTypeface(typeface, false);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTypeface(typeface, false);
        }
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTypeface(typeface, z10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setTypeface(typeface, z10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setTypeface(typeface, z10);
        }
    }

    public void setVisibleItems(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setVisibleItems(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setVisibleItems(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setVisibleItems(i10);
        }
    }

    public void setWheelDividerPadding(float f10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerPadding(f10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerPadding(f10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerPadding(f10);
        }
    }

    public void setWheelDividerPadding(int i10) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setDividerPadding(i10);
        }
        WheelMonthView wheelMonthView = this.f87429b;
        if (wheelMonthView != null) {
            wheelMonthView.setDividerPadding(i10);
        }
        WheelDayView wheelDayView = this.f87430c;
        if (wheelDayView != null) {
            wheelDayView.setDividerPadding(i10);
        }
    }

    public void setYearMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setYearRange(int i10, int i11) {
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setYearRange(i10, i11);
        }
    }

    public void setYearTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        WheelYearView wheelYearView = this.f87428a;
        if (wheelYearView != null) {
            wheelYearView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }
}
