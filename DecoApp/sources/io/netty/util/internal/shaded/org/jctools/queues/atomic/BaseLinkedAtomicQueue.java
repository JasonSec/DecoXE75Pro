package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueueUtil;
import java.util.Iterator;

abstract class BaseLinkedAtomicQueue<E> extends BaseLinkedAtomicQueuePad2<E> {
    BaseLinkedAtomicQueue() {
    }

    public int capacity() {
        return -1;
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer) {
        return MessagePassingQueueUtil.drain(this, consumer);
    }

    public int drain(MessagePassingQueue.Consumer<E> consumer, int i10) {
        if (consumer == null) {
            throw new IllegalArgumentException("c is null");
        } else if (i10 >= 0) {
            int i11 = 0;
            if (i10 == 0) {
                return 0;
            }
            LinkedQueueAtomicNode lpConsumerNode = lpConsumerNode();
            while (i11 < i10) {
                LinkedQueueAtomicNode lvNext = lpConsumerNode.lvNext();
                if (lvNext == null) {
                    return i11;
                }
                consumer.accept(getSingleConsumerNodeValue(lpConsumerNode, lvNext));
                i11++;
                lpConsumerNode = lvNext;
            }
            return i10;
        } else {
            throw new IllegalArgumentException("limit is negative: " + i10);
        }
    }

    public void drain(MessagePassingQueue.Consumer<E> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
        MessagePassingQueueUtil.drain(this, consumer, waitStrategy, exitCondition);
    }

    /* access modifiers changed from: protected */
    public E getSingleConsumerNodeValue(LinkedQueueAtomicNode<E> linkedQueueAtomicNode, LinkedQueueAtomicNode<E> linkedQueueAtomicNode2) {
        E andNullValue = linkedQueueAtomicNode2.getAndNullValue();
        linkedQueueAtomicNode.soNext(linkedQueueAtomicNode);
        spConsumerNode(linkedQueueAtomicNode2);
        return andNullValue;
    }

    public boolean isEmpty() {
        return lvConsumerNode() == lvProducerNode();
    }

    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public final LinkedQueueAtomicNode<E> newNode() {
        return new LinkedQueueAtomicNode<>();
    }

    /* access modifiers changed from: protected */
    public final LinkedQueueAtomicNode<E> newNode(E e10) {
        return new LinkedQueueAtomicNode<>(e10);
    }

    public E peek() {
        LinkedQueueAtomicNode lpConsumerNode = lpConsumerNode();
        LinkedQueueAtomicNode lvNext = lpConsumerNode.lvNext();
        if (lvNext != null) {
            return lvNext.lpValue();
        }
        if (lpConsumerNode != lvProducerNode()) {
            return spinWaitForNextNode(lpConsumerNode).lpValue();
        }
        return null;
    }

    public E poll() {
        LinkedQueueAtomicNode lpConsumerNode = lpConsumerNode();
        LinkedQueueAtomicNode lvNext = lpConsumerNode.lvNext();
        if (lvNext != null) {
            return getSingleConsumerNodeValue(lpConsumerNode, lvNext);
        }
        if (lpConsumerNode != lvProducerNode()) {
            return getSingleConsumerNodeValue(lpConsumerNode, spinWaitForNextNode(lpConsumerNode));
        }
        return null;
    }

    public boolean relaxedOffer(E e10) {
        return offer(e10);
    }

    public E relaxedPeek() {
        LinkedQueueAtomicNode lvNext = lpConsumerNode().lvNext();
        if (lvNext != null) {
            return lvNext.lpValue();
        }
        return null;
    }

    public E relaxedPoll() {
        LinkedQueueAtomicNode lpConsumerNode = lpConsumerNode();
        LinkedQueueAtomicNode lvNext = lpConsumerNode.lvNext();
        if (lvNext != null) {
            return getSingleConsumerNodeValue(lpConsumerNode, lvNext);
        }
        return null;
    }

    public final int size() {
        LinkedQueueAtomicNode lvConsumerNode = lvConsumerNode();
        LinkedQueueAtomicNode lvProducerNode = lvProducerNode();
        int i10 = 0;
        while (lvConsumerNode != lvProducerNode && lvConsumerNode != null && i10 < Integer.MAX_VALUE) {
            LinkedQueueAtomicNode lvNext = lvConsumerNode.lvNext();
            if (lvNext == lvConsumerNode) {
                return i10;
            }
            i10++;
            lvConsumerNode = lvNext;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public LinkedQueueAtomicNode<E> spinWaitForNextNode(LinkedQueueAtomicNode<E> linkedQueueAtomicNode) {
        LinkedQueueAtomicNode<E> lvNext;
        do {
            lvNext = linkedQueueAtomicNode.lvNext();
        } while (lvNext == null);
        return lvNext;
    }

    public String toString() {
        return getClass().getName();
    }
}
