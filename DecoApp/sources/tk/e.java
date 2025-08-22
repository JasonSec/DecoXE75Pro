package tk;

import com.zyyoona7.picker.ex.WheelAmPmView;
import com.zyyoona7.picker.ex.WheelHourView;
import com.zyyoona7.picker.ex.WheelMinuteView;
import com.zyyoona7.picker.ex.WheelSecondView;
import com.zyyoona7.wheel.WheelView;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk.a;
import uk.g;
import vk.c;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000eH&J(\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H&J(\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H&J0\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H&J \u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH&J(\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0017H&J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0017H&J\u0010\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0017H&J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0017H&J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H&J(\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020(H&J\b\u00103\u001a\u00020\u0017H&J\b\u00104\u001a\u00020\u0017H&J\b\u00105\u001a\u00020\u001dH&J\b\u00106\u001a\u00020\u001dH&J\b\u00107\u001a\u00020\u001dH&J\b\u00109\u001a\u000208H&J\b\u0010;\u001a\u00020:H&J\b\u0010=\u001a\u00020<H&J\b\u0010?\u001a\u00020>H&¨\u0006@À\u0006\u0003"}, d2 = {"Ltk/e;", "", "Luk/a;", "textHandler", "Lkotlin/d1;", "setAmPmTextHandler", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "setHourTextFormatter", "setMinuteTextFormatter", "setSecondTextFormatter", "Lvk/c;", "listener", "setOnScrollChangedListener", "Luk/g;", "setOnTimeSelectedListener", "", "amPmText", "hourText", "minuteText", "secondText", "setLeftText", "setRightText", "", "is24Hour", "set24Hour", "Ljava/util/Calendar;", "calendar", "setTime", "", "hour", "minute", "second", "isAm", "setTimeFor24", "setTimeFor12", "isShow", "setShowHour", "setShowMinute", "setShowSecond", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setAmPmMaxTextWidthMeasureType", "setHourMaxTextWidthMeasureType", "setMinuteMaxTextWidthMeasureType", "setSecondMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "amPmType", "hourType", "minuteType", "secondType", "f", "e", "getSelectedHour", "getSelectedMinute", "getSelectedSecond", "Lcom/zyyoona7/picker/ex/WheelAmPmView;", "getWheelAmPmView", "Lcom/zyyoona7/picker/ex/WheelHourView;", "getWheelHourView", "Lcom/zyyoona7/picker/ex/WheelMinuteView;", "getWheelMinuteView", "Lcom/zyyoona7/picker/ex/WheelSecondView;", "getWheelSecondView", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface e {
    boolean e();

    boolean f();

    int getSelectedHour();

    int getSelectedMinute();

    int getSelectedSecond();

    @NotNull
    WheelAmPmView getWheelAmPmView();

    @NotNull
    WheelHourView getWheelHourView();

    @NotNull
    WheelMinuteView getWheelMinuteView();

    @NotNull
    WheelSecondView getWheelSecondView();

    void set24Hour(boolean z10);

    void setAmPmMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setAmPmTextHandler(@NotNull a aVar);

    void setHourMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setHourTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);

    void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3, @NotNull WheelView.MeasureType measureType4);

    void setMinuteMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setMinuteTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);

    void setOnScrollChangedListener(@Nullable c cVar);

    void setOnTimeSelectedListener(@Nullable g gVar);

    void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull CharSequence charSequence4);

    void setSecondMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setSecondTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);

    void setShowHour(boolean z10);

    void setShowMinute(boolean z10);

    void setShowSecond(boolean z10);

    void setTime(int i10, int i11, int i12, boolean z10, boolean z11);

    void setTime(@NotNull Calendar calendar, boolean z10);

    void setTimeFor12(int i10, int i11, int i12, boolean z10);

    void setTimeFor24(int i10, int i11, int i12);
}
