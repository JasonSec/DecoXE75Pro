package androidx.camera.core.processing;

import androidx.camera.core.p1;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f4814a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f4815b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p1.a f4816c;

    public /* synthetic */ n(p pVar, CallbackToFutureAdapter.a aVar, p1.a aVar2) {
        this.f4814a = pVar;
        this.f4815b = aVar;
        this.f4816c = aVar2;
    }

    public final void run() {
        this.f4814a.c(this.f4815b, this.f4816c);
    }
}
