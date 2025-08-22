package androidx.databinding.adapters;

import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.adapters.e;
import androidx.databinding.h;

@BindingMethods({@BindingMethod(attribute = "android:completionThreshold", method = "setThreshold", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:popupBackground", method = "setDropDownBackgroundDrawable", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:onDismiss", method = "setOnDismissListener", type = AutoCompleteTextView.class), @BindingMethod(attribute = "android:onItemClick", method = "setOnItemClickListener", type = AutoCompleteTextView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class f {

    class a implements AutoCompleteTextView.Validator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f10263a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f10264b;

        a(c cVar, b bVar) {
            this.f10263a = cVar;
            this.f10264b = bVar;
        }

        public CharSequence fixText(CharSequence charSequence) {
            b bVar = this.f10264b;
            return bVar != null ? bVar.fixText(charSequence) : charSequence;
        }

        public boolean isValid(CharSequence charSequence) {
            c cVar = this.f10263a;
            if (cVar != null) {
                return cVar.isValid(charSequence);
            }
            return true;
        }
    }

    public interface b {
        CharSequence fixText(CharSequence charSequence);
    }

    public interface c {
        boolean isValid(CharSequence charSequence);
    }

    @BindingAdapter(requireAll = false, value = {"android:onItemSelected", "android:onNothingSelected"})
    public static void a(AutoCompleteTextView autoCompleteTextView, e.a aVar, e.c cVar) {
        if (aVar == null && cVar == null) {
            autoCompleteTextView.setOnItemSelectedListener((AdapterView.OnItemSelectedListener) null);
        } else {
            autoCompleteTextView.setOnItemSelectedListener(new e.b(aVar, cVar, (h) null));
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:fixText", "android:isValid"})
    public static void b(AutoCompleteTextView autoCompleteTextView, b bVar, c cVar) {
        if (bVar == null && cVar == null) {
            autoCompleteTextView.setValidator((AutoCompleteTextView.Validator) null);
        } else {
            autoCompleteTextView.setValidator(new a(cVar, bVar));
        }
    }
}
