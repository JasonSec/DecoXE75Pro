package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.epoll.AbstractEpollChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.AbstractScheduledEventExecutor;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.xbill.DNS.TTL;

public class EpollEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long AWAKE = -1;
    private static final long EPOLL_WAIT_MILLIS_THRESHOLD = SystemPropertyUtil.getLong("io.netty.channel.epoll.epollWaitThreshold", 10);
    private static final long MAX_SCHEDULED_TIMERFD_NS = 999999999;
    private static final long NONE = Long.MAX_VALUE;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) EpollEventLoop.class);
    private final boolean allowGrowing;
    private final IntObjectMap<AbstractEpollChannel> channels = new IntObjectHashMap(4096);
    private NativeDatagramPacketArray datagramPacketArray;
    private FileDescriptor epollFd;
    private FileDescriptor eventFd;
    private final EpollEventArray events;
    private volatile int ioRatio = 50;
    private IovArray iovArray;
    private final AtomicLong nextWakeupNanos = new AtomicLong(-1);
    private boolean pendingWakeup;
    private final IntSupplier selectNowSupplier = new IntSupplier() {
        public int get() throws Exception {
            return EpollEventLoop.this.epollWaitNow();
        }
    };
    private final SelectStrategy selectStrategy;
    private FileDescriptor timerFd;

    static {
        Epoll.ensureAvailability();
    }

    EpollEventLoop(EventLoopGroup eventLoopGroup, Executor executor, int i10, SelectStrategy selectStrategy2, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) {
        super(eventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        EpollEventArray epollEventArray;
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy2, "strategy");
        if (i10 == 0) {
            this.allowGrowing = true;
            epollEventArray = new EpollEventArray(4096);
        } else {
            this.allowGrowing = false;
            epollEventArray = new EpollEventArray(i10);
        }
        this.events = epollEventArray;
        openFileDescriptors();
    }

    private void closeAll() {
        for (AbstractEpollChannel abstractEpollChannel : (AbstractEpollChannel[]) this.channels.values().toArray(new AbstractEpollChannel[0])) {
            abstractEpollChannel.unsafe().close(abstractEpollChannel.unsafe().voidPromise());
        }
    }

    private static void closeFileDescriptor(FileDescriptor fileDescriptor) {
        if (fileDescriptor != null) {
            try {
                fileDescriptor.close();
            } catch (Exception unused) {
            }
        }
    }

    private int epollBusyWait() throws IOException {
        return Native.epollBusyWait(this.epollFd, this.events);
    }

    private long epollWait(long j10) throws IOException {
        if (j10 == Long.MAX_VALUE) {
            return Native.epollWait(this.epollFd, this.events, this.timerFd, Integer.MAX_VALUE, 0, EPOLL_WAIT_MILLIS_THRESHOLD);
        }
        long deadlineToDelayNanos = AbstractScheduledEventExecutor.deadlineToDelayNanos(j10);
        int min = (int) Math.min(deadlineToDelayNanos / 1000000000, TTL.MAX_VALUE);
        return Native.epollWait(this.epollFd, this.events, this.timerFd, min, (int) Math.min(deadlineToDelayNanos - (((long) min) * 1000000000), MAX_SCHEDULED_TIMERFD_NS), EPOLL_WAIT_MILLIS_THRESHOLD);
    }

    private int epollWaitNoTimerChange() throws IOException {
        return Native.epollWait(this.epollFd, this.events, false);
    }

    /* access modifiers changed from: private */
    public int epollWaitNow() throws IOException {
        return Native.epollWait(this.epollFd, this.events, true);
    }

    private int epollWaitTimeboxed() throws IOException {
        return Native.epollWait(this.epollFd, this.events, 1000);
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i10) {
        return i10 == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i10);
    }

    private boolean processReady(EpollEventArray epollEventArray, int i10) {
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            int fd2 = epollEventArray.fd(i11);
            if (fd2 == this.eventFd.intValue()) {
                this.pendingWakeup = false;
            } else if (fd2 == this.timerFd.intValue()) {
                z10 = true;
            } else {
                long events2 = (long) epollEventArray.events(i11);
                AbstractEpollChannel abstractEpollChannel = this.channels.get(fd2);
                if (abstractEpollChannel != null) {
                    AbstractEpollChannel.AbstractEpollUnsafe abstractEpollUnsafe = (AbstractEpollChannel.AbstractEpollUnsafe) abstractEpollChannel.unsafe();
                    int i12 = Native.EPOLLERR;
                    if ((((long) (Native.EPOLLOUT | i12)) & events2) != 0) {
                        abstractEpollUnsafe.epollOutReady();
                    }
                    if ((((long) (i12 | Native.EPOLLIN)) & events2) != 0) {
                        abstractEpollUnsafe.epollInReady();
                    }
                    if ((events2 & ((long) Native.EPOLLRDHUP)) != 0) {
                        abstractEpollUnsafe.epollRdHupReady();
                    }
                } else {
                    try {
                        Native.epollCtlDel(this.epollFd.intValue(), fd2);
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void add(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int intValue = abstractEpollChannel.socket.intValue();
        Native.epollCtlAdd(this.epollFd.intValue(), intValue, abstractEpollChannel.flags);
        AbstractEpollChannel put = this.channels.put(intValue, abstractEpollChannel);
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
    public NativeDatagramPacketArray cleanDatagramPacketArray() {
        NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
        if (nativeDatagramPacketArray == null) {
            this.datagramPacketArray = new NativeDatagramPacketArray();
        } else {
            nativeDatagramPacketArray.clear();
        }
        return this.datagramPacketArray;
    }

    /* access modifiers changed from: package-private */
    public IovArray cleanIovArray() {
        IovArray iovArray2 = this.iovArray;
        if (iovArray2 == null) {
            this.iovArray = new IovArray();
        } else {
            iovArray2.clear();
        }
        return this.iovArray;
    }

    /* access modifiers changed from: protected */
    public void cleanup() {
        try {
            closeFileDescriptors();
            IovArray iovArray2 = this.iovArray;
            if (iovArray2 != null) {
                iovArray2.release();
                this.iovArray = null;
            }
            NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
            if (nativeDatagramPacketArray != null) {
                nativeDatagramPacketArray.release();
                this.datagramPacketArray = null;
            }
            this.events.free();
        } catch (Throwable th2) {
            if (this.iovArray != null) {
                this.iovArray.release();
                this.iovArray = null;
            }
            NativeDatagramPacketArray nativeDatagramPacketArray2 = this.datagramPacketArray;
            if (nativeDatagramPacketArray2 != null) {
                nativeDatagramPacketArray2.release();
                this.datagramPacketArray = null;
            }
            this.events.free();
            throw th2;
        }
    }

    public void closeFileDescriptors() {
        while (true) {
            if (this.pendingWakeup) {
                try {
                    int epollWaitTimeboxed = epollWaitTimeboxed();
                    if (epollWaitTimeboxed == 0) {
                        break;
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= epollWaitTimeboxed) {
                            break;
                        } else if (this.events.fd(i10) == this.eventFd.intValue()) {
                            this.pendingWakeup = false;
                            break;
                        } else {
                            i10++;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        try {
            this.eventFd.close();
        } catch (IOException e10) {
            logger.warn("Failed to close the event fd.", (Throwable) e10);
        }
        try {
            this.timerFd.close();
        } catch (IOException e11) {
            logger.warn("Failed to close the timer fd.", (Throwable) e11);
        }
        try {
            this.epollFd.close();
        } catch (IOException e12) {
            logger.warn("Failed to close the epoll fd.", (Throwable) e12);
        }
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    /* access modifiers changed from: package-private */
    public void handleLoopException(Throwable th2) {
        logger.warn("Unexpected exception in the selector loop.", th2);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public void modify(AbstractEpollChannel abstractEpollChannel) throws IOException {
        Native.epollCtlMod(this.epollFd.intValue(), abstractEpollChannel.socket.intValue(), abstractEpollChannel.flags);
    }

    /* access modifiers changed from: protected */
    public Queue<Runnable> newTaskQueue(int i10) {
        return newTaskQueue0(i10);
    }

    public void openFileDescriptors() {
        FileDescriptor fileDescriptor;
        FileDescriptor fileDescriptor2;
        FileDescriptor fileDescriptor3 = null;
        try {
            FileDescriptor newEpollCreate = Native.newEpollCreate();
            try {
                this.epollFd = newEpollCreate;
                fileDescriptor = Native.newEventFd();
                try {
                    this.eventFd = fileDescriptor;
                    int intValue = newEpollCreate.intValue();
                    int intValue2 = fileDescriptor.intValue();
                    int i10 = Native.EPOLLIN;
                    int i11 = Native.EPOLLET;
                    Native.epollCtlAdd(intValue, intValue2, i10 | i11);
                    fileDescriptor3 = Native.newTimerFd();
                    this.timerFd = fileDescriptor3;
                    Native.epollCtlAdd(newEpollCreate.intValue(), fileDescriptor3.intValue(), i10 | i11);
                } catch (IOException e10) {
                    throw new IllegalStateException("Unable to add eventFd filedescriptor to epoll", e10);
                } catch (IOException e11) {
                    throw new IllegalStateException("Unable to add timerFd filedescriptor to epoll", e11);
                } catch (Throwable th2) {
                    th = th2;
                    FileDescriptor fileDescriptor4 = newEpollCreate;
                    fileDescriptor2 = fileDescriptor3;
                    fileDescriptor3 = fileDescriptor4;
                    closeFileDescriptor(fileDescriptor3);
                    closeFileDescriptor(fileDescriptor);
                    closeFileDescriptor(fileDescriptor2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileDescriptor = null;
                fileDescriptor3 = newEpollCreate;
                fileDescriptor2 = null;
                closeFileDescriptor(fileDescriptor3);
                closeFileDescriptor(fileDescriptor);
                closeFileDescriptor(fileDescriptor2);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor2 = null;
            fileDescriptor = null;
            closeFileDescriptor(fileDescriptor3);
            closeFileDescriptor(fileDescriptor);
            closeFileDescriptor(fileDescriptor2);
            throw th;
        }
    }

    public int registeredChannels() {
        return this.channels.size();
    }

    public Iterator<Channel> registeredChannelsIterator() {
        IntObjectMap<AbstractEpollChannel> intObjectMap = this.channels;
        return intObjectMap.isEmpty() ? SingleThreadEventLoop.ChannelsReadOnlyIterator.empty() : new SingleThreadEventLoop.ChannelsReadOnlyIterator(intObjectMap.values());
    }

    /* access modifiers changed from: package-private */
    public void remove(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int intValue = abstractEpollChannel.socket.intValue();
        AbstractEpollChannel remove = this.channels.remove(intValue);
        if (remove != null && remove != abstractEpollChannel) {
            this.channels.put(intValue, remove);
        } else if (abstractEpollChannel.isOpen()) {
            Native.epollCtlDel(this.epollFd.intValue(), intValue);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ac, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ad, code lost:
        handleLoopException(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00b3, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0127, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0128, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ac A[ExcHandler: all (r4v3 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r2 
      PHI: (r2v4 long) = (r2v3 long), (r2v6 long), (r2v1 long) binds: [B:96:0x012d, B:86:0x0117, B:45:0x009b] A[DONT_GENERATE, DONT_INLINE], Splitter:B:45:0x009b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r12 = this;
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = r0
        L_0x0006:
            io.netty.channel.SelectStrategy r4 = r12.selectStrategy     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            io.netty.util.IntSupplier r5 = r12.selectNowSupplier     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            boolean r6 = r12.hasTasks()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r4 = r4.calculateStrategy(r5, r6)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r5 = -3
            if (r4 == r5) goto L_0x00b4
            r5 = -2
            if (r4 == r5) goto L_0x009b
            r5 = -1
            if (r4 == r5) goto L_0x001d
            goto L_0x00b8
        L_0x001d:
            boolean r5 = r12.pendingWakeup     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            if (r5 == 0) goto L_0x003b
            int r4 = r12.epollWaitTimeboxed()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            if (r4 == 0) goto L_0x0029
            goto L_0x00b8
        L_0x0029:
            io.netty.util.internal.logging.InternalLogger r5 = logger     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            java.lang.String r6 = "Missed eventfd write (not seen after > 1 second)"
            r5.warn((java.lang.String) r6)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r5 = 0
            r12.pendingWakeup = r5     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            boolean r5 = r12.hasTasks()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            if (r5 == 0) goto L_0x003b
            goto L_0x00b8
        L_0x003b:
            long r5 = r12.nextScheduledTaskDeadlineNanos()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r7 = -1
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0046
            r5 = r0
        L_0x0046:
            java.util.concurrent.atomic.AtomicLong r9 = r12.nextWakeupNanos     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r9.set(r5)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r9 = 1
            boolean r10 = r12.hasTasks()     // Catch:{ all -> 0x0083 }
            if (r10 != 0) goto L_0x006c
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x005b
            int r4 = r12.epollWaitNoTimerChange()     // Catch:{ all -> 0x0083 }
            goto L_0x006c
        L_0x005b:
            long r10 = r12.epollWait(r5)     // Catch:{ all -> 0x0083 }
            int r4 = io.netty.channel.epoll.Native.epollReady(r10)     // Catch:{ all -> 0x0083 }
            boolean r2 = io.netty.channel.epoll.Native.epollTimerWasUsed(r10)     // Catch:{ all -> 0x0083 }
            if (r2 == 0) goto L_0x006a
            goto L_0x006b
        L_0x006a:
            r5 = r0
        L_0x006b:
            r2 = r5
        L_0x006c:
            java.util.concurrent.atomic.AtomicLong r5 = r12.nextWakeupNanos     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r5 = r5.get()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0080
            java.util.concurrent.atomic.AtomicLong r5 = r12.nextWakeupNanos     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r5 = r5.getAndSet(r7)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x00b8
        L_0x0080:
            r12.pendingWakeup = r9     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            goto L_0x00b8
        L_0x0083:
            r4 = move-exception
            java.util.concurrent.atomic.AtomicLong r5 = r12.nextWakeupNanos     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r5 = r5.get()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0098
            java.util.concurrent.atomic.AtomicLong r5 = r12.nextWakeupNanos     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r5 = r5.getAndSet(r7)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x009a
        L_0x0098:
            r12.pendingWakeup = r9     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x009a:
            throw r4     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x009b:
            boolean r4 = r12.isShuttingDown()     // Catch:{ Error -> 0x00b2, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            r12.closeAll()     // Catch:{ Error -> 0x00b2, all -> 0x00ac }
            boolean r4 = r12.confirmShutdown()     // Catch:{ Error -> 0x00b2, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            goto L_0x0151
        L_0x00ac:
            r4 = move-exception
            r12.handleLoopException(r4)
            goto L_0x0006
        L_0x00b2:
            r0 = move-exception
            throw r0
        L_0x00b4:
            int r4 = r12.epollBusyWait()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x00b8:
            int r5 = r12.ioRatio     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r6 = 100
            if (r5 != r6) goto L_0x00d3
            if (r4 <= 0) goto L_0x00cf
            io.netty.channel.epoll.EpollEventArray r5 = r12.events     // Catch:{ all -> 0x00ca }
            boolean r5 = r12.processReady(r5, r4)     // Catch:{ all -> 0x00ca }
            if (r5 == 0) goto L_0x00cf
            r2 = r0
            goto L_0x00cf
        L_0x00ca:
            r4 = move-exception
            r12.runAllTasks()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            throw r4     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x00cf:
            r12.runAllTasks()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            goto L_0x0106
        L_0x00d3:
            if (r4 <= 0) goto L_0x0101
            long r6 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            io.netty.channel.epoll.EpollEventArray r8 = r12.events     // Catch:{ all -> 0x00f1 }
            boolean r8 = r12.processReady(r8, r4)     // Catch:{ all -> 0x00f1 }
            if (r8 == 0) goto L_0x00e2
            r2 = r0
        L_0x00e2:
            long r8 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 - r6
            int r6 = 100 - r5
            long r6 = (long) r6     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 * r6
            long r5 = (long) r5     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 / r5
            r12.runAllTasks(r8)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            goto L_0x0106
        L_0x00f1:
            r4 = move-exception
            long r8 = java.lang.System.nanoTime()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 - r6
            int r6 = 100 - r5
            long r6 = (long) r6     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 * r6
            long r5 = (long) r5     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            long r8 = r8 / r5
            r12.runAllTasks(r8)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            throw r4     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x0101:
            r5 = 0
            r12.runAllTasks(r5)     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x0106:
            boolean r5 = r12.allowGrowing     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            if (r5 == 0) goto L_0x0117
            io.netty.channel.epoll.EpollEventArray r5 = r12.events     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            int r5 = r5.length()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            if (r4 != r5) goto L_0x0117
            io.netty.channel.epoll.EpollEventArray r4 = r12.events     // Catch:{ Error -> 0x013f, all -> 0x0129 }
            r4.increase()     // Catch:{ Error -> 0x013f, all -> 0x0129 }
        L_0x0117:
            boolean r4 = r12.isShuttingDown()     // Catch:{ Error -> 0x0127, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            r12.closeAll()     // Catch:{ Error -> 0x0127, all -> 0x00ac }
            boolean r4 = r12.confirmShutdown()     // Catch:{ Error -> 0x0127, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            goto L_0x0151
        L_0x0127:
            r0 = move-exception
            throw r0
        L_0x0129:
            r4 = move-exception
            r12.handleLoopException(r4)     // Catch:{ all -> 0x0141 }
            boolean r4 = r12.isShuttingDown()     // Catch:{ Error -> 0x013d, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            r12.closeAll()     // Catch:{ Error -> 0x013d, all -> 0x00ac }
            boolean r4 = r12.confirmShutdown()     // Catch:{ Error -> 0x013d, all -> 0x00ac }
            if (r4 == 0) goto L_0x0006
            goto L_0x0151
        L_0x013d:
            r0 = move-exception
            throw r0
        L_0x013f:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0141 }
        L_0x0141:
            r0 = move-exception
            boolean r1 = r12.isShuttingDown()     // Catch:{ Error -> 0x0157, all -> 0x0152 }
            if (r1 == 0) goto L_0x0156
            r12.closeAll()     // Catch:{ Error -> 0x0157, all -> 0x0152 }
            boolean r1 = r12.confirmShutdown()     // Catch:{ Error -> 0x0157, all -> 0x0152 }
            if (r1 == 0) goto L_0x0156
        L_0x0151:
            return
        L_0x0152:
            r1 = move-exception
            r12.handleLoopException(r1)
        L_0x0156:
            throw r0
        L_0x0157:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.epoll.EpollEventLoop.run():void");
    }

    public void setIoRatio(int i10) {
        if (i10 <= 0 || i10 > 100) {
            throw new IllegalArgumentException("ioRatio: " + i10 + " (expected: 0 < ioRatio <= 100)");
        }
        this.ioRatio = i10;
    }

    /* access modifiers changed from: protected */
    public void wakeup(boolean z10) {
        if (!z10 && this.nextWakeupNanos.getAndSet(-1) != -1) {
            Native.eventFdWrite(this.eventFd.intValue(), 1);
        }
    }
}
