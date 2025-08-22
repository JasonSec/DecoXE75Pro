package kotlinx.coroutines.rx2;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/d1;", "run", "()V", "kotlinx/coroutines/RunnableKt$Runnable$1", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class DispatcherScheduler$scheduleDirect$1$invoke$$inlined$Runnable$1 implements Runnable {
    final /* synthetic */ l $task$inlined;
    final /* synthetic */ DispatcherScheduler this$0;

    public DispatcherScheduler$scheduleDirect$1$invoke$$inlined$Runnable$1(DispatcherScheduler dispatcherScheduler, l lVar) {
        this.this$0 = dispatcherScheduler;
        this.$task$inlined = lVar;
    }

    public final void run() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, (CoroutineContext) null, (CoroutineStart) null, new DispatcherScheduler$scheduleDirect$1$1$1(this.$task$inlined, (c<? super DispatcherScheduler$scheduleDirect$1$1$1>) null), 3, (Object) null);
    }
}
