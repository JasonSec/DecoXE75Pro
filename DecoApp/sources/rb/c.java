package rb;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lrb/c;", "Lrb/d;", "", "progress", "", "progressText", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class c implements d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f51886a = new a((u) null);

    /* renamed from: b  reason: collision with root package name */
    public static final int f51887b = 100;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lrb/c$a;", "", "", "ONE_HUNDRED", "I", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @NotNull
    public String a(float f10, @NotNull String str) {
        f0.p(str, "progressText");
        s0 s0Var = s0.f92571a;
        String format = String.format("%s%s%d%%", Arrays.copyOf(new Object[]{str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, Integer.valueOf((int) (f10 * ((float) 100)))}, 3));
        f0.o(format, "format(format, *args)");
        return format;
    }
}
