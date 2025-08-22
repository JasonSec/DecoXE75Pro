package androidx.activity;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.graphics.Rect;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(26)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Landroidx/activity/e;", "", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "hint", "Lkotlin/d1;", "a", "<init>", "()V", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f102a = new e();

    private e() {
    }

    public final void a(@NotNull Activity activity, @NotNull Rect rect) {
        f0.p(activity, "activity");
        f0.p(rect, "hint");
        activity.setPictureInPictureParams(new PictureInPictureParams.Builder().setSourceRectHint(rect).build());
    }
}
