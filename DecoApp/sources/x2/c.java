package x2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.material.internal.b0;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class c {
    private c() {
    }

    @NonNull
    public static Rect a(@NonNull Context context, @AttrRes int i10, int i11) {
        TypedArray k10 = b0.k(context, (AttributeSet) null, a.o.MaterialAlertDialog, i10, i11, new int[0]);
        int dimensionPixelSize = k10.getDimensionPixelSize(a.o.MaterialAlertDialog_backgroundInsetStart, context.getResources().getDimensionPixelSize(a.f.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = k10.getDimensionPixelSize(a.o.MaterialAlertDialog_backgroundInsetTop, context.getResources().getDimensionPixelSize(a.f.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = k10.getDimensionPixelSize(a.o.MaterialAlertDialog_backgroundInsetEnd, context.getResources().getDimensionPixelSize(a.f.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = k10.getDimensionPixelSize(a.o.MaterialAlertDialog_backgroundInsetBottom, context.getResources().getDimensionPixelSize(a.f.mtrl_alert_dialog_background_inset_bottom));
        k10.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            int i12 = dimensionPixelSize3;
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = i12;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    @NonNull
    public static InsetDrawable b(@Nullable Drawable drawable, @NonNull Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
