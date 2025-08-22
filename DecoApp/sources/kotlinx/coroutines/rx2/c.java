package kotlinx.coroutines.rx2;

import gm.p;
import io.reactivex.s;
import io.reactivex.u;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

public final /* synthetic */ class c implements u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f92985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f92986b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f92987c;

    public /* synthetic */ c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar) {
        this.f92985a = coroutineScope;
        this.f92986b = coroutineContext;
        this.f92987c = pVar;
    }

    public final void a(s sVar) {
        RxMaybeKt.m94rxMaybeInternal$lambda1(this.f92985a, this.f92986b, this.f92987c, sVar);
    }
}
