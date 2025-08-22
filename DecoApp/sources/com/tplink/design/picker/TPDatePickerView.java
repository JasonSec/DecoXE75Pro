package com.tplink.design.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.tplink.design.picker.internal.TPWheelDayView;
import com.tplink.design.picker.internal.TPWheelMonthView;
import com.tplink.design.picker.internal.TPWheelYearView;
import com.tplink.design.picker.internal.h;
import com.tplink.design.picker.internal.i;
import com.zyyoona7.picker.ex.WheelDayView;
import com.zyyoona7.picker.ex.WheelMonthView;
import com.zyyoona7.picker.ex.WheelYearView;
import com.zyyoona7.wheel.WheelView;
import com.zyyoona7.wheel.formatter.a;
import com.zyyoona7.wheel.formatter.c;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.g;
import yb.b;

@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b%\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0006\bä\u0001\u0010å\u0001J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0012\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001cH\u0016J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0016J \u0010#\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020!H\u0016J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020!2\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020$H\u0016J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020$2\u0006\u0010,\u001a\u00020+H\u0016J\u0018\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020!2\u0006\u0010)\u001a\u00020!H\u0016J \u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020!2\u0006\u0010)\u001a\u00020!2\u0006\u0010,\u001a\u00020+H\u0016J\u0018\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020$2\u0006\u0010-\u001a\u00020$H\u0016J \u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020$2\u0006\u0010-\u001a\u00020$2\u0006\u0010,\u001a\u00020+H\u0016J\u0010\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016J\u0010\u00104\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016J\u0010\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u000201H\u0016J\u0010\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016J\u0010\u00109\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016J\u0010\u0010:\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016J\u0010\u0010;\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016J \u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u0002062\u0006\u0010=\u001a\u0002062\u0006\u0010>\u001a\u000206H\u0016J\b\u0010?\u001a\u00020!H\u0016J\b\u0010A\u001a\u00020@H\u0016J\b\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u00020\bH\u0016J\b\u0010D\u001a\u00020\bH\u0016J\b\u0010F\u001a\u00020EH\u0016J\b\u0010H\u001a\u00020GH\u0016J\b\u0010J\u001a\u00020IH\u0016J\b\u0010K\u001a\u00020\rH\u0016J\b\u0010L\u001a\u00020\u000fH\u0016J\b\u0010M\u001a\u00020\u0011H\u0016J\u0010\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\bH\u0016J\u0010\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\bH\u0016J\u0010\u0010Q\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020RH\u0016J\u0010\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u000201H\u0016J\u0010\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\bH\u0016J\u0010\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020RH\u0016J\u0010\u0010Z\u001a\u00020\u000b2\u0006\u0010Y\u001a\u000201H\u0016J\u0010\u0010\\\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\bH\u0016J\u0010\u0010\\\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020RH\u0016J\u0010\u0010`\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020^H\u0016J\u0012\u0010b\u001a\u00020\u000b2\b\b\u0001\u0010a\u001a\u00020\bH\u0016J\u0012\u0010d\u001a\u00020\u000b2\b\b\u0001\u0010c\u001a\u00020\bH\u0016J\u0012\u0010e\u001a\u00020\u000b2\b\b\u0001\u0010a\u001a\u00020\bH\u0016J\u0012\u0010f\u001a\u00020\u000b2\b\b\u0001\u0010c\u001a\u00020\bH\u0016J\u0010\u0010h\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\bH\u0016J\u0010\u0010h\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020RH\u0016J\u0010\u0010k\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020\bH\u0016J\u0010\u0010k\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020RH\u0016J\u0010\u0010n\u001a\u00020\u000b2\u0006\u0010m\u001a\u00020\bH\u0016J\u0010\u0010n\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020RH\u0016J\u0010\u0010r\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020pH\u0016J\u0018\u0010r\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u000201H\u0016J\u0010\u0010u\u001a\u00020\u000b2\u0006\u0010t\u001a\u000201H\u0016J\u0012\u0010w\u001a\u00020\u000b2\b\b\u0001\u0010v\u001a\u00020\bH\u0016J\u0012\u0010y\u001a\u00020\u000b2\b\b\u0001\u0010x\u001a\u00020\bH\u0016J\u0010\u0010{\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020\bH\u0016J\u0010\u0010{\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020RH\u0016J\u0010\u0010\u001a\u00020\u000b2\u0006\u0010~\u001a\u00020}H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\bH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020RH\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020RH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u000201H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bJ\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u000201H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020RH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020RH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u000201H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020RH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u000201H\u0016J\u0013\u0010¢\u0001\u001a\u00020\u000b2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016J'\u0010¢\u0001\u001a\u00020\u000b2\b\u0010£\u0001\u001a\u00030 \u00012\b\u0010¤\u0001\u001a\u00030 \u00012\b\u0010¥\u0001\u001a\u00030 \u0001H\u0016J\u0013\u0010¦\u0001\u001a\u00020\u000b2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016J'\u0010¦\u0001\u001a\u00020\u000b2\b\u0010§\u0001\u001a\u00030 \u00012\b\u0010¨\u0001\u001a\u00030 \u00012\b\u0010©\u0001\u001a\u00030 \u0001H\u0016J\u0011\u0010ª\u0001\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\bH\u0016J\u0011\u0010ª\u0001\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020RH\u0016J\u0011\u0010«\u0001\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\bH\u0016J\u0011\u0010«\u0001\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020RH\u0016J\u0014\u0010­\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0001\u001a\u00020\bH\u0016J\u0014\u0010¯\u0001\u001a\u00020\u000b2\t\b\u0001\u0010®\u0001\u001a\u00020\bH\u0016J\u0014\u0010°\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0001\u001a\u00020\bH\u0016J\u0014\u0010±\u0001\u001a\u00020\u000b2\t\b\u0001\u0010®\u0001\u001a\u00020\bH\u0016J\u0012\u0010³\u0001\u001a\u00020\u000b2\u0007\u0010²\u0001\u001a\u00020\bH\u0016J\u0012\u0010³\u0001\u001a\u00020\u000b2\u0007\u0010´\u0001\u001a\u00020RH\u0016J\u0012\u0010¶\u0001\u001a\u00020\u000b2\u0007\u0010µ\u0001\u001a\u00020\bH\u0016J\u0012\u0010¶\u0001\u001a\u00020\u000b2\u0007\u0010·\u0001\u001a\u00020RH\u0016J\u0012\u0010¹\u0001\u001a\u00020\u000b2\u0007\u0010¸\u0001\u001a\u00020\bH\u0016J\u0012\u0010º\u0001\u001a\u00020\u000b2\u0007\u0010¸\u0001\u001a\u00020\bH\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010»\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0004¢\u0006\u0007\n\u0005\b\f\u0010¼\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010Ë\u0001\u001a\u0002018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R)\u0010Ò\u0001\u001a\u00020R8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R)\u0010Ö\u0001\u001a\u00020R8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Í\u0001\u001a\u0006\bÔ\u0001\u0010Ï\u0001\"\u0006\bÕ\u0001\u0010Ñ\u0001R)\u0010Ú\u0001\u001a\u00020R8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Í\u0001\u001a\u0006\bØ\u0001\u0010Ï\u0001\"\u0006\bÙ\u0001\u0010Ñ\u0001R)\u0010Ý\u0001\u001a\u0002018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Æ\u0001\u001a\u0006\bÂ\u0001\u0010È\u0001\"\u0006\bÜ\u0001\u0010Ê\u0001R)\u0010à\u0001\u001a\u0002018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÞ\u0001\u0010Æ\u0001\u001a\u0006\b¿\u0001\u0010È\u0001\"\u0006\bß\u0001\u0010Ê\u0001R)\u0010ã\u0001\u001a\u0002018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010Æ\u0001\u001a\u0006\b½\u0001\u0010È\u0001\"\u0006\bâ\u0001\u0010Ê\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/tplink/design/picker/TPDatePickerView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/design/picker/internal/h;", "Ltk/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "b", "Lcom/tplink/design/picker/internal/TPWheelYearView;", "wheelYearView", "Lcom/tplink/design/picker/internal/TPWheelMonthView;", "wheelMonthView", "Lcom/tplink/design/picker/internal/TPWheelDayView;", "wheelDayView", "a", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setYearTextFormatter", "setMonthTextFormatter", "setDayTextFormatter", "Luk/c;", "listener", "setOnDateSelectedListener", "Lvk/c;", "setOnScrollChangedListener", "startYear", "endYear", "setYearRange", "Ljava/util/Date;", "date", "setSelectedDate", "Ljava/util/Calendar;", "calendar", "year", "month", "day", "maxDate", "setMaxSelectedDate", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "maxCalendar", "minDate", "setDateRange", "minCalendar", "", "isShow", "setShowYear", "setShowMonth", "setShowDay", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setYearMaxTextWidthMeasureType", "setMonthMaxTextWidthMeasureType", "setDayMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "yearType", "monthType", "dayType", "getSelectedDate", "", "getSelectedDateStr", "getSelectedYear", "getSelectedMonth", "getSelectedDay", "Lcom/zyyoona7/picker/ex/WheelYearView;", "getWheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "getWheelMonthView", "Lcom/zyyoona7/picker/ex/WheelDayView;", "getWheelDayView", "getTPWheelYearView", "getTPWheelMonthView", "getTPWheelDayView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curtainPrimaryColor", "setCurtainPrimaryColor", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "yearLeft", "monthLeft", "dayLeft", "setRightText", "yearRight", "monthRight", "dayRight", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "Landroid/content/Context;", "Lcom/tplink/design/picker/internal/TPWheelYearView;", "c", "Lcom/tplink/design/picker/internal/TPWheelMonthView;", "d", "Lcom/tplink/design/picker/internal/TPWheelDayView;", "Lcom/tplink/design/picker/internal/i;", "e", "Lcom/tplink/design/picker/internal/i;", "datePickerHelper", "f", "Z", "getWidthWeightMode$libtpdesign_release", "()Z", "setWidthWeightMode$libtpdesign_release", "(Z)V", "widthWeightMode", "g", "F", "getYearWeight$libtpdesign_release", "()F", "setYearWeight$libtpdesign_release", "(F)V", "yearWeight", "h", "getMonthWeight$libtpdesign_release", "setMonthWeight$libtpdesign_release", "monthWeight", "i", "getDayWeight$libtpdesign_release", "setDayWeight$libtpdesign_release", "dayWeight", "j", "setShowYear$libtpdesign_release", "isShowYear", "k", "setShowMonth$libtpdesign_release", "isShowMonth", "l", "setSHowDay$libtpdesign_release", "isSHowDay", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPDatePickerView extends LinearLayout implements h, g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46447a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final TPWheelYearView f46448b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final TPWheelMonthView f46449c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final TPWheelDayView f46450d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final i f46451e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46452f;

    /* renamed from: g  reason: collision with root package name */
    private float f46453g;

    /* renamed from: h  reason: collision with root package name */
    private float f46454h;

    /* renamed from: i  reason: collision with root package name */
    private float f46455i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46456j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f46457k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f46458l;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDatePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDatePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDatePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPDatePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46447a = context;
        this.f46453g = 1.0f;
        this.f46454h = 1.0f;
        this.f46455i = 1.0f;
        this.f46456j = true;
        this.f46457k = true;
        this.f46458l = true;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.f46447a = context2;
        View inflate = View.inflate(getContext(), b.k.tpds_picker_date_view, this);
        View findViewById = inflate.findViewById(b.h.wheel_year);
        f0.o(findViewById, "rootView.findViewById(R.id.wheel_year)");
        TPWheelYearView tPWheelYearView = (TPWheelYearView) findViewById;
        this.f46448b = tPWheelYearView;
        View findViewById2 = inflate.findViewById(b.h.wheel_month);
        f0.o(findViewById2, "rootView.findViewById(R.id.wheel_month)");
        TPWheelMonthView tPWheelMonthView = (TPWheelMonthView) findViewById2;
        this.f46449c = tPWheelMonthView;
        View findViewById3 = inflate.findViewById(b.h.wheel_day);
        f0.o(findViewById3, "rootView.findViewById(R.id.wheel_day)");
        TPWheelDayView tPWheelDayView = (TPWheelDayView) findViewById3;
        this.f46450d = tPWheelDayView;
        this.f46451e = new i(this, tPWheelYearView, tPWheelMonthView, tPWheelDayView);
        Context context3 = getContext();
        f0.o(context3, "getContext()");
        b(context3, attributeSet, i10, i11);
        a(tPWheelYearView, tPWheelMonthView, tPWheelDayView);
        setShowYear(this.f46456j);
        setShowMonth(this.f46457k);
        setShowDay(this.f46458l);
        tPWheelYearView.setTextFormatter((c) new a("%04d"));
        tPWheelMonthView.setTextFormatter((c) new a());
        tPWheelDayView.setTextFormatter((c) new a(TimeModel.f25382h));
        tPWheelMonthView.setCurvedArcDirection(WheelView.CurvedArcDirection.LEFT);
        tPWheelYearView.setCurvedArcDirection(WheelView.CurvedArcDirection.RIGHT);
        WheelView.MeasureType measureType = WheelView.MeasureType.SAME_WIDTH_WITH_NUM;
        setMaxTextWidthMeasureType(measureType, WheelView.MeasureType.MAX_LENGTH_WITH_NUM, measureType);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPDatePickerView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.datePickerViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Picker_Date : i11);
    }

    private final void a(TPWheelYearView tPWheelYearView, TPWheelMonthView tPWheelMonthView, TPWheelDayView tPWheelDayView) {
        int i10 = 0;
        setOrientation(0);
        if (!this.f46452f) {
            i10 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i10, -2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i10, -2);
        layoutParams.gravity = 16;
        layoutParams2.gravity = 16;
        layoutParams3.gravity = 16;
        if (this.f46452f) {
            layoutParams.weight = this.f46453g;
            layoutParams2.weight = this.f46454h;
            layoutParams3.weight = this.f46455i;
        }
        removeAllViews();
        addView(tPWheelMonthView, layoutParams2);
        addView(tPWheelDayView, layoutParams3);
        addView(tPWheelYearView, layoutParams);
    }

    private final void b(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f46451e.c(attributeSet, i10, i11);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPDatePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        int i12 = b.q.TPDatePickerView_dpv_yearTextAlign;
        if (obtainStyledAttributes.hasValue(i12)) {
            this.f46448b.setTextAlign(WheelView.Companion.d(obtainStyledAttributes.getInt(i12, 1)));
        }
        int i13 = b.q.TPDatePickerView_dpv_monthTextAlign;
        if (obtainStyledAttributes.hasValue(i13)) {
            this.f46449c.setTextAlign(WheelView.Companion.d(obtainStyledAttributes.getInt(i13, 1)));
        }
        int i14 = b.q.TPDatePickerView_dpv_dayTextAlign;
        if (obtainStyledAttributes.hasValue(i14)) {
            this.f46450d.setTextAlign(WheelView.Companion.d(obtainStyledAttributes.getInt(i14, 1)));
        }
        int i15 = b.q.TPDatePickerView_dpv_textPaddingLeft;
        if (obtainStyledAttributes.hasValue(i15)) {
            this.f46449c.setTextPaddingLeft(obtainStyledAttributes.getDimensionPixelSize(i15, WheelView.Companion.j()));
        }
        int i16 = b.q.TPDatePickerView_dpv_textPaddingRight;
        if (obtainStyledAttributes.hasValue(i16)) {
            this.f46448b.setTextPaddingRight(obtainStyledAttributes.getDimensionPixelSize(i16, WheelView.Companion.j()));
        }
        boolean z10 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(b.q.TPDatePickerView_dpv_curtainCornerSize, 0);
        this.f46449c.setCurtainCornerSize(dimensionPixelSize);
        this.f46449c.setCurtainCornerTopLeft(!z10);
        this.f46449c.setCurtainCornerTopRight(z10);
        this.f46449c.setCurtainCornerBottomLeft(!z10);
        this.f46449c.setCurtainCornerBottomRight(z10);
        this.f46448b.setCurtainCornerSize(dimensionPixelSize);
        this.f46448b.setCurtainCornerTopLeft(z10);
        this.f46448b.setCurtainCornerTopRight(!z10);
        this.f46448b.setCurtainCornerBottomLeft(z10);
        this.f46448b.setCurtainCornerBottomRight(!z10);
        int i17 = b.q.TPDatePickerView_dpv_curtainColorPrimary;
        if (obtainStyledAttributes.hasValue(i17)) {
            int color = obtainStyledAttributes.getColor(i17, 0);
            this.f46449c.setCurtainPrimaryColor(color);
            this.f46450d.setCurtainPrimaryColor(color);
            this.f46448b.setCurtainPrimaryColor(color);
        }
        obtainStyledAttributes.recycle();
        setAutoFitTextSize(true);
    }

    public final boolean c() {
        return this.f46458l;
    }

    public final boolean d() {
        return this.f46457k;
    }

    public final boolean e() {
        return this.f46456j;
    }

    public final float getDayWeight$libtpdesign_release() {
        return this.f46455i;
    }

    public final float getMonthWeight$libtpdesign_release() {
        return this.f46454h;
    }

    @NotNull
    public Date getSelectedDate() {
        return this.f46451e.getSelectedDate();
    }

    @NotNull
    public String getSelectedDateStr() {
        return this.f46451e.getSelectedDateStr();
    }

    public int getSelectedDay() {
        return this.f46451e.getSelectedDay();
    }

    public int getSelectedMonth() {
        return this.f46451e.getSelectedMonth();
    }

    public int getSelectedYear() {
        return this.f46451e.getSelectedYear();
    }

    @NotNull
    public TPWheelDayView getTPWheelDayView() {
        return this.f46451e.getTPWheelDayView();
    }

    @NotNull
    public TPWheelMonthView getTPWheelMonthView() {
        return this.f46451e.getTPWheelMonthView();
    }

    @NotNull
    public TPWheelYearView getTPWheelYearView() {
        return this.f46451e.getTPWheelYearView();
    }

    @NotNull
    public WheelDayView getWheelDayView() {
        return this.f46451e.getWheelDayView();
    }

    @NotNull
    public WheelMonthView getWheelMonthView() {
        return this.f46451e.getWheelMonthView();
    }

    @NotNull
    public WheelYearView getWheelYearView() {
        return this.f46451e.getWheelYearView();
    }

    public final boolean getWidthWeightMode$libtpdesign_release() {
        return this.f46452f;
    }

    public final float getYearWeight$libtpdesign_release() {
        return this.f46453g;
    }

    public void setAutoFitTextSize(boolean z10) {
        this.f46451e.setAutoFitTextSize(z10);
    }

    public void setCurtainColor(@ColorInt int i10) {
        this.f46451e.setCurtainColor(i10);
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        this.f46451e.setCurtainColorRes(i10);
    }

    public final void setCurtainPrimaryColor(@ColorInt int i10) {
        this.f46449c.setCurtainPrimaryColor(i10);
        this.f46448b.setCurtainPrimaryColor(i10);
    }

    public void setCurved(boolean z10) {
        this.f46451e.setCurved(z10);
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        this.f46451e.setCurvedArcDirection(curvedArcDirection);
    }

    public void setCurvedArcDirectionFactor(float f10) {
        this.f46451e.setCurvedArcDirectionFactor(f10);
    }

    public void setCyclic(boolean z10) {
        this.f46451e.setCyclic(z10);
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        this.f46451e.setDateRange(calendar, calendar2);
    }

    public void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "minCalendar");
        f0.p(calendar2, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        this.f46451e.setDateRange(calendar, calendar2, overRangeMode);
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        this.f46451e.setDateRange(date, date2);
    }

    public void setDateRange(@NotNull Date date, @NotNull Date date2, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "minDate");
        f0.p(date2, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        this.f46451e.setDateRange(date, date2, overRangeMode);
    }

    public void setDayMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46451e.setDayMaxTextWidthMeasureType(measureType);
    }

    public void setDayTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46451e.setDayTextFormatter(aVar);
    }

    public final void setDayWeight$libtpdesign_release(float f10) {
        this.f46455i = f10;
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f46451e.setDividerCap(cap);
    }

    public void setDividerColor(@ColorInt int i10) {
        this.f46451e.setDividerColor(i10);
    }

    public void setDividerColorRes(@ColorRes int i10) {
        this.f46451e.setDividerColorRes(i10);
    }

    public void setDividerHeight(float f10) {
        this.f46451e.setDividerHeight(f10);
    }

    public void setDividerHeight(int i10) {
        this.f46451e.setDividerHeight(i10);
    }

    public void setDividerOffsetY(float f10) {
        this.f46451e.setDividerOffsetY(f10);
    }

    public void setDividerOffsetY(int i10) {
        this.f46451e.setDividerOffsetY(i10);
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f46451e.setDividerType(dividerType);
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f46451e.setLeftText(charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearLeft");
        f0.p(charSequence2, "monthLeft");
        f0.p(charSequence3, "dayLeft");
        this.f46451e.setLeftText(charSequence, charSequence2, charSequence3);
    }

    public void setLeftTextColor(@ColorInt int i10) {
        this.f46451e.setLeftTextColor(i10);
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        this.f46451e.setLeftTextColorRes(i10);
    }

    public void setLeftTextGravity(int i10) {
        this.f46451e.setLeftTextGravity(i10);
    }

    public void setLeftTextMarginRight(float f10) {
        this.f46451e.setLeftTextMarginRight(f10);
    }

    public void setLeftTextMarginRight(int i10) {
        this.f46451e.setLeftTextMarginRight(i10);
    }

    public void setLeftTextSize(float f10) {
        this.f46451e.setLeftTextSize(f10);
    }

    public void setLeftTextSize(int i10) {
        this.f46451e.setLeftTextSize(i10);
    }

    public void setLineSpacing(float f10) {
        this.f46451e.setLineSpacing(f10);
    }

    public void setLineSpacing(int i10) {
        this.f46451e.setLineSpacing(i10);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "maxCalendar");
        this.f46451e.setMaxSelectedDate(calendar);
    }

    public void setMaxSelectedDate(@NotNull Calendar calendar, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(calendar, "maxCalendar");
        f0.p(overRangeMode, "overRangeMode");
        this.f46451e.setMaxSelectedDate(calendar, overRangeMode);
    }

    public void setMaxSelectedDate(@NotNull Date date) {
        f0.p(date, "maxDate");
        this.f46451e.setMaxSelectedDate(date);
    }

    public void setMaxSelectedDate(@NotNull Date date, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(date, "maxDate");
        f0.p(overRangeMode, "overRangeMode");
        this.f46451e.setMaxSelectedDate(date, overRangeMode);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46451e.setMaxTextWidthMeasureType(measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3) {
        f0.p(measureType, "yearType");
        f0.p(measureType2, "monthType");
        f0.p(measureType3, "dayType");
        this.f46451e.setMaxTextWidthMeasureType(measureType, measureType2, measureType3);
    }

    public void setMinTextSize(float f10) {
        this.f46451e.setMinTextSize(f10);
    }

    public void setMinTextSize(int i10) {
        this.f46451e.setMinTextSize(i10);
    }

    public void setMonthMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46451e.setMonthMaxTextWidthMeasureType(measureType);
    }

    public void setMonthTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46451e.setMonthTextFormatter(aVar);
    }

    public final void setMonthWeight$libtpdesign_release(float f10) {
        this.f46454h = f10;
    }

    public void setNormalTextColor(@ColorInt int i10) {
        this.f46451e.setNormalTextColor(i10);
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        this.f46451e.setNormalTextColorRes(i10);
    }

    public void setOnDateSelectedListener(@Nullable uk.c cVar) {
        this.f46451e.setOnDateSelectedListener(cVar);
    }

    public void setOnScrollChangedListener(@Nullable vk.c cVar) {
        this.f46451e.setOnScrollChangedListener(cVar);
    }

    public void setRefractRatio(float f10) {
        this.f46451e.setRefractRatio(f10);
    }

    public void setResetSelectedPosition(boolean z10) {
        this.f46451e.setResetSelectedPosition(z10);
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f46451e.setRightText(charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "yearRight");
        f0.p(charSequence2, "monthRight");
        f0.p(charSequence3, "dayRight");
        this.f46451e.setRightText(charSequence, charSequence2, charSequence3);
    }

    public void setRightTextColor(@ColorInt int i10) {
        this.f46451e.setRightTextColor(i10);
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        this.f46451e.setRightTextColorRes(i10);
    }

    public void setRightTextGravity(int i10) {
        this.f46451e.setRightTextGravity(i10);
    }

    public void setRightTextMarginLeft(float f10) {
        this.f46451e.setRightTextMarginLeft(f10);
    }

    public void setRightTextMarginLeft(int i10) {
        this.f46451e.setRightTextMarginLeft(i10);
    }

    public void setRightTextSize(float f10) {
        this.f46451e.setRightTextSize(f10);
    }

    public void setRightTextSize(int i10) {
        this.f46451e.setRightTextSize(i10);
    }

    public final void setSHowDay$libtpdesign_release(boolean z10) {
        this.f46458l = z10;
    }

    public void setSelectedDate(int i10, int i11, int i12) {
        this.f46451e.setSelectedDate(i10, i11, i12);
    }

    public void setSelectedDate(@NotNull Calendar calendar) {
        f0.p(calendar, "calendar");
        this.f46451e.setSelectedDate(calendar);
    }

    public void setSelectedDate(@NotNull Date date) {
        f0.p(date, "date");
        this.f46451e.setSelectedDate(date);
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        this.f46451e.setSelectedTextColor(i10);
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        this.f46451e.setSelectedTextColorRes(i10);
    }

    public void setShowCurtain(boolean z10) {
        this.f46451e.setShowCurtain(z10);
    }

    public void setShowDay(boolean z10) {
        this.f46451e.setShowDay(z10);
    }

    public void setShowDivider(boolean z10) {
        this.f46451e.setShowDivider(z10);
    }

    public void setShowMonth(boolean z10) {
        this.f46451e.setShowMonth(z10);
    }

    public final void setShowMonth$libtpdesign_release(boolean z10) {
        this.f46457k = z10;
    }

    public void setShowYear(boolean z10) {
        this.f46451e.setShowYear(z10);
    }

    public final void setShowYear$libtpdesign_release(boolean z10) {
        this.f46456j = z10;
    }

    public void setSoundEffect(boolean z10) {
        this.f46451e.setSoundEffect(z10);
    }

    public void setSoundResource(@RawRes int i10) {
        this.f46451e.setSoundResource(i10);
    }

    public void setSoundVolume(float f10) {
        this.f46451e.setSoundVolume(f10);
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        this.f46451e.setTextAlign(align);
    }

    public void setTextPadding(float f10) {
        this.f46451e.setTextPadding(f10);
    }

    public void setTextPadding(int i10) {
        this.f46451e.setTextPadding(i10);
    }

    public void setTextPaddingLeft(float f10) {
        this.f46451e.setTextPaddingLeft(f10);
    }

    public void setTextPaddingLeft(int i10) {
        this.f46451e.setTextPaddingLeft(i10);
    }

    public void setTextPaddingRight(float f10) {
        this.f46451e.setTextPaddingRight(f10);
    }

    public void setTextPaddingRight(int i10) {
        this.f46451e.setTextPaddingRight(i10);
    }

    public void setTextSize(float f10) {
        this.f46451e.setTextSize(f10);
    }

    public void setTextSize(int i10) {
        this.f46451e.setTextSize(i10);
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        this.f46451e.setTypeface(typeface);
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        this.f46451e.setTypeface(typeface, z10);
    }

    public void setVisibleItems(int i10) {
        this.f46451e.setVisibleItems(i10);
    }

    public void setWheelDividerPadding(float f10) {
        this.f46451e.setWheelDividerPadding(f10);
    }

    public void setWheelDividerPadding(int i10) {
        this.f46451e.setWheelDividerPadding(i10);
    }

    public final void setWidthWeightMode$libtpdesign_release(boolean z10) {
        this.f46452f = z10;
    }

    public void setYearMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46451e.setYearMaxTextWidthMeasureType(measureType);
    }

    public void setYearRange(int i10, int i11) {
        this.f46451e.setYearRange(i10, i11);
    }

    public void setYearTextFormatter(@NotNull a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46451e.setYearTextFormatter(aVar);
    }

    public final void setYearWeight$libtpdesign_release(float f10) {
        this.f46453g = f10;
    }
}
