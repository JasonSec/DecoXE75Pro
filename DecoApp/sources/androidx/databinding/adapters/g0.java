package androidx.databinding.adapters;

import android.widget.TimePicker;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.h;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class g0 {

    class a implements TimePicker.OnTimeChangedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TimePicker.OnTimeChangedListener f10275a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f10276b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f10277c;

        a(TimePicker.OnTimeChangedListener onTimeChangedListener, h hVar, h hVar2) {
            this.f10275a = onTimeChangedListener;
            this.f10276b = hVar;
            this.f10277c = hVar2;
        }

        public void onTimeChanged(TimePicker timePicker, int i10, int i11) {
            TimePicker.OnTimeChangedListener onTimeChangedListener = this.f10275a;
            if (onTimeChangedListener != null) {
                onTimeChangedListener.onTimeChanged(timePicker, i10, i11);
            }
            h hVar = this.f10276b;
            if (hVar != null) {
                hVar.a();
            }
            h hVar2 = this.f10277c;
            if (hVar2 != null) {
                hVar2.a();
            }
        }
    }

    @InverseBindingAdapter(attribute = "android:hour")
    public static int a(TimePicker timePicker) {
        return timePicker.getHour();
    }

    @InverseBindingAdapter(attribute = "android:minute")
    public static int b(TimePicker timePicker) {
        return timePicker.getMinute();
    }

    @BindingAdapter({"android:hour"})
    public static void c(TimePicker timePicker, int i10) {
        if (timePicker.getHour() != i10) {
            timePicker.setHour(i10);
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:onTimeChanged", "android:hourAttrChanged", "android:minuteAttrChanged"})
    public static void d(TimePicker timePicker, TimePicker.OnTimeChangedListener onTimeChangedListener, h hVar, h hVar2) {
        if (hVar == null && hVar2 == null) {
            timePicker.setOnTimeChangedListener(onTimeChangedListener);
        } else {
            timePicker.setOnTimeChangedListener(new a(onTimeChangedListener, hVar, hVar2));
        }
    }

    @BindingAdapter({"android:minute"})
    public static void e(TimePicker timePicker, int i10) {
        if (timePicker.getMinute() != i10) {
            timePicker.setMinute(i10);
        }
    }
}
