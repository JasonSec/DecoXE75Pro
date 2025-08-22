package kc;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0004\u001a\u0012\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Landroid/content/Context;", "", "value", "b", "", "a", "d", "c", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final int a(@NotNull Context context, float f10) {
        f0.p(context, "<this>");
        return (int) (f10 * context.getResources().getDisplayMetrics().density);
    }

    public static final int b(@NotNull Context context, int i10) {
        f0.p(context, "<this>");
        return (int) (((float) i10) * context.getResources().getDisplayMetrics().density);
    }

    public static final int c(@NotNull Context context, float f10) {
        f0.p(context, "<this>");
        return (int) (f10 * context.getResources().getDisplayMetrics().scaledDensity);
    }

    public static final int d(@NotNull Context context, int i10) {
        f0.p(context, "<this>");
        return (int) (((float) i10) * context.getResources().getDisplayMetrics().scaledDensity);
    }
}
