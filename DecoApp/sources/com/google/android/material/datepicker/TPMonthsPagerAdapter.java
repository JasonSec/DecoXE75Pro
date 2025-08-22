package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.datepicker.MonthsPagerAdapter;
import java.lang.reflect.Field;
import pb.b;

@SuppressLint({"RestrictedApi"})
@Deprecated
public class TPMonthsPagerAdapter extends MonthsPagerAdapter {

    public static class a extends MonthsPagerAdapter.b {
        final TPMaterialCalendarGridView K;

        a(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout, z10);
            this.K = (TPMaterialCalendarGridView) linearLayout.findViewById(b.h.my_month_grid);
        }
    }

    TPMonthsPagerAdapter(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, MaterialCalendar.l lVar) {
        super(context, dateSelector, calendarConstraints, (DayViewDecorator) null, lVar);
    }

    public /* bridge */ /* synthetic */ int getItemCount() {
        return super.getItemCount();
    }

    public /* bridge */ /* synthetic */ long getItemId(int i10) {
        return super.getItemId(i10);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull MonthsPagerAdapter.b bVar, int i10) {
        super.onBindViewHolder(bVar, i10);
    }

    @NonNull
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.isFullscreen(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        try {
            Class cls = getClass();
            while (cls != null && !cls.isAssignableFrom(MonthsPagerAdapter.class)) {
                cls = cls.getSuperclass();
            }
            if (cls != null) {
                Field declaredField = cls.getDeclaredField("itemHeight");
                declaredField.setAccessible(true);
                Integer num = (Integer) declaredField.get(this);
                linearLayout.setLayoutParams(new RecyclerView.m(-1, num == null ? 0 : num.intValue()));
                return new a(linearLayout, true);
            }
            throw new IllegalAccessException();
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            e10.printStackTrace();
            return new a(linearLayout, false);
        }
    }
}
