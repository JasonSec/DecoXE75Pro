package rb;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.wan.b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lrb/a;", "Lrb/d;", "", "progress", "", "progressText", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a implements d {
    @NotNull
    public String a(float f10, @NotNull String str) {
        f0.p(str, "progressText");
        s0 s0Var = s0.f92571a;
        String format = String.format("%s%s%d%s%d", Arrays.copyOf(new Object[]{str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, Integer.valueOf((int) (f10 * ((float) 2))), b.K, 2}, 5));
        f0.o(format, "format(format, *args)");
        return format;
    }
}
