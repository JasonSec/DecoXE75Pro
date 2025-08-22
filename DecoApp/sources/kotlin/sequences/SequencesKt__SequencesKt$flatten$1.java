package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/sequences/m;", "it", "", "a", "(Lkotlin/sequences/m;)Ljava/util/Iterator;"}, k = 3, mv = {1, 7, 1})
final class SequencesKt__SequencesKt$flatten$1 extends Lambda implements l<m<? extends T>, Iterator<? extends T>> {

    /* renamed from: a  reason: collision with root package name */
    public static final SequencesKt__SequencesKt$flatten$1 f92731a = new SequencesKt__SequencesKt$flatten$1();

    SequencesKt__SequencesKt$flatten$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Iterator<T> invoke(@NotNull m<? extends T> mVar) {
        f0.p(mVar, "it");
        return mVar.iterator();
    }
}
