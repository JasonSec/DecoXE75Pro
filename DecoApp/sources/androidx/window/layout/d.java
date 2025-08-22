package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(30)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\t"}, d2 = {"Landroidx/window/layout/d;", "", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "a", "b", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f15409a = new d();

    private d() {
    }

    @NotNull
    public final Rect a(@NotNull Activity activity) {
        f0.p(activity, "activity");
        Rect a10 = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        f0.o(a10, "activity.windowManager.currentWindowMetrics.bounds");
        return a10;
    }

    @NotNull
    public final Rect b(@NotNull Activity activity) {
        f0.p(activity, "activity");
        Rect a10 = activity.getWindowManager().getMaximumWindowMetrics().getBounds();
        f0.o(a10, "activity.windowManager.maximumWindowMetrics.bounds");
        return a10;
    }
}
