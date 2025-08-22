package com.tplink.libtpinappmessaging.utils;

import android.app.Activity;
import androidx.window.layout.WindowMetricsCalculator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0000\u001a\n\u0010\u0007\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\b\u001a\u00020\u0005*\u00020\u0000\u001a\u0012\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003¨\u0006\u000b"}, d2 = {"Landroid/app/Activity;", "", "f", "", "d", "", "c", "b", "a", "dp", "e", "libtpinappmessaging_release"}, k = 2, mv = {1, 6, 0})
public final class b {
    public static final int a(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return WindowMetricsCalculator.f15403a.a().c(activity).a().height();
    }

    public static final float b(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return ((float) a(activity)) / activity.getResources().getDisplayMetrics().density;
    }

    public static final int c(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return WindowMetricsCalculator.f15403a.a().c(activity).a().width();
    }

    public static final float d(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return ((float) c(activity)) / activity.getResources().getDisplayMetrics().density;
    }

    public static final int e(@NotNull Activity activity, float f10) {
        f0.p(activity, "<this>");
        return (int) (f10 * activity.getResources().getDisplayMetrics().density);
    }

    public static final boolean f(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        return d(activity) >= 560.0f && b(activity) >= 560.0f;
    }
}
