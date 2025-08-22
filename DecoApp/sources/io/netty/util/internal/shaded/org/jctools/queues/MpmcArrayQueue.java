package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;

public class MpmcArrayQueue<E> extends MpmcArrayQueueL3Pad<E> {
    public static final int MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.mpmc.max.lookahead.step", 4096).intValue();
    private final int lookAheadStep = Math.max(2, Math.min(capacity() / 4, MAX_LOOK_AHEAD_STEP));

    public MpmcArrayQueue(int i10) {
        super(RangeUtil.checkGreaterThanOrEqual(i10, 2, "capacity"));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002b, code lost:
        r1 = io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.calcCircularRefElementOffset(r7, r3);
        r11 = io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lpRefElement(r5, r1);
        io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.spRefElement(r5, r1, null);
        r1 = r15;
        io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.soLongElement(r1, r9, (r7 + r3) + 1);
        r17.accept(r11);
        r6 = r6 + 1;
        r2 = r1;
        r1 = r18;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int drainOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue.Consumer<E> r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            long[] r2 = r0.sequenceBuffer
            long r3 = r0.mask
            E[] r5 = r0.buffer
            r6 = 0
        L_0x000b:
            if (r6 >= r1) goto L_0x004e
        L_0x000d:
            long r7 = r16.lvConsumerIndex()
            long r9 = io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.calcCircularLongElementOffset(r7, r3)
            long r11 = io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.lvLongElement(r2, r9)
            r13 = 1
            r15 = r2
            long r1 = r7 + r13
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r11 >= 0) goto L_0x0023
            return r6
        L_0x0023:
            if (r11 > 0) goto L_0x0048
            boolean r1 = r0.casConsumerIndex(r7, r1)
            if (r1 == 0) goto L_0x0048
            long r1 = io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.calcCircularRefElementOffset(r7, r3)
            java.lang.Object r11 = io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.lpRefElement(r5, r1)
            r12 = 0
            io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.spRefElement(r5, r1, r12)
            long r7 = r7 + r3
            long r7 = r7 + r13
            r1 = r15
            io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.soLongElement(r1, r9, r7)
            r2 = r17
            r2.accept(r11)
            int r6 = r6 + 1
            r2 = r1
            r1 = r18
            goto L_0x000b
        L_0x0048:
            r2 = r17
            r1 = r18
            r2 = r15
            goto L_0x000d
        L_0x004e:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.shaded.org.jctools.queues.MpmcArrayQueue.drainOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soRefElement(r3, io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.calcCircularRefElementOffset(r5, r1), r13.get());
        io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.soLongElement(r0, r7, r9);
        r4 = r4 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int fillOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue.Supplier<E> r13, int r14) {
        /*
            r12 = this;
            long[] r0 = r12.sequenceBuffer
            long r1 = r12.mask
            E[] r3 = r12.buffer
            r4 = 0
        L_0x0007:
            if (r4 >= r14) goto L_0x0036
        L_0x0009:
            long r5 = r12.lvProducerIndex()
            long r7 = io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.calcCircularLongElementOffset(r5, r1)
            long r9 = io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.lvLongElement(r0, r7)
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 >= 0) goto L_0x001a
            return r4
        L_0x001a:
            if (r9 > 0) goto L_0x0009
            r9 = 1
            long r9 = r9 + r5
            boolean r11 = r12.casProducerIndex(r5, r9)
            if (r11 == 0) goto L_0x0009
            long r5 = io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.calcCircularRefElementOffset(r5, r1)
            java.lang.Object r11 = r13.get()
            io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess.soRefElement(r3, r5, r11)
            io.netty.util.internal.shaded.org.jctools.util.UnsafeLongArrayAccess.soLongElement(r0, r7, r9)
            int r4 = r4 + 1
            goto L_0x0007
        L_0x0036:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.shaded.org.jctools.queues.MpmcArrayQueue.fillOneByOne(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier, int):int");
    }

    private boolean notAvailable(long j10, long j11, long[] jArr, long j12) {
        return UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(j10, j11)) < j12;
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return MessagePassingQueueUtil.drain(this, consumer);
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer, int i10) {
        MpmcArrayQueue mpmcArrayQueue = this;
        MessagePassingQueue.Consumer<E> consumer2 = consumer;
        int i11 = i10;
        if (consumer2 == null) {
            MpmcArrayQueue mpmcArrayQueue2 = mpmcArrayQueue;
            throw new IllegalArgumentException("c is null");
        } else if (i11 < 0) {
            int i12 = i11;
            MpmcArrayQueue mpmcArrayQueue3 = mpmcArrayQueue;
            throw new IllegalArgumentException("limit is negative: " + i12);
        } else if (i11 == 0) {
            return 0;
        } else {
            long[] jArr = mpmcArrayQueue.sequenceBuffer;
            long j10 = mpmcArrayQueue.mask;
            E[] eArr = mpmcArrayQueue.buffer;
            int min = Math.min(mpmcArrayQueue.lookAheadStep, i11);
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i11 - i13;
                int min2 = Math.min(i14, min);
                long lvConsumerIndex = lvConsumerIndex();
                long j11 = (((long) min2) + lvConsumerIndex) - 1;
                E[] eArr2 = eArr;
                long j12 = j11 + 1;
                int i15 = (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(j11, j10)) > j12 ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(j11, j10)) == j12 ? 0 : -1));
                if (i15 != 0 || !mpmcArrayQueue.casConsumerIndex(lvConsumerIndex, j12)) {
                    long j13 = lvConsumerIndex;
                    if (i15 < 0) {
                        if (notAvailable(j13, j10, jArr, j13 + 1)) {
                            return i13;
                        }
                    }
                    return i13 + drainOneByOne(consumer2, i14);
                }
                int i16 = 0;
                while (i16 < min2) {
                    long j14 = ((long) i16) + lvConsumerIndex;
                    long j15 = lvConsumerIndex;
                    long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(j14, j10);
                    int i17 = min;
                    int i18 = min2;
                    long calcCircularRefElementOffset = UnsafeRefArrayAccess.calcCircularRefElementOffset(j14, j10);
                    do {
                    } while (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) != j14 + 1);
                    int i19 = i17;
                    E[] eArr3 = eArr2;
                    Object lpRefElement = UnsafeRefArrayAccess.lpRefElement(eArr3, calcCircularRefElementOffset);
                    UnsafeRefArrayAccess.spRefElement(eArr3, calcCircularRefElementOffset, null);
                    UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, j14 + j10 + 1);
                    consumer2.accept(lpRefElement);
                    i16++;
                    int i20 = i10;
                    min2 = i18;
                    lvConsumerIndex = j15;
                    min = i19;
                }
                eArr = eArr2;
                i13 += min2;
                mpmcArrayQueue = this;
                i11 = i10;
                min = min;
            }
            int i21 = i11;
            MpmcArrayQueue mpmcArrayQueue4 = mpmcArrayQueue;
            return i21;
        }
    }

    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.drain(this, consumer, waitStrategy, exitCondition);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        return MessagePassingQueueUtil.fillBounded(this, supplier);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        MpmcArrayQueue mpmcArrayQueue = this;
        int i11 = i10;
        if (supplier == null) {
            MpmcArrayQueue mpmcArrayQueue2 = mpmcArrayQueue;
            throw new IllegalArgumentException("supplier is null");
        } else if (i11 < 0) {
            MpmcArrayQueue mpmcArrayQueue3 = mpmcArrayQueue;
            throw new IllegalArgumentException("limit is negative:" + i11);
        } else if (i11 == 0) {
            return 0;
        } else {
            long[] jArr = mpmcArrayQueue.sequenceBuffer;
            long j10 = mpmcArrayQueue.mask;
            E[] eArr = mpmcArrayQueue.buffer;
            int min = Math.min(mpmcArrayQueue.lookAheadStep, i11);
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i11 - i12;
                int min2 = Math.min(i13, min);
                long lvProducerIndex = lvProducerIndex();
                long j11 = (((long) min2) + lvProducerIndex) - 1;
                E[] eArr2 = eArr;
                int i14 = (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(j11, j10)) > j11 ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(j11, j10)) == j11 ? 0 : -1));
                if (i14 != 0 || !mpmcArrayQueue.casProducerIndex(lvProducerIndex, j11 + 1)) {
                    long j12 = lvProducerIndex;
                    return (i14 >= 0 || !notAvailable(j12, j10, jArr, j12)) ? i12 + fillOneByOne(supplier, i13) : i12;
                }
                int i15 = 0;
                while (i15 < min2) {
                    long j13 = ((long) i15) + lvProducerIndex;
                    long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(j13, j10);
                    long j14 = lvProducerIndex;
                    long calcCircularRefElementOffset = UnsafeRefArrayAccess.calcCircularRefElementOffset(j13, j10);
                    do {
                    } while (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) != j13);
                    UnsafeRefArrayAccess.soRefElement(eArr2, calcCircularRefElementOffset, supplier.get());
                    UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, j13 + 1);
                    i15++;
                    MessagePassingQueue.Supplier<E> supplier2 = supplier;
                    lvProducerIndex = j14;
                }
                i12 += min2;
                mpmcArrayQueue = this;
                MessagePassingQueue.Supplier<E> supplier3 = supplier;
                eArr = eArr2;
            }
            MpmcArrayQueue mpmcArrayQueue4 = mpmcArrayQueue;
            return i11;
        }
    }

    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.fill(this, supplier, waitStrategy, exitCondition);
    }

    public boolean offer(E e10) {
        e10.getClass();
        long j10 = this.mask;
        long j11 = j10 + 1;
        long[] jArr = this.sequenceBuffer;
        long j12 = Long.MIN_VALUE;
        while (true) {
            long lvProducerIndex = lvProducerIndex();
            long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(lvProducerIndex, j10);
            long lvLongElement = UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset);
            if (lvLongElement < lvProducerIndex) {
                long j13 = lvProducerIndex - j11;
                if (j13 >= j12) {
                    j12 = lvConsumerIndex();
                    if (j13 >= j12) {
                        return false;
                    }
                }
                lvLongElement = lvProducerIndex + 1;
            }
            if (lvLongElement <= lvProducerIndex) {
                long j14 = lvProducerIndex + 1;
                if (casProducerIndex(lvProducerIndex, j14)) {
                    UnsafeRefArrayAccess.spRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(lvProducerIndex, j10), e10);
                    UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, j14);
                    return true;
                }
            }
            E e11 = e10;
        }
    }

    public E peek() {
        long[] jArr = this.sequenceBuffer;
        long j10 = this.mask;
        long j11 = -1;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int i10 = (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10)) > (1 + lvConsumerIndex) ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10)) == (1 + lvConsumerIndex) ? 0 : -1));
            if (i10 < 0) {
                if (lvConsumerIndex >= j11) {
                    j11 = lvProducerIndex();
                    if (lvConsumerIndex == j11) {
                        return null;
                    }
                } else {
                    continue;
                }
            } else if (i10 == 0) {
                E lvRefElement = UnsafeRefArrayAccess.lvRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(lvConsumerIndex, j10));
                if (lvConsumerIndex() == lvConsumerIndex) {
                    return lvRefElement;
                }
            } else {
                continue;
            }
        }
    }

    public E poll() {
        long[] jArr = this.sequenceBuffer;
        long j10 = this.mask;
        long j11 = -1;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10);
            long lvLongElement = UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset);
            long j12 = lvConsumerIndex + 1;
            if (lvLongElement < j12) {
                if (lvConsumerIndex >= j11) {
                    j11 = lvProducerIndex();
                    if (lvConsumerIndex == j11) {
                        return null;
                    }
                }
                lvLongElement = j12 + 1;
            }
            if (lvLongElement <= j12 && casConsumerIndex(lvConsumerIndex, j12)) {
                long calcCircularRefElementOffset = UnsafeRefArrayAccess.calcCircularRefElementOffset(lvConsumerIndex, j10);
                E lpRefElement = UnsafeRefArrayAccess.lpRefElement(this.buffer, calcCircularRefElementOffset);
                UnsafeRefArrayAccess.spRefElement(this.buffer, calcCircularRefElementOffset, null);
                UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, lvConsumerIndex + j10 + 1);
                return lpRefElement;
            }
        }
    }

    public boolean relaxedOffer(E e10) {
        e10.getClass();
        long j10 = this.mask;
        long[] jArr = this.sequenceBuffer;
        while (true) {
            long lvProducerIndex = lvProducerIndex();
            long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(lvProducerIndex, j10);
            int i10 = (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) > lvProducerIndex ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) == lvProducerIndex ? 0 : -1));
            if (i10 < 0) {
                return false;
            }
            if (i10 <= 0) {
                long j11 = 1 + lvProducerIndex;
                if (casProducerIndex(lvProducerIndex, j11)) {
                    UnsafeRefArrayAccess.spRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(lvProducerIndex, j10), e10);
                    UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, j11);
                    return true;
                }
            }
        }
    }

    public E relaxedPeek() {
        long[] jArr = this.sequenceBuffer;
        long j10 = this.mask;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            int i10 = (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10)) > (1 + lvConsumerIndex) ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10)) == (1 + lvConsumerIndex) ? 0 : -1));
            if (i10 < 0) {
                return null;
            }
            if (i10 == 0) {
                E lvRefElement = UnsafeRefArrayAccess.lvRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(lvConsumerIndex, j10));
                if (lvConsumerIndex() == lvConsumerIndex) {
                    return lvRefElement;
                }
            }
        }
    }

    public E relaxedPoll() {
        long[] jArr = this.sequenceBuffer;
        long j10 = this.mask;
        while (true) {
            long lvConsumerIndex = lvConsumerIndex();
            long calcCircularLongElementOffset = UnsafeLongArrayAccess.calcCircularLongElementOffset(lvConsumerIndex, j10);
            long j11 = lvConsumerIndex + 1;
            int i10 = (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) > j11 ? 1 : (UnsafeLongArrayAccess.lvLongElement(jArr, calcCircularLongElementOffset) == j11 ? 0 : -1));
            if (i10 < 0) {
                return null;
            }
            if (i10 <= 0 && casConsumerIndex(lvConsumerIndex, j11)) {
                long calcCircularRefElementOffset = UnsafeRefArrayAccess.calcCircularRefElementOffset(lvConsumerIndex, j10);
                E lpRefElement = UnsafeRefArrayAccess.lpRefElement(this.buffer, calcCircularRefElementOffset);
                UnsafeRefArrayAccess.spRefElement(this.buffer, calcCircularRefElementOffset, null);
                UnsafeLongArrayAccess.soLongElement(jArr, calcCircularLongElementOffset, lvConsumerIndex + j10 + 1);
                return lpRefElement;
            }
        }
    }
}
