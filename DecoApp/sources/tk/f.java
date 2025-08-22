package tk;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.RawRes;
import com.zyyoona7.picker.ex.WheelAmPmView;
import com.zyyoona7.picker.ex.WheelHourView;
import com.zyyoona7.picker.ex.WheelMinuteView;
import com.zyyoona7.picker.ex.WheelSecondView;
import com.zyyoona7.wheel.WheelView;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk.g;
import vk.b;
import vk.c;

@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b0\u0018\u0000 Á\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u000fB4\u0012\t\u0010²\u0001\u001a\u0004\u0018\u00010;\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\t\u0010µ\u0001\u001a\u0004\u0018\u00010>\u0012\t\u0010¸\u0001\u001a\u0004\u0018\u00010@¢\u0006\u0006\b¿\u0001\u0010À\u0001J$\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\"\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0014H\u0016J0\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J \u0010*\u001a\u00020\f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0016J(\u0010+\u001a\u00020\f2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0014H\u0016J\u0010\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0014H\u0016J\u0010\u0010/\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0014H\u0016J\u0010\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00103\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00104\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J\u0010\u00106\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016J(\u00106\u001a\u00020\f2\u0006\u00107\u001a\u0002002\u0006\u00108\u001a\u0002002\u0006\u00109\u001a\u0002002\u0006\u0010:\u001a\u000200H\u0016J\b\u0010<\u001a\u00020;H\u0016J\b\u0010=\u001a\u00020\u0012H\u0016J\b\u0010?\u001a\u00020>H\u0016J\b\u0010A\u001a\u00020@H\u0016J\u0010\u0010C\u001a\u00020\f2\u0006\u0010B\u001a\u00020\nH\u0016J\u0010\u0010E\u001a\u00020\f2\u0006\u0010D\u001a\u00020\nH\u0016J\u0010\u0010E\u001a\u00020\f2\u0006\u0010G\u001a\u00020FH\u0016J\u0010\u0010I\u001a\u00020\f2\u0006\u0010H\u001a\u00020\u0014H\u0016J\u0010\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\nH\u0016J\u0010\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020FH\u0016J\u0010\u0010N\u001a\u00020\f2\u0006\u0010M\u001a\u00020\u0014H\u0016J\u0010\u0010P\u001a\u00020\f2\u0006\u0010O\u001a\u00020\nH\u0016J\u0010\u0010P\u001a\u00020\f2\u0006\u0010Q\u001a\u00020FH\u0016J\u0010\u0010T\u001a\u00020\f2\u0006\u0010S\u001a\u00020RH\u0016J\u0012\u0010V\u001a\u00020\f2\b\b\u0001\u0010U\u001a\u00020\nH\u0016J\u0012\u0010X\u001a\u00020\f2\b\b\u0001\u0010W\u001a\u00020\nH\u0016J\u0012\u0010Y\u001a\u00020\f2\b\b\u0001\u0010U\u001a\u00020\nH\u0016J\u0012\u0010Z\u001a\u00020\f2\b\b\u0001\u0010W\u001a\u00020\nH\u0016J\u0010\u0010\\\u001a\u00020\f2\u0006\u0010[\u001a\u00020\nH\u0016J\u0010\u0010\\\u001a\u00020\f2\u0006\u0010]\u001a\u00020FH\u0016J\u0010\u0010_\u001a\u00020\f2\u0006\u0010^\u001a\u00020\nH\u0016J\u0010\u0010_\u001a\u00020\f2\u0006\u0010`\u001a\u00020FH\u0016J\u0010\u0010b\u001a\u00020\f2\u0006\u0010a\u001a\u00020\nH\u0016J\u0010\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020FH\u0016J\u0010\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020dH\u0016J\u0018\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020d2\u0006\u0010g\u001a\u00020\u0014H\u0016J\u0010\u0010i\u001a\u00020\f2\u0006\u0010h\u001a\u00020\u0014H\u0016J\u0012\u0010k\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\nH\u0016J\u0012\u0010m\u001a\u00020\f2\b\b\u0001\u0010l\u001a\u00020\nH\u0016J\u0010\u0010o\u001a\u00020\f2\u0006\u0010n\u001a\u00020\nH\u0016J\u0010\u0010o\u001a\u00020\f2\u0006\u0010p\u001a\u00020FH\u0016J\u0010\u0010s\u001a\u00020\f2\u0006\u0010r\u001a\u00020qH\u0016J\u0010\u0010t\u001a\u00020\f2\u0006\u0010[\u001a\u00020\nH\u0016J\u0010\u0010t\u001a\u00020\f2\u0006\u0010]\u001a\u00020FH\u0016J\u0010\u0010w\u001a\u00020\f2\u0006\u0010v\u001a\u00020uH\u0016J\u0010\u0010y\u001a\u00020\f2\u0006\u0010x\u001a\u00020\nH\u0016J\u0010\u0010y\u001a\u00020\f2\u0006\u0010z\u001a\u00020FH\u0016J\u0010\u0010|\u001a\u00020\f2\u0006\u0010{\u001a\u00020\u0014H\u0016J\u0012\u0010~\u001a\u00020\f2\b\b\u0001\u0010}\u001a\u00020\nH\u0016J\u0013\u0010\u0001\u001a\u00020\f2\b\b\u0001\u0010\u001a\u00020\nH\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J\u0013\u0010\u0001\u001a\u00020\f2\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020FH\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020FH\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J\u0014\u0010\u0001\u001a\u00020\f2\t\b\u0001\u0010\u0001\u001a\u00020\nH\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020FH\u0016J\u0012\u0010\u0001\u001a\u00020\f2\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J\u0013\u0010\u0001\u001a\u00020\f2\b\u0010\u0001\u001a\u00030\u0001H\u0016J1\u0010\u0001\u001a\u00020\f2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\f2\b\u0010\u0001\u001a\u00030\u0001H\u0016J1\u0010\u0001\u001a\u00020\f2\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u0001H\u0016J\u0011\u0010\u0001\u001a\u00020\f2\u0006\u0010J\u001a\u00020\nH\u0016J\u0011\u0010\u0001\u001a\u00020\f2\u0006\u0010L\u001a\u00020FH\u0016J\u0011\u0010\u0001\u001a\u00020\f2\u0006\u0010J\u001a\u00020\nH\u0016J\u0011\u0010\u0001\u001a\u00020\f2\u0006\u0010L\u001a\u00020FH\u0016J\u0014\u0010\u0001\u001a\u00020\f2\t\b\u0001\u0010\u0001\u001a\u00020\nH\u0016J\u0014\u0010\u0001\u001a\u00020\f2\t\b\u0001\u0010\u0001\u001a\u00020\nH\u0016J\u0014\u0010 \u0001\u001a\u00020\f2\t\b\u0001\u0010\u0001\u001a\u00020\nH\u0016J\u0014\u0010¡\u0001\u001a\u00020\f2\t\b\u0001\u0010\u0001\u001a\u00020\nH\u0016J\u0012\u0010£\u0001\u001a\u00020\f2\u0007\u0010¢\u0001\u001a\u00020\nH\u0016J\u0012\u0010£\u0001\u001a\u00020\f2\u0007\u0010¤\u0001\u001a\u00020FH\u0016J\u0012\u0010¦\u0001\u001a\u00020\f2\u0007\u0010¥\u0001\u001a\u00020\nH\u0016J\u0012\u0010¦\u0001\u001a\u00020\f2\u0007\u0010§\u0001\u001a\u00020FH\u0016J\u0012\u0010©\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\nH\u0016J\u0012\u0010ª\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\nH\u0016J\u0011\u0010«\u0001\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0014H\u0016J\t\u0010¬\u0001\u001a\u00020\u0014H\u0016J\t\u0010­\u0001\u001a\u00020\u0014H\u0016J\t\u0010®\u0001\u001a\u00020\nH\u0016J\t\u0010¯\u0001\u001a\u00020\nH\u0016J\t\u0010°\u0001\u001a\u00020\nH\u0016R\u001a\u0010²\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010±\u0001R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\r\u0010³\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010´\u0001R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001b\u0010º\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010¹\u0001R\u001b\u0010¼\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010½\u0001¨\u0006Â\u0001"}, d2 = {"Ltk/f;", "Lvk/b;", "Lvk/c;", "Luk/b;", "Ltk/e;", "Ltk/g;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "scrollOffsetY", "a", "state", "g", "Lcom/zyyoona7/picker/ex/WheelHourView;", "wheelHourView", "", "isAm", "c", "Luk/a;", "textHandler", "setAmPmTextHandler", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setHourTextFormatter", "setMinuteTextFormatter", "setSecondTextFormatter", "listener", "setOnScrollChangedListener", "Luk/g;", "setOnTimeSelectedListener", "Ljava/util/Calendar;", "calendar", "is24Hour", "setTime", "hour", "minute", "second", "setTimeFor24", "setTimeFor12", "isShow", "setShowHour", "setShowMinute", "setShowSecond", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setAmPmMaxTextWidthMeasureType", "setHourMaxTextWidthMeasureType", "setMinuteMaxTextWidthMeasureType", "setSecondMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "amPmType", "hourType", "minuteType", "secondType", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "getWheelAmPmView", "getWheelHourView", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "getWheelMinuteView", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "getWheelSecondView", "visibleItems", "setVisibleItems", "lineSpacingPx", "setLineSpacing", "", "lineSpacingDp", "isCyclic", "setCyclic", "textSizePx", "setTextSize", "textSizeSp", "autoFit", "setAutoFitTextSize", "minTextSizePx", "setMinTextSize", "minTextSizeSp", "Landroid/graphics/Paint$Align;", "textAlign", "setTextAlign", "textColor", "setNormalTextColor", "textColorRes", "setNormalTextColorRes", "setSelectedTextColor", "setSelectedTextColorRes", "paddingPx", "setTextPadding", "paddingDp", "textPaddingLeftPx", "setTextPaddingLeft", "textPaddingLeftDp", "textPaddingRightPx", "setTextPaddingRight", "textPaddingRightDp", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "isBoldForSelectedItem", "showDivider", "setShowDivider", "dividerColor", "setDividerColor", "dividerColorRes", "setDividerColorRes", "dividerHeightPx", "setDividerHeight", "dividerHeightDp", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "setDividerType", "setWheelDividerPadding", "Landroid/graphics/Paint$Cap;", "cap", "setDividerCap", "offsetYPx", "setDividerOffsetY", "offsetYDp", "showCurtain", "setShowCurtain", "curtainColor", "setCurtainColor", "curtainColorRes", "setCurtainColorRes", "curved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "direction", "setCurvedArcDirection", "factor", "setCurvedArcDirectionFactor", "ratio", "setRefractRatio", "soundEffect", "setSoundEffect", "soundRes", "setSoundResource", "playVolume", "setSoundVolume", "reset", "setResetSelectedPosition", "", "text", "setLeftText", "amPmText", "hourText", "minuteText", "secondText", "setRightText", "setLeftTextSize", "setRightTextSize", "color", "setLeftTextColor", "colorRes", "setLeftTextColorRes", "setRightTextColor", "setRightTextColorRes", "marginRightPx", "setLeftTextMarginRight", "marginRightDp", "marginLeftPx", "setRightTextMarginLeft", "marginLeftDp", "gravity", "setLeftTextGravity", "setRightTextGravity", "set24Hour", "f", "e", "getSelectedHour", "getSelectedMinute", "getSelectedSecond", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "wheelAmPmView", "Lcom/zyyoona7/picker/ex/WheelHourView;", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "wheelMinuteView", "d", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "wheelSecondView", "Lvk/c;", "scrollChangedListener", "Lcom/zyyoona7/wheel/formatter/a;", "hourTextFormatter", "Luk/g;", "timeSelectedListener", "<init>", "(Lcom/zyyoona7/picker/ex/WheelAmPmView;Lcom/zyyoona7/picker/ex/WheelHourView;Lcom/zyyoona7/picker/ex/WheelMinuteView;Lcom/zyyoona7/picker/ex/WheelSecondView;)V", "h", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class f implements b, c, uk.b, e, g {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f87447h = new a((u) null);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private WheelAmPmView f87448a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private WheelHourView f87449b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private WheelMinuteView f87450c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private WheelSecondView f87451d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c f87452e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private com.zyyoona7.wheel.formatter.a f87453f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private g f87454g;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Ltk/f$a;", "", "Landroid/content/Context;", "context", "", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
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

    public f(@Nullable WheelAmPmView wheelAmPmView, @Nullable WheelHourView wheelHourView, @Nullable WheelMinuteView wheelMinuteView, @Nullable WheelSecondView wheelSecondView) {
        this.f87448a = wheelAmPmView;
        this.f87449b = wheelHourView;
        this.f87450c = wheelMinuteView;
        this.f87451d = wheelSecondView;
        if (wheelAmPmView != null) {
            wheelAmPmView.setOnItemSelectedListener(this);
        }
        WheelHourView wheelHourView2 = this.f87449b;
        if (wheelHourView2 != null) {
            wheelHourView2.setOnItemSelectedListener(this);
        }
        WheelMinuteView wheelMinuteView2 = this.f87450c;
        if (wheelMinuteView2 != null) {
            wheelMinuteView2.setOnItemSelectedListener(this);
        }
        WheelSecondView wheelSecondView2 = this.f87451d;
        if (wheelSecondView2 != null) {
            wheelSecondView2.setOnItemSelectedListener(this);
        }
        WheelAmPmView wheelAmPmView2 = this.f87448a;
        if (wheelAmPmView2 != null) {
            wheelAmPmView2.setOnScrollChangedListener(this);
        }
        WheelHourView wheelHourView3 = this.f87449b;
        if (wheelHourView3 != null) {
            wheelHourView3.setOnScrollChangedListener(this);
        }
        WheelMinuteView wheelMinuteView3 = this.f87450c;
        if (wheelMinuteView3 != null) {
            wheelMinuteView3.setOnScrollChangedListener(this);
        }
        WheelSecondView wheelSecondView3 = this.f87451d;
        if (wheelSecondView3 != null) {
            wheelSecondView3.setOnScrollChangedListener(this);
        }
        WheelHourView wheelHourView4 = this.f87449b;
        if (wheelHourView4 != null) {
            wheelHourView4.setOnAmPmChangedListener(this);
        }
    }

    public void a(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87452e;
        if (cVar != null) {
            cVar.a(wheelView, i10);
        }
    }

    public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
        com.zyyoona7.wheel.adapter.a<?> adapter;
        Integer num;
        com.zyyoona7.wheel.adapter.a<?> adapter2;
        Integer num2;
        com.zyyoona7.wheel.adapter.a<?> adapter3;
        Integer num3;
        WheelHourView wheelHourView;
        f0.p(wheelView, "wheelView");
        f0.p(aVar, "adapter");
        int id2 = wheelView.getId();
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (!(wheelAmPmView == null || wheelAmPmView.getId() != id2 || (wheelHourView = this.f87449b) == null)) {
            wheelHourView.setHourType(i10 == 0 ? WheelHourView.HourType.AM : WheelHourView.HourType.PM);
        }
        WheelHourView wheelHourView2 = this.f87449b;
        boolean z10 = false;
        boolean is24Hour = wheelHourView2 != null ? wheelHourView2.is24Hour() : false;
        WheelHourView wheelHourView3 = this.f87449b;
        int intValue = (wheelHourView3 == null || (adapter3 = wheelHourView3.getAdapter()) == null || (num3 = (Integer) adapter3.p(i10)) == null) ? -1 : num3.intValue();
        WheelHourView wheelHourView4 = this.f87449b;
        if ((wheelHourView4 != null ? wheelHourView4.getHourType() : null) == WheelHourView.HourType.AM) {
            z10 = true;
        }
        boolean z11 = z10;
        WheelMinuteView wheelMinuteView = this.f87450c;
        int intValue2 = (wheelMinuteView == null || (adapter2 = wheelMinuteView.getAdapter()) == null || (num2 = (Integer) adapter2.p(i10)) == null) ? -1 : num2.intValue();
        WheelSecondView wheelSecondView = this.f87451d;
        int intValue3 = (wheelSecondView == null || (adapter = wheelSecondView.getAdapter()) == null || (num = (Integer) adapter.p(i10)) == null) ? -1 : num.intValue();
        g gVar = this.f87454g;
        if (gVar != null) {
            gVar.a(is24Hour, intValue, intValue2, intValue3, z11);
        }
    }

    public void c(@NotNull WheelHourView wheelHourView, boolean z10) {
        f0.p(wheelHourView, "wheelHourView");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            WheelView.setSelectedPosition$default(wheelAmPmView, z10 ^ true ? 1 : 0, true, 0, 4, (Object) null);
        }
    }

    public boolean e() {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            return wheelAmPmView.isAm();
        }
        return false;
    }

    public boolean f() {
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            return wheelHourView.is24Hour();
        }
        return false;
    }

    public void g(@NotNull WheelView wheelView, int i10) {
        f0.p(wheelView, "wheelView");
        c cVar = this.f87452e;
        if (cVar != null) {
            cVar.g(wheelView, i10);
        }
    }

    public int getSelectedHour() {
        Integer num = (Integer) getWheelHourView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 12;
    }

    public int getSelectedMinute() {
        Integer num = (Integer) getWheelMinuteView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getSelectedSecond() {
        Integer num = (Integer) getWheelSecondView().getSelectedItem();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    public WheelAmPmView getWheelAmPmView() {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            f0.m(wheelAmPmView);
            return wheelAmPmView;
        }
        throw new IllegalArgumentException("WheelAmPmView is null.".toString());
    }

    @NotNull
    public WheelHourView getWheelHourView() {
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            f0.m(wheelHourView);
            return wheelHourView;
        }
        throw new IllegalArgumentException("WheelHourView is null.".toString());
    }

    @NotNull
    public WheelMinuteView getWheelMinuteView() {
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            f0.m(wheelMinuteView);
            return wheelMinuteView;
        }
        throw new IllegalArgumentException("WheelMinuteView is null.".toString());
    }

    @NotNull
    public WheelSecondView getWheelSecondView() {
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            f0.m(wheelSecondView);
            return wheelSecondView;
        }
        throw new IllegalArgumentException("WheelSecondView is null.".toString());
    }

    public void set24Hour(boolean z10) {
        WheelHourView wheelHourView;
        WheelHourView wheelHourView2 = this.f87449b;
        int i10 = 0;
        boolean z11 = wheelHourView2 != null && wheelHourView2.getVisibility() == 0;
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            if (z10 || !z11) {
                i10 = 8;
            }
            wheelAmPmView.setVisibility(i10);
        }
        WheelHourView wheelHourView3 = this.f87449b;
        if (wheelHourView3 != null) {
            wheelHourView3.set24Hour(z10);
        }
        if (this.f87453f == null && (wheelHourView = this.f87449b) != null) {
            wheelHourView.setTextFormatter((com.zyyoona7.wheel.formatter.c) z10 ? new com.zyyoona7.wheel.formatter.a((String) null, 1, (u) null) : new com.zyyoona7.wheel.formatter.a("%d"));
        }
    }

    public void setAmPmMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setAmPmTextHandler(@NotNull uk.a aVar) {
        f0.p(aVar, "textHandler");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setAmPmTextHandler(aVar);
        }
    }

    public void setAutoFitTextSize(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setAutoFitTextSize(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setAutoFitTextSize(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setAutoFitTextSize(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setAutoFitTextSize(z10);
        }
    }

    public void setCurtainColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setCurtainColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCurtainColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCurtainColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCurtainColor(i10);
        }
    }

    public void setCurtainColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setCurtainColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCurtainColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCurtainColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCurtainColorRes(i10);
        }
    }

    public void setCurved(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setCurved(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCurved(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCurved(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCurved(z10);
        }
    }

    public void setCurvedArcDirection(@NotNull WheelView.CurvedArcDirection curvedArcDirection) {
        f0.p(curvedArcDirection, "direction");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCurvedArcDirection(curvedArcDirection);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCurvedArcDirection(curvedArcDirection);
        }
    }

    public void setCurvedArcDirectionFactor(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setCurvedArcDirectionFactor(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCurvedArcDirectionFactor(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCurvedArcDirectionFactor(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCurvedArcDirectionFactor(f10);
        }
    }

    public void setCyclic(boolean z10) {
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setCyclic(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setCyclic(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setCyclic(z10);
        }
    }

    public void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "cap");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerCap(cap);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerCap(cap);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerCap(cap);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerCap(cap);
        }
    }

    public void setDividerColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerColor(i10);
        }
    }

    public void setDividerColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerColorRes(i10);
        }
    }

    public void setDividerHeight(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerHeight(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerHeight(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerHeight(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerHeight(f10);
        }
    }

    public void setDividerHeight(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerHeight(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerHeight(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerHeight(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerHeight(i10);
        }
    }

    public void setDividerOffsetY(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerOffsetY(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerOffsetY(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerOffsetY(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerOffsetY(f10);
        }
    }

    public void setDividerOffsetY(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerOffsetY(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerOffsetY(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerOffsetY(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerOffsetY(i10);
        }
    }

    public void setDividerType(@NotNull WheelView.DividerType dividerType) {
        f0.p(dividerType, "dividerType");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerType(dividerType);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerType(dividerType);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerType(dividerType);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerType(dividerType);
        }
    }

    public void setHourMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setHourTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        this.f87453f = aVar;
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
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
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftText(charSequence);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftText(charSequence2);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftText(charSequence3);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftText(charSequence4);
        }
    }

    public void setLeftTextColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextColor(i10);
        }
    }

    public void setLeftTextColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextColorRes(i10);
        }
    }

    public void setLeftTextGravity(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextGravity(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextGravity(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextGravity(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextGravity(i10);
        }
    }

    public void setLeftTextMarginRight(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextMarginRight(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextMarginRight(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextMarginRight(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextMarginRight(f10);
        }
    }

    public void setLeftTextMarginRight(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextMarginRight(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextMarginRight(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextMarginRight(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextMarginRight(i10);
        }
    }

    public void setLeftTextSize(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextSize(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextSize(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextSize(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextSize(f10);
        }
    }

    public void setLeftTextSize(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLeftTextSize(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLeftTextSize(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLeftTextSize(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLeftTextSize(i10);
        }
    }

    public void setLineSpacing(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLineSpacing(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLineSpacing(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLineSpacing(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLineSpacing(f10);
        }
    }

    public void setLineSpacing(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setLineSpacing(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setLineSpacing(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setLineSpacing(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setLineSpacing(i10);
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
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setMinTextSize(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setMinTextSize(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setMinTextSize(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setMinTextSize(f10);
        }
    }

    public void setMinTextSize(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setMinTextSize(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setMinTextSize(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setMinTextSize(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setMinTextSize(i10);
        }
    }

    public void setMinuteMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setMinuteTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setNormalTextColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setNormalTextColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setNormalTextColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setNormalTextColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setNormalTextColor(i10);
        }
    }

    public void setNormalTextColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setNormalTextColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setNormalTextColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setNormalTextColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setNormalTextColorRes(i10);
        }
    }

    public void setOnScrollChangedListener(@Nullable c cVar) {
        this.f87452e = cVar;
    }

    public void setOnTimeSelectedListener(@Nullable g gVar) {
        this.f87454g = gVar;
    }

    public void setRefractRatio(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRefractRatio(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRefractRatio(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRefractRatio(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRefractRatio(f10);
        }
    }

    public void setResetSelectedPosition(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setResetSelectedPosition(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setResetSelectedPosition(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setResetSelectedPosition(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setResetSelectedPosition(z10);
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
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightText(charSequence);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightText(charSequence2);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightText(charSequence3);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightText(charSequence4);
        }
    }

    public void setRightTextColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextColor(i10);
        }
    }

    public void setRightTextColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextColorRes(i10);
        }
    }

    public void setRightTextGravity(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextGravity(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextGravity(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextGravity(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextGravity(i10);
        }
    }

    public void setRightTextMarginLeft(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextMarginLeft(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextMarginLeft(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextMarginLeft(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextMarginLeft(f10);
        }
    }

    public void setRightTextMarginLeft(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextMarginLeft(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextMarginLeft(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextMarginLeft(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextMarginLeft(i10);
        }
    }

    public void setRightTextSize(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextSize(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextSize(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextSize(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextSize(f10);
        }
    }

    public void setRightTextSize(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setRightTextSize(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setRightTextSize(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setRightTextSize(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setRightTextSize(i10);
        }
    }

    public void setSecondMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType) {
        f0.p(measureType, "measureType");
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setMaxTextWidthMeasureType(measureType);
        }
    }

    public void setSecondTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar) {
        f0.p(aVar, "textFormatter");
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextFormatter((com.zyyoona7.wheel.formatter.c) aVar);
        }
    }

    public void setSelectedTextColor(@ColorInt int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setSelectedTextColor(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setSelectedTextColor(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setSelectedTextColor(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextColorRes(@ColorRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setSelectedTextColorRes(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setSelectedTextColorRes(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setSelectedTextColorRes(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setSelectedTextColorRes(i10);
        }
    }

    public void setShowCurtain(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setShowCurtain(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setShowCurtain(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setShowCurtain(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setShowCurtain(z10);
        }
    }

    public void setShowDivider(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setShowDivider(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setShowDivider(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setShowDivider(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setShowDivider(z10);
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
            com.zyyoona7.picker.ex.WheelHourView r2 = r3.f87449b
            if (r2 != 0) goto L_0x000c
            goto L_0x000f
        L_0x000c:
            r2.setVisibility(r1)
        L_0x000f:
            com.zyyoona7.picker.ex.WheelAmPmView r2 = r3.f87448a
            if (r2 != 0) goto L_0x0014
            goto L_0x002a
        L_0x0014:
            if (r4 == 0) goto L_0x0026
            com.zyyoona7.picker.ex.WheelHourView r4 = r3.f87449b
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
        throw new UnsupportedOperationException("Method not decompiled: tk.f.setShowHour(boolean):void");
    }

    public void setShowMinute(boolean z10) {
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setShowSecond(boolean z10) {
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setSoundEffect(boolean z10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setSoundEffect(z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setSoundEffect(z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setSoundEffect(z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setSoundEffect(z10);
        }
    }

    public void setSoundResource(@RawRes int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setSoundResource(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setSoundResource(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setSoundResource(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setSoundResource(i10);
        }
    }

    public void setSoundVolume(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setSoundVolume(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setSoundVolume(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setSoundVolume(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setSoundVolume(f10);
        }
    }

    public void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "textAlign");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextAlign(align);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextAlign(align);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextAlign(align);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextAlign(align);
        }
    }

    public void setTextPadding(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPadding(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPadding(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPadding(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPadding(f10);
        }
    }

    public void setTextPadding(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPaddingLeft(i10);
        }
        WheelAmPmView wheelAmPmView2 = this.f87448a;
        if (wheelAmPmView2 != null) {
            wheelAmPmView2.setTextPaddingRight(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPaddingLeft(i10);
        }
        WheelHourView wheelHourView2 = this.f87449b;
        if (wheelHourView2 != null) {
            wheelHourView2.setTextPaddingRight(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPaddingLeft(i10);
        }
        WheelMinuteView wheelMinuteView2 = this.f87450c;
        if (wheelMinuteView2 != null) {
            wheelMinuteView2.setTextPaddingRight(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPaddingLeft(i10);
        }
        WheelSecondView wheelSecondView2 = this.f87451d;
        if (wheelSecondView2 != null) {
            wheelSecondView2.setTextPaddingRight(i10);
        }
    }

    public void setTextPaddingLeft(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPaddingLeft(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPaddingLeft(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPaddingLeft(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPaddingLeft(f10);
        }
    }

    public void setTextPaddingLeft(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPaddingLeft(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPaddingLeft(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPaddingLeft(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPaddingLeft(i10);
        }
    }

    public void setTextPaddingRight(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPaddingRight(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPaddingRight(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPaddingRight(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPaddingRight(f10);
        }
    }

    public void setTextPaddingRight(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextPaddingRight(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextPaddingRight(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextPaddingRight(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextPaddingRight(i10);
        }
    }

    public void setTextSize(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextSize(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextSize(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextSize(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextSize(f10);
        }
    }

    public void setTextSize(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTextSize(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTextSize(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTextSize(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTextSize(i10);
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
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null ? wheelHourView.is24Hour() : true) {
            set24Hour(false);
        }
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            WheelView.setSelectedPosition$default(wheelAmPmView, z10 ^ true ? 1 : 0, false, 0, 6, (Object) null);
        }
        WheelHourView wheelHourView2 = this.f87449b;
        if (wheelHourView2 != null) {
            WheelHourView.setSelectedHour$default(wheelHourView2, i10, false, 0, 6, (Object) null);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            WheelMinuteView.setSelectedMinute$default(wheelMinuteView, i11, false, 0, 6, (Object) null);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            WheelSecondView.setSelectedSecond$default(wheelSecondView, i12, false, 0, 6, (Object) null);
        }
    }

    public void setTimeFor24(int i10, int i11, int i12) {
        WheelHourView wheelHourView = this.f87449b;
        if (!(wheelHourView != null ? wheelHourView.is24Hour() : true)) {
            set24Hour(true);
        }
        WheelHourView wheelHourView2 = this.f87449b;
        if (wheelHourView2 != null) {
            WheelHourView.setSelectedHour$default(wheelHourView2, i10, false, 0, 6, (Object) null);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            WheelMinuteView.setSelectedMinute$default(wheelMinuteView, i11, false, 0, 6, (Object) null);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            WheelSecondView.setSelectedSecond$default(wheelSecondView, i12, false, 0, 6, (Object) null);
        }
    }

    public void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTypeface(typeface, false);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTypeface(typeface, false);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTypeface(typeface, false);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTypeface(typeface, false);
        }
    }

    public void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setTypeface(typeface, z10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setTypeface(typeface, z10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setTypeface(typeface, z10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setTypeface(typeface, z10);
        }
    }

    public void setVisibleItems(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setVisibleItems(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setVisibleItems(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setVisibleItems(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setVisibleItems(i10);
        }
    }

    public void setWheelDividerPadding(float f10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerPadding(f10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerPadding(f10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerPadding(f10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerPadding(f10);
        }
    }

    public void setWheelDividerPadding(int i10) {
        WheelAmPmView wheelAmPmView = this.f87448a;
        if (wheelAmPmView != null) {
            wheelAmPmView.setDividerPadding(i10);
        }
        WheelHourView wheelHourView = this.f87449b;
        if (wheelHourView != null) {
            wheelHourView.setDividerPadding(i10);
        }
        WheelMinuteView wheelMinuteView = this.f87450c;
        if (wheelMinuteView != null) {
            wheelMinuteView.setDividerPadding(i10);
        }
        WheelSecondView wheelSecondView = this.f87451d;
        if (wheelSecondView != null) {
            wheelSecondView.setDividerPadding(i10);
        }
    }
}
