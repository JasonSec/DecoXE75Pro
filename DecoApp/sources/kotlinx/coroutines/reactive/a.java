package kotlinx.coroutines.reactive;

import gm.p;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import org.reactivestreams.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CoroutineScope f92975a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f92976b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f92977c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ p f92978d;

    public /* synthetic */ a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar, p pVar2) {
        this.f92975a = coroutineScope;
        this.f92976b = coroutineContext;
        this.f92977c = pVar;
        this.f92978d = pVar2;
    }

    public final void subscribe(org.reactivestreams.p pVar) {
        PublishKt.m90publishInternal$lambda1(this.f92975a, this.f92976b, this.f92977c, this.f92978d, pVar);
    }
}
