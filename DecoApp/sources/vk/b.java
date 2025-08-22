package vk;

import com.zyyoona7.wheel.WheelView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lvk/b;", "", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "", "h", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public interface b {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @NotNull
        @Deprecated
        public static String a(@NotNull b bVar, @NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            return b.super.h(wheelView, aVar, i10);
        }
    }

    void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10);

    @NotNull
    String h(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
        f0.p(wheelView, "wheelView");
        f0.p(aVar, "adapter");
        return "";
    }
}
