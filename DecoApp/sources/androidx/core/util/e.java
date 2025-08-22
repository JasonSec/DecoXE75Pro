package androidx.core.util;

import androidx.annotation.RequiresApi;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(24)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¨\u0006\u0004"}, d2 = {"T", "Lkotlin/coroutines/c;", "Ljava/util/function/Consumer;", "a", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @RequiresApi(24)
    @NotNull
    public static final <T> Consumer<T> a(@NotNull c<? super T> cVar) {
        f0.p(cVar, "<this>");
        return new ContinuationConsumer(cVar);
    }
}
