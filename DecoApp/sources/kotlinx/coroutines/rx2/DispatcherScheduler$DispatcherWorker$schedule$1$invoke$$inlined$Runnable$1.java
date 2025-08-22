package kotlinx.coroutines.rx2;

import gm.l;
import kotlin.Metadata;
import kotlinx.coroutines.rx2.DispatcherScheduler;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/d1;", "run", "()V", "kotlinx/coroutines/RunnableKt$Runnable$1", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class DispatcherScheduler$DispatcherWorker$schedule$1$invoke$$inlined$Runnable$1 implements Runnable {
    final /* synthetic */ l $task$inlined;
    final /* synthetic */ DispatcherScheduler.DispatcherWorker this$0;

    public DispatcherScheduler$DispatcherWorker$schedule$1$invoke$$inlined$Runnable$1(DispatcherScheduler.DispatcherWorker dispatcherWorker, l lVar) {
        this.this$0 = dispatcherWorker;
        this.$task$inlined = lVar;
    }

    public final void run() {
        this.this$0.blockChannel.m57trySendJP2dKIU(this.$task$inlined);
    }
}
