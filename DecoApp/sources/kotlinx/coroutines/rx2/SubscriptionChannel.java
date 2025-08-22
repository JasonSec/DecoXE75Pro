package kotlinx.coroutines.rx2;

import gm.l;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.channels.LinkedListChannel;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0007¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/rx2/SubscriptionChannel;", "T", "Lkotlinx/coroutines/channels/LinkedListChannel;", "Lio/reactivex/g0;", "Lio/reactivex/t;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "closed", "Lkotlin/d1;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lio/reactivex/disposables/b;", "sub", "onSubscribe", "(Lio/reactivex/disposables/b;)V", "t", "onSuccess", "(Ljava/lang/Object;)V", "onNext", "onComplete", "()V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "<init>", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
final class SubscriptionChannel<T> extends LinkedListChannel<T> implements g0<T>, t<T> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _subscription$FU = AtomicReferenceFieldUpdater.newUpdater(SubscriptionChannel.class, Object.class, "_subscription");
    @NotNull
    private volatile /* synthetic */ Object _subscription = null;

    public SubscriptionChannel() {
        super((l) null);
    }

    public void onClosedIdempotent(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        b bVar = (b) _subscription$FU.getAndSet(this, (Object) null);
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public void onComplete() {
        close((Throwable) null);
    }

    public void onError(@NotNull Throwable th2) {
        close(th2);
    }

    public void onNext(T t10) {
        m26trySendJP2dKIU(t10);
    }

    public void onSubscribe(@NotNull b bVar) {
        this._subscription = bVar;
    }

    public void onSuccess(T t10) {
        m26trySendJP2dKIU(t10);
        close((Throwable) null);
    }
}
