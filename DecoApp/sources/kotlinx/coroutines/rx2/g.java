package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import kotlinx.coroutines.DisposableHandle;

public final /* synthetic */ class g implements DisposableHandle {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f92995a;

    public /* synthetic */ g(b bVar) {
        this.f92995a = bVar;
    }

    public final void dispose() {
        SchedulerCoroutineDispatcher.m99invokeOnTimeout$lambda2(this.f92995a);
    }
}
