package com.tplink.design.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.tplink.design.picker.internal.TPWheelAmPmView;
import com.tplink.design.picker.internal.TPWheelHourView;
import com.tplink.design.picker.internal.TPWheelMinuteView;
import com.tplink.design.picker.internal.TPWheelSecondView;
import com.tplink.design.picker.internal.k;
import com.tplink.design.picker.internal.l;
import com.zyyoona7.picker.ex.WheelAmPmView;
import com.zyyoona7.picker.ex.WheelHourView;
import com.zyyoona7.picker.ex.WheelMinuteView;
import com.zyyoona7.picker.ex.WheelSecondView;
import com.zyyoona7.wheel.WheelView;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import tk.g;
import uk.a;
import vk.c;

@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b(\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0006\bã\u0001\u0010ä\u0001J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J(\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0012\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\"\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010'\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016J0\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0016J \u0010,\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0016J(\u0010-\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020%H\u0016J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020%H\u0016J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020%H\u0016J\u0010\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020%H\u0016J\u0010\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016J\u0010\u00105\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016J\u0010\u00106\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016J\u0010\u00107\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016J\u0010\u00108\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016J(\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u0002022\u0006\u0010<\u001a\u000202H\u0016J(\u0010B\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020=H\u0016J(\u0010C\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020=H\u0016J\b\u0010E\u001a\u00020DH\u0016J\b\u0010G\u001a\u00020FH\u0016J\b\u0010I\u001a\u00020HH\u0016J\b\u0010K\u001a\u00020JH\u0016J\b\u0010L\u001a\u00020\rH\u0016J\b\u0010M\u001a\u00020\u000fH\u0016J\b\u0010N\u001a\u00020\u0011H\u0016J\b\u0010O\u001a\u00020\u0013H\u0016J\u0010\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\bH\u0016J\u0010\u0010S\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\bH\u0016J\u0010\u0010S\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020TH\u0016J\u0010\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020%H\u0016J\u0010\u0010Y\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\bH\u0016J\u0010\u0010Y\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020TH\u0016J\u0010\u0010\\\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020%H\u0016J\u0010\u0010^\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\bH\u0016J\u0010\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020TH\u0016J\u0010\u0010b\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020`H\u0016J\u0012\u0010d\u001a\u00020\u000b2\b\b\u0001\u0010c\u001a\u00020\bH\u0016J\u0012\u0010f\u001a\u00020\u000b2\b\b\u0001\u0010e\u001a\u00020\bH\u0016J\u0012\u0010g\u001a\u00020\u000b2\b\b\u0001\u0010c\u001a\u00020\bH\u0016J\u0012\u0010h\u001a\u00020\u000b2\b\b\u0001\u0010e\u001a\u00020\bH\u0016J\u0010\u0010j\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\bH\u0016J\u0010\u0010j\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020TH\u0016J\u0010\u0010m\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\bH\u0016J\u0010\u0010m\u001a\u00020\u000b2\u0006\u0010n\u001a\u00020TH\u0016J\u0010\u0010p\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\bH\u0016J\u0010\u0010p\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020TH\u0016J\u0010\u0010t\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020rH\u0016J\u0018\u0010t\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020r2\u0006\u0010u\u001a\u00020%H\u0016J\u0010\u0010w\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020%H\u0016J\u0012\u0010y\u001a\u00020\u000b2\b\b\u0001\u0010x\u001a\u00020\bH\u0016J\u0012\u0010{\u001a\u00020\u000b2\b\b\u0001\u0010z\u001a\u00020\bH\u0016J\u0010\u0010}\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020\bH\u0016J\u0010\u0010}\u001a\u00020\u000b2\u0006\u0010~\u001a\u00020TH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020H\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\bH\u0016J\u0011\u0010\u0001\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020TH\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020TH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bJ\u0010\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020\bJ\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020%H\u0016J\u0013\u0010\u0001\u001a\u00020\u000b2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020TH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020TH\u0016J\u0012\u0010\u0001\u001a\u00020\u000b2\u0007\u0010\u0001\u001a\u00020%H\u0016J\u0014\u0010\u0001\u001a\u00020\u000b2\t\b\u0001\u0010\u0001\u001a\u00020\bH\u0016J\u0012\u0010¡\u0001\u001a\u00020\u000b2\u0007\u0010 \u0001\u001a\u00020TH\u0016J\u0012\u0010£\u0001\u001a\u00020\u000b2\u0007\u0010¢\u0001\u001a\u00020%H\u0016J\u0011\u0010B\u001a\u00020\u000b2\u0007\u0010¤\u0001\u001a\u00020=H\u0016J\u0011\u0010C\u001a\u00020\u000b2\u0007\u0010¤\u0001\u001a\u00020=H\u0016J\u0011\u0010¥\u0001\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\bH\u0016J\u0011\u0010¥\u0001\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020TH\u0016J\u0011\u0010¦\u0001\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\bH\u0016J\u0011\u0010¦\u0001\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020TH\u0016J\u0014\u0010¨\u0001\u001a\u00020\u000b2\t\b\u0001\u0010§\u0001\u001a\u00020\bH\u0016J\u0014\u0010ª\u0001\u001a\u00020\u000b2\t\b\u0001\u0010©\u0001\u001a\u00020\bH\u0016J\u0014\u0010«\u0001\u001a\u00020\u000b2\t\b\u0001\u0010§\u0001\u001a\u00020\bH\u0016J\u0014\u0010¬\u0001\u001a\u00020\u000b2\t\b\u0001\u0010©\u0001\u001a\u00020\bH\u0016J\u0012\u0010®\u0001\u001a\u00020\u000b2\u0007\u0010­\u0001\u001a\u00020\bH\u0016J\u0012\u0010®\u0001\u001a\u00020\u000b2\u0007\u0010¯\u0001\u001a\u00020TH\u0016J\u0012\u0010±\u0001\u001a\u00020\u000b2\u0007\u0010°\u0001\u001a\u00020\bH\u0016J\u0012\u0010±\u0001\u001a\u00020\u000b2\u0007\u0010²\u0001\u001a\u00020TH\u0016J\u0012\u0010´\u0001\u001a\u00020\u000b2\u0007\u0010³\u0001\u001a\u00020\bH\u0016J\u0012\u0010µ\u0001\u001a\u00020\u000b2\u0007\u0010³\u0001\u001a\u00020\bH\u0016J\u0011\u0010¶\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016J\t\u0010·\u0001\u001a\u00020%H\u0016J\t\u0010¸\u0001\u001a\u00020%H\u0016J\t\u0010¹\u0001\u001a\u00020\bH\u0016J\t\u0010º\u0001\u001a\u00020\bH\u0016J\t\u0010»\u0001\u001a\u00020\bH\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010¼\u0001R\u0017\u0010¿\u0001\u001a\u00030½\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\f\u0010¾\u0001R)\u0010Æ\u0001\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Í\u0001\u001a\u00020T8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R)\u0010Ð\u0001\u001a\u00020T8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010È\u0001\u001a\u0006\bÎ\u0001\u0010Ê\u0001\"\u0006\bÏ\u0001\u0010Ì\u0001R)\u0010Ó\u0001\u001a\u00020T8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010È\u0001\u001a\u0006\bÑ\u0001\u0010Ê\u0001\"\u0006\bÒ\u0001\u0010Ì\u0001R)\u0010×\u0001\u001a\u00020T8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010È\u0001\u001a\u0006\bÕ\u0001\u0010Ê\u0001\"\u0006\bÖ\u0001\u0010Ì\u0001R(\u0010&\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Á\u0001\u001a\u0006\bÀ\u0001\u0010Ã\u0001\"\u0006\bÙ\u0001\u0010Å\u0001R)\u0010Ü\u0001\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010Á\u0001\u001a\u0006\bÇ\u0001\u0010Ã\u0001\"\u0006\bÛ\u0001\u0010Å\u0001R)\u0010ß\u0001\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Á\u0001\u001a\u0006\bÔ\u0001\u0010Ã\u0001\"\u0006\bÞ\u0001\u0010Å\u0001R)\u0010â\u0001\u001a\u00020%8\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010Á\u0001\u001a\u0006\bØ\u0001\u0010Ã\u0001\"\u0006\bá\u0001\u0010Å\u0001¨\u0006å\u0001"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/design/picker/internal/k;", "Ltk/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "b", "Lcom/tplink/design/picker/internal/TPWheelAmPmView;", "amPmView", "Lcom/tplink/design/picker/internal/TPWheelHourView;", "hourView", "Lcom/tplink/design/picker/internal/TPWheelMinuteView;", "minuteView", "Lcom/tplink/design/picker/internal/TPWheelSecondView;", "secondView", "a", "Luk/a;", "textHandler", "setAmPmTextHandler", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setHourTextFormatter", "setMinuteTextFormatter", "setSecondTextFormatter", "Lvk/c;", "listener", "setOnScrollChangedListener", "Luk/g;", "setOnTimeSelectedListener", "Ljava/util/Calendar;", "calendar", "", "is24Hour", "setTime", "hour", "minute", "second", "isAm", "setTimeFor24", "setTimeFor12", "isShow", "setShowHour", "setShowMinute", "setShowSecond", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setAmPmMaxTextWidthMeasureType", "setHourMaxTextWidthMeasureType", "setMinuteMaxTextWidthMeasureType", "setSecondMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "amPmType", "hourType", "minuteType", "secondType", "", "amPmText", "hourText", "minuteText", "secondText", "setLeftText", "setRightText", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "getWheelAmPmView", "Lcom/zyyoona7/picker/ex/WheelHourView;", "getWheelHourView", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "getWheelMinuteView", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "getWheelSecondView", "getTPWheelAmPmView", "getTPWheelHourView", "getTPWheelMinuteView", "getTPWheelSecondView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curtainPrimaryColor", "setCurtainPrimaryColor", "cornerSize", "setCurtainCornerSize", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "text", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "set24Hour", "f", "e", "getSelectedHour", "getSelectedMinute", "getSelectedSecond", "Landroid/content/Context;", "Lcom/tplink/design/picker/internal/l;", "Lcom/tplink/design/picker/internal/l;", "timePickerHelper", "c", "Z", "getWidthWeightMode$libtpdesign_release", "()Z", "setWidthWeightMode$libtpdesign_release", "(Z)V", "widthWeightMode", "d", "F", "getAmPmWeight$libtpdesign_release", "()F", "setAmPmWeight$libtpdesign_release", "(F)V", "amPmWeight", "getHourWeight$libtpdesign_release", "setHourWeight$libtpdesign_release", "hourWeight", "getMinuteWeight$libtpdesign_release", "setMinuteWeight$libtpdesign_release", "minuteWeight", "g", "getSecondWeight$libtpdesign_release", "setSecondWeight$libtpdesign_release", "secondWeight", "h", "set24Hour$libtpdesign_release", "i", "setShowHour$libtpdesign_release", "isShowHour", "j", "setShowMinute$libtpdesign_release", "isShowMinute", "k", "setShowSecond$libtpdesign_release", "isShowSecond", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPTimePickerView extends LinearLayout implements k, g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Context f46516a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final l f46517b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f46518c;

    /* renamed from: d  reason: collision with root package name */
    private float f46519d;

    /* renamed from: e  reason: collision with root package name */
    private float f46520e;

    /* renamed from: f  reason: collision with root package name */
    private float f46521f;

    /* renamed from: g  reason: collision with root package name */
    private float f46522g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f46523h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f46524i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46525j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f46526k;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TPTimePickerView(@org.jetbrains.annotations.NotNull android.content.Context r17, @org.jetbrains.annotations.Nullable android.util.AttributeSet r18, int r19, int r20) {
        /*
            r16 = this;
            r6 = r16
            r0 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            java.lang.String r1 = "context"
            kotlin.jvm.internal.f0.p(r0, r1)
            android.content.Context r1 = yb.b.a(r17, r18, r19, r20)
            r6.<init>(r1, r7, r8, r9)
            r6.f46516a = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r6.f46519d = r0
            r6.f46520e = r0
            r6.f46521f = r0
            r6.f46522g = r0
            r10 = 1
            r6.f46524i = r10
            r6.f46525j = r10
            r6.f46526k = r10
            android.content.Context r0 = r16.getContext()
            java.lang.String r11 = "getContext()"
            kotlin.jvm.internal.f0.o(r0, r11)
            r6.f46516a = r0
            android.content.Context r0 = r16.getContext()
            int r1 = pb.b.k.tpds_picker_time_view
            android.view.View r0 = android.view.View.inflate(r0, r1, r6)
            int r1 = pb.b.h.wheel_am_pm
            android.view.View r1 = r0.findViewById(r1)
            java.lang.String r2 = "rootView.findViewById(R.id.wheel_am_pm)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r12 = r1
            com.tplink.design.picker.internal.TPWheelAmPmView r12 = (com.tplink.design.picker.internal.TPWheelAmPmView) r12
            int r1 = pb.b.h.wheel_hour
            android.view.View r1 = r0.findViewById(r1)
            java.lang.String r2 = "rootView.findViewById(R.id.wheel_hour)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r13 = r1
            com.tplink.design.picker.internal.TPWheelHourView r13 = (com.tplink.design.picker.internal.TPWheelHourView) r13
            int r1 = pb.b.h.wheel_minute
            android.view.View r1 = r0.findViewById(r1)
            java.lang.String r2 = "rootView.findViewById(R.id.wheel_minute)"
            kotlin.jvm.internal.f0.o(r1, r2)
            r14 = r1
            com.tplink.design.picker.internal.TPWheelMinuteView r14 = (com.tplink.design.picker.internal.TPWheelMinuteView) r14
            int r1 = pb.b.h.wheel_second
            android.view.View r0 = r0.findViewById(r1)
            java.lang.String r1 = "rootView.findViewById(R.id.wheel_second)"
            kotlin.jvm.internal.f0.o(r0, r1)
            r15 = r0
            com.tplink.design.picker.internal.TPWheelSecondView r15 = (com.tplink.design.picker.internal.TPWheelSecondView) r15
            com.tplink.design.picker.internal.l r5 = new com.tplink.design.picker.internal.l
            r0 = r5
            r1 = r16
            r2 = r12
            r3 = r13
            r4 = r14
            r10 = r5
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f46517b = r10
            android.content.Context r0 = r16.getContext()
            kotlin.jvm.internal.f0.o(r0, r11)
            r6.b(r0, r7, r8, r9)
            r6.a(r12, r13, r14, r15)
            boolean r0 = r6.f46524i
            r6.setShowHour(r0)
            boolean r0 = r6.f46525j
            r6.setShowMinute(r0)
            boolean r0 = r6.f46526k
            r6.setShowSecond(r0)
            boolean r0 = r6.f46523h
            r6.set24Hour(r0)
            com.zyyoona7.wheel.formatter.a r0 = new com.zyyoona7.wheel.formatter.a
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2, r1)
            r6.setMinuteTextFormatter(r0)
            com.zyyoona7.wheel.formatter.a r0 = new com.zyyoona7.wheel.formatter.a
            r0.<init>(r1, r2, r1)
            r6.setSecondTextFormatter(r0)
            com.zyyoona7.wheel.WheelView$MeasureType r0 = com.zyyoona7.wheel.WheelView.MeasureType.MAX_LENGTH
            com.zyyoona7.wheel.WheelView$MeasureType r1 = com.zyyoona7.wheel.WheelView.MeasureType.MAX_LENGTH_WITH_NUM
            com.zyyoona7.wheel.WheelView$MeasureType r2 = com.zyyoona7.wheel.WheelView.MeasureType.SAME_WIDTH_WITH_NUM
            r6.setMaxTextWidthMeasureType(r0, r1, r2, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.picker.TPTimePickerView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPTimePickerView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.timePickerViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_Picker_Time : i11);
    }

    private final void a(TPWheelAmPmView tPWheelAmPmView, TPWheelHourView tPWheelHourView, TPWheelMinuteView tPWheelMinuteView, TPWheelSecondView tPWheelSecondView) {
        int i10 = 0;
        setOrientation(0);
        if (!this.f46518c) {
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
        if (this.f46518c) {
            layoutParams.weight = this.f46519d;
            layoutParams2.weight = this.f46520e;
            layoutParams3.weight = this.f46521f;
            layoutParams4.weight = this.f46522g;
        }
        removeAllViews();
        addView(tPWheelHourView, layoutParams2);
        addView(tPWheelMinuteView, layoutParams3);
        addView(tPWheelSecondView, layoutParams4);
        addView(tPWheelAmPmView, layoutParams);
    }

    private final void b(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f46517b.i(attributeSet, i10, i11);
        TPWheelHourView tPWheelHourView = getTPWheelHourView();
        TPWheelAmPmView tPWheelAmPmView = getTPWheelAmPmView();
        TPWheelMinuteView tPWheelMinuteView = getTPWheelMinuteView();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPTimePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        int i12 = b.q.TPTimePickerView_tpv_textPaddingLeft;
        if (obtainStyledAttributes.hasValue(i12)) {
            tPWheelHourView.setTextPaddingLeft(obtainStyledAttributes.getDimensionPixelSize(i12, WheelView.Companion.j()));
        }
        int i13 = b.q.TPTimePickerView_tpv_textPaddingRight;
        if (obtainStyledAttributes.hasValue(i13)) {
            if (this.f46523h) {
                tPWheelMinuteView.setTextPaddingRight(obtainStyledAttributes.getDimensionPixelSize(i13, WheelView.Companion.j()));
            } else {
                tPWheelAmPmView.setTextPaddingRight(obtainStyledAttributes.getDimensionPixelSize(i13, WheelView.Companion.j()));
            }
        }
        setCurtainCornerSize(obtainStyledAttributes.getDimensionPixelSize(b.q.TPTimePickerView_tpv_curtainCornerSize, 0));
        int i14 = b.q.TPTimePickerView_tpv_curtainColorPrimary;
        if (obtainStyledAttributes.hasValue(i14)) {
            int color = obtainStyledAttributes.getColor(i14, 0);
            tPWheelHourView.setCurtainPrimaryColor(color);
            tPWheelMinuteView.setCurtainPrimaryColor(color);
            tPWheelAmPmView.setCurtainPrimaryColor(color);
        }
        obtainStyledAttributes.recycle();
        setAutoFitTextSize(true);
    }

    public final boolean c() {
        return this.f46523h;
    }

    public final boolean d() {
        return this.f46524i;
    }

    public boolean e() {
        return this.f46517b.e();
    }

    public boolean f() {
        return this.f46517b.f();
    }

    public final boolean g() {
        return this.f46525j;
    }

    public final float getAmPmWeight$libtpdesign_release() {
        return this.f46519d;
    }

    public final float getHourWeight$libtpdesign_release() {
        return this.f46520e;
    }

    public final float getMinuteWeight$libtpdesign_release() {
        return this.f46521f;
    }

    public final float getSecondWeight$libtpdesign_release() {
        return this.f46522g;
    }

    public int getSelectedHour() {
        return this.f46517b.getSelectedHour();
    }

    public int getSelectedMinute() {
        return this.f46517b.getSelectedMinute();
    }

    public int getSelectedSecond() {
        return this.f46517b.getSelectedSecond();
    }

    @NotNull
    public TPWheelAmPmView getTPWheelAmPmView() {
        return this.f46517b.getTPWheelAmPmView();
    }

    @NotNull
    public TPWheelHourView getTPWheelHourView() {
        return this.f46517b.getTPWheelHourView();
    }

    @NotNull
    public TPWheelMinuteView getTPWheelMinuteView() {
        return this.f46517b.getTPWheelMinuteView();
    }

    @NotNull
    public TPWheelSecondView getTPWheelSecondView() {
        return this.f46517b.getTPWheelSecondView();
    }

    @NotNull
    public WheelAmPmView getWheelAmPmView() {
        return this.f46517b.getWheelAmPmView();
    }

    @NotNull
    public WheelHourView getWheelHourView() {
        return this.f46517b.getWheelHourView();
    }

    @NotNull
    public WheelMinuteView getWheelMinuteView() {
        return this.f46517b.getWheelMinuteView();
    }

    @NotNull
    public WheelSecondView getWheelSecondView() {
        return this.f46517b.getWheelSecondView();
    }

    public final boolean getWidthWeightMode$libtpdesign_release() {
        return this.f46518c;
    }

    public final boolean h() {
        return this.f46526k;
    }

    public void set24Hour(boolean z10) {
        this.f46517b.set24Hour(z10);
    }

    public final void set24Hour$libtpdesign_release(boolean z10) {
        this.f46523h = z10;
    }

    public void setAmPmMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46517b.setAmPmMaxTextWidthMeasureType(measureType);
    }

    public void setAmPmTextHandler(@NotNull a aVar) {
        f0.p(aVar, "textHandler");
        this.f46517b.setAmPmTextHandler(aVar);
    }

    public final void setAmPmWeight$libtpdesign_release(float f10) {
        this.f46519d = f10;
    }

    public void setAutoFitTextSize(boolean z10) {
        this.f46517b.setAutoFitTextSize(z10);
    }

    public void setCurtainColor(@ColorInt int i10) {
        this.f46517b.setCurtainColor(i10);
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        this.f46517b.setCurtainColorRes(i10);
    }

    public final void setCurtainCornerSize(int i10) {
        this.f46517b.k(i10);
    }

    public final void setCurtainPrimaryColor(@ColorInt int i10) {
        View findViewById = getRootView().findViewById(b.h.wheel_am_pm);
        f0.o(findViewById, "rootView.findViewById(R.id.wheel_am_pm)");
        View findViewById2 = getRootView().findViewById(b.h.wheel_hour);
        f0.o(findViewById2, "rootView.findViewById(R.id.wheel_hour)");
        View findViewById3 = getRootView().findViewById(b.h.wheel_minute);
        f0.o(findViewById3, "rootView.findViewById(R.id.wheel_minute)");
        ((TPWheelHourView) findViewById2).setCurtainPrimaryColor(i10);
        ((TPWheelMinuteView) findViewById3).setCurtainPrimaryColor(i10);
        ((TPWheelAmPmView) findViewById).setCurtainPrimaryColor(i10);
    }

    public void setCurved(boolean z10) {
        this.f46517b.setCurved(z10);
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        this.f46517b.setCurvedArcDirection(curvedArcDirection);
    }

    public void setCurvedArcDirectionFactor(float f10) {
        this.f46517b.setCurvedArcDirectionFactor(f10);
    }

    public void setCyclic(boolean z10) {
        this.f46517b.setCyclic(z10);
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        this.f46517b.setDividerCap(cap);
    }

    public void setDividerColor(@ColorInt int i10) {
        this.f46517b.setDividerColor(i10);
    }

    public void setDividerColorRes(@ColorRes int i10) {
        this.f46517b.setDividerColorRes(i10);
    }

    public void setDividerHeight(float f10) {
        this.f46517b.setDividerHeight(f10);
    }

    public void setDividerHeight(int i10) {
        this.f46517b.setDividerHeight(i10);
    }

    public void setDividerOffsetY(float f10) {
        this.f46517b.setDividerOffsetY(f10);
    }

    public void setDividerOffsetY(int i10) {
        this.f46517b.setDividerOffsetY(i10);
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        this.f46517b.setDividerType(dividerType);
    }

    public void setHourMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46517b.setHourMaxTextWidthMeasureType(measureType);
    }

    public void setHourTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46517b.setHourTextFormatter(aVar);
    }

    public final void setHourWeight$libtpdesign_release(float f10) {
        this.f46520e = f10;
    }

    public void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f46517b.setLeftText(charSequence);
    }

    public void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        this.f46517b.setLeftText(charSequence, charSequence2, charSequence3, charSequence4);
    }

    public void setLeftTextColor(@ColorInt int i10) {
        this.f46517b.setLeftTextColor(i10);
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        this.f46517b.setLeftTextColorRes(i10);
    }

    public void setLeftTextGravity(int i10) {
        this.f46517b.setLeftTextGravity(i10);
    }

    public void setLeftTextMarginRight(float f10) {
        this.f46517b.setLeftTextMarginRight(f10);
    }

    public void setLeftTextMarginRight(int i10) {
        this.f46517b.setLeftTextMarginRight(i10);
    }

    public void setLeftTextSize(float f10) {
        this.f46517b.setLeftTextSize(f10);
    }

    public void setLeftTextSize(int i10) {
        this.f46517b.setLeftTextSize(i10);
    }

    public void setLineSpacing(float f10) {
        this.f46517b.setLineSpacing(f10);
    }

    public void setLineSpacing(int i10) {
        this.f46517b.setLineSpacing(i10);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46517b.setMaxTextWidthMeasureType(measureType);
    }

    public void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3, @NotNull WheelView.MeasureType measureType4) {
        f0.p(measureType, "amPmType");
        f0.p(measureType2, "hourType");
        f0.p(measureType3, "minuteType");
        f0.p(measureType4, "secondType");
        this.f46517b.setMaxTextWidthMeasureType(measureType, measureType2, measureType3, measureType4);
    }

    public void setMinTextSize(float f10) {
        this.f46517b.setMinTextSize(f10);
    }

    public void setMinTextSize(int i10) {
        this.f46517b.setMinTextSize(i10);
    }

    public void setMinuteMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46517b.setMinuteMaxTextWidthMeasureType(measureType);
    }

    public void setMinuteTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46517b.setMinuteTextFormatter(aVar);
    }

    public final void setMinuteWeight$libtpdesign_release(float f10) {
        this.f46521f = f10;
    }

    public void setNormalTextColor(@ColorInt int i10) {
        this.f46517b.setNormalTextColor(i10);
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        this.f46517b.setNormalTextColorRes(i10);
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f46517b.setOnScrollChangedListener(cVar);
    }

    public void setOnTimeSelectedListener(@Nullable uk.g gVar) {
        this.f46517b.setOnTimeSelectedListener(gVar);
    }

    public void setRefractRatio(float f10) {
        this.f46517b.setRefractRatio(f10);
    }

    public void setResetSelectedPosition(boolean z10) {
        this.f46517b.setResetSelectedPosition(z10);
    }

    public void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, e.f16351i);
        this.f46517b.setRightText(charSequence);
    }

    public void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4) {
        f0.p(charSequence, "amPmText");
        f0.p(charSequence2, "hourText");
        f0.p(charSequence3, "minuteText");
        f0.p(charSequence4, "secondText");
        this.f46517b.setRightText(charSequence, charSequence2, charSequence3, charSequence4);
    }

    public void setRightTextColor(@ColorInt int i10) {
        this.f46517b.setRightTextColor(i10);
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        this.f46517b.setRightTextColorRes(i10);
    }

    public void setRightTextGravity(int i10) {
        this.f46517b.setRightTextGravity(i10);
    }

    public void setRightTextMarginLeft(float f10) {
        this.f46517b.setRightTextMarginLeft(f10);
    }

    public void setRightTextMarginLeft(int i10) {
        this.f46517b.setRightTextMarginLeft(i10);
    }

    public void setRightTextSize(float f10) {
        this.f46517b.setRightTextSize(f10);
    }

    public void setRightTextSize(int i10) {
        this.f46517b.setRightTextSize(i10);
    }

    public void setSecondMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        this.f46517b.setSecondMaxTextWidthMeasureType(measureType);
    }

    public void setSecondTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f46517b.setSecondTextFormatter(aVar);
    }

    public final void setSecondWeight$libtpdesign_release(float f10) {
        this.f46522g = f10;
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        this.f46517b.setSelectedTextColor(i10);
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        this.f46517b.setSelectedTextColorRes(i10);
    }

    public void setShowCurtain(boolean z10) {
        this.f46517b.setShowCurtain(z10);
    }

    public void setShowDivider(boolean z10) {
        this.f46517b.setShowDivider(z10);
    }

    public void setShowHour(boolean z10) {
        this.f46517b.setShowHour(z10);
    }

    public final void setShowHour$libtpdesign_release(boolean z10) {
        this.f46524i = z10;
    }

    public void setShowMinute(boolean z10) {
        this.f46517b.setShowMinute(z10);
    }

    public final void setShowMinute$libtpdesign_release(boolean z10) {
        this.f46525j = z10;
    }

    public void setShowSecond(boolean z10) {
        this.f46517b.setShowSecond(z10);
    }

    public final void setShowSecond$libtpdesign_release(boolean z10) {
        this.f46526k = z10;
    }

    public void setSoundEffect(boolean z10) {
        this.f46517b.setSoundEffect(z10);
    }

    public void setSoundResource(@RawRes int i10) {
        this.f46517b.setSoundResource(i10);
    }

    public void setSoundVolume(float f10) {
        this.f46517b.setSoundVolume(f10);
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        this.f46517b.setTextAlign(align);
    }

    public void setTextPadding(float f10) {
        this.f46517b.setTextPadding(f10);
    }

    public void setTextPadding(int i10) {
        this.f46517b.setTextPadding(i10);
    }

    public void setTextPaddingLeft(float f10) {
        this.f46517b.setTextPaddingLeft(f10);
    }

    public void setTextPaddingLeft(int i10) {
        this.f46517b.setTextPaddingLeft(i10);
    }

    public void setTextPaddingRight(float f10) {
        this.f46517b.setTextPaddingRight(f10);
    }

    public void setTextPaddingRight(int i10) {
        this.f46517b.setTextPaddingRight(i10);
    }

    public void setTextSize(float f10) {
        this.f46517b.setTextSize(f10);
    }

    public void setTextSize(int i10) {
        this.f46517b.setTextSize(i10);
    }

    public void setTime(int i10, int i11, int i12, boolean z10, boolean z11) {
        this.f46517b.setTime(i10, i11, i12, z10, z11);
    }

    public void setTime(@NotNull Calendar calendar, boolean z10) {
        f0.p(calendar, "calendar");
        this.f46517b.setTime(calendar, z10);
    }

    public void setTimeFor12(int i10, int i11, int i12, boolean z10) {
        this.f46517b.setTimeFor12(i10, i11, i12, z10);
    }

    public void setTimeFor24(int i10, int i11, int i12) {
        this.f46517b.setTimeFor24(i10, i11, i12);
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        this.f46517b.setTypeface(typeface);
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        this.f46517b.setTypeface(typeface, z10);
    }

    public void setVisibleItems(int i10) {
        this.f46517b.setVisibleItems(i10);
    }

    public void setWheelDividerPadding(float f10) {
        this.f46517b.setWheelDividerPadding(f10);
    }

    public void setWheelDividerPadding(int i10) {
        this.f46517b.setWheelDividerPadding(i10);
    }

    public final void setWidthWeightMode$libtpdesign_release(boolean z10) {
        this.f46518c = z10;
    }
}
