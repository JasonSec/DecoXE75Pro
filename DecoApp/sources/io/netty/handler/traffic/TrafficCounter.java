package io.netty.handler.traffic;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;

public class TrafficCounter {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) TrafficCounter.class);
    final AtomicLong checkInterval = new AtomicLong(1000);
    private final AtomicLong cumulativeReadBytes = new AtomicLong();
    private final AtomicLong cumulativeWrittenBytes = new AtomicLong();
    private final AtomicLong currentReadBytes = new AtomicLong();
    private final AtomicLong currentWrittenBytes = new AtomicLong();
    final ScheduledExecutorService executor;
    private long lastCumulativeTime;
    private volatile long lastReadBytes;
    private long lastReadThroughput;
    private volatile long lastReadingTime;
    final AtomicLong lastTime = new AtomicLong();
    private long lastWriteThroughput;
    private volatile long lastWritingTime;
    private volatile long lastWrittenBytes;
    Runnable monitor;
    volatile boolean monitorActive;
    final String name;
    private long readingTime;
    private long realWriteThroughput;
    private final AtomicLong realWrittenBytes = new AtomicLong();
    volatile ScheduledFuture<?> scheduledFuture;
    final AbstractTrafficShapingHandler trafficShapingHandler;
    private long writingTime;

    private final class TrafficMonitoringTask implements Runnable {
        private TrafficMonitoringTask() {
        }

        public void run() {
            if (TrafficCounter.this.monitorActive) {
                TrafficCounter.this.resetAccounting(TrafficCounter.milliSecondFromNano());
                TrafficCounter trafficCounter = TrafficCounter.this;
                AbstractTrafficShapingHandler abstractTrafficShapingHandler = trafficCounter.trafficShapingHandler;
                if (abstractTrafficShapingHandler != null) {
                    abstractTrafficShapingHandler.doAccounting(trafficCounter);
                }
            }
        }
    }

    public TrafficCounter(AbstractTrafficShapingHandler abstractTrafficShapingHandler, ScheduledExecutorService scheduledExecutorService, String str, long j10) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.trafficShapingHandler = (AbstractTrafficShapingHandler) ObjectUtil.checkNotNullWithIAE(abstractTrafficShapingHandler, "trafficShapingHandler");
        this.executor = scheduledExecutorService;
        init(j10);
    }

    public TrafficCounter(ScheduledExecutorService scheduledExecutorService, String str, long j10) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.trafficShapingHandler = null;
        this.executor = scheduledExecutorService;
        init(j10);
    }

    private void init(long j10) {
        this.lastCumulativeTime = System.currentTimeMillis();
        long milliSecondFromNano = milliSecondFromNano();
        this.writingTime = milliSecondFromNano;
        this.readingTime = milliSecondFromNano;
        this.lastWritingTime = milliSecondFromNano;
        this.lastReadingTime = this.writingTime;
        configure(j10);
    }

    public static long milliSecondFromNano() {
        return System.nanoTime() / 1000000;
    }

    /* access modifiers changed from: package-private */
    public void bytesRealWriteFlowControl(long j10) {
        this.realWrittenBytes.addAndGet(j10);
    }

    /* access modifiers changed from: package-private */
    public void bytesRecvFlowControl(long j10) {
        this.currentReadBytes.addAndGet(j10);
        this.cumulativeReadBytes.addAndGet(j10);
    }

    /* access modifiers changed from: package-private */
    public void bytesWriteFlowControl(long j10) {
        this.currentWrittenBytes.addAndGet(j10);
        this.cumulativeWrittenBytes.addAndGet(j10);
    }

    public long checkInterval() {
        return this.checkInterval.get();
    }

    public void configure(long j10) {
        long j11 = (j10 / 10) * 10;
        if (this.checkInterval.getAndSet(j11) != j11) {
            int i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
            stop();
            if (i10 <= 0) {
                this.lastTime.set(milliSecondFromNano());
            } else {
                start();
            }
        }
    }

    public long cumulativeReadBytes() {
        return this.cumulativeReadBytes.get();
    }

    public long cumulativeWrittenBytes() {
        return this.cumulativeWrittenBytes.get();
    }

    public long currentReadBytes() {
        return this.currentReadBytes.get();
    }

    public long currentWrittenBytes() {
        return this.currentWrittenBytes.get();
    }

    public long getRealWriteThroughput() {
        return this.realWriteThroughput;
    }

    public AtomicLong getRealWrittenBytes() {
        return this.realWrittenBytes;
    }

    public long lastCumulativeTime() {
        return this.lastCumulativeTime;
    }

    public long lastReadBytes() {
        return this.lastReadBytes;
    }

    public long lastReadThroughput() {
        return this.lastReadThroughput;
    }

    public long lastTime() {
        return this.lastTime.get();
    }

    public long lastWriteThroughput() {
        return this.lastWriteThroughput;
    }

    public long lastWrittenBytes() {
        return this.lastWrittenBytes;
    }

    public String name() {
        return this.name;
    }

    @Deprecated
    public long readTimeToWait(long j10, long j11, long j12) {
        return readTimeToWait(j10, j11, j12, milliSecondFromNano());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007f, code lost:
        if (((r1 + r9) - r5) > r25) goto L_0x0081;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ea, code lost:
        if (((r1 + r9) - r5) > r25) goto L_0x0081;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long readTimeToWait(long r21, long r23, long r25, long r27) {
        /*
            r20 = this;
            r0 = r20
            r1 = r27
            r20.bytesRecvFlowControl(r21)
            r3 = 0
            int r5 = (r21 > r3 ? 1 : (r21 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00ed
            int r5 = (r23 > r3 ? 1 : (r23 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0013
            goto L_0x00ed
        L_0x0013:
            java.util.concurrent.atomic.AtomicLong r5 = r0.lastTime
            long r5 = r5.get()
            java.util.concurrent.atomic.AtomicLong r7 = r0.currentReadBytes
            long r7 = r7.get()
            long r9 = r0.readingTime
            long r11 = r0.lastReadBytes
            long r13 = r1 - r5
            r21 = r11
            long r11 = r0.lastReadingTime
            long r11 = r11 - r5
            long r5 = java.lang.Math.max(r11, r3)
            r11 = 10
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            java.lang.String r3 = "Time: "
            r16 = 1000(0x3e8, double:4.94E-321)
            r4 = 58
            if (r15 <= 0) goto L_0x0099
            long r16 = r16 * r7
            long r16 = r16 / r23
            long r16 = r16 - r13
            r21 = r9
            long r9 = r16 + r5
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 <= 0) goto L_0x008e
            io.netty.util.internal.logging.InternalLogger r11 = logger
            boolean r12 = r11.isDebugEnabled()
            if (r12 == 0) goto L_0x0074
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r3)
            r12.append(r9)
            r12.append(r4)
            r12.append(r7)
            r12.append(r4)
            r12.append(r13)
            r12.append(r4)
            r12.append(r5)
            java.lang.String r3 = r12.toString()
            r11.debug((java.lang.String) r3)
        L_0x0074:
            int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0084
            long r3 = r1 + r9
            r5 = r21
            long r3 = r3 - r5
            int r3 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0086
        L_0x0081:
            r9 = r25
            goto L_0x0086
        L_0x0084:
            r5 = r21
        L_0x0086:
            long r1 = r1 + r9
            long r1 = java.lang.Math.max(r5, r1)
            r0.readingTime = r1
            return r9
        L_0x008e:
            r5 = r21
            long r1 = java.lang.Math.max(r5, r1)
            r0.readingTime = r1
            r1 = 0
            return r1
        L_0x0099:
            r18 = r21
            long r7 = r7 + r18
            java.util.concurrent.atomic.AtomicLong r15 = r0.checkInterval
            long r18 = r15.get()
            long r13 = r13 + r18
            long r16 = r16 * r7
            long r16 = r16 / r23
            long r16 = r16 - r13
            r21 = r9
            long r9 = r16 + r5
            int r11 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r11 <= 0) goto L_0x008e
            io.netty.util.internal.logging.InternalLogger r11 = logger
            boolean r12 = r11.isDebugEnabled()
            if (r12 == 0) goto L_0x00df
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r3)
            r12.append(r9)
            r12.append(r4)
            r12.append(r7)
            r12.append(r4)
            r12.append(r13)
            r12.append(r4)
            r12.append(r5)
            java.lang.String r3 = r12.toString()
            r11.debug((java.lang.String) r3)
        L_0x00df:
            int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0084
            long r3 = r1 + r9
            r5 = r21
            long r3 = r3 - r5
            int r3 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x0086
            goto L_0x0081
        L_0x00ed:
            r1 = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.TrafficCounter.readTimeToWait(long, long, long, long):long");
    }

    /* access modifiers changed from: package-private */
    public synchronized void resetAccounting(long j10) {
        long andSet = j10 - this.lastTime.getAndSet(j10);
        if (andSet != 0) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled() && andSet > (checkInterval() << 1)) {
                internalLogger.debug("Acct schedule not ok: " + andSet + " > 2*" + checkInterval() + " from " + this.name);
            }
            this.lastReadBytes = this.currentReadBytes.getAndSet(0);
            this.lastWrittenBytes = this.currentWrittenBytes.getAndSet(0);
            this.lastReadThroughput = (this.lastReadBytes * 1000) / andSet;
            this.lastWriteThroughput = (this.lastWrittenBytes * 1000) / andSet;
            this.realWriteThroughput = (this.realWrittenBytes.getAndSet(0) * 1000) / andSet;
            this.lastWritingTime = Math.max(this.lastWritingTime, this.writingTime);
            this.lastReadingTime = Math.max(this.lastReadingTime, this.readingTime);
        }
    }

    public void resetCumulativeTime() {
        this.lastCumulativeTime = System.currentTimeMillis();
        this.cumulativeReadBytes.set(0);
        this.cumulativeWrittenBytes.set(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void start() {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.monitorActive     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r8)
            return
        L_0x0007:
            java.util.concurrent.atomic.AtomicLong r0 = r8.lastTime     // Catch:{ all -> 0x0039 }
            long r1 = milliSecondFromNano()     // Catch:{ all -> 0x0039 }
            r0.set(r1)     // Catch:{ all -> 0x0039 }
            java.util.concurrent.atomic.AtomicLong r0 = r8.checkInterval     // Catch:{ all -> 0x0039 }
            long r5 = r0.get()     // Catch:{ all -> 0x0039 }
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0037
            java.util.concurrent.ScheduledExecutorService r0 = r8.executor     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x0037
            r0 = 1
            r8.monitorActive = r0     // Catch:{ all -> 0x0039 }
            io.netty.handler.traffic.TrafficCounter$TrafficMonitoringTask r2 = new io.netty.handler.traffic.TrafficCounter$TrafficMonitoringTask     // Catch:{ all -> 0x0039 }
            r0 = 0
            r2.<init>()     // Catch:{ all -> 0x0039 }
            r8.monitor = r2     // Catch:{ all -> 0x0039 }
            java.util.concurrent.ScheduledExecutorService r1 = r8.executor     // Catch:{ all -> 0x0039 }
            r3 = 0
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x0039 }
            java.util.concurrent.ScheduledFuture r0 = r1.scheduleAtFixedRate(r2, r3, r5, r7)     // Catch:{ all -> 0x0039 }
            r8.scheduledFuture = r0     // Catch:{ all -> 0x0039 }
        L_0x0037:
            monitor-exit(r8)
            return
        L_0x0039:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.TrafficCounter.start():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void stop() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.monitorActive     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0007
            monitor-exit(r2)
            return
        L_0x0007:
            r0 = 0
            r2.monitorActive = r0     // Catch:{ all -> 0x0024 }
            long r0 = milliSecondFromNano()     // Catch:{ all -> 0x0024 }
            r2.resetAccounting(r0)     // Catch:{ all -> 0x0024 }
            io.netty.handler.traffic.AbstractTrafficShapingHandler r0 = r2.trafficShapingHandler     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0018
            r0.doAccounting(r2)     // Catch:{ all -> 0x0024 }
        L_0x0018:
            java.util.concurrent.ScheduledFuture<?> r0 = r2.scheduledFuture     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0022
            java.util.concurrent.ScheduledFuture<?> r0 = r2.scheduledFuture     // Catch:{ all -> 0x0024 }
            r1 = 1
            r0.cancel(r1)     // Catch:{ all -> 0x0024 }
        L_0x0022:
            monitor-exit(r2)
            return
        L_0x0024:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.TrafficCounter.stop():void");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(165);
        sb2.append("Monitor ");
        sb2.append(this.name);
        sb2.append(" Current Speed Read: ");
        sb2.append(this.lastReadThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Asked Write: ");
        sb2.append(this.lastWriteThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Real Write: ");
        sb2.append(this.realWriteThroughput >> 10);
        sb2.append(" KB/s, ");
        sb2.append("Current Read: ");
        sb2.append(this.currentReadBytes.get() >> 10);
        sb2.append(" KB, ");
        sb2.append("Current asked Write: ");
        sb2.append(this.currentWrittenBytes.get() >> 10);
        sb2.append(" KB, ");
        sb2.append("Current real Write: ");
        sb2.append(this.realWrittenBytes.get() >> 10);
        sb2.append(" KB");
        return sb2.toString();
    }

    @Deprecated
    public long writeTimeToWait(long j10, long j11, long j12) {
        return writeTimeToWait(j10, j11, j12, milliSecondFromNano());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0079, code lost:
        if (((r1 + r9) - r11) > r25) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d9, code lost:
        if (((r1 + r9) - r11) > r25) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long writeTimeToWait(long r21, long r23, long r25, long r27) {
        /*
            r20 = this;
            r0 = r20
            r1 = r27
            r20.bytesWriteFlowControl(r21)
            r3 = 0
            int r5 = (r21 > r3 ? 1 : (r21 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00dc
            int r5 = (r23 > r3 ? 1 : (r23 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0013
            goto L_0x00dc
        L_0x0013:
            java.util.concurrent.atomic.AtomicLong r5 = r0.lastTime
            long r5 = r5.get()
            java.util.concurrent.atomic.AtomicLong r7 = r0.currentWrittenBytes
            long r7 = r7.get()
            long r9 = r0.lastWrittenBytes
            long r11 = r0.writingTime
            long r13 = r0.lastWritingTime
            long r13 = r13 - r5
            long r13 = java.lang.Math.max(r13, r3)
            long r5 = r1 - r5
            r15 = 10
            int r17 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            java.lang.String r3 = "Time: "
            r18 = 1000(0x3e8, double:4.94E-321)
            if (r17 <= 0) goto L_0x008e
            long r18 = r18 * r7
            long r18 = r18 / r23
            long r18 = r18 - r5
            long r9 = r18 + r13
            int r15 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r15 <= 0) goto L_0x0085
            io.netty.util.internal.logging.InternalLogger r15 = logger
            boolean r16 = r15.isDebugEnabled()
            if (r16 == 0) goto L_0x0070
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r9)
            r3 = 58
            r4.append(r3)
            r4.append(r7)
            r4.append(r3)
            r4.append(r5)
            r4.append(r3)
            r4.append(r13)
            java.lang.String r3 = r4.toString()
            r15.debug((java.lang.String) r3)
        L_0x0070:
            int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x007d
            long r3 = r1 + r9
            long r3 = r3 - r11
            int r3 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x007d
        L_0x007b:
            r9 = r25
        L_0x007d:
            long r1 = r1 + r9
            long r1 = java.lang.Math.max(r11, r1)
            r0.writingTime = r1
            return r9
        L_0x0085:
            long r1 = java.lang.Math.max(r11, r1)
            r0.writingTime = r1
            r1 = 0
            return r1
        L_0x008e:
            long r7 = r7 + r9
            java.util.concurrent.atomic.AtomicLong r4 = r0.checkInterval
            long r9 = r4.get()
            long r5 = r5 + r9
            long r18 = r18 * r7
            long r18 = r18 / r23
            long r18 = r18 - r5
            long r9 = r18 + r13
            int r4 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r4 <= 0) goto L_0x0085
            io.netty.util.internal.logging.InternalLogger r4 = logger
            boolean r15 = r4.isDebugEnabled()
            if (r15 == 0) goto L_0x00d0
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r3)
            r15.append(r9)
            r3 = 58
            r15.append(r3)
            r15.append(r7)
            r15.append(r3)
            r15.append(r5)
            r15.append(r3)
            r15.append(r13)
            java.lang.String r3 = r15.toString()
            r4.debug((java.lang.String) r3)
        L_0x00d0:
            int r3 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x007d
            long r3 = r1 + r9
            long r3 = r3 - r11
            int r3 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r3 <= 0) goto L_0x007d
            goto L_0x007b
        L_0x00dc:
            r1 = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.traffic.TrafficCounter.writeTimeToWait(long, long, long, long):long");
    }
}
