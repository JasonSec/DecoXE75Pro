package kotlinx.coroutines.rx2;

import io.reactivex.a;
import io.reactivex.b0;
import io.reactivex.e0;
import io.reactivex.i0;
import io.reactivex.j;
import io.reactivex.q;
import io.reactivex.z;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.reactive.ReactiveFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a&\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0005*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001\u001a(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001\u001a \u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\f\u001a*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u001a*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u001a*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u001a3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0005*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/Job;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lio/reactivex/a;", "asCompletable", "T", "Lkotlinx/coroutines/Deferred;", "Lio/reactivex/q;", "asMaybe", "", "Lio/reactivex/i0;", "asSingle", "Lio/reactivex/e0;", "Lkotlinx/coroutines/flow/Flow;", "asFlow", "Lio/reactivex/z;", "asObservable", "Lio/reactivex/j;", "asFlowable", "Lkotlinx/coroutines/channels/ReceiveChannel;", "from", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;)Lio/reactivex/j;", "_asFlowable", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;)Lio/reactivex/z;", "_asObservable", "kotlinx-coroutines-rx2"}, k = 2, mv = {1, 6, 0})
public final class RxConvertKt {
    @NotNull
    public static final a asCompletable(@NotNull Job job, @NotNull CoroutineContext coroutineContext) {
        return RxCompletableKt.rxCompletable(coroutineContext, new RxConvertKt$asCompletable$1(job, (c<? super RxConvertKt$asCompletable$1>) null));
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull e0<T> e0Var) {
        return FlowKt.callbackFlow(new RxConvertKt$asFlow$1(e0Var, (c<? super RxConvertKt$asFlow$1>) null));
    }

    @NotNull
    public static final <T> j<T> asFlowable(@NotNull Flow<? extends T> flow, @NotNull CoroutineContext coroutineContext) {
        return j.Z2(ReactiveFlowKt.asPublisher(flow, coroutineContext));
    }

    public static /* synthetic */ j asFlowable$default(Flow flow, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return asFlowable(flow, coroutineContext);
    }

    @NotNull
    public static final <T> q<T> asMaybe(@NotNull Deferred<? extends T> deferred, @NotNull CoroutineContext coroutineContext) {
        return RxMaybeKt.rxMaybe(coroutineContext, new RxConvertKt$asMaybe$1(deferred, (c<? super RxConvertKt$asMaybe$1>) null));
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of Flow", replaceWith = @ReplaceWith(expression = "this.consumeAsFlow().asObservable(context)", imports = {"kotlinx.coroutines.flow.consumeAsFlow"}))
    public static final <T> z<T> asObservable(@NotNull ReceiveChannel<? extends T> receiveChannel, @NotNull CoroutineContext coroutineContext) {
        return RxObservableKt.rxObservable(coroutineContext, new RxConvertKt$asObservable$2(receiveChannel, (c<? super RxConvertKt$asObservable$2>) null));
    }

    @NotNull
    public static final <T> z<T> asObservable(@NotNull Flow<? extends T> flow, @NotNull CoroutineContext coroutineContext) {
        return z.create(new b(coroutineContext, flow));
    }

    public static /* synthetic */ z asObservable$default(Flow flow, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return asObservable(flow, coroutineContext);
    }

    /* access modifiers changed from: private */
    /* renamed from: asObservable$lambda-0  reason: not valid java name */
    public static final void m93asObservable$lambda0(CoroutineContext coroutineContext, Flow flow, b0 b0Var) {
        b0Var.b(new RxCancellable(BuildersKt.launch(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(coroutineContext), CoroutineStart.ATOMIC, new RxConvertKt$asObservable$1$job$1(flow, b0Var, (c<? super RxConvertKt$asObservable$1$job$1>) null))));
    }

    @NotNull
    public static final <T> i0<T> asSingle(@NotNull Deferred<? extends T> deferred, @NotNull CoroutineContext coroutineContext) {
        return RxSingleKt.rxSingle(coroutineContext, new RxConvertKt$asSingle$1(deferred, (c<? super RxConvertKt$asSingle$1>) null));
    }
}
