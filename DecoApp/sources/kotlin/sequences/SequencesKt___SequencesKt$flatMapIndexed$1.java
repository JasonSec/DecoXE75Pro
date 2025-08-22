package kotlin.sequences;

import gm.l;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$1 extends FunctionReferenceImpl implements l<Iterable<? extends R>, Iterator<? extends R>> {

    /* renamed from: a  reason: collision with root package name */
    public static final SequencesKt___SequencesKt$flatMapIndexed$1 f92745a = new SequencesKt___SequencesKt$flatMapIndexed$1();

    SequencesKt___SequencesKt$flatMapIndexed$1() {
        super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @NotNull
    /* renamed from: i */
    public final Iterator<R> invoke(@NotNull Iterable<? extends R> iterable) {
        f0.p(iterable, "p0");
        return iterable.iterator();
    }
}
