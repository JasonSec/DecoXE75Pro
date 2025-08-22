package kotlinx.coroutines.android;

import kotlinx.coroutines.DisposableHandle;

public final /* synthetic */ class a implements DisposableHandle {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerContext f92966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f92967b;

    public /* synthetic */ a(HandlerContext handlerContext, Runnable runnable) {
        this.f92966a = handlerContext;
        this.f92967b = runnable;
    }

    public final void dispose() {
        HandlerContext.m21invokeOnTimeout$lambda3(this.f92966a, this.f92967b);
    }
}
