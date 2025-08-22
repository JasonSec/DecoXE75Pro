package yb;

import android.content.Context;
import android.util.AttributeSet;
import d3.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a&\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "a", "libtpdesign_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    @NotNull
    public static final Context a(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        f0.p(context, "<this>");
        Context c10 = a.c(context, attributeSet, i10, i11);
        f0.o(c10, "wrap(\n        this, attr…leAttr, defStyleRes\n    )");
        return g.f53357a.f() ? a.f53355a.b(c10, attributeSet, i10, i10) : c10;
    }

    public static /* synthetic */ Context b(Context context, AttributeSet attributeSet, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            attributeSet = null;
        }
        return a(context, attributeSet, i10, i11);
    }
}
