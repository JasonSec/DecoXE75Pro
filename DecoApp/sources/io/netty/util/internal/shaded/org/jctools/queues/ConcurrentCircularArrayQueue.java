package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.queues.IndexedQueueSizeUtil;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;
import java.util.NoSuchElementException;

abstract class ConcurrentCircularArrayQueue<E> extends ConcurrentCircularArrayQueueL0Pad<E> implements MessagePassingQueue<E>, IndexedQueueSizeUtil.IndexedQueue, QueueProgressIndicators, b {
    protected final E[] buffer;
    protected final long mask;

    private static class WeakIterator<E> implements Iterator<E> {
        private final E[] buffer;
        private final long mask;
        private E nextElement = getNext();
        private long nextIndex;
        private final long pIndex;

        WeakIterator(long j10, long j11, long j12, E[] eArr) {
            this.nextIndex = j10;
            this.pIndex = j11;
            this.mask = j12;
            this.buffer = eArr;
        }

        private E getNext() {
            E lvRefElement;
            do {
                long j10 = this.nextIndex;
                if (j10 >= this.pIndex) {
                    return null;
                }
                this.nextIndex = 1 + j10;
                lvRefElement = UnsafeRefArrayAccess.lvRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j10, this.mask));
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

    ConcurrentCircularArrayQueue(int i10) {
        int roundToPowerOfTwo = Pow2.roundToPowerOfTwo(i10);
        this.mask = (long) (roundToPowerOfTwo - 1);
        this.buffer = UnsafeRefArrayAccess.allocateRefArray(roundToPowerOfTwo);
    }

    public int capacity() {
        return (int) (this.mask + 1);
    }

    public void clear() {
        do {
        } while (poll() != null);
    }

    public long currentConsumerIndex() {
        return lvConsumerIndex();
    }

    public long currentProducerIndex() {
        return lvProducerIndex();
    }

    public boolean isEmpty() {
        return IndexedQueueSizeUtil.isEmpty(this);
    }

    public Iterator<E> iterator() {
        return new WeakIterator(lvConsumerIndex(), lvProducerIndex(), this.mask, this.buffer);
    }

    public int size() {
        return IndexedQueueSizeUtil.size(this, 1);
    }

    public String toString() {
        return getClass().getName();
    }
}
