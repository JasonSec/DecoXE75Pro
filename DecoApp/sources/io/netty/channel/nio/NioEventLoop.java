package io.netty.channel.nio;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.EventLoopException;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.nio.AbstractNioChannel;
import io.netty.util.IntSupplier;
import io.netty.util.concurrent.AbstractScheduledEventExecutor;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReflectionUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

public final class NioEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long AWAKE = -1;
    private static final int CLEANUP_INTERVAL = 256;
    private static final boolean DISABLE_KEY_SET_OPTIMIZATION = SystemPropertyUtil.getBoolean("io.netty.noKeySetOptimization", false);
    private static final int MIN_PREMATURE_SELECTOR_RETURNS = 3;
    private static final long NONE = Long.MAX_VALUE;
    private static final int SELECTOR_AUTO_REBUILD_THRESHOLD;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) NioEventLoop.class);
    private int cancelledKeys;
    private volatile int ioRatio = 50;
    private boolean needsToSelectAgain;
    private final AtomicLong nextWakeupNanos = new AtomicLong(-1);
    private final SelectorProvider provider;
    private final IntSupplier selectNowSupplier = new IntSupplier() {
        public int get() throws Exception {
            return NioEventLoop.this.selectNow();
        }
    };
    private final SelectStrategy selectStrategy;
    private SelectedSelectionKeySet selectedKeys;
    private Selector selector;
    private Selector unwrappedSelector;

    private static final class SelectorTuple {
        final Selector selector;
        final Selector unwrappedSelector;

        SelectorTuple(Selector selector2) {
            this.unwrappedSelector = selector2;
            this.selector = selector2;
        }

        SelectorTuple(Selector selector2, Selector selector3) {
            this.unwrappedSelector = selector2;
            this.selector = selector3;
        }
    }

    static {
        int i10 = 0;
        if (PlatformDependent.javaVersion() < 7 && SystemPropertyUtil.get("sun.nio.ch.bugLevel") == null) {
            try {
                AccessController.doPrivileged(new PrivilegedAction<Void>() {
                    public Void run() {
                        System.setProperty("sun.nio.ch.bugLevel", "");
                        return null;
                    }
                });
            } catch (SecurityException e10) {
                logger.debug("Unable to get/set System Property: sun.nio.ch.bugLevel", (Throwable) e10);
            }
        }
        int i11 = SystemPropertyUtil.getInt("io.netty.selectorAutoRebuildThreshold", 512);
        if (i11 >= 3) {
            i10 = i11;
        }
        SELECTOR_AUTO_REBUILD_THRESHOLD = i10;
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("-Dio.netty.noKeySetOptimization: {}", (Object) Boolean.valueOf(DISABLE_KEY_SET_OPTIMIZATION));
            internalLogger.debug("-Dio.netty.selectorAutoRebuildThreshold: {}", (Object) Integer.valueOf(i10));
        }
    }

    NioEventLoop(NioEventLoopGroup nioEventLoopGroup, Executor executor, SelectorProvider selectorProvider, SelectStrategy selectStrategy2, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) {
        super(nioEventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        this.provider = (SelectorProvider) ObjectUtil.checkNotNull(selectorProvider, "selectorProvider");
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy2, "selectStrategy");
        SelectorTuple openSelector = openSelector();
        this.selector = openSelector.selector;
        this.unwrappedSelector = openSelector.unwrappedSelector;
    }

    private void closeAll() {
        selectAgain();
        Set<SelectionKey> keys = this.selector.keys();
        ArrayList<AbstractNioChannel> arrayList = new ArrayList<>(keys.size());
        for (SelectionKey next : keys) {
            Object attachment = next.attachment();
            if (attachment instanceof AbstractNioChannel) {
                arrayList.add((AbstractNioChannel) attachment);
            } else {
                next.cancel();
                invokeChannelUnregistered((NioTask) attachment, next, (Throwable) null);
            }
        }
        for (AbstractNioChannel abstractNioChannel : arrayList) {
            abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
        }
    }

    private static void handleLoopException(Throwable th2) {
        logger.warn("Unexpected exception in the selector loop.", th2);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException unused) {
        }
    }

    private static void invokeChannelUnregistered(NioTask<SelectableChannel> nioTask, SelectionKey selectionKey, Throwable th2) {
        try {
            nioTask.channelUnregistered(selectionKey.channel(), th2);
        } catch (Exception e10) {
            logger.warn("Unexpected exception while running NioTask.channelUnregistered()", (Throwable) e10);
        }
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i10) {
        return i10 == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i10);
    }

    private SelectorTuple openSelector() {
        try {
            final AbstractSelector openSelector = this.provider.openSelector();
            if (DISABLE_KEY_SET_OPTIMIZATION) {
                return new SelectorTuple(openSelector);
            }
            Object doPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() {
                public Object run() {
                    try {
                        return Class.forName("sun.nio.ch.SelectorImpl", false, PlatformDependent.getSystemClassLoader());
                    } catch (Throwable th2) {
                        return th2;
                    }
                }
            });
            if (doPrivileged instanceof Class) {
                final Class cls = (Class) doPrivileged;
                if (cls.isAssignableFrom(openSelector.getClass())) {
                    final SelectedSelectionKeySet selectedSelectionKeySet = new SelectedSelectionKeySet();
                    Object doPrivileged2 = AccessController.doPrivileged(new PrivilegedAction<Object>() {
                        public Object run() {
                            try {
                                Field declaredField = cls.getDeclaredField("selectedKeys");
                                Field declaredField2 = cls.getDeclaredField("publicSelectedKeys");
                                if (PlatformDependent.javaVersion() >= 9 && PlatformDependent.hasUnsafe()) {
                                    long objectFieldOffset = PlatformDependent.objectFieldOffset(declaredField);
                                    long objectFieldOffset2 = PlatformDependent.objectFieldOffset(declaredField2);
                                    if (!(objectFieldOffset == -1 || objectFieldOffset2 == -1)) {
                                        PlatformDependent.putObject(openSelector, objectFieldOffset, selectedSelectionKeySet);
                                        PlatformDependent.putObject(openSelector, objectFieldOffset2, selectedSelectionKeySet);
                                        return null;
                                    }
                                }
                                Throwable trySetAccessible = ReflectionUtil.trySetAccessible(declaredField, true);
                                if (trySetAccessible != null) {
                                    return trySetAccessible;
                                }
                                Throwable trySetAccessible2 = ReflectionUtil.trySetAccessible(declaredField2, true);
                                if (trySetAccessible2 != null) {
                                    return trySetAccessible2;
                                }
                                declaredField.set(openSelector, selectedSelectionKeySet);
                                declaredField2.set(openSelector, selectedSelectionKeySet);
                                return null;
                            } catch (NoSuchFieldException e10) {
                                return e10;
                            } catch (IllegalAccessException e11) {
                                return e11;
                            }
                        }
                    });
                    if (doPrivileged2 instanceof Exception) {
                        this.selectedKeys = null;
                        logger.trace("failed to instrument a special java.util.Set into: {}", openSelector, (Exception) doPrivileged2);
                        return new SelectorTuple(openSelector);
                    }
                    this.selectedKeys = selectedSelectionKeySet;
                    logger.trace("instrumented a special java.util.Set into: {}", (Object) openSelector);
                    return new SelectorTuple(openSelector, new SelectedSelectionKeySetSelector(openSelector, selectedSelectionKeySet));
                }
            }
            if (doPrivileged instanceof Throwable) {
                logger.trace("failed to instrument a special java.util.Set into: {}", openSelector, (Throwable) doPrivileged);
            }
            return new SelectorTuple(openSelector);
        } catch (IOException e10) {
            throw new ChannelException("failed to open a new selector", e10);
        }
    }

    private void processSelectedKey(SelectionKey selectionKey, AbstractNioChannel abstractNioChannel) {
        AbstractNioChannel.NioUnsafe unsafe = abstractNioChannel.unsafe();
        if (!selectionKey.isValid()) {
            try {
                if (abstractNioChannel.eventLoop() == this) {
                    unsafe.close(unsafe.voidPromise());
                }
            } catch (Throwable unused) {
            }
        } else {
            try {
                int readyOps = selectionKey.readyOps();
                if ((readyOps & 8) != 0) {
                    selectionKey.interestOps(selectionKey.interestOps() & -9);
                    unsafe.finishConnect();
                }
                if ((readyOps & 4) != 0) {
                    unsafe.forceFlush();
                }
                if ((readyOps & 17) != 0 || readyOps == 0) {
                    unsafe.read();
                }
            } catch (CancelledKeyException unused2) {
                unsafe.close(unsafe.voidPromise());
            }
        }
    }

    private static void processSelectedKey(SelectionKey selectionKey, NioTask<SelectableChannel> nioTask) {
        try {
            nioTask.channelReady(selectionKey.channel(), selectionKey);
            if (!selectionKey.isValid()) {
                invokeChannelUnregistered(nioTask, selectionKey, (Throwable) null);
            }
        } catch (Exception e10) {
            selectionKey.cancel();
            invokeChannelUnregistered(nioTask, selectionKey, e10);
        } catch (Throwable th2) {
            selectionKey.cancel();
            invokeChannelUnregistered(nioTask, selectionKey, (Throwable) null);
            throw th2;
        }
    }

    private void processSelectedKeys() {
        if (this.selectedKeys != null) {
            processSelectedKeysOptimized();
        } else {
            processSelectedKeysPlain(this.selector.selectedKeys());
        }
    }

    private void processSelectedKeysOptimized() {
        int i10 = 0;
        while (true) {
            SelectedSelectionKeySet selectedSelectionKeySet = this.selectedKeys;
            if (i10 < selectedSelectionKeySet.size) {
                SelectionKey[] selectionKeyArr = selectedSelectionKeySet.keys;
                SelectionKey selectionKey = selectionKeyArr[i10];
                selectionKeyArr[i10] = null;
                Object attachment = selectionKey.attachment();
                if (attachment instanceof AbstractNioChannel) {
                    processSelectedKey(selectionKey, (AbstractNioChannel) attachment);
                } else {
                    processSelectedKey(selectionKey, (NioTask<SelectableChannel>) (NioTask) attachment);
                }
                if (this.needsToSelectAgain) {
                    this.selectedKeys.reset(i10 + 1);
                    selectAgain();
                    i10 = -1;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private void processSelectedKeysPlain(Set<SelectionKey> set) {
        if (!set.isEmpty()) {
            do {
                Iterator<SelectionKey> it2 = set.iterator();
                do {
                    SelectionKey next = it2.next();
                    Object attachment = next.attachment();
                    it2.remove();
                    if (attachment instanceof AbstractNioChannel) {
                        processSelectedKey(next, (AbstractNioChannel) attachment);
                    } else {
                        processSelectedKey(next, (NioTask<SelectableChannel>) (NioTask) attachment);
                    }
                    if (!it2.hasNext()) {
                        return;
                    }
                } while (!this.needsToSelectAgain);
                selectAgain();
                set = this.selector.selectedKeys();
            } while (!set.isEmpty());
        }
    }

    /* access modifiers changed from: private */
    public void rebuildSelector0() {
        Selector selector2 = this.selector;
        if (selector2 != null) {
            try {
                SelectorTuple openSelector = openSelector();
                int i10 = 0;
                for (SelectionKey next : selector2.keys()) {
                    Object attachment = next.attachment();
                    try {
                        if (next.isValid()) {
                            if (next.channel().keyFor(openSelector.unwrappedSelector) == null) {
                                int interestOps = next.interestOps();
                                next.cancel();
                                SelectionKey register = next.channel().register(openSelector.unwrappedSelector, interestOps, attachment);
                                if (attachment instanceof AbstractNioChannel) {
                                    ((AbstractNioChannel) attachment).selectionKey = register;
                                }
                                i10++;
                            }
                        }
                    } catch (Exception e10) {
                        logger.warn("Failed to re-register a Channel to the new Selector.", (Throwable) e10);
                        if (attachment instanceof AbstractNioChannel) {
                            AbstractNioChannel abstractNioChannel = (AbstractNioChannel) attachment;
                            abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
                        } else {
                            invokeChannelUnregistered((NioTask) attachment, next, e10);
                        }
                    }
                }
                this.selector = openSelector.selector;
                this.unwrappedSelector = openSelector.unwrappedSelector;
                try {
                    selector2.close();
                } catch (Throwable th2) {
                    if (logger.isWarnEnabled()) {
                        logger.warn("Failed to close the old Selector.", th2);
                    }
                }
                InternalLogger internalLogger = logger;
                if (internalLogger.isInfoEnabled()) {
                    internalLogger.info("Migrated " + i10 + " channel(s) to the new Selector.");
                }
            } catch (Exception e11) {
                logger.warn("Failed to create a new Selector.", (Throwable) e11);
            }
        }
    }

    /* access modifiers changed from: private */
    public void register0(SelectableChannel selectableChannel, int i10, NioTask<?> nioTask) {
        try {
            selectableChannel.register(this.unwrappedSelector, i10, nioTask);
        } catch (Exception e10) {
            throw new EventLoopException("failed to register a channel", e10);
        }
    }

    private int select(long j10) throws IOException {
        if (j10 == Long.MAX_VALUE) {
            return this.selector.select();
        }
        long deadlineToDelayNanos = AbstractScheduledEventExecutor.deadlineToDelayNanos(j10 + 995000) / 1000000;
        return deadlineToDelayNanos <= 0 ? this.selector.selectNow() : this.selector.select(deadlineToDelayNanos);
    }

    private void selectAgain() {
        this.needsToSelectAgain = false;
        try {
            this.selector.selectNow();
        } catch (Throwable th2) {
            logger.warn("Failed to update SelectionKeys.", th2);
        }
    }

    private boolean unexpectedSelectorWakeup(int i10) {
        if (Thread.interrupted()) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop.");
            }
            return true;
        }
        int i11 = SELECTOR_AUTO_REBUILD_THRESHOLD;
        if (i11 <= 0 || i10 < i11) {
            return false;
        }
        logger.warn("Selector.select() returned prematurely {} times in a row; rebuilding Selector {}.", Integer.valueOf(i10), this.selector);
        rebuildSelector();
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean afterScheduledTaskSubmitted(long j10) {
        return j10 < this.nextWakeupNanos.get();
    }

    /* access modifiers changed from: protected */
    public boolean beforeScheduledTaskSubmitted(long j10) {
        return j10 < this.nextWakeupNanos.get();
    }

    /* access modifiers changed from: package-private */
    public void cancel(SelectionKey selectionKey) {
        selectionKey.cancel();
        int i10 = this.cancelledKeys + 1;
        this.cancelledKeys = i10;
        if (i10 >= 256) {
            this.cancelledKeys = 0;
            this.needsToSelectAgain = true;
        }
    }

    /* access modifiers changed from: protected */
    public void cleanup() {
        try {
            this.selector.close();
        } catch (IOException e10) {
            logger.warn("Failed to close a selector.", (Throwable) e10);
        }
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    /* access modifiers changed from: protected */
    public Queue<Runnable> newTaskQueue(int i10) {
        return newTaskQueue0(i10);
    }

    public void rebuildSelector() {
        if (!inEventLoop()) {
            execute(new Runnable() {
                public void run() {
                    NioEventLoop.this.rebuildSelector0();
                }
            });
        } else {
            rebuildSelector0();
        }
    }

    public void register(final SelectableChannel selectableChannel, final int i10, final NioTask<?> nioTask) {
        ObjectUtil.checkNotNull(selectableChannel, "ch");
        if (i10 == 0) {
            throw new IllegalArgumentException("interestOps must be non-zero.");
        } else if (((~selectableChannel.validOps()) & i10) == 0) {
            ObjectUtil.checkNotNull(nioTask, "task");
            if (isShutdown()) {
                throw new IllegalStateException("event loop shut down");
            } else if (inEventLoop()) {
                register0(selectableChannel, i10, nioTask);
            } else {
                try {
                    submit((Runnable) new Runnable() {
                        public void run() {
                            NioEventLoop.this.register0(selectableChannel, i10, nioTask);
                        }
                    }).sync();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } else {
            throw new IllegalArgumentException("invalid interestOps: " + i10 + "(validOps: " + selectableChannel.validOps() + ')');
        }
    }

    public int registeredChannels() {
        return this.selector.keys().size() - this.cancelledKeys;
    }

    public Iterator<Channel> registeredChannelsIterator() {
        Set<SelectionKey> keys = this.selector.keys();
        return keys.isEmpty() ? SingleThreadEventLoop.ChannelsReadOnlyIterator.empty() : new Iterator<Channel>(keys) {
            boolean isDone;
            Channel next;
            final Iterator<SelectionKey> selectionKeyIterator;
            final /* synthetic */ Set val$keys;

            {
                this.val$keys = r2;
                this.selectionKeyIterator = ((Set) ObjectUtil.checkNotNull(r2, "selectionKeys")).iterator();
            }

            private Channel nextOrDone() {
                Iterator<SelectionKey> it2 = this.selectionKeyIterator;
                while (it2.hasNext()) {
                    SelectionKey next2 = it2.next();
                    if (next2.isValid()) {
                        Object attachment = next2.attachment();
                        if (attachment instanceof AbstractNioChannel) {
                            return (AbstractNioChannel) attachment;
                        }
                    }
                }
                this.isDone = true;
                return null;
            }

            public boolean hasNext() {
                if (this.isDone) {
                    return false;
                }
                if (this.next != null) {
                    return true;
                }
                Channel nextOrDone = nextOrDone();
                this.next = nextOrDone;
                return nextOrDone != null;
            }

            public Channel next() {
                if (!this.isDone) {
                    Channel channel = this.next;
                    if (channel == null && (channel = nextOrDone()) == null) {
                        throw new NoSuchElementException();
                    }
                    this.next = nextOrDone();
                    return channel;
                }
                throw new NoSuchElementException();
            }

            public void remove() {
                throw new UnsupportedOperationException("remove");
            }
        };
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x010f, code lost:
        closeAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0116, code lost:
        if (confirmShutdown() != false) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0118, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0124, code lost:
        r3.debug(java.nio.channels.CancelledKeyException.class.getSimpleName() + " raised by a Selector {} - JDK bug?", r8.selector, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0146, code lost:
        closeAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x014d, code lost:
        if (confirmShutdown() != false) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x014f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0002, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0002, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0029, code lost:
        handleLoopException(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0064, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        runAllTasks();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0068, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0087, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0088, code lost:
        runAllTasks(((java.lang.System.nanoTime() - r4) * ((long) (100 - r3))) / ((long) r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0096, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00db, code lost:
        r2 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00dd, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00df, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r2 != -1) goto L_0x0052;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x010f A[Catch:{ Error -> 0x0119, all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0124 A[Catch:{ CancelledKeyException -> 0x0103, Error -> 0x00dd, all -> 0x0100, all -> 0x0152 }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0146 A[Catch:{ Error -> 0x0150, all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0002 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0002 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0002 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0028 A[ExcHandler: all (r2v11 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r1 
      PHI: (r1v15 int) = (r1v6 int), (r1v7 int), (r1v17 int), (r1v1 int) binds: [B:115:0x0140, B:102:0x0109, B:66:0x00c2, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE], Splitter:B:115:0x0140] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c8 A[Catch:{ Error -> 0x00d2, all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00dd A[ExcHandler: Error (r0v6 'e' java.lang.Error A[CUSTOM_DECLARE]), Splitter:B:32:0x0054] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r8 = this;
            r0 = 0
        L_0x0001:
            r1 = r0
        L_0x0002:
            io.netty.channel.SelectStrategy r2 = r8.selectStrategy     // Catch:{ IOException -> 0x00e1 }
            io.netty.util.IntSupplier r3 = r8.selectNowSupplier     // Catch:{ IOException -> 0x00e1 }
            boolean r4 = r8.hasTasks()     // Catch:{ IOException -> 0x00e1 }
            int r2 = r2.calculateStrategy(r3, r4)     // Catch:{ IOException -> 0x00e1 }
            r3 = -3
            if (r2 == r3) goto L_0x002f
            r3 = -2
            if (r2 == r3) goto L_0x0018
            r3 = -1
            if (r2 == r3) goto L_0x002f
            goto L_0x0052
        L_0x0018:
            boolean r2 = r8.isShuttingDown()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            r8.closeAll()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            boolean r2 = r8.confirmShutdown()     // Catch:{ Error -> 0x002d, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            return
        L_0x0028:
            r2 = move-exception
            handleLoopException(r2)
            goto L_0x0002
        L_0x002d:
            r0 = move-exception
            throw r0
        L_0x002f:
            long r3 = r8.nextScheduledTaskDeadlineNanos()     // Catch:{ IOException -> 0x00e1 }
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x003e
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x003e:
            java.util.concurrent.atomic.AtomicLong r7 = r8.nextWakeupNanos     // Catch:{ IOException -> 0x00e1 }
            r7.set(r3)     // Catch:{ IOException -> 0x00e1 }
            boolean r7 = r8.hasTasks()     // Catch:{ all -> 0x00d4 }
            if (r7 != 0) goto L_0x004d
            int r2 = r8.select(r3)     // Catch:{ all -> 0x00d4 }
        L_0x004d:
            java.util.concurrent.atomic.AtomicLong r3 = r8.nextWakeupNanos     // Catch:{ IOException -> 0x00e1 }
            r3.lazySet(r5)     // Catch:{ IOException -> 0x00e1 }
        L_0x0052:
            int r1 = r1 + 1
            r8.cancelledKeys = r0     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            r8.needsToSelectAgain = r0     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            int r3 = r8.ioRatio     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            r4 = 100
            if (r3 != r4) goto L_0x006e
            if (r2 <= 0) goto L_0x0069
            r8.processSelectedKeys()     // Catch:{ all -> 0x0064 }
            goto L_0x0069
        L_0x0064:
            r2 = move-exception
            r8.runAllTasks()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            throw r2     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
        L_0x0069:
            boolean r3 = r8.runAllTasks()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            goto L_0x009d
        L_0x006e:
            if (r2 <= 0) goto L_0x0097
            long r4 = java.lang.System.nanoTime()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            r8.processSelectedKeys()     // Catch:{ all -> 0x0087 }
            long r6 = java.lang.System.nanoTime()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 - r4
            int r4 = 100 - r3
            long r4 = (long) r4     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 * r4
            long r3 = (long) r3     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 / r3
            boolean r3 = r8.runAllTasks(r6)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            goto L_0x009d
        L_0x0087:
            r2 = move-exception
            long r6 = java.lang.System.nanoTime()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 - r4
            int r4 = 100 - r3
            long r4 = (long) r4     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 * r4
            long r3 = (long) r3     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            long r6 = r6 / r3
            r8.runAllTasks(r6)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            throw r2     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
        L_0x0097:
            r3 = 0
            boolean r3 = r8.runAllTasks(r3)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
        L_0x009d:
            if (r3 != 0) goto L_0x00a9
            if (r2 <= 0) goto L_0x00a2
            goto L_0x00a9
        L_0x00a2:
            boolean r2 = r8.unexpectedSelectorWakeup(r1)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            if (r2 == 0) goto L_0x00c2
            goto L_0x00c1
        L_0x00a9:
            r2 = 3
            if (r1 <= r2) goto L_0x00c1
            io.netty.util.internal.logging.InternalLogger r2 = logger     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            boolean r3 = r2.isDebugEnabled()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            if (r3 == 0) goto L_0x00c1
            java.lang.String r3 = "Selector.select() returned prematurely {} times in a row for Selector {}."
            int r4 = r1 + -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            java.nio.channels.Selector r5 = r8.selector     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            r2.debug(r3, r4, r5)     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
        L_0x00c1:
            r1 = r0
        L_0x00c2:
            boolean r2 = r8.isShuttingDown()     // Catch:{ Error -> 0x00d2, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            r8.closeAll()     // Catch:{ Error -> 0x00d2, all -> 0x0028 }
            boolean r2 = r8.confirmShutdown()     // Catch:{ Error -> 0x00d2, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            return
        L_0x00d2:
            r0 = move-exception
            throw r0
        L_0x00d4:
            r2 = move-exception
            java.util.concurrent.atomic.AtomicLong r3 = r8.nextWakeupNanos     // Catch:{ IOException -> 0x00e1 }
            r3.lazySet(r5)     // Catch:{ IOException -> 0x00e1 }
            throw r2     // Catch:{ IOException -> 0x00e1 }
        L_0x00db:
            r2 = move-exception
            goto L_0x0106
        L_0x00dd:
            r0 = move-exception
            goto L_0x011b
        L_0x00df:
            r2 = move-exception
            goto L_0x011c
        L_0x00e1:
            r2 = move-exception
            r8.rebuildSelector0()     // Catch:{ CancelledKeyException -> 0x00df, Error -> 0x00dd, all -> 0x00db }
            handleLoopException(r2)     // Catch:{ CancelledKeyException -> 0x0103, Error -> 0x00dd, all -> 0x0100 }
            boolean r1 = r8.isShuttingDown()     // Catch:{ Error -> 0x00fe, all -> 0x00f8 }
            if (r1 == 0) goto L_0x0001
            r8.closeAll()     // Catch:{ Error -> 0x00fe, all -> 0x00f8 }
            boolean r1 = r8.confirmShutdown()     // Catch:{ Error -> 0x00fe, all -> 0x00f8 }
            if (r1 == 0) goto L_0x0001
            return
        L_0x00f8:
            r1 = move-exception
            handleLoopException(r1)
            goto L_0x0001
        L_0x00fe:
            r0 = move-exception
            throw r0
        L_0x0100:
            r2 = move-exception
            r1 = r0
            goto L_0x0106
        L_0x0103:
            r2 = move-exception
            r1 = r0
            goto L_0x011c
        L_0x0106:
            handleLoopException(r2)     // Catch:{ all -> 0x0152 }
            boolean r2 = r8.isShuttingDown()     // Catch:{ Error -> 0x0119, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            r8.closeAll()     // Catch:{ Error -> 0x0119, all -> 0x0028 }
            boolean r2 = r8.confirmShutdown()     // Catch:{ Error -> 0x0119, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            return
        L_0x0119:
            r0 = move-exception
            throw r0
        L_0x011b:
            throw r0     // Catch:{ all -> 0x0152 }
        L_0x011c:
            io.netty.util.internal.logging.InternalLogger r3 = logger     // Catch:{ all -> 0x0152 }
            boolean r4 = r3.isDebugEnabled()     // Catch:{ all -> 0x0152 }
            if (r4 == 0) goto L_0x0140
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0152 }
            r4.<init>()     // Catch:{ all -> 0x0152 }
            java.lang.Class<java.nio.channels.CancelledKeyException> r5 = java.nio.channels.CancelledKeyException.class
            java.lang.String r5 = r5.getSimpleName()     // Catch:{ all -> 0x0152 }
            r4.append(r5)     // Catch:{ all -> 0x0152 }
            java.lang.String r5 = " raised by a Selector {} - JDK bug?"
            r4.append(r5)     // Catch:{ all -> 0x0152 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0152 }
            java.nio.channels.Selector r5 = r8.selector     // Catch:{ all -> 0x0152 }
            r3.debug(r4, r5, r2)     // Catch:{ all -> 0x0152 }
        L_0x0140:
            boolean r2 = r8.isShuttingDown()     // Catch:{ Error -> 0x0150, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            r8.closeAll()     // Catch:{ Error -> 0x0150, all -> 0x0028 }
            boolean r2 = r8.confirmShutdown()     // Catch:{ Error -> 0x0150, all -> 0x0028 }
            if (r2 == 0) goto L_0x0002
            return
        L_0x0150:
            r0 = move-exception
            throw r0
        L_0x0152:
            r0 = move-exception
            boolean r1 = r8.isShuttingDown()     // Catch:{ Error -> 0x0168, all -> 0x0163 }
            if (r1 == 0) goto L_0x0167
            r8.closeAll()     // Catch:{ Error -> 0x0168, all -> 0x0163 }
            boolean r1 = r8.confirmShutdown()     // Catch:{ Error -> 0x0168, all -> 0x0163 }
            if (r1 == 0) goto L_0x0167
            return
        L_0x0163:
            r1 = move-exception
            handleLoopException(r1)
        L_0x0167:
            throw r0
        L_0x0168:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.nio.NioEventLoop.run():void");
    }

    /* access modifiers changed from: package-private */
    public int selectNow() throws IOException {
        return this.selector.selectNow();
    }

    public SelectorProvider selectorProvider() {
        return this.provider;
    }

    public void setIoRatio(int i10) {
        if (i10 <= 0 || i10 > 100) {
            throw new IllegalArgumentException("ioRatio: " + i10 + " (expected: 0 < ioRatio <= 100)");
        }
        this.ioRatio = i10;
    }

    /* access modifiers changed from: package-private */
    public Selector unwrappedSelector() {
        return this.unwrappedSelector;
    }

    /* access modifiers changed from: protected */
    public void wakeup(boolean z10) {
        if (!z10 && this.nextWakeupNanos.getAndSet(-1) != -1) {
            this.selector.wakeup();
        }
    }
}
