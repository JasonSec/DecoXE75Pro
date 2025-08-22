package kotlinx.coroutines.rx2;

import gm.p;
import io.reactivex.c;
import io.reactivex.e;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

public final /* synthetic */ class a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f92980a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f92981b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f92982c;

    public /* synthetic */ a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar) {
        this.f92980a = coroutineScope;
        this.f92981b = coroutineContext;
        this.f92982c = pVar;
    }

    public final void a(c cVar) {
        RxCompletableKt.m92rxCompletableInternal$lambda1(this.f92980a, this.f92981b, this.f92982c, cVar);
    }
}
