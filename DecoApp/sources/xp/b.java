package xp;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¨\u0006\u0005"}, d2 = {"", "", "a", "b", "c", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class b {
    public static final boolean a(@NotNull String str) {
        f0.q(str, "$this$isFloat");
        return s.J0(str) != null;
    }

    public static final boolean b(@NotNull String str) {
        f0.q(str, "$this$isInt");
        return t.X0(str) != null;
    }

    @NotNull
    public static final String c(@NotNull String str) {
        f0.q(str, "$this$quoted");
        return u.k2(str, "\"", "", false, 4, (Object) null);
    }
}
