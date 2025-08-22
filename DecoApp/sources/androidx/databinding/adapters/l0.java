package androidx.databinding.adapters;

import android.view.ViewStub;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.Untaggable;
import androidx.databinding.s;

@BindingMethods({@BindingMethod(attribute = "android:layout", method = "setLayoutResource", type = ViewStub.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Untaggable({"android.view.ViewStub"})
public class l0 {
    @BindingAdapter({"android:onInflate"})
    public static void a(s sVar, ViewStub.OnInflateListener onInflateListener) {
        sVar.l(onInflateListener);
    }
}
