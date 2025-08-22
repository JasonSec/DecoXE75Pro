package androidx.core.view;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.tplink.lib.networktoolsbox.common.utils.h;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(16)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Landroidx/core/view/c;", "", "Landroid/view/View;", "view", "Ljava/lang/Runnable;", "action", "", "delayInMillis", "Lkotlin/d1;", "a", "<init>", "()V", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f9783a = new c();

    private c() {
    }

    @JvmStatic
    @DoNotInline
    public static final void a(@NotNull View view, @NotNull Runnable runnable, long j10) {
        f0.p(view, "view");
        f0.p(runnable, h.f54092e);
        view.postOnAnimationDelayed(runnable, j10);
    }
}
