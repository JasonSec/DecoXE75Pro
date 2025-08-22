package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.n;
import java.util.Collection;

class j extends BaseAdapter {
    private static final int MAXIMUM_GRID_CELLS = ((c0.v().getMaximum(5) + c0.v().getMaximum(7)) - 1);
    static final int MAXIMUM_WEEKS = c0.v().getMaximum(4);
    private static final int NO_DAY_NUMBER = -1;
    final CalendarConstraints calendarConstraints;
    a calendarStyle;
    final DateSelector<?> dateSelector;
    @Nullable
    final DayViewDecorator dayViewDecorator;
    final Month month;
    private Collection<Long> previouslySelectedDates;

    j(Month month2, DateSelector<?> dateSelector2, CalendarConstraints calendarConstraints2, @Nullable DayViewDecorator dayViewDecorator2) {
        this.month = month2;
        this.dateSelector = dateSelector2;
        this.calendarConstraints = calendarConstraints2;
        this.dayViewDecorator = dayViewDecorator2;
        this.previouslySelectedDates = dateSelector2.z3();
    }

    private String getDayContentDescription(Context context, long j10) {
        return f.e(context, j10, isToday(j10), isStartOfRange(j10), isEndOfRange(j10));
    }

    private void initializeStyles(Context context) {
        if (this.calendarStyle == null) {
            this.calendarStyle = new a(context);
        }
    }

    private boolean isSelected(long j10) {
        for (Long longValue : this.dateSelector.z3()) {
            if (c0.a(j10) == c0.a(longValue.longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean isToday(long j10) {
        return c0.t().getTimeInMillis() == j10;
    }

    private void updateSelectedState(@Nullable TextView textView, long j10, int i10) {
        boolean z10;
        CalendarItemStyle calendarItemStyle;
        TextView textView2 = textView;
        long j11 = j10;
        if (textView2 != null) {
            Context context = textView.getContext();
            String dayContentDescription = getDayContentDescription(context, j11);
            textView2.setContentDescription(dayContentDescription);
            boolean N = this.calendarConstraints.m().N(j11);
            if (N) {
                textView2.setEnabled(true);
                boolean isSelected = isSelected(j11);
                textView2.setSelected(isSelected);
                calendarItemStyle = isSelected ? this.calendarStyle.f23715b : isToday(j11) ? this.calendarStyle.f23716c : this.calendarStyle.f23714a;
                z10 = isSelected;
            } else {
                textView2.setEnabled(false);
                z10 = false;
                calendarItemStyle = this.calendarStyle.f23720g;
            }
            DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
            if (dayViewDecorator2 == null || i10 == -1) {
                calendarItemStyle.styleItem(textView2);
                return;
            }
            Month month2 = this.month;
            int i11 = month2.f23684c;
            int i12 = month2.f23683b;
            Context context2 = context;
            int i13 = i11;
            int i14 = i12;
            int i15 = i10;
            boolean z11 = N;
            int i16 = i12;
            boolean z12 = z10;
            calendarItemStyle.styleItem(textView2, dayViewDecorator2.b(context2, i13, i14, i15, z11, z12));
            int i17 = i16;
            boolean z13 = z10;
            textView2.setCompoundDrawables(this.dayViewDecorator.d(context2, i13, i17, i15, z11, z12), this.dayViewDecorator.i(context2, i13, i17, i15, z11, z12), this.dayViewDecorator.f(context2, i13, i17, i15, z11, z10), this.dayViewDecorator.c(context2, i13, i17, i15, z11, z13));
            textView2.setContentDescription(this.dayViewDecorator.k(context2, i13, i17, i15, z11, z13, dayContentDescription));
        }
    }

    private void updateSelectedStateForDate(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (Month.m(j10).equals(this.month)) {
            int u10 = this.month.u(j10);
            updateSelectedState((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().dayToPosition(u10) - materialCalendarGridView.getFirstVisiblePosition()), j10, u10);
        }
    }

    /* access modifiers changed from: package-private */
    public int dayToPosition(int i10) {
        return firstPositionInMonth() + (i10 - 1);
    }

    /* access modifiers changed from: package-private */
    public int firstPositionInMonth() {
        return this.month.s(this.calendarConstraints.p());
    }

    public int getCount() {
        return MAXIMUM_GRID_CELLS;
    }

    @Nullable
    public Long getItem(int i10) {
        if (i10 < firstPositionInMonth() || i10 > lastPositionInMonth()) {
            return null;
        }
        return Long.valueOf(this.month.t(positionToDay(i10)));
    }

    public long getItemId(int i10) {
        return (long) (i10 / this.month.f23685d);
    }

    /* JADX WARNING: type inference failed for: r7v9, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0064  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.widget.TextView getView(int r6, @androidx.annotation.Nullable android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.initializeStyles(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L_0x001e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = v2.a.k.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L_0x001e:
            int r7 = r5.firstPositionInMonth()
            int r7 = r6 - r7
            if (r7 < 0) goto L_0x0054
            com.google.android.material.datepicker.Month r8 = r5.month
            int r2 = r8.f23686e
            if (r7 < r2) goto L_0x002d
            goto L_0x0054
        L_0x002d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L_0x005d
        L_0x0054:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L_0x005d:
            java.lang.Long r6 = r5.getItem((int) r6)
            if (r6 != 0) goto L_0x0064
            return r0
        L_0x0064:
            long r1 = r6.longValue()
            r5.updateSelectedState(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.j.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    public boolean hasStableIds() {
        return true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean isEndOfRange(long j10) {
        for (n<Long, Long> nVar : this.dateSelector.H1()) {
            S s10 = nVar.f9453b;
            if (s10 != null && ((Long) s10).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean isFirstInRow(int i10) {
        return i10 % this.month.f23685d == 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isLastInRow(int i10) {
        return (i10 + 1) % this.month.f23685d == 0;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean isStartOfRange(long j10) {
        for (n<Long, Long> nVar : this.dateSelector.H1()) {
            F f10 = nVar.f9452a;
            if (f10 != null && ((Long) f10).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int lastPositionInMonth() {
        return (firstPositionInMonth() + this.month.f23686e) - 1;
    }

    /* access modifiers changed from: package-private */
    public int positionToDay(int i10) {
        return (i10 - firstPositionInMonth()) + 1;
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        for (Long longValue : this.previouslySelectedDates) {
            updateSelectedStateForDate(materialCalendarGridView, longValue.longValue());
        }
        DateSelector<?> dateSelector2 = this.dateSelector;
        if (dateSelector2 != null) {
            for (Long longValue2 : dateSelector2.z3()) {
                updateSelectedStateForDate(materialCalendarGridView, longValue2.longValue());
            }
            this.previouslySelectedDates = this.dateSelector.z3();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean withinMonth(int i10) {
        return i10 >= firstPositionInMonth() && i10 <= lastPositionInMonth();
    }
}
