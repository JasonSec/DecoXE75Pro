package io.netty.buffer;

import io.netty.buffer.PoolArena;
import io.netty.util.Recycler;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

final class PoolThreadCache {
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) PoolThreadCache.class);
    private int allocations;
    final PoolArena<ByteBuffer> directArena;
    private final FreeOnFinalize freeOnFinalize;
    private final int freeSweepAllocationThreshold;
    private final AtomicBoolean freed = new AtomicBoolean();
    final PoolArena<byte[]> heapArena;
    private final MemoryRegionCache<ByteBuffer>[] normalDirectCaches;
    private final MemoryRegionCache<byte[]>[] normalHeapCaches;
    private final MemoryRegionCache<ByteBuffer>[] smallSubPageDirectCaches;
    private final MemoryRegionCache<byte[]>[] smallSubPageHeapCaches;

    /* renamed from: io.netty.buffer.PoolThreadCache$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$buffer$PoolArena$SizeClass;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.buffer.PoolArena$SizeClass[] r0 = io.netty.buffer.PoolArena.SizeClass.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$buffer$PoolArena$SizeClass = r0
                io.netty.buffer.PoolArena$SizeClass r1 = io.netty.buffer.PoolArena.SizeClass.Normal     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$buffer$PoolArena$SizeClass     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.buffer.PoolArena$SizeClass r1 = io.netty.buffer.PoolArena.SizeClass.Small     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PoolThreadCache.AnonymousClass1.<clinit>():void");
        }
    }

    private static final class FreeOnFinalize {
        private final PoolThreadCache cache;

        private FreeOnFinalize(PoolThreadCache poolThreadCache) {
            this.cache = poolThreadCache;
        }

        /* synthetic */ FreeOnFinalize(PoolThreadCache poolThreadCache, AnonymousClass1 r22) {
            this(poolThreadCache);
        }

        /* access modifiers changed from: protected */
        public void finalize() throws Throwable {
            try {
                super.finalize();
            } finally {
                this.cache.free(true);
            }
        }
    }

    private static abstract class MemoryRegionCache<T> {
        private static final ObjectPool<Entry> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<Entry>() {
            public Entry newObject(ObjectPool.Handle<Entry> handle) {
                return new Entry(handle);
            }
        });
        private int allocations;
        /* access modifiers changed from: private */
        public final Queue<Entry<T>> queue;
        private final int size;
        private final PoolArena.SizeClass sizeClass;

        static final class Entry<T> {
            PoolChunk<T> chunk;
            long handle = -1;
            ByteBuffer nioBuffer;
            int normCapacity;
            final Recycler.EnhancedHandle<Entry<?>> recyclerHandle;

            Entry(ObjectPool.Handle<Entry<?>> handle2) {
                this.recyclerHandle = (Recycler.EnhancedHandle) handle2;
            }

            /* access modifiers changed from: package-private */
            public void recycle() {
                this.chunk = null;
                this.nioBuffer = null;
                this.handle = -1;
                this.recyclerHandle.recycle(this);
            }

            /* access modifiers changed from: package-private */
            public void unguardedRecycle() {
                this.chunk = null;
                this.nioBuffer = null;
                this.handle = -1;
                this.recyclerHandle.unguardedRecycle(this);
            }
        }

        MemoryRegionCache(int i10, PoolArena.SizeClass sizeClass2) {
            int safeFindNextPositivePowerOfTwo = MathUtil.safeFindNextPositivePowerOfTwo(i10);
            this.size = safeFindNextPositivePowerOfTwo;
            this.queue = PlatformDependent.newFixedMpscQueue(safeFindNextPositivePowerOfTwo);
            this.sizeClass = sizeClass2;
        }

        private int free(int i10, boolean z10) {
            int i11 = 0;
            while (i11 < i10) {
                Entry poll = this.queue.poll();
                if (poll == null) {
                    break;
                }
                freeEntry(poll, z10);
                i11++;
            }
            return i11;
        }

        private void freeEntry(Entry entry, boolean z10) {
            PoolChunk<T> poolChunk = entry.chunk;
            long j10 = entry.handle;
            ByteBuffer byteBuffer = entry.nioBuffer;
            int i10 = entry.normCapacity;
            if (!z10) {
                entry.recycle();
            }
            poolChunk.arena.freeChunk(poolChunk, j10, i10, this.sizeClass, byteBuffer, z10);
        }

        private static Entry newEntry(PoolChunk<?> poolChunk, ByteBuffer byteBuffer, long j10, int i10) {
            Entry entry = RECYCLER.get();
            entry.chunk = poolChunk;
            entry.nioBuffer = byteBuffer;
            entry.handle = j10;
            entry.normCapacity = i10;
            return entry;
        }

        public final boolean add(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, int i10) {
            Entry newEntry = newEntry(poolChunk, byteBuffer, j10, i10);
            boolean offer = this.queue.offer(newEntry);
            if (!offer) {
                newEntry.unguardedRecycle();
            }
            return offer;
        }

        public final boolean allocate(PooledByteBuf<T> pooledByteBuf, int i10, PoolThreadCache poolThreadCache) {
            Entry poll = this.queue.poll();
            if (poll == null) {
                return false;
            }
            initBuf(poll.chunk, poll.nioBuffer, poll.handle, pooledByteBuf, i10, poolThreadCache);
            poll.unguardedRecycle();
            this.allocations++;
            return true;
        }

        public final int free(boolean z10) {
            return free(Integer.MAX_VALUE, z10);
        }

        /* access modifiers changed from: protected */
        public abstract void initBuf(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, PooledByteBuf<T> pooledByteBuf, int i10, PoolThreadCache poolThreadCache);

        public final void trim() {
            int i10 = this.size - this.allocations;
            this.allocations = 0;
            if (i10 > 0) {
                free(i10, false);
            }
        }
    }

    private static final class NormalMemoryRegionCache<T> extends MemoryRegionCache<T> {
        NormalMemoryRegionCache(int i10) {
            super(i10, PoolArena.SizeClass.Normal);
        }

        /* access modifiers changed from: protected */
        public void initBuf(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, PooledByteBuf<T> pooledByteBuf, int i10, PoolThreadCache poolThreadCache) {
            poolChunk.initBuf(pooledByteBuf, byteBuffer, j10, i10, poolThreadCache);
        }
    }

    private static final class SubPageMemoryRegionCache<T> extends MemoryRegionCache<T> {
        SubPageMemoryRegionCache(int i10) {
            super(i10, PoolArena.SizeClass.Small);
        }

        /* access modifiers changed from: protected */
        public void initBuf(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, PooledByteBuf<T> pooledByteBuf, int i10, PoolThreadCache poolThreadCache) {
            poolChunk.initBufWithSubpage(pooledByteBuf, byteBuffer, j10, i10, poolThreadCache);
        }
    }

    PoolThreadCache(PoolArena<byte[]> poolArena, PoolArena<ByteBuffer> poolArena2, int i10, int i11, int i12, int i13, boolean z10) {
        ObjectUtil.checkPositiveOrZero(i12, "maxCachedBufferCapacity");
        this.freeSweepAllocationThreshold = i13;
        this.heapArena = poolArena;
        this.directArena = poolArena2;
        FreeOnFinalize freeOnFinalize2 = null;
        if (poolArena2 != null) {
            this.smallSubPageDirectCaches = createSubPageCaches(i10, poolArena2.sizeClass.nSubpages);
            this.normalDirectCaches = createNormalCaches(i11, i12, poolArena2);
            poolArena2.numThreadCaches.getAndIncrement();
        } else {
            this.smallSubPageDirectCaches = null;
            this.normalDirectCaches = null;
        }
        if (poolArena != null) {
            this.smallSubPageHeapCaches = createSubPageCaches(i10, poolArena.sizeClass.nSubpages);
            this.normalHeapCaches = createNormalCaches(i11, i12, poolArena);
            poolArena.numThreadCaches.getAndIncrement();
        } else {
            this.smallSubPageHeapCaches = null;
            this.normalHeapCaches = null;
        }
        if (!(this.smallSubPageDirectCaches == null && this.normalDirectCaches == null && this.smallSubPageHeapCaches == null && this.normalHeapCaches == null) && i13 < 1) {
            throw new IllegalArgumentException("freeSweepAllocationThreshold: " + i13 + " (expected: > 0)");
        }
        this.freeOnFinalize = z10 ? new FreeOnFinalize(this, (AnonymousClass1) null) : freeOnFinalize2;
    }

    private boolean allocate(MemoryRegionCache<?> memoryRegionCache, PooledByteBuf pooledByteBuf, int i10) {
        if (memoryRegionCache == null) {
            return false;
        }
        boolean allocate = memoryRegionCache.allocate(pooledByteBuf, i10, this);
        int i11 = this.allocations + 1;
        this.allocations = i11;
        if (i11 >= this.freeSweepAllocationThreshold) {
            this.allocations = 0;
            trim();
        }
        return allocate;
    }

    private MemoryRegionCache<?> cache(PoolArena<?> poolArena, int i10, PoolArena.SizeClass sizeClass) {
        int i11 = AnonymousClass1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[sizeClass.ordinal()];
        if (i11 == 1) {
            return cacheForNormal(poolArena, i10);
        }
        if (i11 == 2) {
            return cacheForSmall(poolArena, i10);
        }
        throw new Error();
    }

    private static <T> MemoryRegionCache<T> cache(MemoryRegionCache<T>[] memoryRegionCacheArr, int i10) {
        if (memoryRegionCacheArr == null || i10 > memoryRegionCacheArr.length - 1) {
            return null;
        }
        return memoryRegionCacheArr[i10];
    }

    private MemoryRegionCache<?> cacheForNormal(PoolArena<?> poolArena, int i10) {
        int i11 = i10 - poolArena.sizeClass.nSubpages;
        return poolArena.isDirect() ? cache(this.normalDirectCaches, i11) : cache(this.normalHeapCaches, i11);
    }

    private MemoryRegionCache<?> cacheForSmall(PoolArena<?> poolArena, int i10) {
        return poolArena.isDirect() ? cache(this.smallSubPageDirectCaches, i10) : cache(this.smallSubPageHeapCaches, i10);
    }

    private static void checkCacheMayLeak(MemoryRegionCache<?>[] memoryRegionCacheArr, String str) {
        for (MemoryRegionCache<?> access$100 : memoryRegionCacheArr) {
            if (!access$100.queue.isEmpty()) {
                logger.debug("{} memory may leak.", (Object) str);
                return;
            }
        }
    }

    private static <T> MemoryRegionCache<T>[] createNormalCaches(int i10, int i11, PoolArena<T> poolArena) {
        if (i10 <= 0 || i11 <= 0) {
            return null;
        }
        int min = Math.min(poolArena.sizeClass.chunkSize, i11);
        ArrayList arrayList = new ArrayList();
        int i12 = poolArena.sizeClass.nSubpages;
        while (true) {
            SizeClasses sizeClasses = poolArena.sizeClass;
            if (i12 < sizeClasses.nSizes && sizeClasses.sizeIdx2size(i12) <= min) {
                arrayList.add(new NormalMemoryRegionCache(i10));
                i12++;
            }
        }
        return (MemoryRegionCache[]) arrayList.toArray(new MemoryRegionCache[0]);
    }

    private static <T> MemoryRegionCache<T>[] createSubPageCaches(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return null;
        }
        MemoryRegionCache<T>[] memoryRegionCacheArr = new MemoryRegionCache[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            memoryRegionCacheArr[i12] = new SubPageMemoryRegionCache(i10);
        }
        return memoryRegionCacheArr;
    }

    private static int free(MemoryRegionCache<?> memoryRegionCache, boolean z10) {
        if (memoryRegionCache == null) {
            return 0;
        }
        return memoryRegionCache.free(z10);
    }

    private static int free(MemoryRegionCache<?>[] memoryRegionCacheArr, boolean z10) {
        if (memoryRegionCacheArr == null) {
            return 0;
        }
        int i10 = 0;
        for (MemoryRegionCache<?> free : memoryRegionCacheArr) {
            i10 += free(free, z10);
        }
        return i10;
    }

    static int log2(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    private static void trim(MemoryRegionCache<?> memoryRegionCache) {
        if (memoryRegionCache != null) {
            memoryRegionCache.trim();
        }
    }

    private static void trim(MemoryRegionCache<?>[] memoryRegionCacheArr) {
        if (memoryRegionCacheArr != null) {
            for (MemoryRegionCache<?> trim : memoryRegionCacheArr) {
                trim(trim);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean add(PoolArena<?> poolArena, PoolChunk poolChunk, ByteBuffer byteBuffer, long j10, int i10, PoolArena.SizeClass sizeClass) {
        MemoryRegionCache<?> cache = cache(poolArena, poolArena.sizeClass.size2SizeIdx(i10), sizeClass);
        if (cache != null && !this.freed.get()) {
            return cache.add(poolChunk, byteBuffer, j10, i10);
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean allocateNormal(PoolArena<?> poolArena, PooledByteBuf<?> pooledByteBuf, int i10, int i11) {
        return allocate(cacheForNormal(poolArena, i11), pooledByteBuf, i10);
    }

    /* access modifiers changed from: package-private */
    public boolean allocateSmall(PoolArena<?> poolArena, PooledByteBuf<?> pooledByteBuf, int i10, int i11) {
        return allocate(cacheForSmall(poolArena, i11), pooledByteBuf, i10);
    }

    /* access modifiers changed from: package-private */
    public void free(boolean z10) {
        if (this.freed.compareAndSet(false, true)) {
            int free = free((MemoryRegionCache<?>[]) this.smallSubPageDirectCaches, z10) + free((MemoryRegionCache<?>[]) this.normalDirectCaches, z10) + free((MemoryRegionCache<?>[]) this.smallSubPageHeapCaches, z10) + free((MemoryRegionCache<?>[]) this.normalHeapCaches, z10);
            if (free > 0) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("Freed {} thread-local buffer(s) from thread: {}", Integer.valueOf(free), Thread.currentThread().getName());
                }
            }
            PoolArena<ByteBuffer> poolArena = this.directArena;
            if (poolArena != null) {
                poolArena.numThreadCaches.getAndDecrement();
            }
            PoolArena<byte[]> poolArena2 = this.heapArena;
            if (poolArena2 != null) {
                poolArena2.numThreadCaches.getAndDecrement();
                return;
            }
            return;
        }
        checkCacheMayLeak(this.smallSubPageDirectCaches, "SmallSubPageDirectCaches");
        checkCacheMayLeak(this.normalDirectCaches, "NormalDirectCaches");
        checkCacheMayLeak(this.smallSubPageHeapCaches, "SmallSubPageHeapCaches");
        checkCacheMayLeak(this.normalHeapCaches, "NormalHeapCaches");
    }

    /* access modifiers changed from: package-private */
    public void trim() {
        trim((MemoryRegionCache<?>[]) this.smallSubPageDirectCaches);
        trim((MemoryRegionCache<?>[]) this.normalDirectCaches);
        trim((MemoryRegionCache<?>[]) this.smallSubPageHeapCaches);
        trim((MemoryRegionCache<?>[]) this.normalHeapCaches);
    }
}
