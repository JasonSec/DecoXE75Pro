package kotlinx.coroutines.rx2;

import kotlinx.coroutines.CancellableContinuation;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f92996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SchedulerCoroutineDispatcher f92997b;

    public /* synthetic */ h(CancellableContinuation cancellableContinuation, SchedulerCoroutineDispatcher schedulerCoroutineDispatcher) {
        this.f92996a = cancellableContinuation;
        this.f92997b = schedulerCoroutineDispatcher;
    }

    public final void run() {
        SchedulerCoroutineDispatcher.m100scheduleResumeAfterDelay$lambda1(this.f92996a, this.f92997b);
    }
}
