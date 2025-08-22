package kotlinx.coroutines.reactive;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.reactivestreams.q;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class AwaitKt$awaitOne$2$1$onSubscribe$3 extends Lambda implements a<d1> {
    final /* synthetic */ Mode $mode;
    final /* synthetic */ q $sub;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AwaitKt$awaitOne$2$1$onSubscribe$3(q qVar, Mode mode) {
        super(0);
        this.$sub = qVar;
        this.$mode = mode;
    }

    public final void invoke() {
        q qVar = this.$sub;
        Mode mode = this.$mode;
        qVar.request((mode == Mode.FIRST || mode == Mode.FIRST_OR_DEFAULT) ? 1 : Long.MAX_VALUE);
    }
}
