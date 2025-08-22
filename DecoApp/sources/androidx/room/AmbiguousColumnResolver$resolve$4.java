package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/room/AmbiguousColumnResolver$a;", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class AmbiguousColumnResolver$resolve$4 extends Lambda implements l<List<? extends AmbiguousColumnResolver.a>, d1> {
    final /* synthetic */ Ref.ObjectRef<AmbiguousColumnResolver.c> $bestSolution;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AmbiguousColumnResolver$resolve$4(Ref.ObjectRef<AmbiguousColumnResolver.c> objectRef) {
        super(1);
        this.$bestSolution = objectRef;
    }

    public final void a(@NotNull List<AmbiguousColumnResolver.a> list) {
        f0.p(list, "it");
        T a10 = AmbiguousColumnResolver.c.f13770d.a(list);
        if (a10.compareTo((AmbiguousColumnResolver.c) this.$bestSolution.element) < 0) {
            this.$bestSolution.element = a10;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
