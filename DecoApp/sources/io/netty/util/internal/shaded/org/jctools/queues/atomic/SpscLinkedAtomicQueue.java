package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueueUtil;

public class SpscLinkedAtomicQueue<E> extends BaseLinkedAtomicQueue<E> {
    public SpscLinkedAtomicQueue() {
        LinkedQueueAtomicNode newNode = newNode();
        spProducerNode(newNode);
        spConsumerNode(newNode);
        newNode.soNext((LinkedQueueAtomicNode) null);
    }

    public /* bridge */ /* synthetic */ int capacity() {
        return super.capacity();
    }

    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer) {
        return super.drain(consumer);
    }

    public /* bridge */ /* synthetic */ int drain(MessagePassingQueue.Consumer consumer, int i10) {
        return super.drain(consumer, i10);
    }

    public /* bridge */ /* synthetic */ void drain(MessagePassingQueue.Consumer consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        super.drain(consumer, waitStrategy, exitCondition);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier) {
        return MessagePassingQueueUtil.fillUnbounded(this, supplier);
    }

    public int fill(MessagePassingQueue.Supplier<E> supplier, int i10) {
        if (supplier == null) {
            throw new IllegalArgumentException("supplier is null");
        } else if (i10 < 0) {
            throw new IllegalArgumentException("limit is negative:" + i10);
        } else if (i10 == 0) {
            return 0;
        } else {
            LinkedQueueAtomicNode newNode = newNode(supplier.get());
            int i11 = 1;
            LinkedQueueAtomicNode linkedQueueAtomicNode = newNode;
            while (i11 < i10) {
                LinkedQueueAtomicNode newNode2 = newNode(supplier.get());
                linkedQueueAtomicNode.spNext(newNode2);
                i11++;
                linkedQueueAtomicNode = newNode2;
            }
            LinkedQueueAtomicNode lpProducerNode = lpProducerNode();
            soProducerNode(linkedQueueAtomicNode);
            lpProducerNode.soNext(newNode);
            return i10;
        }
    }

    public void fill(MessagePassingQueue.Supplier<E> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.fill(this, supplier, waitStrategy, exitCondition);
    }

    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public boolean offer(E e10) {
        e10.getClass();
        LinkedQueueAtomicNode newNode = newNode(e10);
        LinkedQueueAtomicNode lpProducerNode = lpProducerNode();
        soProducerNode(newNode);
        lpProducerNode.soNext(newNode);
        return true;
    }

    public /* bridge */ /* synthetic */ Object peek() {
        return super.peek();
    }

    public /* bridge */ /* synthetic */ Object poll() {
        return super.poll();
    }

    public /* bridge */ /* synthetic */ boolean relaxedOffer(Object obj) {
        return super.relaxedOffer(obj);
    }

    public /* bridge */ /* synthetic */ Object relaxedPeek() {
        return super.relaxedPeek();
    }

    public /* bridge */ /* synthetic */ Object relaxedPoll() {
        return super.relaxedPoll();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
