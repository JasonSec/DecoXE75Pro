package com.tplink.design.picker.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import com.tplink.design.picker.TPWheelView;
import com.zyyoona7.wheel.WheelView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 42\u00020\u0001:\u00015B'\b\u0007\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\r\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0016\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0011J$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0007J\u001a\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0007J\"\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0007J\u0006\u0010\u001e\u001a\u00020\u0004R*\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R'\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u00066"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelDayView;", "Lcom/tplink/design/picker/TPWheelView;", "Lkotlin/d1;", "updateDayData", "", "getDaysByCalendar", "days", "", "generateDays", "", "item", "", "isCompareFormatText", "indexOf", "year", "month", "setYearAndMonth", "Ljava/util/Date;", "date", "setDate", "getDate", "dayOfMonth", "isSmoothScroll", "smoothDuration", "setSelectedDay", "min", "max", "setSelectedDayRange", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "getMaxDay", "value", "I", "getYear", "()I", "setYear", "(I)V", "getMonth", "setMonth", "Landroid/util/SparseArray;", "daysArray$delegate", "Lkotlin/p;", "getDaysArray", "()Landroid/util/SparseArray;", "daysArray", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPWheelDayView extends TPWheelView {
    @NotNull
    public static final a Companion = new a((u) null);
    public static final int MIN_DAY = 1;
    @NotNull
    private final p daysArray$delegate;
    private int month;
    private int year;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/design/picker/internal/TPWheelDayView$a;", "", "", "MIN_DAY", "I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelDayView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelDayView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPWheelDayView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.year = -1;
        this.month = -1;
        this.daysArray$delegate = r.a(TPWheelDayView$daysArray$2.f46571a);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPWheelDayView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…styleable.TPWheelDayView)");
            setYear(obtainStyledAttributes.getInt(b.q.TPWheelDayView_wv_year, 2019));
            setMonth(obtainStyledAttributes.getInt(b.q.TPWheelDayView_wv_month, 1));
            int i11 = obtainStyledAttributes.getInt(b.q.TPWheelDayView_wv_selectedDay, 1);
            int i12 = obtainStyledAttributes.getInt(b.q.TPWheelDayView_wv_minSelectedDay, -1);
            int i13 = obtainStyledAttributes.getInt(b.q.TPWheelDayView_wv_maxSelectedDay, -1);
            obtainStyledAttributes.recycle();
            initSelectedPositionAndRange(WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i12), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i13), false, 2, (Object) null));
        }
        updateDayData();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPWheelDayView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final List<Integer> generateDays(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        if (1 <= i10) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        getDaysArray().put(i10, arrayList);
        return arrayList;
    }

    private final SparseArray<List<Integer>> getDaysArray() {
        return (SparseArray) this.daysArray$delegate.getValue();
    }

    private final int getDaysByCalendar() {
        Calendar instance = Calendar.getInstance();
        instance.set(1, this.year);
        instance.set(2, this.month - 1);
        instance.set(5, 1);
        instance.roll(5, -1);
        return instance.get(5);
    }

    public static /* synthetic */ void setSelectedDay$default(TPWheelDayView tPWheelDayView, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                i11 = 250;
            }
            tPWheelDayView.setSelectedDay(i10, z10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedDay");
    }

    public static /* synthetic */ void setSelectedDayRange$default(TPWheelDayView tPWheelDayView, int i10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 1;
            }
            tPWheelDayView.setSelectedDayRange(i10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedDayRange");
    }

    public static /* synthetic */ void setSelectedDayRange$default(TPWheelDayView tPWheelDayView, int i10, int i11, WheelView.OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 1;
            }
            tPWheelDayView.setSelectedDayRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedDayRange");
    }

    private final void updateDayData() {
        int daysByCalendar = getDaysByCalendar();
        if (daysByCalendar != getItemCount()) {
            List<Integer> list = getDaysArray().get(daysByCalendar);
            if (list == null) {
                list = generateDays(daysByCalendar);
            }
            setData(list);
        }
    }

    @NotNull
    public final Date getDate() {
        Calendar instance = Calendar.getInstance();
        int i10 = 1;
        instance.set(1, this.year);
        instance.set(2, this.month - 1);
        Integer num = (Integer) getSelectedItem();
        if (num != null) {
            i10 = num.intValue();
        }
        instance.set(5, i10);
        Date time = instance.getTime();
        f0.o(time, "calendar.time");
        return time;
    }

    public final int getMaxDay() {
        Integer num;
        com.zyyoona7.wheel.adapter.a<?> adapter = getAdapter();
        if (adapter == null || (num = (Integer) adapter.p(getItemCount() - 1)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    public int indexOf(@Nullable Object obj, boolean z10) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int daysByCalendar = getDaysByCalendar();
        Number number = (Number) obj;
        int intValue = number.intValue();
        boolean z11 = false;
        if (1 <= intValue && intValue <= daysByCalendar) {
            z11 = true;
        }
        if (z11) {
            return number.intValue() - 1;
        }
        return -1;
    }

    public final void setDate(@NotNull Date date) {
        f0.p(date, "date");
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        setYear(instance.get(1));
        setMonth(instance.get(2) + 1);
        int i10 = instance.get(5);
        updateDayData();
        setSelectedDay$default(this, i10, false, 0, 6, (Object) null);
    }

    public final void setMonth(int i10) {
        if (i10 != this.month) {
            this.month = Math.min(12, Math.max(0, i10));
            updateDayData();
        }
    }

    @JvmOverloads
    public final void setSelectedDay(int i10) {
        setSelectedDay$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedDay(int i10, boolean z10) {
        setSelectedDay$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedDay(int i10, boolean z10, int i11) {
        setSelectedPosition(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), z10, i11);
    }

    @JvmOverloads
    public final void setSelectedDayRange(int i10) {
        setSelectedDayRange$default(this, 0, i10, 1, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedDayRange(int i10, int i11) {
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null));
    }

    @JvmOverloads
    public final void setSelectedDayRange(int i10, int i11, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(WheelView.indexOf$default(this, Integer.valueOf(i10), false, 2, (Object) null), WheelView.indexOf$default(this, Integer.valueOf(i11), false, 2, (Object) null), overRangeMode);
    }

    @JvmOverloads
    public final void setSelectedDayRange(int i10, @NotNull WheelView.OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectedDayRange$default(this, 0, i10, overRangeMode, 1, (Object) null);
    }

    public final void setYear(int i10) {
        if (i10 != this.year) {
            this.year = Math.max(i10, 0);
            updateDayData();
        }
    }

    public final void setYearAndMonth(int i10, int i11) {
        setYear(i10);
        setMonth(i11);
        updateDayData();
    }
}
