package com.google.android.material.datepicker;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class q extends j {
    q(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, @Nullable DayViewDecorator dayViewDecorator) {
        super(month, dateSelector, calendarConstraints, dayViewDecorator);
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
    public TextView getView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
        if (this.calendarStyle == null) {
            this.calendarStyle = p.h(viewGroup.getContext());
        }
        return super.getView(i10, view, viewGroup);
    }

    public /* bridge */ /* synthetic */ boolean hasStableIds() {
        return super.hasStableIds();
    }

    public /* bridge */ /* synthetic */ void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        super.updateSelectedStates(materialCalendarGridView);
    }
}
