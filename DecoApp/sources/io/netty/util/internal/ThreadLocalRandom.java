package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.Thread;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.xbill.DNS.TTL;

public final class ThreadLocalRandom extends Random {
    private static final long addend = 11;
    private static volatile long initialSeedUniquifier = 0;
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ThreadLocalRandom.class);
    private static final long mask = 281474976710655L;
    private static final long multiplier = 25214903917L;
    /* access modifiers changed from: private */
    public static volatile long seedGeneratorEndTime = 0;
    private static final long seedGeneratorStartTime;
    private static final Thread seedGeneratorThread;
    /* access modifiers changed from: private */
    public static final BlockingQueue<Long> seedQueue;
    private static final AtomicLong seedUniquifier = new AtomicLong();
    private static final long serialVersionUID = -5851777807851030925L;
    boolean initialized = true;
    private long pad0;
    private long pad1;
    private long pad2;
    private long pad3;
    private long pad4;
    private long pad5;
    private long pad6;
    private long pad7;
    private long rnd;

    static {
        initialSeedUniquifier = SystemPropertyUtil.getLong("io.netty.initialSeedUniquifier", 0);
        if (initialSeedUniquifier == 0) {
            if (SystemPropertyUtil.getBoolean("java.util.secureRandomSeed", false)) {
                seedQueue = new LinkedBlockingQueue();
                seedGeneratorStartTime = System.nanoTime();
                AnonymousClass1 r02 = new Thread("initialSeedUniquifierGenerator") {
                    public void run() {
                        byte[] generateSeed = new SecureRandom().generateSeed(8);
                        long unused = ThreadLocalRandom.seedGeneratorEndTime = System.nanoTime();
                        ThreadLocalRandom.seedQueue.add(Long.valueOf(((((long) generateSeed[0]) & 255) << 56) | ((((long) generateSeed[1]) & 255) << 48) | ((((long) generateSeed[2]) & 255) << 40) | ((((long) generateSeed[3]) & 255) << 32) | ((((long) generateSeed[4]) & 255) << 24) | ((((long) generateSeed[5]) & 255) << 16) | ((((long) generateSeed[6]) & 255) << 8) | (((long) generateSeed[7]) & 255)));
                    }
                };
                seedGeneratorThread = r02;
                r02.setDaemon(true);
                r02.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
                    public void uncaughtException(Thread thread, Throwable th2) {
                        ThreadLocalRandom.logger.debug("An exception has been raised by {}", thread.getName(), th2);
                    }
                });
                r02.start();
                return;
            }
            initialSeedUniquifier = mix64(System.currentTimeMillis()) ^ mix64(System.nanoTime());
        }
        seedGeneratorThread = null;
        seedQueue = null;
        seedGeneratorStartTime = 0;
    }

    ThreadLocalRandom() {
        super(newSeed());
    }

    public static ThreadLocalRandom current() {
        return InternalThreadLocalMap.get().random();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        seedGeneratorThread.interrupt();
        logger.warn("Failed to generate a seed from SecureRandom within {} seconds. Not enough entropy?", (java.lang.Object) 3L);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008a, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long getInitialSeedUniquifier() {
        /*
            long r0 = initialSeedUniquifier
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x0009
            return r0
        L_0x0009:
            java.lang.Class<io.netty.util.internal.ThreadLocalRandom> r0 = io.netty.util.internal.ThreadLocalRandom.class
            monitor-enter(r0)
            long r4 = initialSeedUniquifier     // Catch:{ all -> 0x008b }
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x0014
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            return r4
        L_0x0014:
            long r6 = seedGeneratorStartTime     // Catch:{ all -> 0x008b }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x008b }
            r8 = 3
            long r10 = r1.toNanos(r8)     // Catch:{ all -> 0x008b }
            long r6 = r6 + r10
        L_0x001f:
            long r10 = java.lang.System.nanoTime()     // Catch:{ all -> 0x008b }
            long r10 = r6 - r10
            int r1 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x0032
            java.util.concurrent.BlockingQueue<java.lang.Long> r10 = seedQueue     // Catch:{ InterruptedException -> 0x0056 }
            java.lang.Object r10 = r10.poll()     // Catch:{ InterruptedException -> 0x0056 }
        L_0x002f:
            java.lang.Long r10 = (java.lang.Long) r10     // Catch:{ InterruptedException -> 0x0056 }
            goto L_0x003b
        L_0x0032:
            java.util.concurrent.BlockingQueue<java.lang.Long> r12 = seedQueue     // Catch:{ InterruptedException -> 0x0056 }
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x0056 }
            java.lang.Object r10 = r12.poll(r10, r13)     // Catch:{ InterruptedException -> 0x0056 }
            goto L_0x002f
        L_0x003b:
            r11 = 0
            if (r10 == 0) goto L_0x0043
            long r4 = r10.longValue()     // Catch:{ InterruptedException -> 0x0056 }
            goto L_0x005e
        L_0x0043:
            if (r1 > 0) goto L_0x001f
            java.lang.Thread r1 = seedGeneratorThread     // Catch:{ all -> 0x008b }
            r1.interrupt()     // Catch:{ all -> 0x008b }
            io.netty.util.internal.logging.InternalLogger r1 = logger     // Catch:{ all -> 0x008b }
            java.lang.String r6 = "Failed to generate a seed from SecureRandom within {} seconds. Not enough entropy?"
            java.lang.Long r7 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x008b }
            r1.warn((java.lang.String) r6, (java.lang.Object) r7)     // Catch:{ all -> 0x008b }
            goto L_0x005e
        L_0x0056:
            io.netty.util.internal.logging.InternalLogger r1 = logger     // Catch:{ all -> 0x008b }
            java.lang.String r6 = "Failed to generate a seed from SecureRandom due to an InterruptedException."
            r1.warn((java.lang.String) r6)     // Catch:{ all -> 0x008b }
            r11 = 1
        L_0x005e:
            r6 = 3627065505421648153(0x3255ecdc33bae119, double:3.253008663204319E-66)
            long r4 = r4 ^ r6
            long r6 = java.lang.System.nanoTime()     // Catch:{ all -> 0x008b }
            long r6 = java.lang.Long.reverse(r6)     // Catch:{ all -> 0x008b }
            long r4 = r4 ^ r6
            initialSeedUniquifier = r4     // Catch:{ all -> 0x008b }
            if (r11 == 0) goto L_0x007d
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x008b }
            r1.interrupt()     // Catch:{ all -> 0x008b }
            java.lang.Thread r1 = seedGeneratorThread     // Catch:{ all -> 0x008b }
            r1.interrupt()     // Catch:{ all -> 0x008b }
        L_0x007d:
            long r6 = seedGeneratorEndTime     // Catch:{ all -> 0x008b }
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x0089
            long r1 = java.lang.System.nanoTime()     // Catch:{ all -> 0x008b }
            seedGeneratorEndTime = r1     // Catch:{ all -> 0x008b }
        L_0x0089:
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            return r4
        L_0x008b:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.ThreadLocalRandom.getInitialSeedUniquifier():long");
    }

    private static long mix64(long j10) {
        long j11 = (j10 ^ (j10 >>> 33)) * -49064778989728563L;
        long j12 = (j11 ^ (j11 >>> 33)) * -4265267296055464877L;
        return j12 ^ (j12 >>> 33);
    }

    private static long newSeed() {
        AtomicLong atomicLong;
        long j10;
        int i10;
        long initialSeedUniquifier2;
        long j11;
        do {
            atomicLong = seedUniquifier;
            j10 = atomicLong.get();
            i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            initialSeedUniquifier2 = i10 != 0 ? j10 : getInitialSeedUniquifier();
            j11 = 181783497276652981L * initialSeedUniquifier2;
        } while (!atomicLong.compareAndSet(j10, j11));
        if (i10 == 0) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug(seedGeneratorEndTime != 0 ? String.format("-Dio.netty.initialSeedUniquifier: 0x%016x (took %d ms)", new Object[]{Long.valueOf(initialSeedUniquifier2), Long.valueOf(TimeUnit.NANOSECONDS.toMillis(seedGeneratorEndTime - seedGeneratorStartTime))}) : String.format("-Dio.netty.initialSeedUniquifier: 0x%016x", new Object[]{Long.valueOf(initialSeedUniquifier2)}));
            }
        }
        return System.nanoTime() ^ j11;
    }

    public static void setInitialSeedUniquifier(long j10) {
        initialSeedUniquifier = j10;
    }

    /* access modifiers changed from: protected */
    public int next(int i10) {
        long j10 = ((this.rnd * multiplier) + addend) & mask;
        this.rnd = j10;
        return (int) (j10 >>> (48 - i10));
    }

    public double nextDouble(double d10) {
        ObjectUtil.checkPositive(d10, "n");
        return nextDouble() * d10;
    }

    public double nextDouble(double d10, double d11) {
        if (d10 < d11) {
            return (nextDouble() * (d11 - d10)) + d10;
        }
        throw new IllegalArgumentException();
    }

    public int nextInt(int i10, int i11) {
        if (i10 < i11) {
            return nextInt(i11 - i10) + i10;
        }
        throw new IllegalArgumentException();
    }

    public long nextLong(long j10) {
        ObjectUtil.checkPositive(j10, "n");
        long j11 = 0;
        while (j10 >= TTL.MAX_VALUE) {
            int next = next(2);
            long j12 = j10 >>> 1;
            if ((next & 2) != 0) {
                j12 = j10 - j12;
            }
            if ((next & 1) == 0) {
                j11 += j10 - j12;
            }
            j10 = j12;
        }
        return j11 + ((long) nextInt((int) j10));
    }

    public long nextLong(long j10, long j11) {
        if (j10 < j11) {
            return nextLong(j11 - j10) + j10;
        }
        throw new IllegalArgumentException();
    }

    public void setSeed(long j10) {
        if (!this.initialized) {
            this.rnd = (j10 ^ multiplier) & mask;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
