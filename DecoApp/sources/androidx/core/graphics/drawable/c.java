package androidx.core.graphics.drawable;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0003H\b¨\u0006\u0005"}, d2 = {"", "Landroid/graphics/drawable/ColorDrawable;", "a", "Landroid/graphics/Color;", "b", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class c {
    @NotNull
    public static final ColorDrawable a(@ColorInt int i10) {
        return new ColorDrawable(i10);
    }

    @RequiresApi(26)
    @NotNull
    @SuppressLint({"ClassVerificationFailure"})
    public static final ColorDrawable b(@NotNull Color color) {
        f0.p(color, "<this>");
        return new ColorDrawable(color.toArgb());
    }
}
