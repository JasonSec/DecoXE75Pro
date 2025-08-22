package pk;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import qk.b;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001c\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u0006H&¨\u0006\r"}, d2 = {"Lpk/c;", "", "", "errorMsg", "Lkotlin/d1;", "c", "", "Lqk/b;", "downloadProgressMap", "a", "Lpk/d;", "updateResultMap", "b", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public interface c {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class a {
        public static void a(@NotNull c cVar, @NotNull Map<String, b> map) {
            f0.p(map, "downloadProgressMap");
        }
    }

    void a(@NotNull Map<String, b> map);

    void b(@NotNull Map<String, d> map);

    void c(@NotNull String str);
}
