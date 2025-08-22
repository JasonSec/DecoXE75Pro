package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\b¨\u0006\u0004"}, d2 = {"T", "Lkotlin/coroutines/c;", "completion", "probeCoroutineCreated", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class ProbesSupportKt {
    @NotNull
    public static final <T> c<T> probeCoroutineCreated(@NotNull c<? super T> cVar) {
        return e.a(cVar);
    }
}
