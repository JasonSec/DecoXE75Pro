package kotlinx.coroutines.rx2;

import gm.p;
import io.reactivex.b0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"", "T", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "kotlinx.coroutines.rx2.RxConvertKt$asObservable$1$job$1", f = "RxConvert.kt", i = {0}, l = {114}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class RxConvertKt$asObservable$1$job$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ b0<Object> $emitter;
    final /* synthetic */ Flow<Object> $this_asObservable;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxConvertKt$asObservable$1$job$1(Flow<Object> flow, b0<Object> b0Var, c<? super RxConvertKt$asObservable$1$job$1> cVar) {
        super(2, cVar);
        this.$this_asObservable = flow;
        this.$emitter = b0Var;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        RxConvertKt$asObservable$1$job$1 rxConvertKt$asObservable$1$job$1 = new RxConvertKt$asObservable$1$job$1(this.$this_asObservable, this.$emitter, cVar);
        rxConvertKt$asObservable$1$job$1.L$0 = obj;
        return rxConvertKt$asObservable$1$job$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((RxConvertKt$asObservable$1$job$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th2;
        CoroutineScope coroutineScope;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            try {
                Flow<Object> flow = this.$this_asObservable;
                final b0<Object> b0Var = this.$emitter;
                AnonymousClass1 r32 = new FlowCollector() {
                    @Nullable
                    public final Object emit(@NotNull T t10, @NotNull c<? super d1> cVar) {
                        b0Var.onNext(t10);
                        return d1.f92397a;
                    }
                };
                this.L$0 = coroutineScope2;
                this.label = 1;
                if (flow.collect(r32, this) == h10) {
                    return h10;
                }
                coroutineScope = coroutineScope2;
            } catch (Throwable th3) {
                Throwable th4 = th3;
                coroutineScope = coroutineScope2;
                th2 = th4;
                if (th2 instanceof CancellationException) {
                    this.$emitter.onComplete();
                } else if (!this.$emitter.a(th2)) {
                    RxCancellableKt.handleUndeliverableException(th2, coroutineScope.getCoroutineContext());
                }
                return d1.f92397a;
            }
        } else if (i10 == 1) {
            coroutineScope = (CoroutineScope) this.L$0;
            try {
                d0.n(obj);
            } catch (Throwable th5) {
                th2 = th5;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$emitter.onComplete();
        return d1.f92397a;
    }
}
