package androidx.databinding.adapters;

import android.widget.CalendarView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import androidx.databinding.h;

@InverseBindingMethods({@InverseBindingMethod(attribute = "android:date", type = CalendarView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class g {

    class a implements CalendarView.OnDateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CalendarView.OnDateChangeListener f10273a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f10274b;

        a(CalendarView.OnDateChangeListener onDateChangeListener, h hVar) {
            this.f10273a = onDateChangeListener;
            this.f10274b = hVar;
        }

        public void onSelectedDayChange(CalendarView calendarView, int i10, int i11, int i12) {
            CalendarView.OnDateChangeListener onDateChangeListener = this.f10273a;
            if (onDateChangeListener != null) {
                onDateChangeListener.onSelectedDayChange(calendarView, i10, i11, i12);
            }
            this.f10274b.a();
        }
    }

    @BindingAdapter({"android:date"})
    public static void a(CalendarView calendarView, long j10) {
        if (calendarView.getDate() != j10) {
            calendarView.setDate(j10);
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:onSelectedDayChange", "android:dateAttrChanged"})
    public static void b(CalendarView calendarView, CalendarView.OnDateChangeListener onDateChangeListener, h hVar) {
        if (hVar == null) {
            calendarView.setOnDateChangeListener(onDateChangeListener);
        } else {
            calendarView.setOnDateChangeListener(new a(onDateChangeListener, hVar));
        }
    }
}
