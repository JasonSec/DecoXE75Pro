package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;
import java.util.NoSuchElementException;

abstract class BaseMpscLinkedArrayQueue<E> extends BaseMpscLinkedArrayQueueColdProducerFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    /* access modifiers changed from: private */
    public static final Object BUFFER_CONSUMED = new Object();
    private static final int CONTINUE_TO_P_INDEX_CAS = 0;
    /* access modifiers changed from: private */
    public static final Object JUMP = new Object();
    private static final int QUEUE_FULL = 2;
    private static final int QUEUE_RESIZE = 3;
    private static final int RETRY = 1;

    private static class WeakIterator<E> implements Iterator<E> {
        private E[] currentBuffer;
        private int mask;
        private E nextElement = getNext();
        private long nextIndex;
        private final long pIndex;

        WeakIterator(E[] eArr, long j10, long j11) {
            this.pIndex = j11 >> 1;
            this.nextIndex = j10 >> 1;
            setBuffer(eArr);
        }

        private E getNext() {
            while (true) {
                long j10 = this.nextIndex;
                if (j10 >= this.pIndex) {
                    break;
                }
                this.nextIndex = 1 + j10;
                E lvRefElement = UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j10, (long) this.mask));
                if (lvRefElement != null) {
                    if (lvRefElement == BaseMpscLinkedArrayQueue.JUMP) {
                        Object lvRefElement2 = UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcRefElementOffset((long) (this.mask + 1)));
                        if (lvRefElement2 == BaseMpscLinkedArrayQueue.BUFFER_CONSUMED || lvRefElement2 == null) {
                            break;
                        }
                        setBuffer((Object[]) lvRefElement2);
                        E lvRefElement3 = UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j10, (long) this.mask));
                        if (lvRefElement3 != null) {
                            return lvRefElement3;
                        }
                    } else {
                        return lvRefElement;
                    }
                }
            }
            return null;
        }

        private void setBuffer(E[] eArr) {
            this.currentBuffer = eArr;
            this.mask = LinkedArrayQueueUtil.length(eArr) - 2;
        }

        public boolean hasNext() {
            return this.nextElement != null;
        }

        public E next() {
            E e10 = this.nextElement;
            if (e10 != null) {
                this.nextElement = getNext();
                return e10;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public BaseMpscLinkedArrayQueue(int i10) {
        RangeUtil.checkGreaterThanOrEqual(i10, 2, "initialCapacity");
        int roundToPowerOfTwo = Pow2.roundToPowerOfTwo(i10);
        long j10 = (long) ((roundToPowerOfTwo - 1) << 1);
        E[] allocateRefArray = UnsafeRefArrayAccess.allocateRefArray(roundToPowerOfTwo + 1);
        this.producerBuffer = allocateRefArray;
        this.producerMask = j10;
        this.consumerBuffer = allocateRefArray;
        this.consumerMask = j10;
        soProducerLimit(j10);
    }

    private E newBufferPeek(E[] eArr, long j10) {
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(j10, this.consumerMask));
        if (lvRefElement != null) {
            return lvRefElement;
        }
        throw new IllegalStateException("new buffer must have at least one element");
    }

    private E newBufferPoll(E[] eArr, long j10) {
        long modifiedCalcCircularRefElementOffset = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(j10, this.consumerMask);
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
        if (lvRefElement != null) {
            UnsafeRefArrayAccess.soRefElement(eArr, modifiedCalcCircularRefElementOffset, null);
            soConsumerIndex(j10 + 2);
            return lvRefElement;
        }
        throw new IllegalStateException("new buffer must have at least one element");
    }

    private static long nextArrayOffset(long j10) {
        return LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(j10 + 2, Long.MAX_VALUE);
    }

    private E[] nextBuffer(E[] eArr, long j10) {
        long nextArrayOffset = nextArrayOffset(j10);
        E[] eArr2 = (Object[]) UnsafeRefArrayAccess.lvRefElement(eArr, nextArrayOffset);
        this.consumerBuffer = eArr2;
        this.consumerMask = (long) ((LinkedArrayQueueUtil.length(eArr2) - 2) << 1);
        UnsafeRefArrayAccess.soRefElement(eArr, nextArrayOffset, BUFFER_CONSUMED);
        return eArr2;
    }

    private int offerSlowPath(long j10, long j11, long j12) {
        long lvConsumerIndex = lvConsumerIndex();
        long currentBufferCapacity = getCurrentBufferCapacity(j10) + lvConsumerIndex;
        if (currentBufferCapacity > j11) {
            return !casProducerLimit(j12, currentBufferCapacity) ? 1 : 0;
        }
        if (availableInQueue(j11, lvConsumerIndex) <= 0) {
            return 2;
        }
        return casProducerIndex(j11, 1 + j11) ? 3 : 1;
    }

    private void resize(long j10, E[] eArr, long j11, E e10, MessagePassingQueue.Supplier<E> supplier) {
        int nextBufferSize = getNextBufferSize(eArr);
        try {
            E[] allocateRefArray = UnsafeRefArrayAccess.allocateRefArray(nextBufferSize);
            this.producerBuffer = allocateRefArray;
            long j12 = (long) ((nextBufferSize - 2) << 1);
            this.producerMask = j12;
            long modifiedCalcCircularRefElementOffset = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(j11, j10);
            long modifiedCalcCircularRefElementOffset2 = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(j11, j12);
            if (e10 == null) {
                e10 = supplier.get();
            }
            UnsafeRefArrayAccess.soRefElement(allocateRefArray, modifiedCalcCircularRefElementOffset2, e10);
            UnsafeRefArrayAccess.soRefElement(eArr, nextArrayOffset(j10), allocateRefArray);
            long availableInQueue = availableInQueue(j11, lvConsumerIndex());
            RangeUtil.checkPositive(availableInQueue, "availableInQueue");
            soProducerLimit(Math.min(j12, availableInQueue) + j11);
            soProducerIndex(j11 + 2);
            UnsafeRefArrayAccess.soRefElement(eArr, modifiedCalcCircularRefElementOffset, JUMP);
        } catch (OutOfMemoryError e11) {
            soProducerIndex(j11);
            throw e11;
        }
    }

    /* access modifiers changed from: protected */
    public abstract long availableInQueue(long j10, long j11);

    public abstract int capacity();

    public long currentConsumerIndex() {
        return lvConsumerIndex() / 2;
    }

    public long currentProducerIndex() {
        return lvProducerIndex() / 2;
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return drain(consumer, capacity());
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer, int i10) {
        return MessagePassingQueueUtil.drain(this, consumer, i10);
    }

    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.drain(this, consumer, waitStrategy, exitCondition);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        int capacity = capacity();
        long j10 = 0;
        do {
            int fill = fill(supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH);
            if (fill == 0) {
                return (int) j10;
            }
            j10 += (long) fill;
        } while (j10 <= ((long) capacity));
        return (int) j10;
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        long j10;
        int i11 = i10;
        if (supplier == null) {
            throw new IllegalArgumentException("supplier is null");
        } else if (i11 >= 0) {
            if (i11 == 0) {
                return 0;
            }
            while (true) {
                long lvProducerLimit = lvProducerLimit();
                long lvProducerIndex = lvProducerIndex();
                if ((lvProducerIndex & 1) != 1) {
                    long j11 = this.producerMask;
                    E[] eArr = this.producerBuffer;
                    long min = Math.min(lvProducerLimit, (((long) i11) * 2) + lvProducerIndex);
                    if (lvProducerIndex >= lvProducerLimit) {
                        long j12 = min;
                        int offerSlowPath = offerSlowPath(j11, lvProducerIndex, lvProducerLimit);
                        if (!(offerSlowPath == 0 || offerSlowPath == 1)) {
                            if (offerSlowPath == 2) {
                                return 0;
                            }
                            if (offerSlowPath != 3) {
                                j10 = j12;
                            } else {
                                resize(j11, eArr, lvProducerIndex, (Object) null, supplier);
                                return 1;
                            }
                        }
                    } else {
                        j10 = min;
                    }
                    if (casProducerIndex(lvProducerIndex, j10)) {
                        int i12 = (int) ((j10 - lvProducerIndex) / 2);
                        for (int i13 = 0; i13 < i12; i13++) {
                            UnsafeRefArrayAccess.soRefElement(eArr, LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset((((long) i13) * 2) + lvProducerIndex, j11), supplier.get());
                        }
                        return i12;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("limit is negative:" + i11);
        }
    }

    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.fill(this, supplier, waitStrategy, exitCondition);
    }

    /* access modifiers changed from: protected */
    public abstract long getCurrentBufferCapacity(long j10);

    /* access modifiers changed from: protected */
    public abstract int getNextBufferSize(E[] eArr);

    public boolean isEmpty() {
        return (lvConsumerIndex() - lvProducerIndex()) / 2 == 0;
    }

    public Iterator<E> iterator() {
        return new WeakIterator(this.consumerBuffer, lvConsumerIndex(), lvProducerIndex());
    }

    public boolean offer(E e10) {
        e10.getClass();
        while (true) {
            long lvProducerLimit = lvProducerLimit();
            long lvProducerIndex = lvProducerIndex();
            if ((lvProducerIndex & 1) != 1) {
                long j10 = this.producerMask;
                E[] eArr = this.producerBuffer;
                if (lvProducerLimit <= lvProducerIndex) {
                    int offerSlowPath = offerSlowPath(j10, lvProducerIndex, lvProducerLimit);
                    if (offerSlowPath == 1) {
                        continue;
                    } else if (offerSlowPath == 2) {
                        return false;
                    } else {
                        if (offerSlowPath == 3) {
                            resize(j10, eArr, lvProducerIndex, e10, (MessagePassingQueue.Supplier) null);
                            return true;
                        }
                    }
                }
                if (casProducerIndex(lvProducerIndex, 2 + lvProducerIndex)) {
                    UnsafeRefArrayAccess.soRefElement(eArr, LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(lvProducerIndex, j10), e10);
                    return true;
                }
                E e11 = e10;
            }
        }
    }

    public E peek() {
        E[] eArr = this.consumerBuffer;
        long lpConsumerIndex = lpConsumerIndex();
        long j10 = this.consumerMask;
        long modifiedCalcCircularRefElementOffset = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(lpConsumerIndex, j10);
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
        if (lvRefElement == null) {
            if ((lpConsumerIndex - lvProducerIndex()) / 2 == 0) {
                return null;
            }
            do {
                lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
            } while (lvRefElement == null);
        }
        return lvRefElement == JUMP ? newBufferPeek(nextBuffer(eArr, j10), lpConsumerIndex) : lvRefElement;
    }

    public E poll() {
        E[] eArr = this.consumerBuffer;
        long lpConsumerIndex = lpConsumerIndex();
        long j10 = this.consumerMask;
        long modifiedCalcCircularRefElementOffset = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(lpConsumerIndex, j10);
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
        if (lvRefElement == null) {
            if ((lpConsumerIndex - lvProducerIndex()) / 2 == 0) {
                return null;
            }
            do {
                lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
            } while (lvRefElement == null);
        }
        if (lvRefElement == JUMP) {
            return newBufferPoll(nextBuffer(eArr, j10), lpConsumerIndex);
        }
        UnsafeRefArrayAccess.soRefElement(eArr, modifiedCalcCircularRefElementOffset, null);
        soConsumerIndex(lpConsumerIndex + 2);
        return lvRefElement;
    }

    public boolean relaxedOffer(E e10) {
        return offer(e10);
    }

    public E relaxedPeek() {
        E[] eArr = this.consumerBuffer;
        long lpConsumerIndex = lpConsumerIndex();
        long j10 = this.consumerMask;
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(lpConsumerIndex, j10));
        return lvRefElement == JUMP ? newBufferPeek(nextBuffer(eArr, j10), lpConsumerIndex) : lvRefElement;
    }

    public E relaxedPoll() {
        E[] eArr = this.consumerBuffer;
        long lpConsumerIndex = lpConsumerIndex();
        long j10 = this.consumerMask;
        long modifiedCalcCircularRefElementOffset = LinkedArrayQueueUtil.modifiedCalcCircularRefElementOffset(lpConsumerIndex, j10);
        E lvRefElement = UnsafeRefArrayAccess.lvRefElement(eArr, modifiedCalcCircularRefElementOffset);
        if (lvRefElement == null) {
            return null;
        }
        if (lvRefElement == JUMP) {
            return newBufferPoll(nextBuffer(eArr, j10), lpConsumerIndex);
        }
        UnsafeRefArrayAccess.soRefElement(eArr, modifiedCalcCircularRefElementOffset, null);
        soConsumerIndex(lpConsumerIndex + 2);
        return lvRefElement;
    }

    public int size() {
        return IndexedQueueSizeUtil.size(this, 2);
    }

    public String toString() {
        return getClass().getName();
    }
}
