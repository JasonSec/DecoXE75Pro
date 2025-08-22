package kotlinx.coroutines.rx2;

import gm.l;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.plugins.a;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\u0013\u0010\u0005\u001a\u00020\u0003*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0004\u001a\n\u0010\u0006\u001a\u00020\u0000*\u00020\u0001\u001aQ\u0010\u0013\u001a\u00020\u0012*\u00020\u00072\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2,\u0010\u0011\u001a(\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r\u0012\b\u0012\u00060\bj\u0002`\t0\rH\u0002ø\u0001\u0000*8\b\u0002\u0010\u0014\"\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lio/reactivex/h0;", "Lkotlinx/coroutines/CoroutineDispatcher;", "asCoroutineDispatcher", "Lkotlinx/coroutines/rx2/SchedulerCoroutineDispatcher;", "(Lio/reactivex/h0;)Lkotlinx/coroutines/rx2/SchedulerCoroutineDispatcher;", "asCoroutineDispatcher0", "asScheduler", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "delayMillis", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "", "adaptForScheduling", "Lio/reactivex/disposables/b;", "scheduleTask", "Task", "kotlinx-coroutines-rx2"}, k = 2, mv = {1, 6, 0})
public final class RxSchedulerKt {
    @NotNull
    public static final CoroutineDispatcher asCoroutineDispatcher(@NotNull h0 h0Var) {
        return h0Var instanceof DispatcherScheduler ? ((DispatcherScheduler) h0Var).dispatcher : new SchedulerCoroutineDispatcher(h0Var);
    }

    @NotNull
    public static final h0 asScheduler(@NotNull CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher instanceof SchedulerCoroutineDispatcher ? ((SchedulerCoroutineDispatcher) coroutineDispatcher).getScheduler() : new DispatcherScheduler(coroutineDispatcher);
    }

    /* access modifiers changed from: private */
    public static final b scheduleTask(CoroutineScope coroutineScope, Runnable runnable, long j10, l<? super l<? super c<? super d1>, ? extends Object>, ? extends Runnable> lVar) {
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b f10 = io.reactivex.disposables.c.f(new e(objectRef));
        Runnable runnable2 = (Runnable) lVar.invoke(new RxSchedulerKt$scheduleTask$toSchedule$1(f10, coroutineContext, a.b0(runnable)));
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            return io.reactivex.disposables.c.a();
        }
        if (j10 <= 0) {
            runnable2.run();
        } else {
            objectRef.element = DelayKt.getDelay(coroutineContext).invokeOnTimeout(j10, runnable2, coroutineContext);
        }
        return f10;
    }

    /* access modifiers changed from: private */
    /* renamed from: scheduleTask$lambda-0  reason: not valid java name */
    public static final void m97scheduleTask$lambda0(Ref.ObjectRef objectRef) {
        DisposableHandle disposableHandle = (DisposableHandle) objectRef.element;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: kotlin.coroutines.CoroutineContext} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object scheduleTask$task(io.reactivex.disposables.b r4, kotlin.coroutines.CoroutineContext r5, java.lang.Runnable r6, kotlin.coroutines.c<? super kotlin.d1> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1 r0 = (kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1 r0 = new kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            kotlin.d0.n(r7)     // Catch:{ all -> 0x0053 }
            goto L_0x0057
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            kotlin.d0.n(r7)
            boolean r4 = r4.isDisposed()
            if (r4 == 0) goto L_0x0042
            kotlin.d1 r4 = kotlin.d1.f92397a
            return r4
        L_0x0042:
            kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$2 r4 = new kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$2     // Catch:{ all -> 0x0053 }
            r4.<init>(r6)     // Catch:{ all -> 0x0053 }
            r0.L$0 = r5     // Catch:{ all -> 0x0053 }
            r0.label = r3     // Catch:{ all -> 0x0053 }
            r6 = 0
            java.lang.Object r4 = kotlinx.coroutines.InterruptibleKt.runInterruptible$default(r6, r4, r0, r3, r6)     // Catch:{ all -> 0x0053 }
            if (r4 != r1) goto L_0x0057
            return r1
        L_0x0053:
            r4 = move-exception
            kotlinx.coroutines.rx2.RxCancellableKt.handleUndeliverableException(r4, r5)
        L_0x0057:
            kotlin.d1 r4 = kotlin.d1.f92397a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.RxSchedulerKt.scheduleTask$task(io.reactivex.disposables.b, kotlin.coroutines.CoroutineContext, java.lang.Runnable, kotlin.coroutines.c):java.lang.Object");
    }
}
