package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\u001a?\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\b\u0010\b\u001a\u00020\u0005H\u0007\u001a\u001a\u0010\n\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0007¨\u0006\u000b"}, d2 = {"", "Lkotlin/Pair;", "", "", "pairs", "Landroid/os/PersistableBundle;", "b", "([Lkotlin/Pair;)Landroid/os/PersistableBundle;", "a", "", "c", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class z {
    @RequiresApi(21)
    @NotNull
    public static final PersistableBundle a() {
        return x.a(0);
    }

    @RequiresApi(21)
    @NotNull
    public static final PersistableBundle b(@NotNull Pair<String, ? extends Object>... pairArr) {
        f0.p(pairArr, "pairs");
        PersistableBundle a10 = x.a(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            x.b(a10, pair.component1(), pair.component2());
        }
        return a10;
    }

    @RequiresApi(21)
    @NotNull
    public static final PersistableBundle c(@NotNull Map<String, ? extends Object> map) {
        f0.p(map, "<this>");
        PersistableBundle a10 = x.a(map.size());
        for (Map.Entry next : map.entrySet()) {
            x.b(a10, (String) next.getKey(), next.getValue());
        }
        return a10;
    }
}
