package androidx.window.layout;

import gm.a;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1 extends Lambda implements a<Boolean> {
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1(ClassLoader classLoader) {
        super(0);
        this.$classLoader = classLoader;
    }

    @NotNull
    public final Boolean invoke() {
        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f15369a;
        boolean z10 = false;
        Method method = safeWindowLayoutComponentProvider.t(this.$classLoader).getMethod("getWindowLayoutComponent", new Class[0]);
        Class h10 = safeWindowLayoutComponentProvider.v(this.$classLoader);
        f0.o(method, "getWindowLayoutComponentMethod");
        if (safeWindowLayoutComponentProvider.o(method)) {
            f0.o(h10, "windowLayoutComponentClass");
            if (safeWindowLayoutComponentProvider.j(method, h10)) {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
