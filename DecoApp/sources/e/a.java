package e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.r0;
import androidx.core.content.ContextCompat;

@SuppressLint({"RestrictedAPI"})
public final class a {
    private a() {
    }

    public static ColorStateList a(@NonNull Context context, @ColorRes int i10) {
        return ContextCompat.getColorStateList(context, i10);
    }

    @Nullable
    public static Drawable b(@NonNull Context context, @DrawableRes int i10) {
        return r0.h().j(context, i10);
    }
}
