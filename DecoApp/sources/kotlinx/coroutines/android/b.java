package kotlinx.coroutines.android;

import android.view.Choreographer;
import kotlinx.coroutines.CancellableContinuation;

public final /* synthetic */ class b implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation f92968a;

    public /* synthetic */ b(CancellableContinuation cancellableContinuation) {
        this.f92968a = cancellableContinuation;
    }

    public final void doFrame(long j10) {
        HandlerDispatcherKt.m22postFrameCallback$lambda6(this.f92968a, j10);
    }
}
