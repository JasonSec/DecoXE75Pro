package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;

abstract class MpmcArrayQueueProducerIndexField<E> extends MpmcArrayQueueL1Pad<E> {
    private static final long P_INDEX_OFFSET = UnsafeAccess.fieldOffset(MpmcArrayQueueProducerIndexField.class, "producerIndex");
    private volatile long producerIndex;

    MpmcArrayQueueProducerIndexField(int i10) {
        super(i10);
    }

    /* access modifiers changed from: package-private */
    public final boolean casProducerIndex(long j10, long j11) {
        return UnsafeAccess.UNSAFE.compareAndSwapLong(this, P_INDEX_OFFSET, j10, j11);
    }

    public final long lvProducerIndex() {
        return this.producerIndex;
    }
}
