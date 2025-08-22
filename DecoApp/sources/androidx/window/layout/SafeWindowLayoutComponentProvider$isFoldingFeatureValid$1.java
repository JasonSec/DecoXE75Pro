package androidx.window.layout;

import android.graphics.Rect;
import gm.a;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1 extends Lambda implements a<Boolean> {
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1(ClassLoader classLoader) {
        super(0);
        this.$classLoader = classLoader;
    }

    @NotNull
    public final Boolean invoke() {
        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = SafeWindowLayoutComponentProvider.f15369a;
        Class d10 = safeWindowLayoutComponentProvider.l(this.$classLoader);
        boolean z10 = false;
        Method method = d10.getMethod("getBounds", new Class[0]);
        Method method2 = d10.getMethod("getType", new Class[0]);
        Method method3 = d10.getMethod("getState", new Class[0]);
        f0.o(method, "getBoundsMethod");
        if (safeWindowLayoutComponentProvider.k(method, n0.d(Rect.class)) && safeWindowLayoutComponentProvider.o(method)) {
            f0.o(method2, "getTypeMethod");
            Class cls = Integer.TYPE;
            if (safeWindowLayoutComponentProvider.k(method2, n0.d(cls)) && safeWindowLayoutComponentProvider.o(method2)) {
                f0.o(method3, "getStateMethod");
                if (safeWindowLayoutComponentProvider.k(method3, n0.d(cls)) && safeWindowLayoutComponentProvider.o(method3)) {
                    z10 = true;
                }
            }
        }
        return Boolean.valueOf(z10);
    }
}
