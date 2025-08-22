package kotlinx.coroutines.reactive;

import gm.p;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.o;

@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\u001aW\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012/\b\u0001\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aw\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u00032-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a]\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\u00020\r2\b\b\u0002\u0010\u0002\u001a\u00020\u00012/\b\u0001\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016\"&\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/c;", "Lkotlin/d1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lorg/reactivestreams/o;", "publish", "(Lkotlin/coroutines/CoroutineContext;Lgm/p;)Lorg/reactivestreams/o;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "exceptionOnCancelHandler", "publishInternal", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lgm/p;Lgm/p;)Lorg/reactivestreams/o;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lgm/p;)Lorg/reactivestreams/o;", "", "CLOSED", "J", "SIGNALLED", "DEFAULT_HANDLER", "Lgm/p;", "kotlinx-coroutines-reactive"}, k = 2, mv = {1, 6, 0})
public final class PublishKt {
    private static final long CLOSED = -1;
    @NotNull
    private static final p<Throwable, CoroutineContext, d1> DEFAULT_HANDLER = PublishKt$DEFAULT_HANDLER$1.INSTANCE;
    private static final long SIGNALLED = -2;

    @NotNull
    public static final <T> o<T> publish(@NotNull CoroutineContext coroutineContext, @NotNull @BuilderInference p<? super ProducerScope<? super T>, ? super c<? super d1>, ? extends Object> pVar) {
        if (coroutineContext.get(Job.Key) == null) {
            return publishInternal(GlobalScope.INSTANCE, coroutineContext, DEFAULT_HANDLER, pVar);
        }
        throw new IllegalArgumentException(("Publisher context cannot contain job in it.Its lifecycle should be managed via subscription. Had " + coroutineContext).toString());
    }

    public static /* synthetic */ o publish$default(CoroutineContext coroutineContext, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return publish(coroutineContext, pVar);
    }

    public static /* synthetic */ o publish$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return publishInternal(coroutineScope, coroutineContext, DEFAULT_HANDLER, pVar);
    }

    @NotNull
    @InternalCoroutinesApi
    public static final <T> o<T> publishInternal(@NotNull CoroutineScope coroutineScope, @NotNull CoroutineContext coroutineContext, @NotNull p<? super Throwable, ? super CoroutineContext, d1> pVar, @NotNull p<? super ProducerScope<? super T>, ? super c<? super d1>, ? extends Object> pVar2) {
        return new a(coroutineScope, coroutineContext, pVar, pVar2);
    }

    /* access modifiers changed from: private */
    /* renamed from: publishInternal$lambda-1  reason: not valid java name */
    public static final void m90publishInternal$lambda1(CoroutineScope coroutineScope, CoroutineContext coroutineContext, p pVar, p pVar2, org.reactivestreams.p pVar3) {
        if (pVar3 != null) {
            PublisherCoroutine publisherCoroutine = new PublisherCoroutine(CoroutineContextKt.newCoroutineContext(coroutineScope, coroutineContext), pVar3, pVar);
            pVar3.onSubscribe(publisherCoroutine);
            publisherCoroutine.start(CoroutineStart.DEFAULT, publisherCoroutine, pVar2);
            return;
        }
        throw new NullPointerException("Subscriber cannot be null");
    }
}
