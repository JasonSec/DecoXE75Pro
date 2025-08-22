package kotlin.sequences;

import java.util.Enumeration;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\b¨\u0006\u0004"}, d2 = {"T", "Ljava/util/Enumeration;", "Lkotlin/sequences/m;", "c", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/sequences/SequencesKt")
class r extends q {
    @InlineOnly
    private static final <T> m<T> c(Enumeration<T> enumeration) {
        f0.p(enumeration, "<this>");
        return SequencesKt__SequencesKt.e(w.d0(enumeration));
    }
}
