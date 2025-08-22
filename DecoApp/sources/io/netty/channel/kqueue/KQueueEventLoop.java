package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.kqueue.AbstractKQueueChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

final class KQueueEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int KQUEUE_MAX_TIMEOUT_SECONDS = 86399;
    private static final int KQUEUE_WAKE_UP_IDENT = 0;
    private static final AtomicIntegerFieldUpdater<KQueueEventLoop> WAKEN_UP_UPDATER;
    private static final InternalLogger logger;
    private final boolean allowGrowing;
    private final KQueueEventArray changeList;
    private final IntObjectMap<AbstractKQueueChannel> channels = new IntObjectHashMap(4096);
    private final KQueueEventArray eventList;
    private volatile int ioRatio = 50;
    private final IovArray iovArray = new IovArray();
    private final FileDescriptor kqueueFd;
    private final IntSupplier selectNowSupplier = new IntSupplier() {
        public int get() throws Exception {
            return KQueueEventLoop.this.kqueueWaitNow();
        }
    };
    private final SelectStrategy selectStrategy;
    private volatile int wakenUp;

    static {
        Class<KQueueEventLoop> cls = KQueueEventLoop.class;
        logger = InternalLoggerFactory.getInstance((Class<?>) cls);
        WAKEN_UP_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "wakenUp");
        KQueue.ensureAvailability();
    }

    KQueueEventLoop(EventLoopGroup eventLoopGroup, Executor executor, int i10, SelectStrategy selectStrategy2, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) {
        super(eventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy2, "strategy");
        FileDescriptor newKQueue = Native.newKQueue();
        this.kqueueFd = newKQueue;
        if (i10 == 0) {
            this.allowGrowing = true;
            i10 = 4096;
        } else {
            this.allowGrowing = false;
        }
        this.changeList = new KQueueEventArray(i10);
        this.eventList = new KQueueEventArray(i10);
        int keventAddUserEvent = Native.keventAddUserEvent(newKQueue.intValue(), 0);
        if (keventAddUserEvent < 0) {
            cleanup();
            throw new IllegalStateException("kevent failed to add user event with errno: " + (-keventAddUserEvent));
        }
    }

    private void closeAll() {
        try {
            kqueueWaitNow();
        } catch (IOException unused) {
        }
        for (AbstractKQueueChannel abstractKQueueChannel : (AbstractKQueueChannel[]) this.channels.values().toArray(new AbstractKQueueChannel[0])) {
            abstractKQueueChannel.unsafe().close(abstractKQueueChannel.unsafe().voidPromise());
        }
    }

    private static void handleLoopException(Throwable th2) {
        logger.warn("Unexpected exception in the selector loop.", th2);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException unused) {
        }
    }

    private int kqueueWait(int i10, int i11) throws IOException {
        int keventWait = Native.keventWait(this.kqueueFd.intValue(), this.changeList, this.eventList, i10, i11);
        this.changeList.clear();
        return keventWait;
    }

    private int kqueueWait(boolean z10) throws IOException {
        if (z10 && hasTasks()) {
            return kqueueWaitNow();
        }
        long delayNanos = delayNanos(System.nanoTime());
        return kqueueWait((int) Math.min(delayNanos / 1000000000, 86399), (int) (delayNanos % 1000000000));
    }

    /* access modifiers changed from: private */
    public int kqueueWaitNow() throws IOException {
        return kqueueWait(0, 0);
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i10) {
        return i10 == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i10);
    }

    private void processReady(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            short filter = this.eventList.filter(i11);
            short flags = this.eventList.flags(i11);
            int fd2 = this.eventList.fd(i11);
            if (filter != Native.EVFILT_USER && (Native.EV_ERROR & flags) == 0) {
                AbstractKQueueChannel abstractKQueueChannel = this.channels.get(fd2);
                if (abstractKQueueChannel == null) {
                    logger.warn("events[{}]=[{}, {}] had no channel!", Integer.valueOf(i11), Integer.valueOf(this.eventList.fd(i11)), Short.valueOf(filter));
                } else {
                    AbstractKQueueChannel.AbstractKQueueUnsafe abstractKQueueUnsafe = (AbstractKQueueChannel.AbstractKQueueUnsafe) abstractKQueueChannel.unsafe();
                    if (filter == Native.EVFILT_WRITE) {
                        abstractKQueueUnsafe.writeReady();
                    } else if (filter == Native.EVFILT_READ) {
                        abstractKQueueUnsafe.readReady(this.eventList.data(i11));
                    } else if (filter == Native.EVFILT_SOCK && (this.eventList.fflags(i11) & Native.NOTE_RDHUP) != 0) {
                        abstractKQueueUnsafe.readEOF();
                    }
                    if ((Native.EV_EOF & flags) != 0) {
                        abstractKQueueUnsafe.readEOF();
                    }
                }
            }
        }
    }

    private void wakeup() {
        Native.keventTriggerUserEvent(this.kqueueFd.intValue(), 0);
    }

    /* access modifiers changed from: package-private */
    public void add(AbstractKQueueChannel abstractKQueueChannel) {
        AbstractKQueueChannel put = this.channels.put(abstractKQueueChannel.fd().intValue(), abstractKQueueChannel);
    }

    /* access modifiers changed from: package-private */
    public IovArray cleanArray() {
        this.iovArray.clear();
        return this.iovArray;
    }

    /* access modifiers changed from: protected */
    public void cleanup() {
        try {
            this.kqueueFd.close();
        } catch (IOException e10) {
            logger.warn("Failed to close the kqueue fd.", (Throwable) e10);
        } catch (Throwable th2) {
            this.changeList.free();
            this.eventList.free();
            throw th2;
        }
        this.changeList.free();
        this.eventList.free();
    }

    /* access modifiers changed from: package-private */
    public void evSet(AbstractKQueueChannel abstractKQueueChannel, short s10, short s11, int i10) {
        this.changeList.evSet(abstractKQueueChannel, s10, s11, i10);
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    /* access modifiers changed from: protected */
    public Queue<Runnable> newTaskQueue(int i10) {
        return newTaskQueue0(i10);
    }

    public int registeredChannels() {
        return this.channels.size();
    }

    public Iterator<Channel> registeredChannelsIterator() {
        IntObjectMap<AbstractKQueueChannel> intObjectMap = this.channels;
        return intObjectMap.isEmpty() ? SingleThreadEventLoop.ChannelsReadOnlyIterator.empty() : new SingleThreadEventLoop.ChannelsReadOnlyIterator(intObjectMap.values());
    }

    /* access modifiers changed from: package-private */
    public void remove(AbstractKQueueChannel abstractKQueueChannel) throws Exception {
        int intValue = abstractKQueueChannel.fd().intValue();
        AbstractKQueueChannel remove = this.channels.remove(intValue);
        if (remove != null && remove != abstractKQueueChannel) {
            this.channels.put(intValue, remove);
        } else if (abstractKQueueChannel.isOpen()) {
            abstractKQueueChannel.unregisterFilters();
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        handleLoopException(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00a4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00a5, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00ba, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00bb, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        if (r0 != -1) goto L_0x0046;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0028 A[ExcHandler: all (r0v7 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:8:0x0017] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r7 = this;
        L_0x0000:
            io.netty.channel.SelectStrategy r0 = r7.selectStrategy     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            io.netty.util.IntSupplier r1 = r7.selectNowSupplier     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            boolean r2 = r7.hasTasks()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            int r0 = r0.calculateStrategy(r1, r2)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            r1 = -3
            r2 = 0
            if (r0 == r1) goto L_0x002f
            r1 = -2
            if (r0 == r1) goto L_0x0017
            r1 = -1
            if (r0 == r1) goto L_0x002f
            goto L_0x0046
        L_0x0017:
            boolean r0 = r7.isShuttingDown()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            r7.closeAll()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            boolean r0 = r7.confirmShutdown()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            goto L_0x00ce
        L_0x0028:
            r0 = move-exception
            handleLoopException(r0)
            goto L_0x0000
        L_0x002d:
            r0 = move-exception
            throw r0
        L_0x002f:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater<io.netty.channel.kqueue.KQueueEventLoop> r0 = WAKEN_UP_UPDATER     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            int r0 = r0.getAndSet(r7, r2)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            r1 = 1
            if (r0 != r1) goto L_0x003a
            r0 = r1
            goto L_0x003b
        L_0x003a:
            r0 = r2
        L_0x003b:
            int r0 = r7.kqueueWait(r0)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            int r3 = r7.wakenUp     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            if (r3 != r1) goto L_0x0046
            r7.wakeup()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
        L_0x0046:
            int r1 = r7.ioRatio     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            r3 = 100
            if (r1 != r3) goto L_0x005b
            if (r0 <= 0) goto L_0x0057
            r7.processReady(r0)     // Catch:{ all -> 0x0052 }
            goto L_0x0057
        L_0x0052:
            r0 = move-exception
            r7.runAllTasks()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            throw r0     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
        L_0x0057:
            r7.runAllTasks()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            goto L_0x0083
        L_0x005b:
            long r3 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            if (r0 <= 0) goto L_0x0075
            r7.processReady(r0)     // Catch:{ all -> 0x0065 }
            goto L_0x0075
        L_0x0065:
            r0 = move-exception
            long r5 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 - r3
            int r2 = 100 - r1
            long r2 = (long) r2     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 * r2
            long r1 = (long) r1     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 / r1
            r7.runAllTasks(r5)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            throw r0     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
        L_0x0075:
            long r5 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 - r3
            int r3 = 100 - r1
            long r3 = (long) r3     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 * r3
            long r3 = (long) r1     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            long r5 = r5 / r3
            r7.runAllTasks(r5)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
        L_0x0083:
            boolean r1 = r7.allowGrowing     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            if (r1 == 0) goto L_0x0094
            io.netty.channel.kqueue.KQueueEventArray r1 = r7.eventList     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            int r1 = r1.capacity()     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            if (r0 != r1) goto L_0x0094
            io.netty.channel.kqueue.KQueueEventArray r0 = r7.eventList     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
            r0.realloc(r2)     // Catch:{ Error -> 0x00bc, all -> 0x00a6 }
        L_0x0094:
            boolean r0 = r7.isShuttingDown()     // Catch:{ Error -> 0x00a4, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            r7.closeAll()     // Catch:{ Error -> 0x00a4, all -> 0x0028 }
            boolean r0 = r7.confirmShutdown()     // Catch:{ Error -> 0x00a4, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            goto L_0x00ce
        L_0x00a4:
            r0 = move-exception
            throw r0
        L_0x00a6:
            r0 = move-exception
            handleLoopException(r0)     // Catch:{ all -> 0x00be }
            boolean r0 = r7.isShuttingDown()     // Catch:{ Error -> 0x00ba, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            r7.closeAll()     // Catch:{ Error -> 0x00ba, all -> 0x0028 }
            boolean r0 = r7.confirmShutdown()     // Catch:{ Error -> 0x00ba, all -> 0x0028 }
            if (r0 == 0) goto L_0x0000
            goto L_0x00ce
        L_0x00ba:
            r0 = move-exception
            throw r0
        L_0x00bc:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00be:
            r0 = move-exception
            boolean r1 = r7.isShuttingDown()     // Catch:{ Error -> 0x00d4, all -> 0x00cf }
            if (r1 == 0) goto L_0x00d3
            r7.closeAll()     // Catch:{ Error -> 0x00d4, all -> 0x00cf }
            boolean r1 = r7.confirmShutdown()     // Catch:{ Error -> 0x00d4, all -> 0x00cf }
            if (r1 == 0) goto L_0x00d3
        L_0x00ce:
            return
        L_0x00cf:
            r1 = move-exception
            handleLoopException(r1)
        L_0x00d3:
            throw r0
        L_0x00d4:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.kqueue.KQueueEventLoop.run():void");
    }

    public void setIoRatio(int i10) {
        if (i10 <= 0 || i10 > 100) {
            throw new IllegalArgumentException("ioRatio: " + i10 + " (expected: 0 < ioRatio <= 100)");
        }
        this.ioRatio = i10;
    }

    /* access modifiers changed from: protected */
    public void wakeup(boolean z10) {
        if (!z10 && WAKEN_UP_UPDATER.compareAndSet(this, 0, 1)) {
            wakeup();
        }
    }
}
