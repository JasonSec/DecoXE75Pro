package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
import sb.c;
import sb.d;
import v2.a;

class d0 extends RecyclerView.Adapter<b> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final MaterialCalendar<?> f23740a;

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f23741a;

        /* renamed from: c  reason: collision with root package name */
        private c f23743c;

        a(int i10) {
            this.f23741a = i10;
        }

        public void onClick(View view) {
            if (this.f23743c == null) {
                this.f23743c = new c();
            }
            if (!this.f23743c.b(d.b("com/google/android/material/datepicker/YearGridAdapter$1", "onClick", new Object[]{view}))) {
                d0.this.f23740a.setCurrentMonth(d0.this.f23740a.getCalendarConstraints().k(Month.k(this.f23741a, d0.this.f23740a.getCurrentMonth().f23683b)));
                d0.this.f23740a.setSelector(MaterialCalendar.CalendarSelector.DAY);
            }
        }
    }

    public static class b extends RecyclerView.a0 {
        final TextView I;

        b(TextView textView) {
            super(textView);
            this.I = textView;
        }
    }

    d0(MaterialCalendar<?> materialCalendar) {
        this.f23740a = materialCalendar;
    }

    @NonNull
    private View.OnClickListener f(int i10) {
        return new a(i10);
    }

    /* access modifiers changed from: package-private */
    public int g(int i10) {
        return i10 - this.f23740a.getCalendarConstraints().v().f23684c;
    }

    public int getItemCount() {
        return this.f23740a.getCalendarConstraints().E();
    }

    /* access modifiers changed from: package-private */
    public int h(int i10) {
        return this.f23740a.getCalendarConstraints().v().f23684c + i10;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        int h10 = h(i10);
        bVar.I.setText(String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(h10)}));
        TextView textView = bVar.I;
        textView.setContentDescription(f.k(textView.getContext(), h10));
        a calendarStyle = this.f23740a.getCalendarStyle();
        Calendar t10 = c0.t();
        CalendarItemStyle calendarItemStyle = t10.get(1) == h10 ? calendarStyle.f23719f : calendarStyle.f23717d;
        for (Long longValue : this.f23740a.getDateSelector().z3()) {
            t10.setTimeInMillis(longValue.longValue());
            if (t10.get(1) == h10) {
                calendarItemStyle = calendarStyle.f23718e;
            }
        }
        calendarItemStyle.styleItem(bVar.I);
        bVar.I.setOnClickListener(f(h10));
    }

    @NonNull
    /* renamed from: j */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.k.mtrl_calendar_year, viewGroup, false));
    }
}
