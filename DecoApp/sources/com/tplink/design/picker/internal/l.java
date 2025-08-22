package com.tplink.design.picker.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.picker.internal.TPWheelHourView;
import com.zyyoona7.picker.ex.WheelAmPmView;
import com.zyyoona7.picker.ex.WheelHourView;
import com.zyyoona7.picker.ex.WheelMinuteView;
import com.zyyoona7.picker.ex.WheelSecondView;
import com.zyyoona7.wheel.WheelView;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.g;
import vk.b;
import vk.c;

@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u0014B>\u0012\b\u0010Ã\u0001\u001a\u00030Á\u0001\u0012\t\u0010Å\u0001\u001a\u0004\u0018\u00010H\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\t\u0010É\u0001\u001a\u0004\u0018\u00010K\u0012\t\u0010Ë\u0001\u001a\u0004\u0018\u00010M¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J \u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ$\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u0018\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0012\u0010%\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010'\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010&H\u0016J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0019H\u0016J0\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J \u0010/\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0016J(\u00100\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0019H\u0016J\u0010\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0019H\u0016J\u0010\u00104\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0019H\u0016J\u0010\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0016J\u0010\u00108\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0016J\u0010\u00109\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0016J\u0010\u0010:\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0016J\u0010\u0010;\u001a\u00020\u000b2\u0006\u00106\u001a\u000205H\u0016J(\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u0002052\u0006\u0010=\u001a\u0002052\u0006\u0010>\u001a\u0002052\u0006\u0010?\u001a\u000205H\u0016J\b\u0010A\u001a\u00020@H\u0016J\b\u0010C\u001a\u00020BH\u0016J\b\u0010E\u001a\u00020DH\u0016J\b\u0010G\u001a\u00020FH\u0016J\b\u0010I\u001a\u00020HH\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\b\u0010L\u001a\u00020KH\u0016J\b\u0010N\u001a\u00020MH\u0016J\u0010\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\bH\u0016J\u0010\u0010R\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\bH\u0016J\u0010\u0010R\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020SH\u0016J\u0010\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u0019H\u0016J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\bH\u0016J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020SH\u0016J\u0010\u0010[\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\u0019H\u0016J\u0010\u0010]\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\bH\u0016J\u0010\u0010]\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020SH\u0016J\u0010\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020_H\u0016J\u0012\u0010c\u001a\u00020\u000b2\b\b\u0001\u0010b\u001a\u00020\bH\u0016J\u0012\u0010e\u001a\u00020\u000b2\b\b\u0001\u0010d\u001a\u00020\bH\u0016J\u0012\u0010f\u001a\u00020\u000b2\b\b\u0001\u0010b\u001a\u00020\bH\u0016J\u0012\u0010g\u001a\u00020\u000b2\b\b\u0001\u0010d\u001a\u00020\bH\u0016J\u0010\u0010i\u001a\u00020\u000b2\u0006\u0010h\u001a\u00020\bH\u0016J\u0010\u0010i\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020SH\u0016J\u0010\u0010l\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\bH\u0016J\u0010\u0010l\u001a\u00020\u000b2\u0006\u0010m\u001a\u00020SH\u0016J\u0010\u0010o\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020\bH\u0016J\u0010\u0010o\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020SH\u0016J\u0010\u0010s\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020qH\u0016J\u0018\u0010s\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020q2\u0006\u0010t\u001a\u00020\u0019H\u0016J\u0010\u0010v\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020\u0019H\u0016J\u0012\u0010x\u001a\u00020\u000b2\b\b\u0001\u0010w\u001a\u00020\bH\u0016J\u0012\u0010z\u001a\u00020\u000b2\b\b\u0001\u0010y\u001a\u00020\bH\u0016J\u0010\u0010|\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\bH\u0016J\u0010\u0010|\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020SH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u001a\u00020~H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010h\u001a\u00020\bH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020SH\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020SH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u0019H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0010\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\bJ\u0007\u0010\u0001\u001a\u00020\u000bJ\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u0019H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020SH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020SH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\u0019H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020SH\u0016J\u0012\u0010¡\u0001\u001a\u00020\u000b2\u0007\u0010 \u0001\u001a\u00020\u0019H\u0016J\u0013\u0010¤\u0001\u001a\u00020\u000b2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0016J1\u0010¤\u0001\u001a\u00020\u000b2\b\u0010¥\u0001\u001a\u00030¢\u00012\b\u0010¦\u0001\u001a\u00030¢\u00012\b\u0010§\u0001\u001a\u00030¢\u00012\b\u0010¨\u0001\u001a\u00030¢\u0001H\u0016J\u0013\u0010©\u0001\u001a\u00020\u000b2\b\u0010£\u0001\u001a\u00030¢\u0001H\u0016J1\u0010©\u0001\u001a\u00020\u000b2\b\u0010¥\u0001\u001a\u00030¢\u00012\b\u0010¦\u0001\u001a\u00030¢\u00012\b\u0010§\u0001\u001a\u00030¢\u00012\b\u0010¨\u0001\u001a\u00030¢\u0001H\u0016J\u0011\u0010ª\u0001\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\bH\u0016J\u0011\u0010ª\u0001\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020SH\u0016J\u0011\u0010«\u0001\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\bH\u0016J\u0011\u0010«\u0001\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020SH\u0016J\u0014\u0010­\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0001\u001a\u00020\bH\u0016J\u0014\u0010¯\u0001\u001a\u00020\u000b2\t\b\u0001\u0010®\u0001\u001a\u00020\bH\u0016J\u0014\u0010°\u0001\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0001\u001a\u00020\bH\u0016J\u0014\u0010±\u0001\u001a\u00020\u000b2\t\b\u0001\u0010®\u0001\u001a\u00020\bH\u0016J\u0012\u0010³\u0001\u001a\u00020\u000b2\u0007\u0010²\u0001\u001a\u00020\bH\u0016J\u0012\u0010³\u0001\u001a\u00020\u000b2\u0007\u0010´\u0001\u001a\u00020SH\u0016J\u0012\u0010¶\u0001\u001a\u00020\u000b2\u0007\u0010µ\u0001\u001a\u00020\bH\u0016J\u0012\u0010¶\u0001\u001a\u00020\u000b2\u0007\u0010·\u0001\u001a\u00020SH\u0016J\u0012\u0010¹\u0001\u001a\u00020\u000b2\u0007\u0010¸\u0001\u001a\u00020\bH\u0016J\u0012\u0010º\u0001\u001a\u00020\u000b2\u0007\u0010¸\u0001\u001a\u00020\bH\u0016J\u0011\u0010»\u0001\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0019H\u0016J\t\u0010¼\u0001\u001a\u00020\u0019H\u0016J\t\u0010½\u0001\u001a\u00020\u0019H\u0016J\t\u0010¾\u0001\u001a\u00020\bH\u0016J\t\u0010¿\u0001\u001a\u00020\bH\u0016J\t\u0010À\u0001\u001a\u00020\bH\u0016R\u0017\u0010Ã\u0001\u001a\u00030Á\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010Â\u0001R\u001a\u0010Å\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0012\u0010Ä\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010Æ\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010Ê\u0001R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010Ì\u0001R\u001a\u0010Ï\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010Î\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Õ\u0001"}, d2 = {"Lcom/tplink/design/picker/internal/l;", "Lvk/b;", "Lvk/c;", "Lcom/tplink/design/picker/internal/d;", "Lcom/tplink/design/picker/internal/k;", "Ltk/g;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "i", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "position", "b", "scrollOffsetY", "a", "state", "g", "Lcom/tplink/design/picker/internal/TPWheelHourView;", "wheelHourView", "", "isAm", "c", "Luk/a;", "textHandler", "setAmPmTextHandler", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setHourTextFormatter", "setMinuteTextFormatter", "setSecondTextFormatter", "listener", "setOnScrollChangedListener", "Luk/g;", "setOnTimeSelectedListener", "Ljava/util/Calendar;", "calendar", "is24Hour", "setTime", "hour", "minute", "second", "setTimeFor24", "setTimeFor12", "isShow", "setShowHour", "setShowMinute", "setShowSecond", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setAmPmMaxTextWidthMeasureType", "setHourMaxTextWidthMeasureType", "setMinuteMaxTextWidthMeasureType", "setSecondMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "amPmType", "hourType", "minuteType", "secondType", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "getWheelAmPmView", "Lcom/zyyoona7/picker/ex/WheelHourView;", "getWheelHourView", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "getWheelMinuteView", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "getWheelSecondView", "Lcom/tplink/design/picker/internal/TPWheelAmPmView;", "getTPWheelAmPmView", "getTPWheelHourView", "Lcom/tplink/design/picker/internal/TPWheelMinuteView;", "getTPWheelMinuteView", "Lcom/tplink/design/picker/internal/TPWheelSecondView;", "getTPWheelSecondView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "cornerSize", "k", "j", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "amPmText", "hourText", "minuteText", "secondText", "setRightText", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "set24Hour", "f", "e", "getSelectedHour", "getSelectedMinute", "getSelectedSecond", "Lcom/tplink/design/picker/TPTimePickerView;", "Lcom/tplink/design/picker/TPTimePickerView;", "timePickerView", "Lcom/tplink/design/picker/internal/TPWheelAmPmView;", "wheelAmPmView", "Lcom/tplink/design/picker/internal/TPWheelHourView;", "d", "Lcom/tplink/design/picker/internal/TPWheelMinuteView;", "wheelMinuteView", "Lcom/tplink/design/picker/internal/TPWheelSecondView;", "wheelSecondView", "Lvk/c;", "scrollChangedListener", "Lcom/zyyoona7/wheel/formatter/a;", "hourTextFormatter", "h", "Luk/g;", "timeSelectedListener", "<init>", "(Lcom/tplink/design/picker/TPTimePickerView;Lcom/tplink/design/picker/internal/TPWheelAmPmView;Lcom/tplink/design/picker/internal/TPWheelHourView;Lcom/tplink/design/picker/internal/TPWheelMinuteView;Lcom/tplink/design/picker/internal/TPWheelSecondView;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class l implements b, c, d, k, g {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f46604i = new a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTimePickerView f46605a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TPWheelAmPmView f46606b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private TPWheelHourView f46607c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TPWheelMinuteView f46608d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private TPWheelSecondView f46609e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private c f46610f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private com.zyyoona7.wheel.formatter.a f46611g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private uk.g f46612h;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/design/picker/internal/l$a;", "", "Landroid/content/Context;", "context", "", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final boolean a(@NotNull Context context) {
            f0.p(context, "context");
            return DateFormat.is24HourFormat(context);
        }
    }

    public l(@NotNull TPTimePickerView tPTimePickerView, @Nullable TPWheelAmPmView tPWheelAmPmView, @Nullable TPWheelHourView tPWheelHourView, @Nullable TPWheelMinuteView tPWheelMinuteView, @Nullable TPWheelSecondView tPWheelSecondView) {
        f0.p(tPTimePickerView, "timePickerView");
        this.f46605a = tPTimePickerView;
        this.f46606b = tPWheelAmPmView;
        this.f46607c = tPWheelHourView;
        this.f46608d = tPWheelMinuteView;
        this.f46609e = tPWheelSecondView;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setOnItemSelectedListener(this);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        if (tPWheelHourView2 != null) {
            tPWheelHourView2.setOnItemSelectedListener(this);
        }
        TPWheelMinuteView tPWheelMinuteView2 = this.f46608d;
        if (tPWheelMinuteView2 != null) {
            tPWheelMinuteView2.setOnItemSelectedListener(this);
        }
        TPWheelSecondView tPWheelSecondView2 = this.f46609e;
        if (tPWheelSecondView2 != null) {
            tPWheelSecondView2.setOnItemSelectedListener(this);
        }
        TPWheelAmPmView tPWheelAmPmView2 = this.f46606b;
        if (tPWheelAmPmView2 != null) {
            tPWheelAmPmView2.setOnScrollChangedListener(this);
        }
        TPWheelHourView tPWheelHourView3 = this.f46607c;
        if (tPWheelHourView3 != null) {
            tPWheelHourView3.setOnScrollChangedListener(this);
        }
        TPWheelMinuteView tPWheelMinuteView3 = this.f46608d;
        if (tPWheelMinuteView3 != null) {
            tPWheelMinuteView3.setOnScrollChangedListener(this);
        }
        TPWheelSecondView tPWheelSecondView3 = this.f46609e;
        if (tPWheelSecondView3 != null) {
            tPWheelSecondView3.setOnScrollChangedListener(this);
        }
        TPWheelHourView tPWheelHourView4 = this.f46607c;
        if (tPWheelHourView4 != null) {
            tPWheelHourView4.setOnAmPmChangedListener(this);
        }
    }

    public void a(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f46610f;
        if (cVar != null) {
            cVar.a(wheelView, i10);
        }
    }

    public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
        Integer num;
        Integer num2;
        Integer num3;
        TPWheelHourView tPWheelHourView;
        f0.p(wheelView, "wheelView");
        f0.p(aVar, "adapter");
        int id2 = wheelView.getId();
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (!(tPWheelAmPmView == null || tPWheelAmPmView.getId() != id2 || (tPWheelHourView = this.f46607c) == null)) {
            tPWheelHourView.setHourType(i10 == 0 ? TPWheelHourView.HourType.AM : TPWheelHourView.HourType.PM);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        boolean z10 = false;
        boolean is24Hour = tPWheelHourView2 != null ? tPWheelHourView2.is24Hour() : false;
        TPWheelHourView tPWheelHourView3 = this.f46607c;
        int intValue = (tPWheelHourView3 == null || (num3 = (Integer) tPWheelHourView3.getSelectedItem()) == null) ? -1 : num3.intValue();
        TPWheelHourView tPWheelHourView4 = this.f46607c;
        if ((tPWheelHourView4 != null ? tPWheelHourView4.getHourType() : null) != TPWheelHourView.HourType.PM) {
            z10 = true;
        }
        boolean z11 = z10;
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        int intValue2 = (tPWheelMinuteView == null || (num2 = (Integer) tPWheelMinuteView.getSelectedItem()) == null) ? -1 : num2.intValue();
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        int intValue3 = (tPWheelSecondView == null || (num = (Integer) tPWheelSecondView.getSelectedItem()) == null) ? -1 : num.intValue();
        uk.g gVar = this.f46612h;
        if (gVar != null) {
            gVar.a(is24Hour, intValue, intValue2, intValue3, z11);
        }
    }

    public void c(@NotNull TPWheelHourView tPWheelHourView, boolean z10) {
        f0.p(tPWheelHourView, "wheelHourView");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            WheelView.setSelectedPosition$default(tPWheelAmPmView, z10 ^ true ? 1 : 0, true, 0, 4, (Object) null);
        }
    }

    public boolean e() {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            return tPWheelAmPmView.isAm();
        }
        return false;
    }

    public boolean f() {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            return tPWheelHourView.is24Hour();
        }
        return false;
    }

    public void g(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f46610f;
        if (cVar != null) {
            cVar.g(wheelView, i10);
        }
    }

    public int getSelectedHour() {
        Integer num = (Integer) getTPWheelHourView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 12;
    }

    public int getSelectedMinute() {
        Integer num = (Integer) getTPWheelMinuteView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getSelectedSecond() {
        Integer num = (Integer) getTPWheelSecondView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    public TPWheelAmPmView getTPWheelAmPmView() {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            f0.m(tPWheelAmPmView);
            return tPWheelAmPmView;
        }
        throw new IllegalArgumentException("WheelAmPmView is null.".toString());
    }

    @NotNull
    public TPWheelHourView getTPWheelHourView() {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            f0.m(tPWheelHourView);
            return tPWheelHourView;
        }
        throw new IllegalArgumentException("WheelHourView is null.".toString());
    }

    @NotNull
    public TPWheelMinuteView getTPWheelMinuteView() {
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            f0.m(tPWheelMinuteView);
            return tPWheelMinuteView;
        }
        throw new IllegalArgumentException("WheelMinuteView is null.".toString());
    }

    @NotNull
    public TPWheelSecondView getTPWheelSecondView() {
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            f0.m(tPWheelSecondView);
            return tPWheelSecondView;
        }
        throw new IllegalArgumentException("WheelSecondView is null.".toString());
    }

    @NotNull
    public WheelAmPmView getWheelAmPmView() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public WheelHourView getWheelHourView() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public WheelMinuteView getWheelMinuteView() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    public WheelSecondView getWheelSecondView() {
        throw new UnsupportedOperationException();
    }

    public final void i(@Nullable AttributeSet attributeSet, int i10, int i11) {
        TypedArray obtainStyledAttributes = this.f46605a.getContext().obtainStyledAttributes(attributeSet, b.q.TimePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "timePickerView.context.o…efStyleAttr, defStyleRes)");
        TPTimePickerView tPTimePickerView = this.f46605a;
        int i12 = b.q.TimePickerView_tpv_is24Hour;
        a aVar = f46604i;
        Context context = tPTimePickerView.getContext();
        f0.o(context, "timePickerView.context");
        tPTimePickerView.set24Hour$libtpdesign_release(obtainStyledAttributes.getBoolean(i12, aVar.a(context)));
        this.f46605a.setWidthWeightMode$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_widthWeightMode, false));
        this.f46605a.setAmPmWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_amPmWeight, 1.0f));
        this.f46605a.setHourWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_hourWeight, 1.0f));
        this.f46605a.setMinuteWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_minuteWeight, 1.0f));
        this.f46605a.setSecondWeight$libtpdesign_release(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_secondWeight, 1.0f));
        this.f46605a.setShowHour$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showHour, true));
        this.f46605a.setShowMinute$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showMinute, true));
        this.f46605a.setShowSecond$libtpdesign_release(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showSecond, true));
        setVisibleItems(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_visibleItems, 5));
        int i13 = b.q.TimePickerView_tpv_lineSpacing;
        WheelView.a aVar2 = WheelView.Companion;
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(i13, aVar2.h()));
        setCyclic(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_cyclic, true));
        setTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_textSize, aVar2.k()));
        setTextAlign(aVar2.d(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_textAlign, 1)));
        setTextPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_textPadding, aVar2.j()));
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
        setLeftTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_leftTextSize, aVar2.k()));
        setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextSize, aVar2.k()));
        setLeftTextMarginRight(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_leftTextMarginRight, aVar2.j()));
        setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_rightTextMarginLeft, aVar2.j()));
        setLeftTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_leftTextColor, -16777216));
        setRightTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_rightTextColor, -16777216));
        setLeftTextGravity(aVar2.e(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_leftTextGravity, 0)));
        setRightTextGravity(aVar2.e(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_rightTextGravity, 0)));
        setNormalTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_normalTextColor, WheelView.DEFAULT_NORMAL_TEXT_COLOR));
        setSelectedTextColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_selectedTextColor, -16777216));
        setShowDivider(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showDivider, false));
        setDividerType(aVar2.c(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_dividerType, 0)));
        setDividerColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_dividerColor, -16777216));
        setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerHeight, aVar2.g()));
        setWheelDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.TimePickerView_tpv_dividerPadding, aVar2.j()));
        setDividerOffsetY(obtainStyledAttributes.getDimensionPixelOffset(b.q.TimePickerView_tpv_dividerOffsetY, 0));
        setCurved(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_curved, true));
        setCurvedArcDirection(aVar2.b(obtainStyledAttributes.getInt(b.q.TimePickerView_tpv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(obtainStyledAttributes.getFloat(b.q.TimePickerView_tpv_curvedArcDirectionFactor, 0.75f));
        setShowCurtain(obtainStyledAttributes.getBoolean(b.q.TimePickerView_tpv_showCurtain, false));
        setCurtainColor(obtainStyledAttributes.getColor(b.q.TimePickerView_tpv_curtainColor, 0));
        obtainStyledAttributes.recycle();
    }

    public final void j() {
        boolean z10 = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurtainCornerTopLeft(!z10);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        if (tPWheelHourView2 != null) {
            tPWheelHourView2.setCurtainCornerTopRight(z10);
        }
        TPWheelHourView tPWheelHourView3 = this.f46607c;
        if (tPWheelHourView3 != null) {
            tPWheelHourView3.setCurtainCornerBottomLeft(!z10);
        }
        TPWheelHourView tPWheelHourView4 = this.f46607c;
        if (tPWheelHourView4 != null) {
            tPWheelHourView4.setCurtainCornerBottomRight(z10);
        }
        if (f()) {
            TPWheelMinuteView tPWheelMinuteView = this.f46608d;
            if (tPWheelMinuteView != null) {
                tPWheelMinuteView.setCurtainCornerTopLeft(z10);
            }
            TPWheelMinuteView tPWheelMinuteView2 = this.f46608d;
            if (tPWheelMinuteView2 != null) {
                tPWheelMinuteView2.setCurtainCornerTopRight(!z10);
            }
            TPWheelMinuteView tPWheelMinuteView3 = this.f46608d;
            if (tPWheelMinuteView3 != null) {
                tPWheelMinuteView3.setCurtainCornerBottomLeft(z10);
            }
            TPWheelMinuteView tPWheelMinuteView4 = this.f46608d;
            if (tPWheelMinuteView4 != null) {
                tPWheelMinuteView4.setCurtainCornerBottomRight(!z10);
                return;
            }
            return;
        }
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurtainCornerTopLeft(z10);
        }
        TPWheelAmPmView tPWheelAmPmView2 = this.f46606b;
        if (tPWheelAmPmView2 != null) {
            tPWheelAmPmView2.setCurtainCornerTopRight(!z10);
        }
        TPWheelMinuteView tPWheelMinuteView5 = this.f46608d;
        if (tPWheelMinuteView5 != null) {
            tPWheelMinuteView5.setCurtainCornerTopRight(z10);
        }
        TPWheelAmPmView tPWheelAmPmView3 = this.f46606b;
        if (tPWheelAmPmView3 != null) {
            tPWheelAmPmView3.setCurtainCornerBottomLeft(z10);
        }
        TPWheelAmPmView tPWheelAmPmView4 = this.f46606b;
        if (tPWheelAmPmView4 != null) {
            tPWheelAmPmView4.setCurtainCornerBottomRight(!z10);
        }
        TPWheelMinuteView tPWheelMinuteView6 = this.f46608d;
        if (tPWheelMinuteView6 != null) {
            tPWheelMinuteView6.setCurtainCornerBottomRight(z10);
        }
    }

    public final void k(int i10) {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurtainCornerSize(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurtainCornerSize(i10);
        }
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurtainCornerSize(i10);
        }
        j();
    }

    public void set24Hour(boolean z10) {
        TPWheelHourView tPWheelHourView;
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        int i10 = 0;
        boolean z11 = tPWheelHourView2 != null && tPWheelHourView2.getVisibility() == 0;
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            if (z10 || !z11) {
                i10 = 8;
            }
            tPWheelAmPmView.setVisibility(i10);
        }
        TPWheelHourView tPWheelHourView3 = this.f46607c;
        if (tPWheelHourView3 != null) {
            tPWheelHourView3.set24Hour(z10);
        }
        if (this.f46611g == null && (tPWheelHourView = this.f46607c) != null) {
            tPWheelHourView.setTextFormatter((com.zyyoona7.wheel.formatter.c) z10 ? new com.zyyoona7.wheel.formatter.a((String) null, 1, (u) null) : new com.zyyoona7.wheel.formatter.a("%d"));
        }
        j();
    }

    public void setAmPmMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setAmPmTextHandler(@NotNull uk.a aVar) {
        f0.p(aVar, "textHandler");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setAmPmTextHandler(aVar);
        }
    }

    public void setAutoFitTextSize(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setAutoFitTextSize(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setAutoFitTextSize(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setAutoFitTextSize(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setAutoFitTextSize(z10);
        }
    }

    public void setCurtainColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurtainColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurtainColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurtainColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCurtainColor(i10);
        }
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurtainColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurtainColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurtainColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCurtainColorRes(i10);
        }
    }

    public void setCurved(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurved(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurved(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurved(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCurved(z10);
        }
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurvedArcDirection(curvedArcDirection);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurvedArcDirection(curvedArcDirection);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurvedArcDirection(curvedArcDirection);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCurvedArcDirection(curvedArcDirection);
        }
    }

    public void setCurvedArcDirectionFactor(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setCurvedArcDirectionFactor(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCurvedArcDirectionFactor(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCurvedArcDirectionFactor(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCurvedArcDirectionFactor(f10);
        }
    }

    public void setCyclic(boolean z10) {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setCyclic(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setCyclic(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setCyclic(z10);
        }
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerCap(cap);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerCap(cap);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerCap(cap);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerCap(cap);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerColor(i10);
        }
    }

    public void setDividerColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerColorRes(i10);
        }
    }

    public void setDividerHeight(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerHeight(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerHeight(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerHeight(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerHeight(f10);
        }
    }

    public void setDividerHeight(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerHeight(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerHeight(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerHeight(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerHeight(i10);
        }
    }

    public void setDividerOffsetY(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerOffsetY(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerOffsetY(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerOffsetY(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerOffsetY(f10);
        }
    }

    public void setDividerOffsetY(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerOffsetY(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerOffsetY(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerOffsetY(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerOffsetY(i10);
        }
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerType(dividerType);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerType(dividerType);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerType(dividerType);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerType(dividerType);
        }
    }

    public void setHourMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setHourTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46611g = aVar;
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        setLeftText(charSequence, charSequence, charSequence, charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftText(charSequence);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftText(charSequence2);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftText(charSequence3);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftText(charSequence4);
        }
    }

    public void setLeftTextColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextColor(i10);
        }
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextColorRes(i10);
        }
    }

    public void setLeftTextGravity(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextGravity(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextGravity(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextGravity(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextGravity(i10);
        }
    }

    public void setLeftTextMarginRight(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextMarginRight(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextMarginRight(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextMarginRight(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextMarginRight(f10);
        }
    }

    public void setLeftTextMarginRight(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextMarginRight(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextMarginRight(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextMarginRight(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextMarginRight(i10);
        }
    }

    public void setLeftTextSize(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextSize(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextSize(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextSize(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextSize(f10);
        }
    }

    public void setLeftTextSize(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLeftTextSize(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLeftTextSize(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLeftTextSize(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLeftTextSize(i10);
        }
    }

    public void setLineSpacing(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLineSpacing(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLineSpacing(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLineSpacing(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLineSpacing(f10);
        }
    }

    public void setLineSpacing(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setLineSpacing(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setLineSpacing(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setLineSpacing(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setLineSpacing(i10);
        }
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        setMaxTextWidthMeasureType(measureType, measureType, measureType, measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3, @NotNull WheelView.MeasureType measureType4) {
        f0.p(measureType, "amPmType");
        f0.p(measureType2, "hourType");
        f0.p(measureType3, "minuteType");
        f0.p(measureType4, "secondType");
        setAmPmMaxTextWidthMeasureType(measureType);
        setHourMaxTextWidthMeasureType(measureType2);
        setMinuteMaxTextWidthMeasureType(measureType3);
        setSecondMaxTextWidthMeasureType(measureType4);
    }

    public void setMinTextSize(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setMinTextSize(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setMinTextSize(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setMinTextSize(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setMinTextSize(f10);
        }
    }

    public void setMinTextSize(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setMinTextSize(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setMinTextSize(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setMinTextSize(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setMinTextSize(i10);
        }
    }

    public void setMinuteMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setMinuteTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setNormalTextColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setNormalTextColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setNormalTextColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setNormalTextColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setNormalTextColor(i10);
        }
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setNormalTextColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setNormalTextColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setNormalTextColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setNormalTextColorRes(i10);
        }
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f46610f = cVar;
    }

    public void setOnTimeSelectedListener(@Nullable uk.g gVar) {
        this.f46612h = gVar;
    }

    public void setRefractRatio(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRefractRatio(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRefractRatio(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRefractRatio(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRefractRatio(f10);
        }
    }

    public void setResetSelectedPosition(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setResetSelectedPosition(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setResetSelectedPosition(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setResetSelectedPosition(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setResetSelectedPosition(z10);
        }
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        setRightText(charSequence, charSequence, charSequence, charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightText(charSequence);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightText(charSequence2);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightText(charSequence3);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightText(charSequence4);
        }
    }

    public void setRightTextColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextColor(i10);
        }
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextColorRes(i10);
        }
    }

    public void setRightTextGravity(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextGravity(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextGravity(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextGravity(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextGravity(i10);
        }
    }

    public void setRightTextMarginLeft(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextMarginLeft(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextMarginLeft(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextMarginLeft(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextMarginLeft(f10);
        }
    }

    public void setRightTextMarginLeft(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextMarginLeft(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextMarginLeft(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextMarginLeft(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextMarginLeft(i10);
        }
    }

    public void setRightTextSize(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextSize(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextSize(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextSize(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextSize(f10);
        }
    }

    public void setRightTextSize(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setRightTextSize(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setRightTextSize(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setRightTextSize(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setRightTextSize(i10);
        }
    }

    public void setSecondMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setSecondTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setSelectedTextColor(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setSelectedTextColor(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setSelectedTextColor(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setSelectedTextColorRes(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setSelectedTextColorRes(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setSelectedTextColorRes(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setSelectedTextColorRes(i10);
        }
    }

    public void setShowCurtain(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setShowCurtain(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setShowCurtain(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setShowCurtain(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setShowCurtain(z10);
        }
    }

    public void setShowDivider(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setShowDivider(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setShowDivider(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setShowDivider(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setShowDivider(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0023, code lost:
        if ((r4 != null && !r4.is24Hour()) != false) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setShowHour(boolean r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x0005
            r1 = r0
            goto L_0x0007
        L_0x0005:
            r1 = 8
        L_0x0007:
            com.tplink.design.picker.internal.TPWheelHourView r2 = r3.f46607c
            if (r2 != 0) goto L_0x000c
            goto L_0x000f
        L_0x000c:
            r2.setVisibility(r1)
        L_0x000f:
            com.tplink.design.picker.internal.TPWheelAmPmView r2 = r3.f46606b
            if (r2 != 0) goto L_0x0014
            goto L_0x002a
        L_0x0014:
            if (r4 == 0) goto L_0x0026
            com.tplink.design.picker.internal.TPWheelHourView r4 = r3.f46607c
            if (r4 == 0) goto L_0x0022
            boolean r4 = r4.is24Hour()
            if (r4 != 0) goto L_0x0022
            r4 = 1
            goto L_0x0023
        L_0x0022:
            r4 = r0
        L_0x0023:
            if (r4 == 0) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            r2.setVisibility(r0)
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.picker.internal.l.setShowHour(boolean):void");
    }

    public void setShowMinute(boolean z10) {
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowSecond(boolean z10) {
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setSoundEffect(boolean z10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setSoundEffect(z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setSoundEffect(z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setSoundEffect(z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setSoundEffect(z10);
        }
    }

    public void setSoundResource(@RawRes int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setSoundResource(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setSoundResource(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setSoundResource(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setSoundResource(i10);
        }
    }

    public void setSoundVolume(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setSoundVolume(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setSoundVolume(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setSoundVolume(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setSoundVolume(f10);
        }
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextAlign(align);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextAlign(align);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextAlign(align);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextAlign(align);
        }
    }

    public void setTextPadding(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPadding(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPadding(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPadding(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPadding(f10);
        }
    }

    public void setTextPadding(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPaddingLeft(i10);
        }
        TPWheelAmPmView tPWheelAmPmView2 = this.f46606b;
        if (tPWheelAmPmView2 != null) {
            tPWheelAmPmView2.setTextPaddingRight(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPaddingLeft(i10);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        if (tPWheelHourView2 != null) {
            tPWheelHourView2.setTextPaddingRight(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPaddingLeft(i10);
        }
        TPWheelMinuteView tPWheelMinuteView2 = this.f46608d;
        if (tPWheelMinuteView2 != null) {
            tPWheelMinuteView2.setTextPaddingRight(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPaddingLeft(i10);
        }
        TPWheelSecondView tPWheelSecondView2 = this.f46609e;
        if (tPWheelSecondView2 != null) {
            tPWheelSecondView2.setTextPaddingRight(i10);
        }
    }

    public void setTextPaddingLeft(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPaddingLeft(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPaddingLeft(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPaddingLeft(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPaddingLeft(f10);
        }
    }

    public void setTextPaddingLeft(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPaddingLeft(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPaddingLeft(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPaddingLeft(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPaddingLeft(i10);
        }
    }

    public void setTextPaddingRight(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPaddingRight(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPaddingRight(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPaddingRight(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPaddingRight(f10);
        }
    }

    public void setTextPaddingRight(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextPaddingRight(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextPaddingRight(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextPaddingRight(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextPaddingRight(i10);
        }
    }

    public void setTextSize(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextSize(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextSize(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextSize(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextSize(f10);
        }
    }

    public void setTextSize(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTextSize(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTextSize(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTextSize(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTextSize(i10);
        }
    }

    public void setTime(int i10, int i11, int i12, boolean z10, boolean z11) {
        Calendar instance = Calendar.getInstance();
        instance.set(z10 ? 11 : 10, i10);
        instance.set(9, z11 ^ true ? 1 : 0);
        instance.set(12, i11);
        instance.set(13, i12);
        f0.o(instance, "calendar");
        setTime(instance, z10);
    }

    public void setTime(@NotNull Calendar calendar, boolean z10) {
        f0.p(calendar, "calendar");
        int i10 = calendar.get(11);
        int i11 = calendar.get(10);
        int i12 = calendar.get(9);
        int i13 = calendar.get(12);
        int i14 = calendar.get(13);
        if (z10) {
            setTimeFor24(i10, i13, i14);
        } else {
            setTimeFor12(i11, i13, i14, i12 == 0);
        }
    }

    public void setTimeFor12(int i10, int i11, int i12, boolean z10) {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null ? tPWheelHourView.is24Hour() : true) {
            set24Hour(false);
        }
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            WheelView.setSelectedPosition$default(tPWheelAmPmView, z10 ^ true ? 1 : 0, false, 0, 6, (Object) null);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        if (tPWheelHourView2 != null) {
            TPWheelHourView.setSelectedHour$default(tPWheelHourView2, i10, false, 0, 6, (Object) null);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            TPWheelMinuteView.setSelectedMinute$default(tPWheelMinuteView, i11, false, 0, 6, (Object) null);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            TPWheelSecondView.setSelectedSecond$default(tPWheelSecondView, i12, false, 0, 6, (Object) null);
        }
    }

    public void setTimeFor24(int i10, int i11, int i12) {
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (!(tPWheelHourView != null ? tPWheelHourView.is24Hour() : true)) {
            set24Hour(true);
        }
        TPWheelHourView tPWheelHourView2 = this.f46607c;
        if (tPWheelHourView2 != null) {
            TPWheelHourView.setSelectedHour$default(tPWheelHourView2, i10, false, 0, 6, (Object) null);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            TPWheelMinuteView.setSelectedMinute$default(tPWheelMinuteView, i11, false, 0, 6, (Object) null);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            TPWheelSecondView.setSelectedSecond$default(tPWheelSecondView, i12, false, 0, 6, (Object) null);
        }
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTypeface(typeface, false);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTypeface(typeface, false);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTypeface(typeface, false);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTypeface(typeface, false);
        }
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setTypeface(typeface, z10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setTypeface(typeface, z10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setTypeface(typeface, z10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setTypeface(typeface, z10);
        }
    }

    public void setVisibleItems(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setVisibleItems(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setVisibleItems(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setVisibleItems(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setVisibleItems(i10);
        }
    }

    public void setWheelDividerPadding(float f10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerPadding(f10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerPadding(f10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerPadding(f10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerPadding(f10);
        }
    }

    public void setWheelDividerPadding(int i10) {
        TPWheelAmPmView tPWheelAmPmView = this.f46606b;
        if (tPWheelAmPmView != null) {
            tPWheelAmPmView.setDividerPadding(i10);
        }
        TPWheelHourView tPWheelHourView = this.f46607c;
        if (tPWheelHourView != null) {
            tPWheelHourView.setDividerPadding(i10);
        }
        TPWheelMinuteView tPWheelMinuteView = this.f46608d;
        if (tPWheelMinuteView != null) {
            tPWheelMinuteView.setDividerPadding(i10);
        }
        TPWheelSecondView tPWheelSecondView = this.f46609e;
        if (tPWheelSecondView != null) {
            tPWheelSecondView.setDividerPadding(i10);
        }
    }
}
