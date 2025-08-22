package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

abstract class MpmcAtomicArrayQueueConsumerIndexField<E> extends MpmcAtomicArrayQueueL2Pad<E> {
    private static final AtomicLongFieldUpdater<MpmcAtomicArrayQueueConsumerIndexField> C_INDEX_UPDATER = AtomicLongFieldUpdater.newUpdater(MpmcAtomicArrayQueueConsumerIndexField.class, "consumerIndex");
    private volatile long consumerIndex;

    MpmcAtomicArrayQueueConsumerIndexField(int i10) {
        super(i10);
    }

    /* access modifiers changed from: package-private */
    public final boolean casConsumerIndex(long j10, long j11) {
        return C_INDEX_UPDATER.compareAndSet(this, j10, j11);
    }

    public final long lvConsumerIndex() {
        return this.consumerIndex;
    }
}
