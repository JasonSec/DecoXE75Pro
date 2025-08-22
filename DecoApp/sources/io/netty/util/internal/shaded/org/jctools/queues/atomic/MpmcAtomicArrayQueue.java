package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueueUtil;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class MpmcAtomicArrayQueue<E> extends MpmcAtomicArrayQueueL3Pad<E> {
    public static final int MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.mpmc.max.lookahead.step", 4096).intValue();
    private final int lookAheadStep = Math.max(2, Math.min(capacity() / 4, MAX_LOOK_AHEAD_STEP));

    public MpmcAtomicArrayQueue(int i10) {
        super(RangeUtil.checkGreaterThanOrEqual(i10, 2, "capacity"));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002a, code lost:
        r9 = (long) r3;
        r13 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularRefElementOffset(r6, r9);
        r14 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.lpRefElement(r4, r13);
        io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.spRefElement(r4, r13, null);
        io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soLongElement(r2, r8, (r6 + r9) + 1);
        r17.accept(r14);
        r5 = r5 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int drainOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue.Consumer<E> r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.util.concurrent.atomic.AtomicLongArray r2 = r0.sequenceBuffer
            int r3 = r0.mask
            java.util.concurrent.atomic.AtomicReferenceArray<E> r4 = r0.buffer
            r5 = 0
        L_0x000b:
            if (r5 >= r1) goto L_0x0047
        L_0x000d:
            long r6 = r16.lvConsumerIndex()
            int r8 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularLongElementOffset(r6, r3)
            long r9 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.lvLongElement(r2, r8)
            r11 = 1
            long r13 = r6 + r11
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 >= 0) goto L_0x0022
            return r5
        L_0x0022:
            if (r9 > 0) goto L_0x0044
            boolean r9 = r0.casConsumerIndex(r6, r13)
            if (r9 == 0) goto L_0x0044
            long r9 = (long) r3
            int r13 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularRefElementOffset(r6, r9)
            java.lang.Object r14 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.lpRefElement(r4, r13)
            r15 = 0
            io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.spRefElement(r4, r13, r15)
            long r6 = r6 + r9
            long r6 = r6 + r11
            io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soLongElement(r2, r8, r6)
            r6 = r17
            r6.accept(r14)
            int r5 = r5 + 1
            goto L_0x000b
        L_0x0044:
            r6 = r17
            goto L_0x000d
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpmcAtomicArrayQueue.drainOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soRefElement(r2, io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularRefElementOffset(r4, (long) r1), r12.get());
        io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soLongElement(r0, r6, r7);
        r3 = r3 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int fillOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue.Supplier<E> r12, int r13) {
        /*
            r11 = this;
            java.util.concurrent.atomic.AtomicLongArray r0 = r11.sequenceBuffer
            int r1 = r11.mask
            java.util.concurrent.atomic.AtomicReferenceArray<E> r2 = r11.buffer
            r3 = 0
        L_0x0007:
            if (r3 >= r13) goto L_0x0037
        L_0x0009:
            long r4 = r11.lvProducerIndex()
            int r6 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularLongElementOffset(r4, r1)
            long r7 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.lvLongElement(r0, r6)
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x001a
            return r3
        L_0x001a:
            if (r7 > 0) goto L_0x0009
            r7 = 1
            long r7 = r7 + r4
            boolean r9 = r11.casProducerIndex(r4, r7)
            if (r9 == 0) goto L_0x0009
            long r9 = (long) r1
            int r4 = io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.calcCircularRefElementOffset(r4, r9)
            java.lang.Object r5 = r12.get()
            io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soRefElement(r2, r4, r5)
            io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soLongElement(r0, r6, r7)
            int r3 = r3 + 1
            goto L_0x0007
        L_0x0037:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.shaded.org.jctools.queues.atomic.MpmcAtomicArrayQueue.fillOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier, int):int");
    }

    private boolean notAvailable(long j10, int i10, AtomicLongArray atomicLongArray, long j11) {
        return AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(j10, i10)) < j11;
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return MessagePassingQueueUtil.drain(this, consumer);
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer, int i10) {
        MessagePassingQueue.Consumer<E> consumer2 = consumer;
        int i11 = i10;
        if (consumer2 == null) {
            throw new IllegalArgumentException("c is null");
        } else if (i11 < 0) {
            throw new IllegalArgumentException("limit is negative: " + i11);
        } else if (i11 == 0) {
            return 0;
        } else {
            AtomicLongArray atomicLongArray = this.sequenceBuffer;
            int i12 = this.mask;
            AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
            int min = Math.min(this.lookAheadStep, i11);
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i11 - i13;
                int min2 = Math.min(i14, min);
                long lvConsumerIndex = lvConsumerIndex();
                long j10 = 1;
                long j11 = (((long) min2) + lvConsumerIndex) - 1;
                long j12 = j11 + 1;
                int i15 = (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(j11, i12)) > j12 ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(j11, i12)) == j12 ? 0 : -1));
                if (i15 != 0 || !casConsumerIndex(lvConsumerIndex, j12)) {
                    long j13 = lvConsumerIndex;
                    if (i15 < 0) {
                        if (notAvailable(j13, i12, atomicLongArray, j13 + 1)) {
                            return i13;
                        }
                    }
                    return i13 + drainOneByOne(consumer2, i14);
                }
                int i16 = 0;
                while (i16 < min2) {
                    long j14 = ((long) i16) + lvConsumerIndex;
                    int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(j14, i12);
                    long j15 = lvConsumerIndex;
                    long j16 = (long) i12;
                    int i17 = min;
                    int calcCircularRefElementOffset = AtomicQueueUtil.calcCircularRefElementOffset(j14, j16);
                    do {
                    } while (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) != j14 + j10);
                    E lpRefElement = AtomicQueueUtil.lpRefElement(atomicReferenceArray, calcCircularRefElementOffset);
                    AtomicQueueUtil.spRefElement(atomicReferenceArray, calcCircularRefElementOffset, null);
                    AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, j14 + j16 + 1);
                    consumer2.accept(lpRefElement);
                    i16++;
                    int i18 = i10;
                    lvConsumerIndex = j15;
                    min = i17;
                    j10 = 1;
                }
                i13 += min2;
                i11 = i10;
                min = min;
            }
            return i11;
        }
    }

    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.drain(this, consumer, waitStrategy, exitCondition);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        return MessagePassingQueueUtil.fillBounded(this, supplier);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        MpmcAtomicArrayQueue mpmcAtomicArrayQueue = this;
        int i11 = i10;
        if (supplier == null) {
            MpmcAtomicArrayQueue mpmcAtomicArrayQueue2 = mpmcAtomicArrayQueue;
            throw new IllegalArgumentException("supplier is null");
        } else if (i11 < 0) {
            MpmcAtomicArrayQueue mpmcAtomicArrayQueue3 = mpmcAtomicArrayQueue;
            throw new IllegalArgumentException("limit is negative:" + i11);
        } else if (i11 == 0) {
            return 0;
        } else {
            AtomicLongArray atomicLongArray = mpmcAtomicArrayQueue.sequenceBuffer;
            int i12 = mpmcAtomicArrayQueue.mask;
            AtomicReferenceArray<E> atomicReferenceArray = mpmcAtomicArrayQueue.buffer;
            int min = Math.min(mpmcAtomicArrayQueue.lookAheadStep, i11);
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i11 - i13;
                int min2 = Math.min(i14, min);
                long lvProducerIndex = lvProducerIndex();
                long j10 = (((long) min2) + lvProducerIndex) - 1;
                int i15 = (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(j10, i12)) > j10 ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(j10, i12)) == j10 ? 0 : -1));
                if (i15 != 0 || !mpmcAtomicArrayQueue.casProducerIndex(lvProducerIndex, j10 + 1)) {
                    return (i15 >= 0 || !notAvailable(lvProducerIndex, i12, atomicLongArray, lvProducerIndex)) ? i13 + fillOneByOne(supplier, i14) : i13;
                }
                int i16 = 0;
                while (i16 < min2) {
                    long j11 = ((long) i16) + lvProducerIndex;
                    int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(j11, i12);
                    int calcCircularRefElementOffset = AtomicQueueUtil.calcCircularRefElementOffset(j11, (long) i12);
                    do {
                    } while (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) != j11);
                    AtomicQueueUtil.soRefElement(atomicReferenceArray, calcCircularRefElementOffset, supplier.get());
                    AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, j11 + 1);
                    i16++;
                    MessagePassingQueue.Supplier<E> supplier2 = supplier;
                }
                i13 += min2;
                mpmcAtomicArrayQueue = this;
                MessagePassingQueue.Supplier<E> supplier3 = supplier;
            }
            MpmcAtomicArrayQueue mpmcAtomicArrayQueue4 = mpmcAtomicArrayQueue;
            return i11;
        }
    }

    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.fill(this, supplier, waitStrategy, exitCondition);
    }

    public boolean offer(E e10) {
        e10.getClass();
        int i10 = this.mask;
        long j10 = (long) (i10 + 1);
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        long j11 = Long.MIN_VALUE;
        while (true) {
            long lvProducerIndex = lvProducerIndex();
            int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(lvProducerIndex, i10);
            long lvLongElement = AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset);
            if (lvLongElement < lvProducerIndex) {
                long j12 = lvProducerIndex - j10;
                if (j12 >= j11) {
                    j11 = lvConsumerIndex();
                    if (j12 >= j11) {
                        return false;
                    }
                }
                lvLongElement = lvProducerIndex + 1;
            }
            if (lvLongElement <= lvProducerIndex) {
                long j13 = 1 + lvProducerIndex;
                if (casProducerIndex(lvProducerIndex, j13)) {
                    AtomicQueueUtil.spRefElement(this.buffer, AtomicQueueUtil.calcCircularRefElementOffset(lvProducerIndex, (long) i10), e10);
                    AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, j13);
                    return true;
                }
            }
        }
    }

    public E peek() {
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        int i10 = this.mask;
        long j10 = -1;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int i11 = (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10)) > (1 + lvConsumerIndex) ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10)) == (1 + lvConsumerIndex) ? 0 : -1));
            if (i11 < 0) {
                if (lvConsumerIndex >= j10) {
                    j10 = lvProducerIndex();
                    if (lvConsumerIndex == j10) {
                        return null;
                    }
                } else {
                    continue;
                }
            } else if (i11 == 0) {
                E lvRefElement = AtomicQueueUtil.lvRefElement(this.buffer, AtomicQueueUtil.calcCircularRefElementOffset(lvConsumerIndex, (long) i10));
                if (lvConsumerIndex() == lvConsumerIndex) {
                    return lvRefElement;
                }
            } else {
                continue;
            }
        }
    }

    public E poll() {
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        int i10 = this.mask;
        long j10 = -1;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10);
            long lvLongElement = AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset);
            long j11 = lvConsumerIndex + 1;
            if (lvLongElement < j11) {
                if (lvConsumerIndex >= j10) {
                    j10 = lvProducerIndex();
                    if (lvConsumerIndex == j10) {
                        return null;
                    }
                }
                lvLongElement = j11 + 1;
            }
            if (lvLongElement <= j11 && casConsumerIndex(lvConsumerIndex, j11)) {
                long j12 = (long) i10;
                int calcCircularRefElementOffset = AtomicQueueUtil.calcCircularRefElementOffset(lvConsumerIndex, j12);
                E lpRefElement = AtomicQueueUtil.lpRefElement(this.buffer, calcCircularRefElementOffset);
                AtomicQueueUtil.spRefElement(this.buffer, calcCircularRefElementOffset, null);
                AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, lvConsumerIndex + j12 + 1);
                return lpRefElement;
            }
        }
    }

    public boolean relaxedOffer(E e10) {
        e10.getClass();
        int i10 = this.mask;
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        while (true) {
            long lvProducerIndex = lvProducerIndex();
            int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(lvProducerIndex, i10);
            int i11 = (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) > lvProducerIndex ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) == lvProducerIndex ? 0 : -1));
            if (i11 < 0) {
                return false;
            }
            if (i11 <= 0) {
                long j10 = 1 + lvProducerIndex;
                if (casProducerIndex(lvProducerIndex, j10)) {
                    AtomicQueueUtil.spRefElement(this.buffer, AtomicQueueUtil.calcCircularRefElementOffset(lvProducerIndex, (long) i10), e10);
                    AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, j10);
                    return true;
                }
            }
        }
    }

    public E relaxedPeek() {
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        int i10 = this.mask;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int i11 = (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10)) > (1 + lvConsumerIndex) ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10)) == (1 + lvConsumerIndex) ? 0 : -1));
            if (i11 < 0) {
                return null;
            }
            if (i11 == 0) {
                E lvRefElement = AtomicQueueUtil.lvRefElement(this.buffer, AtomicQueueUtil.calcCircularRefElementOffset(lvConsumerIndex, (long) i10));
                if (lvConsumerIndex() == lvConsumerIndex) {
                    return lvRefElement;
                }
            }
        }
    }

    public E relaxedPoll() {
        AtomicLongArray atomicLongArray = this.sequenceBuffer;
        int i10 = this.mask;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int calcCircularLongElementOffset = AtomicQueueUtil.calcCircularLongElementOffset(lvConsumerIndex, i10);
            long j10 = lvConsumerIndex + 1;
            int i11 = (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) > j10 ? 1 : (AtomicQueueUtil.lvLongElement(atomicLongArray, calcCircularLongElementOffset) == j10 ? 0 : -1));
            if (i11 < 0) {
                return null;
            }
            if (i11 <= 0 && casConsumerIndex(lvConsumerIndex, j10)) {
                long j11 = (long) i10;
                int calcCircularRefElementOffset = AtomicQueueUtil.calcCircularRefElementOffset(lvConsumerIndex, j11);
                E lpRefElement = AtomicQueueUtil.lpRefElement(this.buffer, calcCircularRefElementOffset);
                AtomicQueueUtil.spRefElement(this.buffer, calcCircularRefElementOffset, null);
                AtomicQueueUtil.soLongElement(atomicLongArray, calcCircularLongElementOffset, lvConsumerIndex + j11 + 1);
                return lpRefElement;
            }
        }
    }
}
