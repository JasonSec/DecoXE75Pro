package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;

@SuppressLint({"RestrictedApi"})
@Deprecated
public class TPMonthAdapter extends j {
    TPMonthAdapter(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        super(month, dateSelector, calendarConstraints, (DayViewDecorator) null);
    }

    private void updateSelectedStateForDate(TPMaterialCalendarGridView tPMaterialCalendarGridView, long j10) {
        if (Month.m(j10).equals(this.month)) {
            int u10 = this.month.u(j10);
            try {
                Class cls = getClass();
                while (cls != null && !cls.isAssignableFrom(j.class)) {
                    cls = cls.getSuperclass();
                }
                if (cls != null) {
                    Method declaredMethod = cls.getDeclaredMethod("updateSelectedState", new Class[]{TextView.class, Long.TYPE, Integer.TYPE});
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this, new Object[]{(TextView) tPMaterialCalendarGridView.getChildAt(tPMaterialCalendarGridView.getAdapter().dayToPosition(u10) - tPMaterialCalendarGridView.getFirstVisiblePosition()), Long.valueOf(j10), Integer.valueOf(u10)});
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    public /* bridge */ /* synthetic */ int getCount() {
        return super.getCount();
    }

    @Nullable
    public /* bridge */ /* synthetic */ Long getItem(int i10) {
        return super.getItem(i10);
    }

    public /* bridge */ /* synthetic */ long getItemId(int i10) {
        return super.getItemId(i10);
    }

    @NonNull
    public /* bridge */ /* synthetic */ TextView getView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
        return super.getView(i10, view, viewGroup);
    }

    public /* bridge */ /* synthetic */ boolean hasStableIds() {
        return super.hasStableIds();
    }

    public /* bridge */ /* synthetic */ void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        super.updateSelectedStates(materialCalendarGridView);
    }

    public void updateSelectedStates(TPMaterialCalendarGridView tPMaterialCalendarGridView) {
        try {
            Class cls = getClass();
            while (cls != null && !cls.isAssignableFrom(j.class)) {
                cls = cls.getSuperclass();
            }
            if (cls != null) {
                Field declaredField = cls.getDeclaredField("previouslySelectedDates");
                declaredField.setAccessible(true);
                Collection<Long> collection = (Collection) declaredField.get(this);
                if (collection != null) {
                    for (Long longValue : collection) {
                        updateSelectedStateForDate(tPMaterialCalendarGridView, longValue.longValue());
                    }
                    DateSelector<?> dateSelector = this.dateSelector;
                    if (dateSelector != null) {
                        for (Long longValue2 : dateSelector.z3()) {
                            updateSelectedStateForDate(tPMaterialCalendarGridView, longValue2.longValue());
                        }
                        declaredField.set(this, this.dateSelector.z3());
                    }
                }
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }
}
