package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.datepicker.MonthsPagerAdapter;
import com.google.android.material.datepicker.TPMonthsPagerAdapter;
import pb.b;

@SuppressLint({"RestrictedApi"})
@Deprecated
public class z extends TPMonthsPagerAdapter {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CalendarConstraints f23778a;

    /* renamed from: b  reason: collision with root package name */
    private final DateSelector<?> f23779b;

    /* renamed from: c  reason: collision with root package name */
    private final MaterialCalendar.l f23780c;

    z(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, MaterialCalendar.l lVar) {
        super(context, dateSelector, calendarConstraints, lVar);
        this.f23778a = calendarConstraints;
        this.f23779b = dateSelector;
        this.f23780c = lVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(TPMaterialCalendarGridView tPMaterialCalendarGridView, AdapterView adapterView, View view, int i10, long j10) {
        if (tPMaterialCalendarGridView.getAdapter().withinMonth(i10)) {
            this.f23780c.a(tPMaterialCalendarGridView.getAdapter().getItem(i10).longValue());
        }
    }

    public void onBindViewHolder(@NonNull MonthsPagerAdapter.b bVar, int i10) {
        Month E = this.f23778a.v().E(i10);
        bVar.I.setText(E.v());
        TPMaterialCalendarGridView tPMaterialCalendarGridView = (TPMaterialCalendarGridView) ((TPMonthsPagerAdapter.a) bVar).K.findViewById(b.h.my_month_grid);
        if (tPMaterialCalendarGridView.getAdapter() == null || !E.equals(tPMaterialCalendarGridView.getAdapter().month)) {
            x xVar = new x(E, this.f23779b, this.f23778a);
            tPMaterialCalendarGridView.setNumColumns(E.f23685d);
            tPMaterialCalendarGridView.setAdapter((ListAdapter) xVar);
        } else {
            tPMaterialCalendarGridView.invalidate();
            tPMaterialCalendarGridView.getAdapter().updateSelectedStates(tPMaterialCalendarGridView);
        }
        tPMaterialCalendarGridView.setOnItemClickListener(new y(this, tPMaterialCalendarGridView));
    }
}
