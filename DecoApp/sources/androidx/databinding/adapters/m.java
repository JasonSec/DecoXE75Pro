package androidx.databinding.adapters;

import android.widget.DatePicker;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import androidx.databinding.h;
import androidx.databinding.library.baseAdapters.c;

@InverseBindingMethods({@InverseBindingMethod(attribute = "android:year", type = DatePicker.class), @InverseBindingMethod(attribute = "android:month", type = DatePicker.class), @InverseBindingMethod(attribute = "android:day", method = "getDayOfMonth", type = DatePicker.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class m {

    private static class b implements DatePicker.OnDateChangedListener {

        /* renamed from: a  reason: collision with root package name */
        DatePicker.OnDateChangedListener f10290a;

        /* renamed from: b  reason: collision with root package name */
        h f10291b;

        /* renamed from: c  reason: collision with root package name */
        h f10292c;

        /* renamed from: d  reason: collision with root package name */
        h f10293d;

        private b() {
        }

        public void a(DatePicker.OnDateChangedListener onDateChangedListener, h hVar, h hVar2, h hVar3) {
            this.f10290a = onDateChangedListener;
            this.f10291b = hVar;
            this.f10292c = hVar2;
            this.f10293d = hVar3;
        }

        public void onDateChanged(DatePicker datePicker, int i10, int i11, int i12) {
            DatePicker.OnDateChangedListener onDateChangedListener = this.f10290a;
            if (onDateChangedListener != null) {
                onDateChangedListener.onDateChanged(datePicker, i10, i11, i12);
            }
            h hVar = this.f10291b;
            if (hVar != null) {
                hVar.a();
            }
            h hVar2 = this.f10292c;
            if (hVar2 != null) {
                hVar2.a();
            }
            h hVar3 = this.f10293d;
            if (hVar3 != null) {
                hVar3.a();
            }
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:year", "android:month", "android:day", "android:onDateChanged", "android:yearAttrChanged", "android:monthAttrChanged", "android:dayAttrChanged"})
    public static void a(DatePicker datePicker, int i10, int i11, int i12, DatePicker.OnDateChangedListener onDateChangedListener, h hVar, h hVar2, h hVar3) {
        if (i10 == 0) {
            i10 = datePicker.getYear();
        }
        if (i12 == 0) {
            i12 = datePicker.getDayOfMonth();
        }
        if (hVar == null && hVar2 == null && hVar3 == null) {
            datePicker.init(i10, i11, i12, onDateChangedListener);
            return;
        }
        int i13 = c.g.onDateChanged;
        b bVar = (b) r.a(datePicker, i13);
        if (bVar == null) {
            bVar = new b();
            r.b(datePicker, bVar, i13);
        }
        bVar.a(onDateChangedListener, hVar, hVar2, hVar3);
        datePicker.init(i10, i11, i12, bVar);
    }
}
