package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.scheduling.Task;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H ¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0016\u001a\u00020\u000bJ\u001a\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tR\u0016\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "", "takeState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "takeState", "takenState", "", "cause", "Lkotlin/d1;", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "state", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "getExceptionalResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "getExceptionalResult", "run", "exception", "finallyException", "handleFatalException", "", "resumeMode", "I", "Lkotlin/coroutines/c;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/c;", "delegate", "<init>", "(I)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class DispatchedTask<T> extends Task {
    @JvmField
    public int resumeMode;

    public DispatchedTask(int i10) {
        this.resumeMode = i10;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th2) {
    }

    @NotNull
    public abstract c<T> getDelegate$kotlinx_coroutines_core();

    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object obj) {
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        if (completedExceptionally != null) {
            return completedExceptionally.cause;
        }
        return null;
    }

    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object obj) {
        return obj;
    }

    public final void handleFatalException(@Nullable Throwable th2, @Nullable Throwable th3) {
        if (th2 != null || th3 != null) {
            if (!(th2 == null || th3 == null)) {
                j.a(th2, th3);
            }
            if (th2 == null) {
                th2 = th3;
            }
            f0.m(th2);
            CoroutineExceptionHandlerKt.handleCoroutineException(getDelegate$kotlinx_coroutines_core().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007c, code lost:
        if (r4.clearThreadContext() != false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a5, code lost:
        if (r4.clearThreadContext() != false) goto L_0x00a7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            kotlinx.coroutines.scheduling.TaskContext r0 = r10.taskContext
            kotlin.coroutines.c r1 = r10.getDelegate$kotlinx_coroutines_core()     // Catch:{ all -> 0x00ab }
            kotlinx.coroutines.internal.DispatchedContinuation r1 = (kotlinx.coroutines.internal.DispatchedContinuation) r1     // Catch:{ all -> 0x00ab }
            kotlin.coroutines.c<T> r2 = r1.continuation     // Catch:{ all -> 0x00ab }
            java.lang.Object r1 = r1.countOrElement     // Catch:{ all -> 0x00ab }
            kotlin.coroutines.CoroutineContext r3 = r2.getContext()     // Catch:{ all -> 0x00ab }
            java.lang.Object r1 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r3, r1)     // Catch:{ all -> 0x00ab }
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.internal.ThreadContextKt.NO_THREAD_ELEMENTS     // Catch:{ all -> 0x00ab }
            r5 = 0
            if (r1 == r4) goto L_0x001e
            kotlinx.coroutines.UndispatchedCoroutine r4 = kotlinx.coroutines.CoroutineContextKt.updateUndispatchedCompletion(r2, r3, r1)     // Catch:{ all -> 0x00ab }
            goto L_0x001f
        L_0x001e:
            r4 = r5
        L_0x001f:
            kotlin.coroutines.CoroutineContext r6 = r2.getContext()     // Catch:{ all -> 0x009e }
            java.lang.Object r7 = r10.takeState$kotlinx_coroutines_core()     // Catch:{ all -> 0x009e }
            java.lang.Throwable r8 = r10.getExceptionalResult$kotlinx_coroutines_core(r7)     // Catch:{ all -> 0x009e }
            if (r8 != 0) goto L_0x003e
            int r9 = r10.resumeMode     // Catch:{ all -> 0x009e }
            boolean r9 = kotlinx.coroutines.DispatchedTaskKt.isCancellableMode(r9)     // Catch:{ all -> 0x009e }
            if (r9 == 0) goto L_0x003e
            kotlinx.coroutines.Job$Key r9 = kotlinx.coroutines.Job.Key     // Catch:{ all -> 0x009e }
            kotlin.coroutines.CoroutineContext$a r6 = r6.get(r9)     // Catch:{ all -> 0x009e }
            kotlinx.coroutines.Job r6 = (kotlinx.coroutines.Job) r6     // Catch:{ all -> 0x009e }
            goto L_0x003f
        L_0x003e:
            r6 = r5
        L_0x003f:
            if (r6 == 0) goto L_0x005c
            boolean r9 = r6.isActive()     // Catch:{ all -> 0x009e }
            if (r9 != 0) goto L_0x005c
            java.util.concurrent.CancellationException r6 = r6.getCancellationException()     // Catch:{ all -> 0x009e }
            r10.cancelCompletedResult$kotlinx_coroutines_core(r7, r6)     // Catch:{ all -> 0x009e }
            kotlin.Result$a r7 = kotlin.Result.Companion     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = kotlin.d0.a(r6)     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = kotlin.Result.m3constructorimpl(r6)     // Catch:{ all -> 0x009e }
        L_0x0058:
            r2.resumeWith(r6)     // Catch:{ all -> 0x009e }
            goto L_0x0074
        L_0x005c:
            if (r8 == 0) goto L_0x0069
            kotlin.Result$a r6 = kotlin.Result.Companion     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = kotlin.d0.a(r8)     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = kotlin.Result.m3constructorimpl(r6)     // Catch:{ all -> 0x009e }
            goto L_0x0058
        L_0x0069:
            kotlin.Result$a r6 = kotlin.Result.Companion     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = r10.getSuccessfulResult$kotlinx_coroutines_core(r7)     // Catch:{ all -> 0x009e }
            java.lang.Object r6 = kotlin.Result.m3constructorimpl(r6)     // Catch:{ all -> 0x009e }
            goto L_0x0058
        L_0x0074:
            kotlin.d1 r2 = kotlin.d1.f92397a     // Catch:{ all -> 0x009e }
            if (r4 == 0) goto L_0x007e
            boolean r4 = r4.clearThreadContext()     // Catch:{ all -> 0x00ab }
            if (r4 == 0) goto L_0x0081
        L_0x007e:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r3, r1)     // Catch:{ all -> 0x00ab }
        L_0x0081:
            kotlin.Result$a r1 = kotlin.Result.Companion     // Catch:{ all -> 0x008b }
            r0.afterTask()     // Catch:{ all -> 0x008b }
            java.lang.Object r0 = kotlin.Result.m3constructorimpl(r2)     // Catch:{ all -> 0x008b }
            goto L_0x0096
        L_0x008b:
            r0 = move-exception
            kotlin.Result$a r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.d0.a(r0)
            java.lang.Object r0 = kotlin.Result.m3constructorimpl(r0)
        L_0x0096:
            java.lang.Throwable r0 = kotlin.Result.m6exceptionOrNullimpl(r0)
            r10.handleFatalException(r5, r0)
            goto L_0x00ca
        L_0x009e:
            r2 = move-exception
            if (r4 == 0) goto L_0x00a7
            boolean r4 = r4.clearThreadContext()     // Catch:{ all -> 0x00ab }
            if (r4 == 0) goto L_0x00aa
        L_0x00a7:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r3, r1)     // Catch:{ all -> 0x00ab }
        L_0x00aa:
            throw r2     // Catch:{ all -> 0x00ab }
        L_0x00ab:
            r1 = move-exception
            kotlin.Result$a r2 = kotlin.Result.Companion     // Catch:{ all -> 0x00b8 }
            r0.afterTask()     // Catch:{ all -> 0x00b8 }
            kotlin.d1 r0 = kotlin.d1.f92397a     // Catch:{ all -> 0x00b8 }
            java.lang.Object r0 = kotlin.Result.m3constructorimpl(r0)     // Catch:{ all -> 0x00b8 }
            goto L_0x00c3
        L_0x00b8:
            r0 = move-exception
            kotlin.Result$a r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.d0.a(r0)
            java.lang.Object r0 = kotlin.Result.m3constructorimpl(r0)
        L_0x00c3:
            java.lang.Throwable r0 = kotlin.Result.m6exceptionOrNullimpl(r0)
            r10.handleFatalException(r1, r0)
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DispatchedTask.run():void");
    }

    @Nullable
    public abstract Object takeState$kotlinx_coroutines_core();
}
