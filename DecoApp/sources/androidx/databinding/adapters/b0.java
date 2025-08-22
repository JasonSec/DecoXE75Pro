package androidx.databinding.adapters;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

@BindingMethods({@BindingMethod(attribute = "android:thumb", method = "setThumbDrawable", type = SwitchCompat.class), @BindingMethod(attribute = "android:track", method = "setTrackDrawable", type = SwitchCompat.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class b0 {
    @BindingAdapter({"android:switchTextAppearance"})
    public static void a(SwitchCompat switchCompat, int i10) {
        switchCompat.setSwitchTextAppearance((Context) null, i10);
    }
}
