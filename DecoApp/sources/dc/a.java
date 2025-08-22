package dc;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003J\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003J\u0006\u0010\n\u001a\u00020\u0007R$\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00030\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000eR$\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00030\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u0013"}, d2 = {"Ldc/a;", "T", "", "Lkotlin/Function0;", "block", "", "c", "Lkotlin/d1;", "a", "d", "b", "Ljava/util/concurrent/BlockingQueue;", "Ljava/util/concurrent/BlockingQueue;", "chainBasket", "Z", "flag", "singleBasket", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class a<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private BlockingQueue<gm.a<T>> f65931a = new LinkedBlockingQueue();

    /* renamed from: b  reason: collision with root package name */
    private boolean f65932b = true;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private BlockingQueue<gm.a<T>> f65933c = new LinkedBlockingQueue(1);

    public final void a() {
        gm.a poll = this.f65931a.poll();
        td.a.e("hxw", "链式任务--消费 " + poll);
        if (poll != null) {
            poll.invoke();
        }
        if (poll == null) {
            this.f65932b = true;
        }
    }

    public final void b() {
        td.a.e("hxw", "单任务-消费 " + this.f65933c.poll());
    }

    public final boolean c(@NotNull gm.a<? extends T> aVar) {
        f0.p(aVar, "block");
        boolean offer = this.f65931a.offer(aVar);
        td.a.e("hxw", "链式任务--生产 " + aVar + " 成功? " + offer);
        if (this.f65932b && offer) {
            this.f65932b = false;
            gm.a poll = this.f65931a.poll();
            td.a.e("hxw", "链式任务--队列只有一个元素，立马消费 " + poll);
            if (poll != null) {
                poll.invoke();
            }
        }
        return offer;
    }

    public final boolean d(@NotNull gm.a<? extends T> aVar) {
        f0.p(aVar, "block");
        boolean offer = this.f65933c.offer(aVar);
        td.a.e("hxw", "单任务--生产 " + aVar + ", 成功? " + offer);
        if (offer) {
            gm.a peek = this.f65933c.peek();
            td.a.e("hxw", "单任务--队列有元素，取出元素，但不消费 " + peek);
            if (peek != null) {
                peek.invoke();
            }
        }
        return offer;
    }
}
