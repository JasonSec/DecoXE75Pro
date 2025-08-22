package kotlinx.coroutines.flow;

import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.time.d;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "emittedItem", "invoke", "(Ljava/lang/Object;)Ljava/lang/Long;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class FlowKt__DelayKt$debounce$3 extends Lambda implements l<T, Long> {
    final /* synthetic */ l<T, d> $timeout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounce$3(l<? super T, d> lVar) {
        super(1);
        this.$timeout = lVar;
    }

    @NotNull
    public final Long invoke(T t10) {
        return Long.valueOf(DelayKt.m17toDelayMillisLRDsOJo(this.$timeout.invoke(t10).A0()));
    }
}
