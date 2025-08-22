package io.netty.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import java.lang.Thread;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.VisibleForTesting;

public abstract class Recycler<T> {
    /* access modifiers changed from: private */
    public static final boolean BATCH_FAST_TL_ONLY;
    /* access modifiers changed from: private */
    public static final boolean BLOCKING_POOL;
    private static final int DEFAULT_INITIAL_MAX_CAPACITY_PER_THREAD = 4096;
    private static final int DEFAULT_MAX_CAPACITY_PER_THREAD;
    private static final int DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD;
    private static final EnhancedHandle<?> NOOP_HANDLE = new EnhancedHandle<Object>() {
        public void recycle(Object obj) {
        }

        public String toString() {
            return "NOOP_HANDLE";
        }

        public void unguardedRecycle(Object obj) {
        }
    };
    private static final int RATIO;
    private static final InternalLogger logger;
    /* access modifiers changed from: private */
    public final int chunkSize;
    /* access modifiers changed from: private */
    public final int interval;
    /* access modifiers changed from: private */
    public final int maxCapacityPerThread;
    private final FastThreadLocal<LocalPool<T>> threadLocal;

    private static final class BlockingMessageQueue<T> implements MessagePassingQueue<T> {
        private final Queue<T> deque = new ArrayDeque();
        private final int maxCapacity;

        BlockingMessageQueue(int i10) {
            this.maxCapacity = i10;
        }

        public int capacity() {
            return this.maxCapacity;
        }

        public synchronized void clear() {
            this.deque.clear();
        }

        public int drain(MessagePassingQueue.Consumer<T> consumer) {
            throw new UnsupportedOperationException();
        }

        public int drain(MessagePassingQueue.Consumer<T> consumer, int i10) {
            int i11 = 0;
            while (i11 < i10) {
                Object poll = poll();
                if (poll == null) {
                    break;
                }
                consumer.accept(poll);
                i11++;
            }
            return i11;
        }

        public void drain(MessagePassingQueue.Consumer<T> consumer, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
            throw new UnsupportedOperationException();
        }

        public int fill(MessagePassingQueue.Supplier<T> supplier) {
            throw new UnsupportedOperationException();
        }

        public int fill(MessagePassingQueue.Supplier<T> supplier, int i10) {
            throw new UnsupportedOperationException();
        }

        public void fill(MessagePassingQueue.Supplier<T> supplier, MessagePassingQueue.WaitStrategy waitStrategy, MessagePassingQueue.ExitCondition exitCondition) {
            throw new UnsupportedOperationException();
        }

        public synchronized boolean isEmpty() {
            return this.deque.isEmpty();
        }

        public synchronized boolean offer(T t10) {
            if (this.deque.size() == this.maxCapacity) {
                return false;
            }
            return this.deque.offer(t10);
        }

        public synchronized T peek() {
            return this.deque.peek();
        }

        public synchronized T poll() {
            return this.deque.poll();
        }

        public boolean relaxedOffer(T t10) {
            return offer(t10);
        }

        public T relaxedPeek() {
            return peek();
        }

        public T relaxedPoll() {
            return poll();
        }

        public synchronized int size() {
            return this.deque.size();
        }
    }

    private static final class DefaultHandle<T> extends EnhancedHandle<T> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int STATE_AVAILABLE = 1;
        private static final int STATE_CLAIMED = 0;
        private static final AtomicIntegerFieldUpdater<DefaultHandle<?>> STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(DefaultHandle.class, "state");
        private final LocalPool<T> localPool;
        private volatile int state;
        private T value;

        DefaultHandle(LocalPool<T> localPool2) {
            super();
            this.localPool = localPool2;
        }

        /* access modifiers changed from: package-private */
        public T get() {
            return this.value;
        }

        public void recycle(Object obj) {
            if (obj == this.value) {
                this.localPool.release(this, true);
                return;
            }
            throw new IllegalArgumentException("object does not belong to handle");
        }

        /* access modifiers changed from: package-private */
        public void set(T t10) {
            this.value = t10;
        }

        /* access modifiers changed from: package-private */
        public void toAvailable() {
            if (STATE_UPDATER.getAndSet(this, 1) == 1) {
                throw new IllegalStateException("Object has been recycled already.");
            }
        }

        /* access modifiers changed from: package-private */
        public void toClaimed() {
            STATE_UPDATER.lazySet(this, 0);
        }

