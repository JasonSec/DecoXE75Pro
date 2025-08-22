package androidx.activity.result;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0002¨\u0006\u0005"}, d2 = {"Landroidx/activity/result/ActivityResult;", "", "a", "Landroid/content/Intent;", "b", "activity-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    public static final int a(@NotNull ActivityResult activityResult) {
        f0.p(activityResult, "<this>");
        return activityResult.c();
    }

    @Nullable
    public static final Intent b(@NotNull ActivityResult activityResult) {
        f0.p(activityResult, "<this>");
        return activityResult.b();
    }
}
