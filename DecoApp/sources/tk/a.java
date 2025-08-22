package tk;

import com.zyyoona7.picker.ex.WheelDayView;
import com.zyyoona7.picker.ex.WheelMonthView;
import com.zyyoona7.picker.ex.WheelYearView;
import com.zyyoona7.wheel.WheelView;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uk.c;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH&J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H&J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH&J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0011H&J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0014H&J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H&J \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H&J \u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH&J \u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!H&J \u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020!H&J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H&J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H&J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H&J\u0010\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H&J\u0010\u00102\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H&J\u0010\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H&J\u0010\u00104\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H&J \u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020/H&J\b\u00108\u001a\u00020\u0011H&J\b\u0010:\u001a\u000209H&J\b\u0010;\u001a\u00020\rH&J\b\u0010<\u001a\u00020\rH&J\b\u0010=\u001a\u00020\rH&J\b\u0010?\u001a\u00020>H&J\b\u0010A\u001a\u00020@H&J\b\u0010C\u001a\u00020BH&¨\u0006DÀ\u0006\u0003"}, d2 = {"Ltk/a;", "", "Lcom/zyyoona7/wheel/formatter/a;", "textFormatter", "Lkotlin/d1;", "setYearTextFormatter", "setMonthTextFormatter", "setDayTextFormatter", "Luk/c;", "listener", "setOnDateSelectedListener", "Lvk/c;", "setOnScrollChangedListener", "", "startYear", "endYear", "setYearRange", "Ljava/util/Date;", "date", "setSelectedDate", "Ljava/util/Calendar;", "calendar", "year", "month", "day", "maxDate", "setMaxSelectedDate", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "maxCalendar", "minDate", "setDateRange", "minCalendar", "", "yearLeft", "monthLeft", "dayLeft", "setLeftText", "yearRight", "monthRight", "dayRight", "setRightText", "", "isShow", "setShowYear", "setShowMonth", "setShowDay", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "measureType", "setYearMaxTextWidthMeasureType", "setMonthMaxTextWidthMeasureType", "setDayMaxTextWidthMeasureType", "setMaxTextWidthMeasureType", "yearType", "monthType", "dayType", "getSelectedDate", "", "getSelectedDateStr", "getSelectedYear", "getSelectedMonth", "getSelectedDay", "Lcom/zyyoona7/picker/ex/WheelYearView;", "getWheelYearView", "Lcom/zyyoona7/picker/ex/WheelMonthView;", "getWheelMonthView", "Lcom/zyyoona7/picker/ex/WheelDayView;", "getWheelDayView", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    Date getSelectedDate();

    @NotNull
    String getSelectedDateStr();

    int getSelectedDay();

    int getSelectedMonth();

    int getSelectedYear();

    @NotNull
    WheelDayView getWheelDayView();

    @NotNull
    WheelMonthView getWheelMonthView();

    @NotNull
    WheelYearView getWheelYearView();

    void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2);

    void setDateRange(@NotNull Calendar calendar, @NotNull Calendar calendar2, @NotNull WheelView.OverRangeMode overRangeMode);

    void setDateRange(@NotNull Date date, @NotNull Date date2);

    void setDateRange(@NotNull Date date, @NotNull Date date2, @NotNull WheelView.OverRangeMode overRangeMode);

    void setDayMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setDayTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);

    void setLeftText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3);

    void setMaxSelectedDate(@NotNull Calendar calendar);

    void setMaxSelectedDate(@NotNull Calendar calendar, @NotNull WheelView.OverRangeMode overRangeMode);

    void setMaxSelectedDate(@NotNull Date date);

    void setMaxSelectedDate(@NotNull Date date, @NotNull WheelView.OverRangeMode overRangeMode);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType, @NotNull WheelView.MeasureType measureType2, @NotNull WheelView.MeasureType measureType3);

    void setMonthMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setMonthTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);

    void setOnDateSelectedListener(@Nullable c cVar);

    void setOnScrollChangedListener(@Nullable vk.c cVar);

    void setRightText(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3);

    void setSelectedDate(int i10, int i11, int i12);

    void setSelectedDate(@NotNull Calendar calendar);

    void setSelectedDate(@NotNull Date date);

    void setShowDay(boolean z10);

    void setShowMonth(boolean z10);

    void setShowYear(boolean z10);

    void setYearMaxTextWidthMeasureType(@NotNull WheelView.MeasureType measureType);

    void setYearRange(int i10, int i11);

    void setYearTextFormatter(@NotNull com.zyyoona7.wheel.formatter.a aVar);
}