        public void unguardedRecycle(Object obj) {
            if (obj == this.value) {
                this.localPool.release(this, false);
                return;
            }
            throw new IllegalArgumentException("object does not belong to handle");
        }

        /* access modifiers changed from: package-private */
        public void unguardedToAvailable() {
            if (this.state != 1) {
                STATE_UPDATER.lazySet(this, 1);
                return;
            }
            throw new IllegalStateException("Object has been recycled already.");
        }
    }

    public static abstract class EnhancedHandle<T> implements a<T> {
        private EnhancedHandle() {
        }

        public abstract void unguardedRecycle(Object obj);
    }

    private static final class LocalPool<T> implements MessagePassingQueue.Consumer<DefaultHandle<T>> {
        /* access modifiers changed from: private */
        public final ArrayDeque<DefaultHandle<T>> batch;
        private final int chunkSize;
        /* access modifiers changed from: private */
        public volatile Thread owner;
        /* access modifiers changed from: private */
        public volatile MessagePassingQueue<DefaultHandle<T>> pooledHandles;
        private int ratioCounter;
        private final int ratioInterval;

        LocalPool(int i10, int i11, int i12) {
            this.ratioInterval = i11;
            this.chunkSize = i12;
            this.batch = new ArrayDeque<>(i12);
            Thread currentThread = Thread.currentThread();
            if (Recycler.BATCH_FAST_TL_ONLY && !(currentThread instanceof FastThreadLocalThread)) {
                currentThread = null;
            }
            this.owner = currentThread;
            if (Recycler.BLOCKING_POOL) {
                this.pooledHandles = new BlockingMessageQueue(i10);
            } else {
                this.pooledHandles = (MessagePassingQueue) PlatformDependent.newMpscQueue(i12, i10);
            }
            this.ratioCounter = i11;
        }

        private static boolean isTerminated(Thread thread) {
            if (PlatformDependent.isJ9Jvm()) {
                if (!thread.isAlive()) {
                    return true;
                }
            } else if (thread.getState() == Thread.State.TERMINATED) {
                return true;
            }
            return false;
        }

        public void accept(DefaultHandle<T> defaultHandle) {
            this.batch.addLast(defaultHandle);
        }

        /* access modifiers changed from: package-private */
        public DefaultHandle<T> claim() {
            MessagePassingQueue<DefaultHandle<T>> messagePassingQueue = this.pooledHandles;
            if (messagePassingQueue == null) {
                return null;
            }
            if (this.batch.isEmpty()) {
                messagePassingQueue.drain(this, this.chunkSize);
            }
            DefaultHandle<T> pollFirst = this.batch.pollFirst();
            if (pollFirst != null) {
                pollFirst.toClaimed();
            }
            return pollFirst;
        }

        /* access modifiers changed from: package-private */
        public DefaultHandle<T> newHandle() {
            int i10 = this.ratioCounter + 1;
            this.ratioCounter = i10;
            if (i10 < this.ratioInterval) {
                return null;
            }
            this.ratioCounter = 0;
            return new DefaultHandle<>(this);
        }

        /* access modifiers changed from: package-private */
        public void release(DefaultHandle<T> defaultHandle, boolean z10) {
            if (z10) {
                defaultHandle.toAvailable();
            } else {
                defaultHandle.unguardedToAvailable();
            }
            Thread thread = this.owner;
            if (thread != null && Thread.currentThread() == thread && this.batch.size() < this.chunkSize) {
                accept(defaultHandle);
            } else if (thread == null || !isTerminated(thread)) {
                MessagePassingQueue<DefaultHandle<T>> messagePassingQueue = this.pooledHandles;
                if (messagePassingQueue != null) {
                    messagePassingQueue.relaxedOffer(defaultHandle);
                }
            } else {
                this.owner = null;
                this.pooledHandles = null;
            }
        }
    }

    public interface a<T> extends ObjectPool.Handle<T> {
    }

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) Recycler.class);
        logger = instance;
        int i10 = 4096;
        int i11 = SystemPropertyUtil.getInt("io.netty.recycler.maxCapacityPerThread", SystemPropertyUtil.getInt("io.netty.recycler.maxCapacity", 4096));
        if (i11 >= 0) {
            i10 = i11;
        }
        DEFAULT_MAX_CAPACITY_PER_THREAD = i10;
        int i12 = SystemPropertyUtil.getInt("io.netty.recycler.chunkSize", 32);
        DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD = i12;
        int max = Math.max(0, SystemPropertyUtil.getInt("io.netty.recycler.ratio", 8));
        RATIO = max;
        boolean z10 = SystemPropertyUtil.getBoolean("io.netty.recycler.blocking", false);
        BLOCKING_POOL = z10;
        boolean z11 = SystemPropertyUtil.getBoolean("io.netty.recycler.batchFastThreadLocalOnly", true);
        BATCH_FAST_TL_ONLY = z11;
        if (!instance.isDebugEnabled()) {
            return;
        }
        if (i10 == 0) {
            instance.debug("-Dio.netty.recycler.maxCapacityPerThread: disabled");
            instance.debug("-Dio.netty.recycler.ratio: disabled");
            instance.debug("-Dio.netty.recycler.chunkSize: disabled");
            instance.debug("-Dio.netty.recycler.blocking: disabled");
            instance.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: disabled");
            return;
        }
        instance.debug("-Dio.netty.recycler.maxCapacityPerThread: {}", (Object) Integer.valueOf(i10));
        instance.debug("-Dio.netty.recycler.ratio: {}", (Object) Integer.valueOf(max));
        instance.debug("-Dio.netty.recycler.chunkSize: {}", (Object) Integer.valueOf(i12));
        instance.debug("-Dio.netty.recycler.blocking: {}", (Object) Boolean.valueOf(z10));
        instance.debug("-Dio.netty.recycler.batchFastThreadLocalOnly: {}", (Object) Boolean.valueOf(z11));
    }

    protected Recycler() {
        this(DEFAULT_MAX_CAPACITY_PER_THREAD);
    }

    protected Recycler(int i10) {
        this(i10, RATIO, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    @Deprecated
    protected Recycler(int i10, int i11) {
        this(i10, RATIO, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    protected Recycler(int i10, int i11, int i12) {
        this.threadLocal = new FastThreadLocal<LocalPool<T>>() {
            /* access modifiers changed from: protected */
            public LocalPool<T> initialValue() {
                return new LocalPool<>(Recycler.this.maxCapacityPerThread, Recycler.this.interval, Recycler.this.chunkSize);
            }

            /* access modifiers changed from: protected */
            public void onRemoval(LocalPool<T> localPool) throws Exception {
                super.onRemoval(localPool);
                MessagePassingQueue access$400 = localPool.pooledHandles;
                MessagePassingQueue unused = localPool.pooledHandles = null;
                Thread unused2 = localPool.owner = null;
                access$400.clear();
            }
        };
        this.interval = Math.max(0, i11);
        if (i10 <= 0) {
            this.maxCapacityPerThread = 0;
            this.chunkSize = 0;
            return;
        }
        int max = Math.max(4, i10);
        this.maxCapacityPerThread = max;
        this.chunkSize = Math.max(2, Math.min(i12, max >> 1));
    }

    @Deprecated
    protected Recycler(int i10, int i11, int i12, int i13) {
        this(i10, i12, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    @Deprecated
    protected Recycler(int i10, int i11, int i12, int i13, int i14) {
        this(i10, i12, DEFAULT_QUEUE_CHUNK_SIZE_PER_THREAD);
    }

    public final T get() {
        if (this.maxCapacityPerThread == 0) {
            return newObject(NOOP_HANDLE);
        }
        LocalPool localPool = this.threadLocal.get();
        DefaultHandle claim = localPool.claim();
        if (claim != null) {
            return claim.get();
        }
        DefaultHandle newHandle = localPool.newHandle();
        if (newHandle == null) {
            return newObject(NOOP_HANDLE);
        }
        T newObject = newObject(newHandle);
        newHandle.set(newObject);
        return newObject;
    }

    /* access modifiers changed from: protected */
    public abstract T newObject(a<T> aVar);

    @Deprecated
    public final boolean recycle(T t10, a<T> aVar) {
        if (aVar == NOOP_HANDLE) {
            return false;
        }
        aVar.recycle(t10);
        return true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final int threadLocalSize() {
        LocalPool ifExists = this.threadLocal.getIfExists();
        if (ifExists == null) {
            return 0;
        }
        return ifExists.batch.size() + ifExists.pooledHandles.size();
    }
}
