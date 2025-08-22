package androidx.databinding.adapters;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import androidx.databinding.BindingConversion;

public class l {
    @BindingConversion
    public static ColorStateList a(int i10) {
        return ColorStateList.valueOf(i10);
    }

    @BindingConversion
    public static ColorDrawable b(int i10) {
        return new ColorDrawable(i10);
    }
}
