package androidx.databinding.adapters;

import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import androidx.databinding.h;

@BindingMethods({@BindingMethod(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AdapterView.class), @BindingMethod(attribute = "android:onItemLongClick", method = "setOnItemLongClickListener", type = AdapterView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:selectedItemPosition", type = AdapterView.class), @InverseBindingMethod(attribute = "android:selection", event = "android:selectedItemPositionAttrChanged", method = "getSelectedItemPosition", type = AdapterView.class)})
public class e {

    public interface a {
        void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10);
    }

    public static class b implements AdapterView.OnItemSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        private final a f10258a;

        /* renamed from: b  reason: collision with root package name */
        private final c f10259b;

        /* renamed from: c  reason: collision with root package name */
        private final h f10260c;

        public b(a aVar, c cVar, h hVar) {
            this.f10258a = aVar;
            this.f10259b = cVar;
            this.f10260c = hVar;
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            a aVar = this.f10258a;
            if (aVar != null) {
                aVar.onItemSelected(adapterView, view, i10, j10);
            }
            h hVar = this.f10260c;
            if (hVar != null) {
                hVar.a();
            }
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
            c cVar = this.f10259b;
            if (cVar != null) {
                cVar.onNothingSelected(adapterView);
            }
            h hVar = this.f10260c;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    public interface c {
        void onNothingSelected(AdapterView<?> adapterView);
    }

    @BindingAdapter(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected", "android:selectedItemPositionAttrChanged"})
    public static void a(AdapterView adapterView, a aVar, c cVar, h hVar) {
        if (aVar == null && cVar == null && hVar == null) {
            adapterView.setOnItemSelectedListener((AdapterView.OnItemSelectedListener) null);
        } else {
            adapterView.setOnItemSelectedListener(new b(aVar, cVar, hVar));
        }
    }

    @BindingAdapter({"android:selectedItemPosition"})
    public static void b(AdapterView adapterView, int i10) {
        if (adapterView.getSelectedItemPosition() != i10) {
            adapterView.setSelection(i10);
        }
    }

    @BindingAdapter({"android:selectedItemPosition", "android:adapter"})
    public static void c(AdapterView adapterView, int i10, Adapter adapter) {
        if (adapter != adapterView.getAdapter()) {
            adapterView.setAdapter(adapter);
        } else if (adapterView.getSelectedItemPosition() == i10) {
            return;
        }
        adapterView.setSelection(i10);
    }

    @BindingAdapter({"android:selection"})
    public static void d(AdapterView adapterView, int i10) {
        b(adapterView, i10);
    }

    @BindingAdapter({"android:selection", "android:adapter"})
    public static void e(AdapterView adapterView, int i10, Adapter adapter) {
        c(adapterView, i10, adapter);
    }
}
