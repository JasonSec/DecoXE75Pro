package com.google.android.material.datepicker;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@Deprecated
public class x extends TPMonthAdapter {
    x(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        super(month, dateSelector, calendarConstraints);
    }

    @NonNull
    public TextView getView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
        if (this.calendarStyle == null) {
            this.calendarStyle = w.h(viewGroup.getContext());
        }
        return super.getView(i10, view, viewGroup);
    }
}
