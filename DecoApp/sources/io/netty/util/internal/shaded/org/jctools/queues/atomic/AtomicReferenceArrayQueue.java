package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators;
import io.netty.util.internal.shaded.org.jctools.queues.b;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

public abstract class AtomicReferenceArrayQueue<E> extends AbstractQueue<E> implements IndexedQueueSizeUtil.IndexedQueue, QueueProgressIndicators, MessagePassingQueue<E>, b {
    protected final AtomicReferenceArray<E> buffer;
    protected final int mask;

    private static class WeakIterator<E> implements Iterator<E> {
        private final AtomicReferenceArray<E> buffer;
        private final int mask;
        private E nextElement = getNext();
        private long nextIndex;
        private final long pIndex;

        WeakIterator(long j10, long j11, int i10, AtomicReferenceArray<E> atomicReferenceArray) {
            this.nextIndex = j10;
            this.pIndex = j11;
            this.mask = i10;
            this.buffer = atomicReferenceArray;
        }

        private E getNext() {
            E lvRefElement;
            int i10 = this.mask;
            AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
            do {
                long j10 = this.nextIndex;
                if (j10 >= this.pIndex) {
                    return null;
                }
                this.nextIndex = 1 + j10;
                lvRefElement = AtomicQueueUtil.lvRefElement(atomicReferenceArray, AtomicQueueUtil.calcCircularRefElementOffset(j10, (long) i10));
            } while (lvRefElement == null);
            return lvRefElement;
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

    public AtomicReferenceArrayQueue(int i10) {
        int roundToPowerOfTwo = Pow2.roundToPowerOfTwo(i10);
        this.mask = roundToPowerOfTwo - 1;
        this.buffer = new AtomicReferenceArray<>(roundToPowerOfTwo);
    }

    public final int capacity() {
        return this.mask + 1;
    }

    public void clear() {
        do {
        } while (poll() != null);
    }

    public final long currentConsumerIndex() {
        return lvConsumerIndex();
    }

    public final long currentProducerIndex() {
        return lvProducerIndex();
    }

    public final boolean isEmpty() {
        return IndexedQueueSizeUtil.isEmpty(this);
    }

    public final Iterator<E> iterator() {
        return new WeakIterator(lvConsumerIndex(), lvProducerIndex(), this.mask, this.buffer);
    }

    public final int size() {
        return IndexedQueueSizeUtil.size(this, 1);
    }

    public String toString() {
        return getClass().getName();
    }
}
