package kotlinx.coroutines.reactive;

import gm.l;
import gm.p;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.q;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006B7\u0012\u0006\u0010G\u001a\u000207\u0012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004\u0012\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00030%¢\u0006\u0004\bH\u0010IJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00030\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0006\u0010\u001b\u001a\u00028\u0000H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b \u0010!JX\u0010)\u001a\u00020\u0003\"\u0004\b\u0001\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010\u001b\u001a\u00028\u00002(\u0010(\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010&\u0012\u0006\u0012\u0004\u0018\u00010'0%H\u0016ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u0003H\u0014¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0003H\u0016¢\u0006\u0004\b3\u0010\rR\u001a\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000048\bX\u0004¢\u0006\u0006\n\u0004\b5\u00106R&\u00108\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00030%8\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR&\u0010F\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u00068VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006J"}, d2 = {"Lkotlinx/coroutines/reactive/PublisherCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/d1;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lorg/reactivestreams/q;", "Lkotlinx/coroutines/selects/SelectClause2;", "Lkotlinx/coroutines/channels/SendChannel;", "elem", "", "doLockedNext", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "unlockAndCheckCompleted", "()V", "cause", "", "handled", "doLockedSignalCompleted", "(Ljava/lang/Throwable;Z)V", "signalCompleted", "close", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "handler", "", "invokeOnClose", "(Lgm/l;)Ljava/lang/Void;", "element", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySend", "send", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lgm/p;)V", "", "n", "request", "(J)V", "value", "onCompleted", "(Lkotlin/d1;)V", "onCancelled", "cancel", "Lorg/reactivestreams/p;", "subscriber", "Lorg/reactivestreams/p;", "Lkotlin/coroutines/CoroutineContext;", "exceptionOnCancelHandler", "Lgm/p;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cancelled", "Z", "getChannel", "()Lkotlinx/coroutines/channels/SendChannel;", "channel", "isClosedForSend", "()Z", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "parentContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lorg/reactivestreams/p;Lgm/p;)V", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 6, 0})
@InternalCoroutinesApi
public final class PublisherCoroutine<T> extends AbstractCoroutine<d1> implements ProducerScope<T>, q, SelectClause2<T, SendChannel<? super T>> {
    private static final /* synthetic */ AtomicLongFieldUpdater _nRequested$FU = AtomicLongFieldUpdater.newUpdater(PublisherCoroutine.class, "_nRequested");
    @NotNull
    private volatile /* synthetic */ long _nRequested = 0;
    private volatile boolean cancelled;
    @NotNull
    private final p<Throwable, CoroutineContext, d1> exceptionOnCancelHandler;
    /* access modifiers changed from: private */
    @NotNull
    public final Mutex mutex = MutexKt.Mutex(true);
    @NotNull
    private final org.reactivestreams.p<T> subscriber;

    public PublisherCoroutine(@NotNull CoroutineContext coroutineContext, @NotNull org.reactivestreams.p<T> pVar, @NotNull p<? super Throwable, ? super CoroutineContext, d1> pVar2) {
        super(coroutineContext, false, true);
        this.subscriber = pVar;
        this.exceptionOnCancelHandler = pVar2;
    }

    /* access modifiers changed from: private */
    public final Throwable doLockedNext(T t10) {
        if (t10 == null) {
            unlockAndCheckCompleted();
            throw new NullPointerException("Attempted to emit `null` inside a reactive publisher");
        } else if (!isActive()) {
            unlockAndCheckCompleted();
            return getCancellationException();
        } else {
            try {
                this.subscriber.onNext(t10);
                while (true) {
                    long j10 = this._nRequested;
                    if (j10 < 0 || j10 == Long.MAX_VALUE) {
                        break;
                    }
                    long j11 = j10 - 1;
                    if (_nRequested$FU.compareAndSet(this, j10, j11)) {
                        if (j11 == 0) {
                            return null;
                        }
                    }
                }
                unlockAndCheckCompleted();
                return null;
            } catch (Throwable th2) {
                this.cancelled = true;
                boolean close = close(th2);
                unlockAndCheckCompleted();
                if (close) {
                    return th2;
                }
                this.exceptionOnCancelHandler.invoke(th2, getContext());
                return getCancellationException();
            }
        }
    }

    private final void doLockedSignalCompleted(Throwable th2, boolean z10) {
        CoroutineContext context;
        try {
            if (this._nRequested != -2) {
                this._nRequested = -2;
                if (!this.cancelled) {
                    if (th2 == null) {
                        this.subscriber.onComplete();
                    } else {
                        try {
                            this.subscriber.onError(th2);
                        } catch (Throwable th3) {
                            if (th3 != th2) {
                                j.a(th2, th3);
                            }
                            context = getContext();
                            CoroutineExceptionHandlerKt.handleCoroutineException(context, th2);
                            Mutex.DefaultImpls.unlock$default(this.mutex, (Object) null, 1, (Object) null);
                            return;
                        }
                    }
                    Mutex.DefaultImpls.unlock$default(this.mutex, (Object) null, 1, (Object) null);
                    return;
                } else if (th2 != null && !z10) {
                    this.exceptionOnCancelHandler.invoke(th2, getContext());
                }
            }
            Mutex.DefaultImpls.unlock$default(this.mutex, (Object) null, 1, (Object) null);
        } catch (Throwable th4) {
            Mutex.DefaultImpls.unlock$default(this.mutex, (Object) null, 1, (Object) null);
            throw th4;
        }
    }

