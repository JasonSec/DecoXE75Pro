package kotlinx.coroutines.reactive;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.p;
import org.reactivestreams.q;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B-\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0014\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00148\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/reactive/FlowSubscription;", "T", "Lorg/reactivestreams/q;", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/d1;", "Lkotlin/coroutines/c;", "createInitialContinuation", "()Lkotlin/coroutines/c;", "flowProcessing", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "consumeFlow", "cancel", "()V", "", "n", "request", "(J)V", "Lkotlinx/coroutines/flow/Flow;", "flow", "Lkotlinx/coroutines/flow/Flow;", "Lorg/reactivestreams/p;", "subscriber", "Lorg/reactivestreams/p;", "", "cancellationRequested", "Z", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lorg/reactivestreams/p;Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 6, 0})
@InternalCoroutinesApi
public final class FlowSubscription<T> extends AbstractCoroutine<d1> implements q {
    static final /* synthetic */ AtomicReferenceFieldUpdater producer$FU;
    static final /* synthetic */ AtomicLongFieldUpdater requested$FU;
    private volatile boolean cancellationRequested;
    @NotNull
    @JvmField
    public final Flow<T> flow;
    @NotNull
    volatile /* synthetic */ Object producer = createInitialContinuation();
    @NotNull
    volatile /* synthetic */ long requested = 0;
    @NotNull
    @JvmField
    public final p<? super T> subscriber;

    static {
        Class<FlowSubscription> cls = FlowSubscription.class;
        requested$FU = AtomicLongFieldUpdater.newUpdater(cls, "requested");
        producer$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "producer");
    }

    public FlowSubscription(@NotNull Flow<? extends T> flow2, @NotNull p<? super T> pVar, @NotNull CoroutineContext coroutineContext) {
        super(coroutineContext, false, true);
        this.flow = flow2;
        this.subscriber = pVar;
    }

    /* access modifiers changed from: private */
    public final Object consumeFlow(c<? super d1> cVar) {
        Object collect = this.flow.collect(new FlowSubscription$consumeFlow$2(this), cVar);
        return collect == b.h() ? collect : d1.f92397a;
    }

    private final c<d1> createInitialContinuation() {
        return new FlowSubscription$createInitialContinuation$$inlined$Continuation$1(getCoroutineContext(), this);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object flowProcessing(kotlin.coroutines.c<? super kotlin.d1> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.reactive.FlowSubscription$flowProcessing$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            kotlinx.coroutines.reactive.FlowSubscription$flowProcessing$1 r0 = (kotlinx.coroutines.reactive.FlowSubscription$flowProcessing$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.reactive.FlowSubscription$flowProcessing$1 r0 = new kotlinx.coroutines.reactive.FlowSubscription$flowProcessing$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.reactive.FlowSubscription r0 = (kotlinx.coroutines.reactive.FlowSubscription) r0
            kotlin.d0.n(r5)     // Catch:{ all -> 0x002d }
            goto L_0x0046
        L_0x002d:
            r5 = move-exception
            goto L_0x0059
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0037:
            kotlin.d0.n(r5)
            r0.L$0 = r4     // Catch:{ all -> 0x0057 }
            r0.label = r3     // Catch:{ all -> 0x0057 }
            java.lang.Object r5 = r4.consumeFlow(r0)     // Catch:{ all -> 0x0057 }
            if (r5 != r1) goto L_0x0045
            return r1
        L_0x0045:
            r0 = r4
        L_0x0046:
            org.reactivestreams.p<? super T> r5 = r0.subscriber     // Catch:{ all -> 0x004c }
            r5.onComplete()     // Catch:{ all -> 0x004c }
            goto L_0x0054
        L_0x004c:
            r5 = move-exception
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            kotlinx.coroutines.CoroutineExceptionHandlerKt.handleCoroutineException(r0, r5)
        L_0x0054:
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        L_0x0057:
            r5 = move-exception
            r0 = r4
        L_0x0059:
            boolean r1 = r0.cancellationRequested
            if (r1 == 0) goto L_0x0069
            boolean r1 = r0.isActive()
            if (r1 != 0) goto L_0x0069
            java.util.concurrent.CancellationException r1 = r0.getCancellationException()
            if (r5 == r1) goto L_0x007a
        L_0x0069:
            org.reactivestreams.p<? super T> r1 = r0.subscriber     // Catch:{ all -> 0x006f }
            r1.onError(r5)     // Catch:{ all -> 0x006f }
            goto L_0x007a
        L_0x006f:
            r1 = move-exception
            kotlin.j.a(r5, r1)
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            kotlinx.coroutines.CoroutineExceptionHandlerKt.handleCoroutineException(r0, r5)
        L_0x007a:
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.FlowSubscription.flowProcessing(kotlin.coroutines.c):java.lang.Object");
    }

    public void cancel() {
        this.cancellationRequested = true;
        cancel((CancellationException) null);
    }

    public void request(long j10) {
        long j11;
        long j12;
        c cVar;
        if (j10 > 0) {
            do {
                j11 = this.requested;
                j12 = j11 + j10;
                if (j12 <= 0) {
                    j12 = Long.MAX_VALUE;
                }
            } while (!requested$FU.compareAndSet(this, j11, j12));
            if (j11 <= 0) {
                do {
                    cVar = (c) producer$FU.getAndSet(this, (Object) null);
                } while (cVar == null);
                Result.a aVar = Result.Companion;
                cVar.resumeWith(Result.m3constructorimpl(d1.f92397a));
            }
        }
    }
}
