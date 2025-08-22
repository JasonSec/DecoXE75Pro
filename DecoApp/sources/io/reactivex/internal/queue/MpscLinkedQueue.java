package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReference;
import pl.n;

public final class MpscLinkedQueue<T> implements n<T> {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<LinkedQueueNode<T>> f90155a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<LinkedQueueNode<T>> f90156b = new AtomicReference<>();

    static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;

        LinkedQueueNode() {
        }

        LinkedQueueNode(E e10) {
            e(e10);
        }

        public E a() {
            E b10 = b();
            e((Object) null);
            return b10;
        }

        public E b() {
            return this.value;
        }

        public LinkedQueueNode<E> c() {
            return (LinkedQueueNode) get();
        }

        public void d(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public void e(E e10) {
            this.value = e10;
        }
    }

    public MpscLinkedQueue() {
        LinkedQueueNode linkedQueueNode = new LinkedQueueNode();
        e(linkedQueueNode);
        f(linkedQueueNode);
    }

    /* access modifiers changed from: package-private */
    public LinkedQueueNode<T> a() {
        return this.f90156b.get();
    }

    /* access modifiers changed from: package-private */
    public LinkedQueueNode<T> b() {
        return this.f90156b.get();
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear() {
        /*
            r1 = this;
        L_0x0000:
            java.lang.Object r0 = r1.poll()
            if (r0 == 0) goto L_0x000d
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.queue.MpscLinkedQueue.clear():void");
    }

    /* access modifiers changed from: package-private */
    public LinkedQueueNode<T> d() {
        return this.f90155a.get();
    }

    /* access modifiers changed from: package-private */
    public void e(LinkedQueueNode<T> linkedQueueNode) {
        this.f90156b.lazySet(linkedQueueNode);
    }

    /* access modifiers changed from: package-private */
    public LinkedQueueNode<T> f(LinkedQueueNode<T> linkedQueueNode) {
        return this.f90155a.getAndSet(linkedQueueNode);
    }

    public boolean isEmpty() {
        return b() == d();
    }

    public boolean offer(T t10) {
        if (t10 != null) {
            LinkedQueueNode linkedQueueNode = new LinkedQueueNode(t10);
            f(linkedQueueNode).d(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public boolean offer(T t10, T t11) {
        offer(t10);
        offer(t11);
        return true;
    }

    @Nullable
    public T poll() {
        LinkedQueueNode a10 = a();
        LinkedQueueNode c10 = a10.c();
        if (c10 == null) {
            if (a10 == d()) {
                return null;
            }
            do {
                c10 = a10.c();
            } while (c10 == null);
        }
        T a11 = c10.a();
        e(c10);
        return a11;
    }
}