    private final void signalCompleted(Throwable th2, boolean z10) {
        long j10;
        int i10;
        do {
            j10 = this._nRequested;
            if (j10 != -2) {
                i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
                if (!(i10 >= 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                return;
            }
        } while (!_nRequested$FU.compareAndSet(this, j10, -1));
        if (i10 == 0 || Mutex.DefaultImpls.tryLock$default(this.mutex, (Object) null, 1, (Object) null)) {
            doLockedSignalCompleted(th2, z10);
        }
    }

    private final void unlockAndCheckCompleted() {
        Mutex.DefaultImpls.unlock$default(this.mutex, (Object) null, 1, (Object) null);
        if (isCompleted() && Mutex.DefaultImpls.tryLock$default(this.mutex, (Object) null, 1, (Object) null)) {
            doLockedSignalCompleted(getCompletionCause(), getCompletionCauseHandled());
        }
    }

    public void cancel() {
        this.cancelled = true;
        super.cancel((CancellationException) null);
    }

    public boolean close(@Nullable Throwable th2) {
        return cancelCoroutine(th2);
    }

    @NotNull
    public SendChannel<T> getChannel() {
        return this;
    }

    @NotNull
    public SelectClause2<T, SendChannel<T>> getOnSend() {
        return this;
    }

    @NotNull
    public Void invokeOnClose(@NotNull l<? super Throwable, d1> lVar) {
        throw new UnsupportedOperationException("PublisherCoroutine doesn't support invokeOnClose");
    }

    public boolean isClosedForSend() {
        return !isActive();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(T t10) {
        return ProducerScope.DefaultImpls.offer(this, t10);
    }

    /* access modifiers changed from: protected */
    public void onCancelled(@NotNull Throwable th2, boolean z10) {
        signalCompleted(th2, z10);
    }

    /* access modifiers changed from: protected */
    public void onCompleted(@NotNull d1 d1Var) {
        signalCompleted((Throwable) null, false);
    }

    public <R> void registerSelectClause2(@NotNull SelectInstance<? super R> selectInstance, T t10, @NotNull p<? super SendChannel<? super T>, ? super c<? super R>, ? extends Object> pVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, (CoroutineContext) null, CoroutineStart.UNDISPATCHED, new PublisherCoroutine$registerSelectClause2$1(this, selectInstance, new PublisherCoroutine$registerSelectClause2$clause$1(this, t10, pVar, (c<? super PublisherCoroutine$registerSelectClause2$clause$1>) null), (c<? super PublisherCoroutine$registerSelectClause2$1>) null), 1, (Object) null);
    }

    public void request(long j10) {
        long j11;
        int i10;
        long j12;
        if (j10 <= 0) {
            cancelCoroutine(new IllegalArgumentException("non-positive subscription request " + j10));
            return;
        }
        do {
            j11 = this._nRequested;
            i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
            if (i10 >= 0) {
                long j13 = j11 + j10;
                j12 = (j13 < 0 || j10 == Long.MAX_VALUE) ? Long.MAX_VALUE : j13;
                if (j11 == j12) {
                    return;
                }
            } else {
                return;
            }
        } while (!_nRequested$FU.compareAndSet(this, j11, j12));
        if (i10 == 0) {
            unlockAndCheckCompleted();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object send(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super kotlin.d1> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.reactive.PublisherCoroutine$send$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.reactive.PublisherCoroutine$send$1 r0 = (kotlinx.coroutines.reactive.PublisherCoroutine$send$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.reactive.PublisherCoroutine$send$1 r0 = new kotlinx.coroutines.reactive.PublisherCoroutine$send$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r5 = r0.L$1
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.reactive.PublisherCoroutine r0 = (kotlinx.coroutines.reactive.PublisherCoroutine) r0
            kotlin.d0.n(r6)
            goto L_0x004b
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            kotlin.d0.n(r6)
            kotlinx.coroutines.sync.Mutex r6 = r4.mutex
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            r2 = 0
            java.lang.Object r6 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r6, r2, r0, r3, r2)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r0 = r4
        L_0x004b:
            java.lang.Throwable r5 = r0.doLockedNext(r5)
            if (r5 != 0) goto L_0x0054
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        L_0x0054:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.PublisherCoroutine.send(java.lang.Object, kotlin.coroutines.c):java.lang.Object");
    }

    @NotNull
    /* renamed from: trySend-JP2dKIU  reason: not valid java name */
    public Object m91trySendJP2dKIU(T t10) {
        if (!Mutex.DefaultImpls.tryLock$default(this.mutex, (Object) null, 1, (Object) null)) {
            return ChannelResult.Companion.m49failurePtdJZtk();
        }
        Throwable doLockedNext = doLockedNext(t10);
        return doLockedNext == null ? ChannelResult.Companion.m50successJP2dKIU(d1.f92397a) : ChannelResult.Companion.m48closedJP2dKIU(doLockedNext);
    }
}
