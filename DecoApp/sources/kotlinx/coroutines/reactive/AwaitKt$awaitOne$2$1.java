package kotlinx.coroutines.reactive;

import gm.a;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.p;
import org.reactivestreams.q;

@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"kotlinx/coroutines/reactive/AwaitKt$awaitOne$2$1", "Lorg/reactivestreams/p;", "", "signalName", "", "tryEnterTerminalState", "Lkotlin/Function0;", "Lkotlin/d1;", "block", "withSubscriptionLock", "Lorg/reactivestreams/q;", "sub", "onSubscribe", "t", "onNext", "(Ljava/lang/Object;)V", "onComplete", "", "e", "onError", "subscription", "Lorg/reactivestreams/q;", "value", "Ljava/lang/Object;", "seenValue", "Z", "inTerminalState", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 6, 0})
public final class AwaitKt$awaitOne$2$1 implements p<T> {
    final /* synthetic */ CancellableContinuation<T> $cont;
    final /* synthetic */ T $default;
    final /* synthetic */ Mode $mode;
    private boolean inTerminalState;
    private boolean seenValue;
    @Nullable
    private q subscription;
    @Nullable
    private T value;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            iArr[Mode.FIRST.ordinal()] = 1;
            iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
            iArr[Mode.LAST.ordinal()] = 3;
            iArr[Mode.SINGLE.ordinal()] = 4;
            iArr[Mode.SINGLE_OR_DEFAULT.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    AwaitKt$awaitOne$2$1(CancellableContinuation<? super T> cancellableContinuation, Mode mode, T t10) {
        this.$cont = cancellableContinuation;
        this.$mode = mode;
        this.$default = t10;
    }

    private final boolean tryEnterTerminalState(String str) {
        if (this.inTerminalState) {
            AwaitKt.gotSignalInTerminalStateException(this.$cont.getContext(), str);
            return false;
        }
        this.inTerminalState = true;
        return true;
    }

    /* access modifiers changed from: private */
    public final synchronized void withSubscriptionLock(a<d1> aVar) {
        aVar.invoke();
    }

    public void onComplete() {
        T t10;
        CancellableContinuation<T> cancellableContinuation;
        if (tryEnterTerminalState("onComplete")) {
            if (this.seenValue) {
                Mode mode = this.$mode;
                if (mode != Mode.FIRST_OR_DEFAULT && mode != Mode.FIRST && this.$cont.isActive()) {
                    CancellableContinuation<T> cancellableContinuation2 = this.$cont;
                    Result.a aVar = Result.Companion;
                    cancellableContinuation2.resumeWith(Result.m3constructorimpl(this.value));
                    return;
                }
                return;
            }
            Mode mode2 = this.$mode;
            if (mode2 == Mode.FIRST_OR_DEFAULT || mode2 == Mode.SINGLE_OR_DEFAULT) {
                cancellableContinuation = this.$cont;
                Result.a aVar2 = Result.Companion;
                t10 = this.$default;
            } else if (this.$cont.isActive()) {
                cancellableContinuation = this.$cont;
                Result.a aVar3 = Result.Companion;
                t10 = d0.a(new NoSuchElementException("No value received via onNext for " + this.$mode));
            } else {
                return;
            }
            cancellableContinuation.resumeWith(Result.m3constructorimpl(t10));
        }
    }

    public void onError(@NotNull Throwable th2) {
        if (tryEnterTerminalState("onError")) {
            CancellableContinuation<T> cancellableContinuation = this.$cont;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
        }
    }

    public void onNext(T t10) {
        q qVar = this.subscription;
        CancellableContinuation<T> cancellableContinuation = this.$cont;
        if (qVar == null) {
            CoroutineExceptionHandlerKt.handleCoroutineException(cancellableContinuation.getContext(), new IllegalStateException("'onNext' was called before 'onSubscribe'"));
        } else if (this.inTerminalState) {
            AwaitKt.gotSignalInTerminalStateException(cancellableContinuation.getContext(), "onNext");
        } else {
            int i10 = WhenMappings.$EnumSwitchMapping$0[this.$mode.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (this.seenValue) {
                    AwaitKt.moreThanOneValueProvidedException(this.$cont.getContext(), this.$mode);
                    return;
                }
                this.seenValue = true;
                withSubscriptionLock(new AwaitKt$awaitOne$2$1$onNext$1(qVar));
                CancellableContinuation<T> cancellableContinuation2 = this.$cont;
                Result.a aVar = Result.Companion;
                cancellableContinuation2.resumeWith(Result.m3constructorimpl(t10));
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                Mode mode = this.$mode;
                if ((mode == Mode.SINGLE || mode == Mode.SINGLE_OR_DEFAULT) && this.seenValue) {
                    withSubscriptionLock(new AwaitKt$awaitOne$2$1$onNext$2(qVar));
                    if (this.$cont.isActive()) {
                        CancellableContinuation<T> cancellableContinuation3 = this.$cont;
                        Result.a aVar2 = Result.Companion;
                        cancellableContinuation3.resumeWith(Result.m3constructorimpl(d0.a(new IllegalArgumentException("More than one onNext value for " + this.$mode))));
                        return;
                    }
                    return;
                }
                this.value = t10;
                this.seenValue = true;
            }
        }
    }

    public void onSubscribe(@NotNull q qVar) {
        a awaitKt$awaitOne$2$1$onSubscribe$3;
        if (this.subscription != null) {
            awaitKt$awaitOne$2$1$onSubscribe$3 = new AwaitKt$awaitOne$2$1$onSubscribe$1(qVar);
        } else {
            this.subscription = qVar;
            this.$cont.invokeOnCancellation(new AwaitKt$awaitOne$2$1$onSubscribe$2(this, qVar));
            awaitKt$awaitOne$2$1$onSubscribe$3 = new AwaitKt$awaitOne$2$1$onSubscribe$3(qVar, this.$mode);
        }
        withSubscriptionLock(awaitKt$awaitOne$2$1$onSubscribe$3);
    }
}
