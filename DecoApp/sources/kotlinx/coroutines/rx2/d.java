package kotlinx.coroutines.rx2;

import gm.p;
import io.reactivex.b0;
import io.reactivex.c0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

public final /* synthetic */ class d implements c0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f92988a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f92989b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f92990c;

    public /* synthetic */ d(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar) {
        this.f92988a = coroutineScope;
        this.f92989b = coroutineContext;
        this.f92990c = pVar;
    }

    public final void subscribe(b0 b0Var) {
        RxObservableKt.m96rxObservableInternal$lambda1(this.f92988a, this.f92989b, this.f92990c, b0Var);
    }
}
