package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import v2.a;

class MonthsPagerAdapter extends RecyclerView.Adapter<b> {
    @NonNull
    private final CalendarConstraints calendarConstraints;
    private final DateSelector<?> dateSelector;
    @Nullable
    private final DayViewDecorator dayViewDecorator;
    private final int itemHeight;
    /* access modifiers changed from: private */
    public final MaterialCalendar.l onDayClickListener;

    class a implements AdapterView.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f23689a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f23689a = materialCalendarGridView;
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f23689a.getAdapter().withinMonth(i10)) {
                MonthsPagerAdapter.this.onDayClickListener.a(this.f23689a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    public static class b extends RecyclerView.a0 {
        final TextView I;
        final MaterialCalendarGridView J;

        b(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(a.h.month_title);
            this.I = textView;
            ViewCompat.C1(textView, true);
            this.J = (MaterialCalendarGridView) linearLayout.findViewById(a.h.month_grid);
            if (!z10) {
                textView.setVisibility(8);
            }
        }
    }

    MonthsPagerAdapter(@NonNull Context context, DateSelector<?> dateSelector2, @NonNull CalendarConstraints calendarConstraints2, @Nullable DayViewDecorator dayViewDecorator2, MaterialCalendar.l lVar) {
        Month v10 = calendarConstraints2.v();
        Month n10 = calendarConstraints2.n();
        Month t10 = calendarConstraints2.t();
        if (v10.compareTo(t10) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (t10.compareTo(n10) <= 0) {
            this.itemHeight = (j.MAXIMUM_WEEKS * MaterialCalendar.getDayHeight(context)) + (MaterialDatePicker.isFullscreen(context) ? MaterialCalendar.getDayHeight(context) : 0);
            this.calendarConstraints = calendarConstraints2;
            this.dateSelector = dateSelector2;
            this.dayViewDecorator = dayViewDecorator2;
            this.onDayClickListener = lVar;
            setHasStableIds(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    public int getItemCount() {
        return this.calendarConstraints.s();
    }

    public long getItemId(int i10) {
        return this.calendarConstraints.v().E(i10).w();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Month getPageMonth(int i10) {
        return this.calendarConstraints.v().E(i10);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CharSequence getPageTitle(int i10) {
        return getPageMonth(i10).v();
    }

    /* access modifiers changed from: package-private */
    public int getPosition(@NonNull Month month) {
        return this.calendarConstraints.v().G(month);
    }

    public void onBindViewHolder(@NonNull b bVar, int i10) {
        Month E = this.calendarConstraints.v().E(i10);
        bVar.I.setText(E.v());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.J.findViewById(a.h.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !E.equals(materialCalendarGridView.getAdapter().month)) {
            j jVar = new j(E, this.dateSelector, this.calendarConstraints, this.dayViewDecorator);
            materialCalendarGridView.setNumColumns(E.f23685d);
            materialCalendarGridView.setAdapter((ListAdapter) jVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().updateSelectedStates(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @NonNull
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.isFullscreen(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.m(-1, this.itemHeight));
        return new b(linearLayout, true);
    }
}
