package io.netty.buffer;

import io.netty.buffer.PoolArena;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PooledByteBufAllocator extends AbstractByteBufAllocator implements ByteBufAllocatorMetricProvider {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int CACHE_NOT_USED = 0;
    public static final PooledByteBufAllocator DEFAULT = new PooledByteBufAllocator(PlatformDependent.directBufferPreferred());
    /* access modifiers changed from: private */
    public static final int DEFAULT_CACHE_TRIM_INTERVAL;
    /* access modifiers changed from: private */
    public static final long DEFAULT_CACHE_TRIM_INTERVAL_MILLIS;
    private static final int DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT;
    static final int DEFAULT_MAX_CACHED_BUFFER_CAPACITY;
    static final int DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK;
    private static final int DEFAULT_MAX_ORDER;
    private static final int DEFAULT_NORMAL_CACHE_SIZE;
    private static final int DEFAULT_NUM_DIRECT_ARENA;
    private static final int DEFAULT_NUM_HEAP_ARENA;
    private static final int DEFAULT_PAGE_SIZE;
    private static final int DEFAULT_SMALL_CACHE_SIZE;
    private static final boolean DEFAULT_USE_CACHE_FOR_ALL_THREADS;
    private static final int MAX_CHUNK_SIZE = 1073741824;
    private static final int MIN_PAGE_SIZE = 4096;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) PooledByteBufAllocator.class);
    private final int chunkSize;
    private final List<PoolArenaMetric> directArenaMetrics;
    /* access modifiers changed from: private */
    public final PoolArena<ByteBuffer>[] directArenas;
    private final List<PoolArenaMetric> heapArenaMetrics;
    /* access modifiers changed from: private */
    public final PoolArena<byte[]>[] heapArenas;
    private final PooledByteBufAllocatorMetric metric;
    /* access modifiers changed from: private */
    public final int normalCacheSize;
    /* access modifiers changed from: private */
    public final int smallCacheSize;
    private final PoolThreadLocalCache threadCache;
    /* access modifiers changed from: private */
    public final Runnable trimTask;

    private final class PoolThreadLocalCache extends FastThreadLocal<PoolThreadCache> {
        private final boolean useCacheForAllThreads;

        PoolThreadLocalCache(boolean z10) {
            this.useCacheForAllThreads = z10;
        }

        private <T> PoolArena<T> leastUsedArena(PoolArena<T>[] poolArenaArr) {
            if (poolArenaArr == null || poolArenaArr.length == 0) {
                return null;
            }
            PoolArena<T> poolArena = poolArenaArr[0];
            if (poolArena.numThreadCaches.get() == 0) {
                return poolArena;
            }
            for (int i10 = 1; i10 < poolArenaArr.length; i10++) {
                PoolArena<T> poolArena2 = poolArenaArr[i10];
                if (poolArena2.numThreadCaches.get() < poolArena.numThreadCaches.get()) {
                    poolArena = poolArena2;
                }
            }
            return poolArena;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0070, code lost:
            return r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized io.netty.buffer.PoolThreadCache initialValue() {
            /*
                r11 = this;
                monitor-enter(r11)
                io.netty.buffer.PooledByteBufAllocator r0 = io.netty.buffer.PooledByteBufAllocator.this     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PoolArena[] r0 = r0.heapArenas     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PoolArena r2 = r11.leastUsedArena(r0)     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PooledByteBufAllocator r0 = io.netty.buffer.PooledByteBufAllocator.this     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PoolArena[] r0 = r0.directArenas     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PoolArena r3 = r11.leastUsedArena(r0)     // Catch:{ all -> 0x0071 }
                java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0071 }
                io.netty.util.concurrent.EventExecutor r9 = io.netty.util.internal.ThreadExecutorMap.currentExecutor()     // Catch:{ all -> 0x0071 }
                boolean r1 = r11.useCacheForAllThreads     // Catch:{ all -> 0x0071 }
                if (r1 != 0) goto L_0x0035
                boolean r0 = r0 instanceof io.netty.util.concurrent.FastThreadLocalThread     // Catch:{ all -> 0x0071 }
                if (r0 != 0) goto L_0x0035
                if (r9 == 0) goto L_0x0028
                goto L_0x0035
            L_0x0028:
                io.netty.buffer.PoolThreadCache r0 = new io.netty.buffer.PoolThreadCache     // Catch:{ all -> 0x0071 }
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r1 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0071 }
                monitor-exit(r11)
                return r0
            L_0x0035:
                io.netty.buffer.PoolThreadCache r0 = new io.netty.buffer.PoolThreadCache     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PooledByteBufAllocator r1 = io.netty.buffer.PooledByteBufAllocator.this     // Catch:{ all -> 0x0071 }
                int r4 = r1.smallCacheSize     // Catch:{ all -> 0x0071 }
                io.netty.buffer.PooledByteBufAllocator r1 = io.netty.buffer.PooledByteBufAllocator.this     // Catch:{ all -> 0x0071 }
                int r5 = r1.normalCacheSize     // Catch:{ all -> 0x0071 }
                int r6 = io.netty.buffer.PooledByteBufAllocator.DEFAULT_MAX_CACHED_BUFFER_CAPACITY     // Catch:{ all -> 0x0071 }
                int r7 = io.netty.buffer.PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL     // Catch:{ all -> 0x0071 }
                r8 = 1
                r1 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0071 }
                long r1 = io.netty.buffer.PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL_MILLIS     // Catch:{ all -> 0x0071 }
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 <= 0) goto L_0x006f
                if (r9 == 0) goto L_0x006f
                io.netty.buffer.PooledByteBufAllocator r1 = io.netty.buffer.PooledByteBufAllocator.this     // Catch:{ all -> 0x0071 }
                java.lang.Runnable r5 = r1.trimTask     // Catch:{ all -> 0x0071 }
                long r6 = io.netty.buffer.PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL_MILLIS     // Catch:{ all -> 0x0071 }
                long r1 = io.netty.buffer.PooledByteBufAllocator.DEFAULT_CACHE_TRIM_INTERVAL_MILLIS     // Catch:{ all -> 0x0071 }
                java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x0071 }
                r4 = r9
                r8 = r1
                r4.scheduleAtFixedRate(r5, r6, r8, r10)     // Catch:{ all -> 0x0071 }
            L_0x006f:
                monitor-exit(r11)
                return r0
            L_0x0071:
                r0 = move-exception
                monitor-exit(r11)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PooledByteBufAllocator.PoolThreadLocalCache.initialValue():io.netty.buffer.PoolThreadCache");
        }

        /* access modifiers changed from: protected */
        public void onRemoval(PoolThreadCache poolThreadCache) {
            poolThreadCache.free(false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00e3  */
    static {
        /*
            java.lang.Class<io.netty.buffer.PooledByteBufAllocator> r0 = io.netty.buffer.PooledByteBufAllocator.class
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance((java.lang.Class<?>) r0)
            logger = r0
            java.lang.String r0 = "io.netty.allocator.directMemoryCacheAlignment"
            r1 = 0
            int r0 = io.netty.util.internal.SystemPropertyUtil.getInt(r0, r1)
            java.lang.String r2 = "io.netty.allocator.pageSize"
            r3 = 8192(0x2000, float:1.14794E-41)
            int r2 = io.netty.util.internal.SystemPropertyUtil.getInt(r2, r3)
            r4 = 0
            validateAndCalculatePageShifts(r2, r0)     // Catch:{ all -> 0x001d }
            r5 = r4
            goto L_0x0021
        L_0x001d:
            r0 = move-exception
            r5 = r0
            r0 = r1
            r2 = r3
        L_0x0021:
            DEFAULT_PAGE_SIZE = r2
            DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT = r0
            java.lang.String r0 = "io.netty.allocator.maxOrder"
            r6 = 9
            int r0 = io.netty.util.internal.SystemPropertyUtil.getInt(r0, r6)
            validateAndCalculateChunkSize(r2, r0)     // Catch:{ all -> 0x0032 }
            r6 = r0
            goto L_0x0034
        L_0x0032:
            r0 = move-exception
            r4 = r0
        L_0x0034:
            DEFAULT_MAX_ORDER = r6
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r2 = io.netty.util.NettyRuntime.availableProcessors()
            int r2 = r2 * 2
            int r7 = DEFAULT_PAGE_SIZE
            int r8 = r7 << r6
            long r9 = (long) r2
            long r11 = r0.maxMemory()
            long r13 = (long) r8
            long r11 = r11 / r13
            r15 = 2
            long r11 = r11 / r15
            r17 = 3
            long r11 = r11 / r17
            long r11 = java.lang.Math.min(r9, r11)
            int r0 = (int) r11
            java.lang.String r2 = "io.netty.allocator.numHeapArenas"
            int r0 = io.netty.util.internal.SystemPropertyUtil.getInt(r2, r0)
            int r0 = java.lang.Math.max(r1, r0)
            DEFAULT_NUM_HEAP_ARENA = r0
            long r11 = io.netty.util.internal.PlatformDependent.maxDirectMemory()
            long r11 = r11 / r13
            long r11 = r11 / r15
            long r11 = r11 / r17
            long r8 = java.lang.Math.min(r9, r11)
            int r2 = (int) r8
            java.lang.String r8 = "io.netty.allocator.numDirectArenas"
            int r2 = io.netty.util.internal.SystemPropertyUtil.getInt(r8, r2)
            int r2 = java.lang.Math.max(r1, r2)
            DEFAULT_NUM_DIRECT_ARENA = r2
            java.lang.String r8 = "io.netty.allocator.smallCacheSize"
            r9 = 256(0x100, float:3.59E-43)
            int r8 = io.netty.util.internal.SystemPropertyUtil.getInt(r8, r9)
            DEFAULT_SMALL_CACHE_SIZE = r8
            java.lang.String r9 = "io.netty.allocator.normalCacheSize"
            r10 = 64
            int r9 = io.netty.util.internal.SystemPropertyUtil.getInt(r9, r10)
            DEFAULT_NORMAL_CACHE_SIZE = r9
            java.lang.String r10 = "io.netty.allocator.maxCachedBufferCapacity"
            r11 = 32768(0x8000, float:4.5918E-41)
            int r10 = io.netty.util.internal.SystemPropertyUtil.getInt(r10, r11)
            DEFAULT_MAX_CACHED_BUFFER_CAPACITY = r10
            java.lang.String r11 = "io.netty.allocator.cacheTrimInterval"
            int r3 = io.netty.util.internal.SystemPropertyUtil.getInt(r11, r3)
            DEFAULT_CACHE_TRIM_INTERVAL = r3
            java.lang.String r11 = "io.netty.allocation.cacheTrimIntervalMillis"
            boolean r12 = io.netty.util.internal.SystemPropertyUtil.contains(r11)
            r13 = 0
            java.lang.String r15 = "io.netty.allocator.cacheTrimIntervalMillis"
            if (r12 == 0) goto L_0x00c2
            io.netty.util.internal.logging.InternalLogger r12 = logger
            java.lang.String r1 = "-Dio.netty.allocation.cacheTrimIntervalMillis is deprecated, use -Dio.netty.allocator.cacheTrimIntervalMillis"
            r12.warn((java.lang.String) r1)
            boolean r1 = io.netty.util.internal.SystemPropertyUtil.contains(r15)
            if (r1 == 0) goto L_0x00bd
            goto L_0x00c2
        L_0x00bd:
            long r11 = io.netty.util.internal.SystemPropertyUtil.getLong(r11, r13)
            goto L_0x00c6
        L_0x00c2:
            long r11 = io.netty.util.internal.SystemPropertyUtil.getLong(r15, r13)
        L_0x00c6:
            DEFAULT_CACHE_TRIM_INTERVAL_MILLIS = r11
            java.lang.String r1 = "io.netty.allocator.useCacheForAllThreads"
            r11 = 0
            boolean r1 = io.netty.util.internal.SystemPropertyUtil.getBoolean(r1, r11)
            DEFAULT_USE_CACHE_FOR_ALL_THREADS = r1
            java.lang.String r11 = "io.netty.allocator.maxCachedByteBuffersPerChunk"
            r12 = 1023(0x3ff, float:1.434E-42)
            int r11 = io.netty.util.internal.SystemPropertyUtil.getInt(r11, r12)
            DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK = r11
            io.netty.util.internal.logging.InternalLogger r12 = logger
            boolean r13 = r12.isDebugEnabled()
            if (r13 == 0) goto L_0x015f
            java.lang.String r13 = "-Dio.netty.allocator.numHeapArenas: {}"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.debug((java.lang.String) r13, (java.lang.Object) r0)
            java.lang.String r0 = "-Dio.netty.allocator.numDirectArenas: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            java.lang.String r0 = "-Dio.netty.allocator.pageSize: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            if (r5 != 0) goto L_0x0101
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            goto L_0x0104
        L_0x0101:
            r12.debug(r0, r2, r5)
        L_0x0104:
            java.lang.String r0 = "-Dio.netty.allocator.maxOrder: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            if (r4 != 0) goto L_0x0110
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            goto L_0x0113
        L_0x0110:
            r12.debug(r0, r2, r4)
        L_0x0113:
            int r0 = r7 << r6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "-Dio.netty.allocator.chunkSize: {}"
            r12.debug((java.lang.String) r2, (java.lang.Object) r0)
            java.lang.String r0 = "-Dio.netty.allocator.smallCacheSize: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            java.lang.String r0 = "-Dio.netty.allocator.normalCacheSize: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            java.lang.String r0 = "-Dio.netty.allocator.maxCachedBufferCapacity: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            java.lang.String r0 = "-Dio.netty.allocator.cacheTrimInterval: {}"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r12.debug((java.lang.String) r0, (java.lang.Object) r2)
            long r2 = DEFAULT_CACHE_TRIM_INTERVAL_MILLIS
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = "-Dio.netty.allocator.cacheTrimIntervalMillis: {}"
            r12.debug((java.lang.String) r2, (java.lang.Object) r0)
            java.lang.String r0 = "-Dio.netty.allocator.useCacheForAllThreads: {}"
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r12.debug((java.lang.String) r0, (java.lang.Object) r1)
            java.lang.String r0 = "-Dio.netty.allocator.maxCachedByteBuffersPerChunk: {}"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            r12.debug((java.lang.String) r0, (java.lang.Object) r1)
        L_0x015f:
            io.netty.buffer.PooledByteBufAllocator r0 = new io.netty.buffer.PooledByteBufAllocator
            boolean r1 = io.netty.util.internal.PlatformDependent.directBufferPreferred()
            r0.<init>(r1)
            DEFAULT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PooledByteBufAllocator.<clinit>():void");
    }

    public PooledByteBufAllocator() {
        this(false);
    }

    public PooledByteBufAllocator(int i10, int i11, int i12, int i13) {
        this(false, i10, i11, i12, i13);
    }

    public PooledByteBufAllocator(boolean z10) {
        this(z10, DEFAULT_NUM_HEAP_ARENA, DEFAULT_NUM_DIRECT_ARENA, DEFAULT_PAGE_SIZE, DEFAULT_MAX_ORDER);
    }

    @Deprecated
    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13) {
        this(z10, i10, i11, i12, i13, 0, DEFAULT_SMALL_CACHE_SIZE, DEFAULT_NORMAL_CACHE_SIZE);
    }

    @Deprecated
    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this(z10, i10, i11, i12, i13, i15, i16, DEFAULT_USE_CACHE_FOR_ALL_THREADS, DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT);
    }

    @Deprecated
    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11) {
        this(z10, i10, i11, i12, i13, i15, i16, z11);
    }

    @Deprecated
    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11, int i17) {
        this(z10, i10, i11, i12, i13, i15, i16, z11, i17);
    }

    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, boolean z11) {
        this(z10, i10, i11, i12, i13, i14, i15, z11, DEFAULT_DIRECT_MEMORY_CACHE_ALIGNMENT);
    }

    public PooledByteBufAllocator(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, boolean z11, int i16) {
        super(z10);
        List<PoolArenaMetric> list;
        List<PoolArenaMetric> list2;
        this.trimTask = new Runnable() {
            public void run() {
                PooledByteBufAllocator.this.trimCurrentThreadCache();
            }
        };
        this.threadCache = new PoolThreadLocalCache(z11);
        this.smallCacheSize = i14;
        this.normalCacheSize = i15;
        if (i16 != 0) {
            if (PlatformDependent.hasAlignDirectByteBuffer()) {
                i12 = (int) PlatformDependent.align((long) i12, i16);
            } else {
                throw new UnsupportedOperationException("Buffer alignment is not supported. Either Unsafe or ByteBuffer.alignSlice() must be available.");
            }
        }
        int validateAndCalculateChunkSize = validateAndCalculateChunkSize(i12, i13);
        this.chunkSize = validateAndCalculateChunkSize;
        ObjectUtil.checkPositiveOrZero(i10, "nHeapArena");
        ObjectUtil.checkPositiveOrZero(i11, "nDirectArena");
        ObjectUtil.checkPositiveOrZero(i16, "directMemoryCacheAlignment");
        if (i16 > 0 && !isDirectMemoryCacheAlignmentSupported()) {
            throw new IllegalArgumentException("directMemoryCacheAlignment is not supported");
        } else if (((-i16) & i16) == i16) {
            int validateAndCalculatePageShifts = validateAndCalculatePageShifts(i12, i16);
            if (i10 > 0) {
                PoolArena<byte[]>[] newArenaArray = newArenaArray(i10);
                this.heapArenas = newArenaArray;
                ArrayList arrayList = new ArrayList(newArenaArray.length);
                SizeClasses sizeClasses = new SizeClasses(i12, validateAndCalculatePageShifts, validateAndCalculateChunkSize, 0);
                for (int i17 = 0; i17 < this.heapArenas.length; i17++) {
                    PoolArena.HeapArena heapArena = new PoolArena.HeapArena(this, sizeClasses);
                    this.heapArenas[i17] = heapArena;
                    arrayList.add(heapArena);
                }
                list = Collections.unmodifiableList(arrayList);
            } else {
                this.heapArenas = null;
                list = Collections.emptyList();
            }
            this.heapArenaMetrics = list;
            if (i11 > 0) {
                PoolArena<ByteBuffer>[] newArenaArray2 = newArenaArray(i11);
                this.directArenas = newArenaArray2;
                ArrayList arrayList2 = new ArrayList(newArenaArray2.length);
                SizeClasses sizeClasses2 = new SizeClasses(i12, validateAndCalculatePageShifts, this.chunkSize, i16);
                for (int i18 = 0; i18 < this.directArenas.length; i18++) {
                    PoolArena.DirectArena directArena = new PoolArena.DirectArena(this, sizeClasses2);
                    this.directArenas[i18] = directArena;
                    arrayList2.add(directArena);
                }
                list2 = Collections.unmodifiableList(arrayList2);
            } else {
                this.directArenas = null;
                list2 = Collections.emptyList();
            }
            this.directArenaMetrics = list2;
            this.metric = new PooledByteBufAllocatorMetric(this);
        } else {
            throw new IllegalArgumentException("directMemoryCacheAlignment: " + i16 + " (expected: power of two)");
        }
    }

    public static int defaultMaxOrder() {
        return DEFAULT_MAX_ORDER;
    }

    public static int defaultNormalCacheSize() {
        return DEFAULT_NORMAL_CACHE_SIZE;
    }

    public static int defaultNumDirectArena() {
        return DEFAULT_NUM_DIRECT_ARENA;
    }

    public static int defaultNumHeapArena() {
        return DEFAULT_NUM_HEAP_ARENA;
    }

    public static int defaultPageSize() {
        return DEFAULT_PAGE_SIZE;
    }

    public static boolean defaultPreferDirect() {
        return PlatformDependent.directBufferPreferred();
    }

    public static int defaultSmallCacheSize() {
        return DEFAULT_SMALL_CACHE_SIZE;
    }

    @Deprecated
    public static int defaultTinyCacheSize() {
        return 0;
    }

    public static boolean defaultUseCacheForAllThreads() {
        return DEFAULT_USE_CACHE_FOR_ALL_THREADS;
    }

    public static boolean isDirectMemoryCacheAlignmentSupported() {
        return PlatformDependent.hasUnsafe();
    }

    private static <T> PoolArena<T>[] newArenaArray(int i10) {
        return new PoolArena[i10];
    }

    private static long pinnedMemory(PoolArena<?>[] poolArenaArr) {
        if (poolArenaArr == null) {
            return -1;
        }
        long j10 = 0;
        for (PoolArena<?> numPinnedBytes : poolArenaArr) {
            j10 += numPinnedBytes.numPinnedBytes();
            if (j10 < 0) {
                return Long.MAX_VALUE;
            }
        }
        return j10;
    }

    private static long usedMemory(PoolArena<?>[] poolArenaArr) {
        if (poolArenaArr == null) {
            return -1;
        }
        long j10 = 0;
        for (PoolArena<?> numActiveBytes : poolArenaArr) {
            j10 += numActiveBytes.numActiveBytes();
            if (j10 < 0) {
                return Long.MAX_VALUE;
            }
        }
        return j10;
    }

    private static int validateAndCalculateChunkSize(int i10, int i11) {
        if (i11 <= 14) {
            int i12 = i10;
            int i13 = i11;
            while (i13 > 0) {
                if (i12 <= 536870912) {
                    i12 <<= 1;
                    i13--;
                } else {
                    throw new IllegalArgumentException(String.format("pageSize (%d) << maxOrder (%d) must not exceed %d", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), 1073741824}));
                }
            }
            return i12;
        }
        throw new IllegalArgumentException("maxOrder: " + i11 + " (expected: 0-14)");
    }

    private static int validateAndCalculatePageShifts(int i10, int i11) {
        if (i10 < 4096) {
            throw new IllegalArgumentException("pageSize: " + i10 + " (expected: " + 4096 + ')');
        } else if (((i10 - 1) & i10) != 0) {
            throw new IllegalArgumentException("pageSize: " + i10 + " (expected: power of 2)");
        } else if (i10 >= i11) {
            return 31 - Integer.numberOfLeadingZeros(i10);
        } else {
            throw new IllegalArgumentException("Alignment cannot be greater than page size. Alignment: " + i11 + ", page size: " + i10 + '.');
        }
    }

    @Deprecated
    public final int chunkSize() {
        return this.chunkSize;
    }

    @Deprecated
    public List<PoolArenaMetric> directArenas() {
        return this.directArenaMetrics;
    }

    public String dumpStats() {
        PoolArena<byte[]>[] poolArenaArr = this.heapArenas;
        int length = poolArenaArr == null ? 0 : poolArenaArr.length;
        StringBuilder sb2 = new StringBuilder(512);
        sb2.append(length);
        sb2.append(" heap arena(s):");
        sb2.append(StringUtil.NEWLINE);
        if (length > 0) {
            for (PoolArena<byte[]> append : this.heapArenas) {
                sb2.append(append);
            }
        }
        PoolArena<ByteBuffer>[] poolArenaArr2 = this.directArenas;
        int length2 = poolArenaArr2 == null ? 0 : poolArenaArr2.length;
        sb2.append(length2);
        sb2.append(" direct arena(s):");
        sb2.append(StringUtil.NEWLINE);
        if (length2 > 0) {
            for (PoolArena<ByteBuffer> append2 : this.directArenas) {
                sb2.append(append2);
            }
        }
        return sb2.toString();
    }

    @Deprecated
    public void freeThreadLocalCache() {
        this.threadCache.remove();
    }

    @Deprecated
    public boolean hasThreadLocalCache() {
        return this.threadCache.isSet();
    }

    @Deprecated
    public List<PoolArenaMetric> heapArenas() {
        return this.heapArenaMetrics;
    }

    public boolean isDirectBufferPooled() {
        return this.directArenas != null;
    }

    public PooledByteBufAllocatorMetric metric() {
        return this.metric;
    }

    /* access modifiers changed from: protected */
    public ByteBuf newDirectBuffer(int i10, int i11) {
        PoolThreadCache poolThreadCache = (PoolThreadCache) this.threadCache.get();
        PoolArena poolArena = poolThreadCache.directArena;
        return AbstractByteBufAllocator.toLeakAwareBuffer(poolArena != null ? poolArena.allocate(poolThreadCache, i10, i11) : PlatformDependent.hasUnsafe() ? UnsafeByteBufUtil.newUnsafeDirectByteBuf(this, i10, i11) : new UnpooledDirectByteBuf((ByteBufAllocator) this, i10, i11));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: io.netty.buffer.PoolArena<byte[]>} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.buffer.ByteBuf newHeapBuffer(int r3, int r4) {
        /*
            r2 = this;
            io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache r0 = r2.threadCache
            java.lang.Object r0 = r0.get()
            io.netty.buffer.PoolThreadCache r0 = (io.netty.buffer.PoolThreadCache) r0
            io.netty.buffer.PoolArena<byte[]> r1 = r0.heapArena
            if (r1 == 0) goto L_0x0011
            io.netty.buffer.PooledByteBuf r3 = r1.allocate((io.netty.buffer.PoolThreadCache) r0, (int) r3, (int) r4)
            goto L_0x0023
        L_0x0011:
            boolean r0 = io.netty.util.internal.PlatformDependent.hasUnsafe()
            if (r0 == 0) goto L_0x001d
            io.netty.buffer.UnpooledUnsafeHeapByteBuf r0 = new io.netty.buffer.UnpooledUnsafeHeapByteBuf
            r0.<init>(r2, r3, r4)
            goto L_0x0022
        L_0x001d:
            io.netty.buffer.UnpooledHeapByteBuf r0 = new io.netty.buffer.UnpooledHeapByteBuf
            r0.<init>((io.netty.buffer.ByteBufAllocator) r2, (int) r3, (int) r4)
        L_0x0022:
            r3 = r0
        L_0x0023:
            io.netty.buffer.ByteBuf r3 = io.netty.buffer.AbstractByteBufAllocator.toLeakAwareBuffer((io.netty.buffer.ByteBuf) r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PooledByteBufAllocator.newHeapBuffer(int, int):io.netty.buffer.ByteBuf");
    }

    @Deprecated
    public int normalCacheSize() {
        return this.normalCacheSize;
    }

    @Deprecated
    public int numDirectArenas() {
        return this.directArenaMetrics.size();
    }

    @Deprecated
    public int numHeapArenas() {
        return this.heapArenaMetrics.size();
    }

    @Deprecated
    public int numThreadLocalCaches() {
        PoolArena[] poolArenaArr = this.heapArenas;
        if (poolArenaArr == null) {
            poolArenaArr = this.directArenas;
        }
        if (poolArenaArr == null) {
            return 0;
        }
        int i10 = 0;
        for (PoolArena poolArena : poolArenaArr) {
            i10 += poolArena.numThreadCaches.get();
        }
        return i10;
    }

    public final long pinnedDirectMemory() {
        return pinnedMemory(this.directArenas);
    }

    public final long pinnedHeapMemory() {
        return pinnedMemory(this.heapArenas);
    }

    @Deprecated
    public int smallCacheSize() {
        return this.smallCacheSize;
    }

    /* access modifiers changed from: package-private */
    public final PoolThreadCache threadCache() {
        return (PoolThreadCache) this.threadCache.get();
    }

    @Deprecated
    public int tinyCacheSize() {
        return 0;
    }

    public boolean trimCurrentThreadCache() {
        PoolThreadCache poolThreadCache = (PoolThreadCache) this.threadCache.getIfExists();
        if (poolThreadCache == null) {
            return false;
        }
        poolThreadCache.trim();
        return true;
    }

    /* access modifiers changed from: package-private */
    public final long usedDirectMemory() {
        return usedMemory(this.directArenas);
    }

    /* access modifiers changed from: package-private */
    public final long usedHeapMemory() {
        return usedMemory(this.heapArenas);
    }
}
