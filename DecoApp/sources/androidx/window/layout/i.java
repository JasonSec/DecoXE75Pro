package androidx.window.layout;

import android.app.Activity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\u0007J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¨\u0006\f"}, d2 = {"Landroidx/window/layout/i;", "", "", "d", "Landroidx/window/layout/i$a;", "extensionCallback", "Lkotlin/d1;", "a", "Landroid/app/Activity;", "activity", "b", "c", "window_release"}, k = 1, mv = {1, 6, 0})
public interface i {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Landroidx/window/layout/i$a;", "", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/u;", "newLayout", "Lkotlin/d1;", "a", "window_release"}, k = 1, mv = {1, 6, 0})
    public interface a {
        void a(@NotNull Activity activity, @NotNull u uVar);
    }

    void a(@NotNull a aVar);

    void b(@NotNull Activity activity);

    void c(@NotNull Activity activity);

    boolean d();
}
