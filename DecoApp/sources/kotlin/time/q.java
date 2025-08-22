package kotlin.time;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"Lkotlin/time/o;", "other", "Lkotlin/time/d;", "b", "(Lkotlin/time/o;Lkotlin/time/o;)J", "", "a", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class q {
    @SinceKotlin(version = "1.3")
    @Deprecated(level = DeprecationLevel.ERROR, message = "Comparing one TimeMark to another is not a well defined operation because these time marks could have been obtained from the different time sources.")
    @InlineOnly
    @ExperimentalTime
    private static final int a(o oVar, o oVar2) {
        f0.p(oVar, "<this>");
        f0.p(oVar2, "other");
        throw new Error("Operation is disallowed.");
    }

    @SinceKotlin(version = "1.3")
    @Deprecated(level = DeprecationLevel.ERROR, message = "Subtracting one TimeMark from another is not a well defined operation because these time marks could have been obtained from the different time sources.")
    @InlineOnly
    @ExperimentalTime
    private static final long b(o oVar, o oVar2) {
        f0.p(oVar, "<this>");
        f0.p(oVar2, "other");
        throw new Error("Operation is disallowed.");
    }
}
