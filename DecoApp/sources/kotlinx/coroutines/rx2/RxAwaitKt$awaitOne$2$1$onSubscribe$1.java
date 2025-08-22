package kotlinx.coroutines.rx2;

import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class RxAwaitKt$awaitOne$2$1$onSubscribe$1 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ b $sub;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxAwaitKt$awaitOne$2$1$onSubscribe$1(b bVar) {
        super(1);
        this.$sub = bVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@Nullable Throwable th2) {
        this.$sub.dispose();
    }
}
