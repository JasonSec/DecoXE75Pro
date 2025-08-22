package kotlinx.coroutines.rx2;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.rx2.DispatcherScheduler;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00060\u0005j\u0002`\u00062\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "", "task", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "invoke", "(Lgm/l;)Ljava/lang/Runnable;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class DispatcherScheduler$DispatcherWorker$schedule$1 extends Lambda implements l<l<? super c<? super d1>, ? extends Object>, Runnable> {
    final /* synthetic */ DispatcherScheduler.DispatcherWorker this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DispatcherScheduler$DispatcherWorker$schedule$1(DispatcherScheduler.DispatcherWorker dispatcherWorker) {
        super(1);
        this.this$0 = dispatcherWorker;
    }

    @NotNull
    public final Runnable invoke(@NotNull l<? super c<? super d1>, ? extends Object> lVar) {
        return new DispatcherScheduler$DispatcherWorker$schedule$1$invoke$$inlined$Runnable$1(this.this$0, lVar);
    }
}
