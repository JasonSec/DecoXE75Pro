package androidx.core.util;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/c;", "Lkotlin/d1;", "Ljava/lang/Runnable;", "a", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class z {
    @NotNull
    public static final Runnable a(@NotNull c<? super d1> cVar) {
        f0.p(cVar, "<this>");
        return new ContinuationRunnable(cVar);
    }
}
