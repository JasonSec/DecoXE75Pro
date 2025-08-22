package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.datepicker.MonthsPagerAdapter;
import cq.b;

@SuppressLint({"RestrictedApi"})
public class s extends MonthsPagerAdapter {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CalendarConstraints f23764a;

    /* renamed from: b  reason: collision with root package name */
    private final DateSelector<?> f23765b;

    /* renamed from: c  reason: collision with root package name */
    private final DayViewDecorator f23766c;

    /* renamed from: d  reason: collision with root package name */
    private final MaterialCalendar.l f23767d;

    s(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, @Nullable DayViewDecorator dayViewDecorator, MaterialCalendar.l lVar) {
        super(context, dateSelector, calendarConstraints, dayViewDecorator, lVar);
        this.f23764a = calendarConstraints;
        this.f23765b = dateSelector;
        this.f23766c = dayViewDecorator;
        this.f23767d = lVar;
    }

    s(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, MaterialCalendar.l lVar) {
        this(context, dateSelector, calendarConstraints, (DayViewDecorator) null, lVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(MaterialCalendarGridView materialCalendarGridView, AdapterView adapterView, View view, int i10, long j10) {
        if (materialCalendarGridView.getAdapter().withinMonth(i10)) {
            this.f23767d.a(materialCalendarGridView.getAdapter().getItem(i10).longValue());
        }
    }

    public /* bridge */ /* synthetic */ int getItemCount() {
        return super.getItemCount();
    }

    public /* bridge */ /* synthetic */ long getItemId(int i10) {
        return super.getItemId(i10);
    }

    public void onBindViewHolder(@NonNull MonthsPagerAdapter.b bVar, int i10) {
        Month E = this.f23764a.v().E(i10);
        bVar.I.setText(E.v());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.J.findViewById(b.h.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !E.equals(materialCalendarGridView.getAdapter().month)) {
            q qVar = new q(E, this.f23765b, this.f23764a, this.f23766c);
            materialCalendarGridView.setNumColumns(E.f23685d);
            materialCalendarGridView.setAdapter((ListAdapter) qVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().updateSelectedStates(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new r(this, materialCalendarGridView));
    }

    @NonNull
    public /* bridge */ /* synthetic */ MonthsPagerAdapter.b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return super.onCreateViewHolder(viewGroup, i10);
    }
}
