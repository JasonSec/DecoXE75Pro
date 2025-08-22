package kotlinx.coroutines.reactive;

import gm.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.channels.LinkedListChannel;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.p;
import org.reactivestreams.q;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/reactive/SubscriptionChannel;", "T", "Lkotlinx/coroutines/channels/LinkedListChannel;", "Lorg/reactivestreams/p;", "Lkotlin/d1;", "onReceiveEnqueued", "()V", "onReceiveDequeued", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "closed", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lorg/reactivestreams/q;", "s", "onSubscribe", "(Lorg/reactivestreams/q;)V", "t", "onNext", "(Ljava/lang/Object;)V", "onComplete", "", "e", "onError", "(Ljava/lang/Throwable;)V", "", "request", "I", "<init>", "(I)V", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 6, 0})
final class SubscriptionChannel<T> extends LinkedListChannel<T> implements p<T> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _requested$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _subscription$FU;
    @NotNull
    private volatile /* synthetic */ int _requested;
    @NotNull
    private volatile /* synthetic */ Object _subscription;
    private final int request;

    static {
        Class<SubscriptionChannel> cls = SubscriptionChannel.class;
        _subscription$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_subscription");
        _requested$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_requested");
    }

    public SubscriptionChannel(int i10) {
        super((l) null);
        this.request = i10;
        if (i10 >= 0) {
            this._subscription = null;
            this._requested = 0;
            return;
        }
        throw new IllegalArgumentException(("Invalid request size: " + i10).toString());
    }

    public void onClosedIdempotent(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        q qVar = (q) _subscription$FU.getAndSet(this, (Object) null);
        if (qVar != null) {
            qVar.cancel();
        }
    }

    public void onComplete() {
        close((Throwable) null);
    }

    public void onError(@NotNull Throwable th2) {
        close(th2);
    }

    public void onNext(T t10) {
        _requested$FU.decrementAndGet(this);
        m26trySendJP2dKIU(t10);
    }

    public void onReceiveDequeued() {
        _requested$FU.incrementAndGet(this);
    }

    public void onReceiveEnqueued() {
        q qVar;
        int i10;
        while (true) {
            int i11 = this._requested;
            qVar = (q) this._subscription;
            i10 = i11 - 1;
            if (qVar != null && i10 < 0) {
                int i12 = this.request;
                if (i11 == i12 || _requested$FU.compareAndSet(this, i11, i12)) {
                    qVar.request((long) (this.request - i10));
                }
            } else if (_requested$FU.compareAndSet(this, i11, i10)) {
                return;
            }
        }
        qVar.request((long) (this.request - i10));
    }

    public void onSubscribe(@NotNull q qVar) {
        this._subscription = qVar;
        while (!isClosedForSend()) {
            int i10 = this._requested;
            int i11 = this.request;
            if (i10 < i11) {
                if (_requested$FU.compareAndSet(this, i10, i11)) {
                    qVar.request((long) (this.request - i10));
                    return;
                }
            } else {
                return;
            }
        }
        qVar.cancel();
    }
}
