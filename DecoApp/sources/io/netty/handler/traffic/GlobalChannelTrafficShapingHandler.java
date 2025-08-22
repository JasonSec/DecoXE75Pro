package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import io.netty.util.Attribute;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.net.nntp.h;

@ChannelHandler.Sharable
public class GlobalChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
    private static final float DEFAULT_ACCELERATION = -0.1f;
    private static final float DEFAULT_DEVIATION = 0.1f;
    private static final float DEFAULT_SLOWDOWN = 0.4f;
    private static final float MAX_DEVIATION = 0.4f;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) GlobalChannelTrafficShapingHandler.class);
    private volatile float accelerationFactor;
    final ConcurrentMap<Integer, PerChannel> channelQueues = PlatformDependent.newConcurrentHashMap();
    private final AtomicLong cumulativeReadBytes = new AtomicLong();
    private final AtomicLong cumulativeWrittenBytes = new AtomicLong();
    private volatile float maxDeviation;
    volatile long maxGlobalWriteSize = 419430400;
    private final AtomicLong queuesSize = new AtomicLong();
    private volatile long readChannelLimit;
    private volatile boolean readDeviationActive;
    private volatile float slowDownFactor;
    private volatile long writeChannelLimit;
    private volatile boolean writeDeviationActive;

    static final class PerChannel {
        TrafficCounter channelTrafficCounter;
        long lastReadTimestamp;
        long lastWriteTimestamp;
        ArrayDeque<ToSend> messagesQueue;
        long queueSize;

        PerChannel() {
        }
    }

    private static final class ToSend {
        final ChannelPromise promise;
        final long relativeTimeAction;
        final long size;
        final Object toSend;

        private ToSend(long j10, Object obj, long j11, ChannelPromise channelPromise) {
            this.relativeTimeAction = j10;
            this.toSend = obj;
            this.size = j11;
            this.promise = channelPromise;
        }
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService) {
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j10) {
        super(j10);
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j10, long j11, long j12, long j13) {
        super(j10, j11);
        this.writeChannelLimit = j12;
        this.readChannelLimit = j13;
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j10, long j11, long j12, long j13, long j14) {
        super(j10, j11, j14);
        this.writeChannelLimit = j12;
        this.readChannelLimit = j13;
        createGlobalTrafficCounter(scheduledExecutorService);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GlobalChannelTrafficShapingHandler(ScheduledExecutorService scheduledExecutorService, long j10, long j11, long j12, long j13, long j14, long j15) {
        super(j10, j11, j14, j15);
        createGlobalTrafficCounter(scheduledExecutorService);
        this.writeChannelLimit = j12;
        this.readChannelLimit = j13;
    }

    private long computeBalancedWait(float f10, float f11, long j10) {
        float f12;
        if (f11 == 0.0f) {
            return j10;
        }
        float f13 = f10 / f11;
        if (f13 <= this.maxDeviation) {
            f12 = this.accelerationFactor;
        } else if (f13 < 1.0f - this.maxDeviation) {
            return j10;
        } else {
            f12 = this.slowDownFactor;
            if (j10 < 10) {
                j10 = 10;
            }
        }
        return (long) (((float) j10) * f12);
    }

    private void computeDeviationCumulativeBytes() {
        long j10 = 0;
        long j11 = Long.MAX_VALUE;
        long j12 = Long.MAX_VALUE;
        long j13 = 0;
        for (PerChannel next : this.channelQueues.values()) {
            long cumulativeWrittenBytes2 = next.channelTrafficCounter.cumulativeWrittenBytes();
            if (j10 < cumulativeWrittenBytes2) {
                j10 = cumulativeWrittenBytes2;
            }
            if (j11 > cumulativeWrittenBytes2) {
                j11 = cumulativeWrittenBytes2;
            }
            long cumulativeReadBytes2 = next.channelTrafficCounter.cumulativeReadBytes();
            if (j13 < cumulativeReadBytes2) {
                j13 = cumulativeReadBytes2;
            }
            if (j12 > cumulativeReadBytes2) {
                j12 = cumulativeReadBytes2;
            }
        }
        boolean z10 = false;
        boolean z11 = this.channelQueues.size() > 1;
        this.readDeviationActive = z11 && j12 < j13 / 2;
        if (z11 && j11 < j10 / 2) {
            z10 = true;
        }
        this.writeDeviationActive = z10;
        this.cumulativeWrittenBytes.set(j10);
        this.cumulativeReadBytes.set(j13);
    }

    private PerChannel getOrSetPerChannel(ChannelHandlerContext channelHandlerContext) {
        Integer valueOf = Integer.valueOf(channelHandlerContext.channel().hashCode());
        PerChannel perChannel = this.channelQueues.get(valueOf);
        if (perChannel != null) {
            return perChannel;
        }
        PerChannel perChannel2 = new PerChannel();
        perChannel2.messagesQueue = new ArrayDeque<>();
        perChannel2.channelTrafficCounter = new TrafficCounter(this, (ScheduledExecutorService) null, "ChannelTC" + channelHandlerContext.channel().hashCode(), this.checkInterval);
        perChannel2.queueSize = 0;
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        perChannel2.lastReadTimestamp = milliSecondFromNano;
        perChannel2.lastWriteTimestamp = milliSecondFromNano;
        this.channelQueues.put(valueOf, perChannel2);
        return perChannel2;
    }

    /* access modifiers changed from: private */
    public void sendAllValid(ChannelHandlerContext channelHandlerContext, PerChannel perChannel, long j10) {
        synchronized (perChannel) {
            Object pollFirst = perChannel.messagesQueue.pollFirst();
            while (true) {
                ToSend toSend = (ToSend) pollFirst;
                if (toSend != null) {
                    if (toSend.relativeTimeAction > j10) {
                        perChannel.messagesQueue.addFirst(toSend);
                        break;
                    }
                    long j11 = toSend.size;
                    this.trafficCounter.bytesRealWriteFlowControl(j11);
                    perChannel.channelTrafficCounter.bytesRealWriteFlowControl(j11);
                    perChannel.queueSize -= j11;
                    this.queuesSize.addAndGet(-j11);
                    channelHandlerContext.write(toSend.toSend, toSend.promise);
                    perChannel.lastWriteTimestamp = j10;
                    pollFirst = perChannel.messagesQueue.pollFirst();
                } else {
                    break;
                }
            }
            if (perChannel.messagesQueue.isEmpty()) {
                releaseWriteSuspended(channelHandlerContext);
            }
        }
        channelHandlerContext.flush();
    }

    public float accelerationFactor() {
        return this.accelerationFactor;
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        long j10;
        ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
        long calculateSize = calculateSize(obj);
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        long j11 = 0;
        if (calculateSize > 0) {
            long readTimeToWait = this.trafficCounter.readTimeToWait(calculateSize, getReadLimit(), this.maxTime, milliSecondFromNano);
            PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
            if (perChannel != null) {
                long j12 = calculateSize;
                PerChannel perChannel2 = perChannel;
                long readTimeToWait2 = perChannel.channelTrafficCounter.readTimeToWait(j12, this.readChannelLimit, this.maxTime, milliSecondFromNano);
                if (this.readDeviationActive) {
                    long cumulativeReadBytes2 = perChannel2.channelTrafficCounter.cumulativeReadBytes();
                    long j13 = this.cumulativeReadBytes.get();
                    if (cumulativeReadBytes2 > 0) {
                        j11 = cumulativeReadBytes2;
                    }
                    if (j13 < j11) {
                        j13 = j11;
                    }
                    j11 = computeBalancedWait((float) j11, (float) j13, readTimeToWait2);
                } else {
                    j11 = readTimeToWait2;
                }
            }
            if (j11 < readTimeToWait) {
                j11 = readTimeToWait;
            }
            j10 = milliSecondFromNano;
            long checkWaitReadTime = checkWaitReadTime(channelHandlerContext, j11, milliSecondFromNano);
            if (checkWaitReadTime >= 10) {
                Channel channel = channelHandlerContext.channel();
                ChannelConfig config = channel.config();
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Read Suspend: " + checkWaitReadTime + ':' + config.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext));
                }
                if (config.isAutoRead() && AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext)) {
                    config.setAutoRead(false);
                    channel.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(Boolean.TRUE);
                    Attribute<Runnable> attr = channel.attr(AbstractTrafficShapingHandler.REOPEN_TASK);
                    Runnable runnable = attr.get();
                    if (runnable == null) {
                        runnable = new AbstractTrafficShapingHandler.ReopenReadTimerTask(channelHandlerContext2);
                        attr.set(runnable);
                    }
                    channelHandlerContext.executor().schedule(runnable, checkWaitReadTime, TimeUnit.MILLISECONDS);
                    if (internalLogger.isDebugEnabled()) {
                        internalLogger.debug("Suspend final status => " + config.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext) + " will reopened at: " + checkWaitReadTime);
                    }
                }
            }
        } else {
            j10 = milliSecondFromNano;
        }
        informReadOperation(channelHandlerContext2, j10);
        channelHandlerContext.fireChannelRead(obj);
    }

    public Collection<TrafficCounter> channelTrafficCounters() {
        return new AbstractCollection<TrafficCounter>() {
            public Iterator<TrafficCounter> iterator() {
                return new Iterator<TrafficCounter>() {
                    final Iterator<PerChannel> iter;

                    {
                        this.iter = GlobalChannelTrafficShapingHandler.this.channelQueues.values().iterator();
                    }

                    public boolean hasNext() {
                        return this.iter.hasNext();
                    }

                    public TrafficCounter next() {
                        return this.iter.next().channelTrafficCounter;
                    }

                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }

            public int size() {
                return GlobalChannelTrafficShapingHandler.this.channelQueues.size();
            }
        };
    }

    /* access modifiers changed from: protected */
    public long checkWaitReadTime(ChannelHandlerContext channelHandlerContext, long j10, long j11) {
        PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
        return (perChannel == null || j10 <= this.maxTime || (j11 + j10) - perChannel.lastReadTimestamp <= this.maxTime) ? j10 : this.maxTime;
    }

    public void configureChannel(long j10, long j11) {
        this.writeChannelLimit = j10;
        this.readChannelLimit = j11;
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        for (PerChannel perChannel : this.channelQueues.values()) {
            perChannel.channelTrafficCounter.resetAccounting(milliSecondFromNano);
        }
    }

    /* access modifiers changed from: package-private */
    public void createGlobalTrafficCounter(ScheduledExecutorService scheduledExecutorService) {
        setMaxDeviation(0.1f, 0.4f, DEFAULT_ACCELERATION);
        ObjectUtil.checkNotNullWithIAE(scheduledExecutorService, "executor");
        GlobalChannelTrafficCounter globalChannelTrafficCounter = new GlobalChannelTrafficCounter(this, scheduledExecutorService, "GlobalChannelTC", this.checkInterval);
        setTrafficCounter(globalChannelTrafficCounter);
        globalChannelTrafficCounter.start();
    }

    /* access modifiers changed from: protected */
    public void doAccounting(TrafficCounter trafficCounter) {
        computeDeviationCumulativeBytes();
        super.doAccounting(trafficCounter);
    }

    public long getMaxGlobalWriteSize() {
        return this.maxGlobalWriteSize;
    }

    public long getReadChannelLimit() {
        return this.readChannelLimit;
    }

    public long getWriteChannelLimit() {
        return this.writeChannelLimit;
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        getOrSetPerChannel(channelHandlerContext);
        this.trafficCounter.resetCumulativeTime();
        super.handlerAdded(channelHandlerContext);
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.trafficCounter.resetCumulativeTime();
        Channel channel = channelHandlerContext.channel();
        PerChannel remove = this.channelQueues.remove(Integer.valueOf(channel.hashCode()));
        if (remove != null) {
            synchronized (remove) {
                if (channel.isActive()) {
                    Iterator<ToSend> it2 = remove.messagesQueue.iterator();
                    while (it2.hasNext()) {
                        ToSend next = it2.next();
                        long calculateSize = calculateSize(next.toSend);
                        this.trafficCounter.bytesRealWriteFlowControl(calculateSize);
                        remove.channelTrafficCounter.bytesRealWriteFlowControl(calculateSize);
                        remove.queueSize -= calculateSize;
                        this.queuesSize.addAndGet(-calculateSize);
                        channelHandlerContext.write(next.toSend, next.promise);
                    }
                } else {
                    this.queuesSize.addAndGet(-remove.queueSize);
                    Iterator<ToSend> it3 = remove.messagesQueue.iterator();
                    while (it3.hasNext()) {
                        Object obj = it3.next().toSend;
                        if (obj instanceof ByteBuf) {
                            ((ByteBuf) obj).release();
                        }
                    }
                }
                remove.messagesQueue.clear();
            }
        }
        releaseWriteSuspended(channelHandlerContext);
        releaseReadSuspended(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    /* access modifiers changed from: protected */
    public void informReadOperation(ChannelHandlerContext channelHandlerContext, long j10) {
        PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
        if (perChannel != null) {
            perChannel.lastReadTimestamp = j10;
        }
    }

    public float maxDeviation() {
        return this.maxDeviation;
    }

    /* access modifiers changed from: protected */
    public long maximumCumulativeReadBytes() {
        return this.cumulativeReadBytes.get();
    }

    /* access modifiers changed from: protected */
    public long maximumCumulativeWrittenBytes() {
        return this.cumulativeWrittenBytes.get();
    }

    public long queuesSize() {
        return this.queuesSize.get();
    }

    public final void release() {
        this.trafficCounter.stop();
    }

    public void setMaxDeviation(float f10, float f11, float f12) {
        if (f10 <= 0.4f) {
            ObjectUtil.checkPositiveOrZero(f11, "slowDownFactor");
            if (f12 <= 0.0f) {
                this.maxDeviation = f10;
                this.accelerationFactor = f12 + 1.0f;
                this.slowDownFactor = f11 + 1.0f;
                return;
            }
            throw new IllegalArgumentException("accelerationFactor must be <= 0");
        }
        throw new IllegalArgumentException("maxDeviation must be <= 0.4");
    }

    public void setMaxGlobalWriteSize(long j10) {
        this.maxGlobalWriteSize = ObjectUtil.checkPositive(j10, "maxGlobalWriteSize");
    }

    public void setReadChannelLimit(long j10) {
        this.readChannelLimit = j10;
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        for (PerChannel perChannel : this.channelQueues.values()) {
            perChannel.channelTrafficCounter.resetAccounting(milliSecondFromNano);
        }
    }

    public void setWriteChannelLimit(long j10) {
        this.writeChannelLimit = j10;
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        for (PerChannel perChannel : this.channelQueues.values()) {
            perChannel.channelTrafficCounter.resetAccounting(milliSecondFromNano);
        }
    }

    public float slowDownFactor() {
        return this.slowDownFactor;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009e, code lost:
        if (r2 == false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a0, code lost:
        setUserDefinedWritability(r0, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a3, code lost:
        r20 = r17;
        r21 = r12;
        r22 = r2.relativeTimeAction;
        r17.executor().schedule((java.lang.Runnable) new io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.AnonymousClass2(r16), r13, java.util.concurrent.TimeUnit.MILLISECONDS);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00bd, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void submitWrite(io.netty.channel.ChannelHandlerContext r17, java.lang.Object r18, long r19, long r21, long r23, io.netty.channel.ChannelPromise r25) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r10 = r19
            r2 = r23
            io.netty.channel.Channel r4 = r17.channel()
            int r4 = r4.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.util.concurrent.ConcurrentMap<java.lang.Integer, io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel> r5 = r1.channelQueues
            java.lang.Object r4 = r5.get(r4)
            io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel r4 = (io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.PerChannel) r4
            if (r4 != 0) goto L_0x0022
            io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$PerChannel r4 = r16.getOrSetPerChannel(r17)
        L_0x0022:
            r12 = r4
            monitor-enter(r12)
            r4 = 0
            int r4 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x0047
            java.util.ArrayDeque<io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$ToSend> r4 = r12.messagesQueue     // Catch:{ all -> 0x00be }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x00be }
            if (r4 == 0) goto L_0x0047
            io.netty.handler.traffic.TrafficCounter r4 = r1.trafficCounter     // Catch:{ all -> 0x00be }
            r4.bytesRealWriteFlowControl(r10)     // Catch:{ all -> 0x00be }
            io.netty.handler.traffic.TrafficCounter r4 = r12.channelTrafficCounter     // Catch:{ all -> 0x00be }
            r4.bytesRealWriteFlowControl(r10)     // Catch:{ all -> 0x00be }
            r5 = r18
            r8 = r25
            r0.write(r5, r8)     // Catch:{ all -> 0x00be }
            r12.lastWriteTimestamp = r2     // Catch:{ all -> 0x00be }
            monitor-exit(r12)     // Catch:{ all -> 0x00be }
            return
        L_0x0047:
            r5 = r18
            r8 = r25
            long r6 = r1.maxTime     // Catch:{ all -> 0x00be }
            int r4 = (r21 > r6 ? 1 : (r21 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x0060
            long r6 = r2 + r21
            long r13 = r12.lastWriteTimestamp     // Catch:{ all -> 0x00be }
            long r6 = r6 - r13
            long r13 = r1.maxTime     // Catch:{ all -> 0x00be }
            int r4 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r4 <= 0) goto L_0x0060
            long r6 = r1.maxTime     // Catch:{ all -> 0x00be }
            r13 = r6
            goto L_0x0062
        L_0x0060:
            r13 = r21
        L_0x0062:
            io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$ToSend r15 = new io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$ToSend     // Catch:{ all -> 0x00be }
            long r3 = r13 + r2
            r9 = 0
            r2 = r15
            r5 = r18
            r6 = r19
            r8 = r25
            r2.<init>(r3, r5, r6, r8)     // Catch:{ all -> 0x00be }
            java.util.ArrayDeque<io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$ToSend> r2 = r12.messagesQueue     // Catch:{ all -> 0x00be }
            r2.addLast(r15)     // Catch:{ all -> 0x00be }
            long r2 = r12.queueSize     // Catch:{ all -> 0x00be }
            long r2 = r2 + r10
            r12.queueSize = r2     // Catch:{ all -> 0x00be }
            java.util.concurrent.atomic.AtomicLong r2 = r1.queuesSize     // Catch:{ all -> 0x00be }
            r2.addAndGet(r10)     // Catch:{ all -> 0x00be }
            long r2 = r12.queueSize     // Catch:{ all -> 0x00be }
            r18 = r16
            r19 = r17
            r20 = r13
            r22 = r2
            r18.checkWriteSuspend(r19, r20, r22)     // Catch:{ all -> 0x00be }
            java.util.concurrent.atomic.AtomicLong r2 = r1.queuesSize     // Catch:{ all -> 0x00be }
            long r2 = r2.get()     // Catch:{ all -> 0x00be }
            long r4 = r1.maxGlobalWriteSize     // Catch:{ all -> 0x00be }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 <= 0) goto L_0x009c
            r2 = 1
            goto L_0x009d
        L_0x009c:
            r2 = r3
        L_0x009d:
            monitor-exit(r12)     // Catch:{ all -> 0x00be }
            if (r2 == 0) goto L_0x00a3
            r1.setUserDefinedWritability(r0, r3)
        L_0x00a3:
            long r2 = r15.relativeTimeAction
            io.netty.util.concurrent.EventExecutor r4 = r17.executor()
            io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$2 r5 = new io.netty.handler.traffic.GlobalChannelTrafficShapingHandler$2
            r18 = r5
            r19 = r16
            r20 = r17
            r21 = r12
            r22 = r2
            r18.<init>(r20, r21, r22)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.schedule((java.lang.Runnable) r5, (long) r13, (java.util.concurrent.TimeUnit) r0)
            return
        L_0x00be:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x00be }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.GlobalChannelTrafficShapingHandler.submitWrite(io.netty.channel.ChannelHandlerContext, java.lang.Object, long, long, long, io.netty.channel.ChannelPromise):void");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(h.f95118r);
        sb2.append(super.toString());
        sb2.append(" Write Channel Limit: ");
        sb2.append(this.writeChannelLimit);
        sb2.append(" Read Channel Limit: ");
        sb2.append(this.readChannelLimit);
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public int userDefinedWritabilityIndex() {
        return 3;
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        long j10;
        long calculateSize = calculateSize(obj);
        long milliSecondFromNano = TrafficCounter.milliSecondFromNano();
        long j11 = 0;
        if (calculateSize > 0) {
            j10 = this.trafficCounter.writeTimeToWait(calculateSize, getWriteLimit(), this.maxTime, milliSecondFromNano);
            PerChannel perChannel = this.channelQueues.get(Integer.valueOf(channelHandlerContext.channel().hashCode()));
            if (perChannel != null) {
                long writeTimeToWait = perChannel.channelTrafficCounter.writeTimeToWait(calculateSize, this.writeChannelLimit, this.maxTime, milliSecondFromNano);
                if (this.writeDeviationActive) {
                    long cumulativeWrittenBytes2 = perChannel.channelTrafficCounter.cumulativeWrittenBytes();
                    long j12 = this.cumulativeWrittenBytes.get();
                    if (cumulativeWrittenBytes2 > 0) {
                        j11 = cumulativeWrittenBytes2;
                    }
                    j11 = computeBalancedWait((float) j11, (float) (j12 < j11 ? j11 : j12), writeTimeToWait);
                } else {
                    j11 = writeTimeToWait;
                }
            }
            if (j11 >= j10) {
                j10 = j11;
            }
            if (j10 >= 10) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Write suspend: " + j10 + ':' + channelHandlerContext.channel().config().isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(channelHandlerContext));
                }
                submitWrite(channelHandlerContext, obj, calculateSize, j10, milliSecondFromNano, channelPromise);
            }
        }
        j10 = 0;
        submitWrite(channelHandlerContext, obj, calculateSize, j10, milliSecondFromNano, channelPromise);
    }
}
