package androidx.core.content.res;

import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleableRes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(26)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Landroidx/core/content/res/o;", "", "Landroid/content/res/TypedArray;", "typedArray", "", "index", "Landroid/graphics/Typeface;", "a", "<init>", "()V", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
final class o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o f8822a = new o();

    private o() {
    }

    @JvmStatic
    @NotNull
    @DoNotInline
    public static final Typeface a(@NotNull TypedArray typedArray, @StyleableRes int i10) {
        f0.p(typedArray, "typedArray");
        Typeface a10 = typedArray.getFont(i10);
        f0.m(a10);
        return a10;
    }
}
