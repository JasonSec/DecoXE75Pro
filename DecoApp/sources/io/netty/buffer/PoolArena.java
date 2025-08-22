package io.netty.buffer;

import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kl.a;

abstract class PoolArena<T> implements PoolArenaMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    /* access modifiers changed from: private */
    public static final boolean HAS_UNSAFE = PlatformDependent.hasUnsafe();
    private final LongCounter activeBytesHuge = PlatformDependent.newLongCounter();
    private final LongCounter allocationsHuge = PlatformDependent.newLongCounter();
    private long allocationsNormal;
    private final LongCounter allocationsSmall = PlatformDependent.newLongCounter();
    private final List<PoolChunkListMetric> chunkListMetrics;
    private final LongCounter deallocationsHuge = PlatformDependent.newLongCounter();
    private long deallocationsNormal;
    private long deallocationsSmall;
    private final ReentrantLock lock = new ReentrantLock();
    final AtomicInteger numThreadCaches = new AtomicInteger();
    final PooledByteBufAllocator parent;
    private final PoolChunkList<T> q000;
    private final PoolChunkList<T> q025;
    private final PoolChunkList<T> q050;
    private final PoolChunkList<T> q075;
    private final PoolChunkList<T> q100;
    private final PoolChunkList<T> qInit;
    final SizeClasses sizeClass;
    final PoolSubpage<T>[] smallSubpagePools;

    /* renamed from: io.netty.buffer.PoolArena$1  reason: invalid class name */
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
            throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PoolArena.AnonymousClass1.<clinit>():void");
        }
    }

    static final class DirectArena extends PoolArena<ByteBuffer> {
        DirectArena(PooledByteBufAllocator pooledByteBufAllocator, SizeClasses sizeClasses) {
            super(pooledByteBufAllocator, sizeClasses);
        }

        private static ByteBuffer allocateDirect(int i10) {
            return PlatformDependent.useDirectBufferNoCleaner() ? PlatformDependent.allocateDirectNoCleaner(i10) : ByteBuffer.allocateDirect(i10);
        }

        /* access modifiers changed from: protected */
        public void destroyChunk(PoolChunk<ByteBuffer> poolChunk) {
            boolean useDirectBufferNoCleaner = PlatformDependent.useDirectBufferNoCleaner();
            ByteBuffer byteBuffer = (ByteBuffer) poolChunk.base;
            if (useDirectBufferNoCleaner) {
                PlatformDependent.freeDirectNoCleaner(byteBuffer);
            } else {
                PlatformDependent.freeDirectBuffer(byteBuffer);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isDirect() {
            return true;
        }

        /* access modifiers changed from: protected */
        public void memoryCopy(ByteBuffer byteBuffer, int i10, PooledByteBuf<ByteBuffer> pooledByteBuf, int i11) {
            if (i11 != 0) {
                if (PoolArena.HAS_UNSAFE) {
                    PlatformDependent.copyMemory(PlatformDependent.directBufferAddress(byteBuffer) + ((long) i10), PlatformDependent.directBufferAddress((ByteBuffer) pooledByteBuf.memory) + ((long) pooledByteBuf.offset), (long) i11);
                    return;
                }
                ByteBuffer duplicate = byteBuffer.duplicate();
                ByteBuffer internalNioBuffer = pooledByteBuf.internalNioBuffer();
                duplicate.position(i10).limit(i10 + i11);
                internalNioBuffer.position(pooledByteBuf.offset);
                internalNioBuffer.put(duplicate);
            }
        }

        /* access modifiers changed from: protected */
        public PooledByteBuf<ByteBuffer> newByteBuf(int i10) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeDirectByteBuf.newInstance(i10) : PooledDirectByteBuf.newInstance(i10);
        }

        /* access modifiers changed from: protected */
        public PoolChunk<ByteBuffer> newChunk(int i10, int i11, int i12, int i13) {
            int i14 = this.sizeClass.directMemoryCacheAlignment;
            if (i14 == 0) {
                ByteBuffer allocateDirect = allocateDirect(i13);
                return new PoolChunk(this, allocateDirect, allocateDirect, i10, i12, i13, i11);
            }
            ByteBuffer allocateDirect2 = allocateDirect(i14 + i13);
            return new PoolChunk(this, allocateDirect2, PlatformDependent.alignDirectBuffer(allocateDirect2, this.sizeClass.directMemoryCacheAlignment), i10, i12, i13, i11);
        }

        /* access modifiers changed from: protected */
        public PoolChunk<ByteBuffer> newUnpooledChunk(int i10) {
            int i11 = this.sizeClass.directMemoryCacheAlignment;
            if (i11 == 0) {
                ByteBuffer allocateDirect = allocateDirect(i10);
                return new PoolChunk<>(this, allocateDirect, allocateDirect, i10);
            }
            ByteBuffer allocateDirect2 = allocateDirect(i11 + i10);
            return new PoolChunk<>(this, allocateDirect2, PlatformDependent.alignDirectBuffer(allocateDirect2, this.sizeClass.directMemoryCacheAlignment), i10);
        }
    }

    static final class HeapArena extends PoolArena<byte[]> {
        HeapArena(PooledByteBufAllocator pooledByteBufAllocator, SizeClasses sizeClasses) {
            super(pooledByteBufAllocator, sizeClasses);
        }

        private static byte[] newByteArray(int i10) {
            return PlatformDependent.allocateUninitializedArray(i10);
        }

        /* access modifiers changed from: protected */
        public void destroyChunk(PoolChunk<byte[]> poolChunk) {
        }

        /* access modifiers changed from: package-private */
        public boolean isDirect() {
            return false;
        }

        /* access modifiers changed from: protected */
        public void memoryCopy(byte[] bArr, int i10, PooledByteBuf<byte[]> pooledByteBuf, int i11) {
            if (i11 != 0) {
                System.arraycopy(bArr, i10, pooledByteBuf.memory, pooledByteBuf.offset, i11);
            }
        }

        /* access modifiers changed from: protected */
        public PooledByteBuf<byte[]> newByteBuf(int i10) {
            return PoolArena.HAS_UNSAFE ? PooledUnsafeHeapByteBuf.newUnsafeInstance(i10) : PooledHeapByteBuf.newInstance(i10);
        }

        /* access modifiers changed from: protected */
        public PoolChunk<byte[]> newChunk(int i10, int i11, int i12, int i13) {
            return new PoolChunk(this, (Object) null, newByteArray(i13), i10, i12, i13, i11);
        }

        /* access modifiers changed from: protected */
        public PoolChunk<byte[]> newUnpooledChunk(int i10) {
            return new PoolChunk<>(this, (Object) null, newByteArray(i10), i10);
        }
    }

    enum SizeClass {
        Small,
        Normal
    }

    protected PoolArena(PooledByteBufAllocator pooledByteBufAllocator, SizeClasses sizeClasses) {
        SizeClasses sizeClasses2 = sizeClasses;
        this.parent = pooledByteBufAllocator;
        this.sizeClass = sizeClasses2;
        this.smallSubpagePools = newSubpagePoolArray(sizeClasses2.nSubpages);
        int i10 = 0;
        while (true) {
            PoolSubpage<T>[] poolSubpageArr = this.smallSubpagePools;
            if (i10 < poolSubpageArr.length) {
                poolSubpageArr[i10] = newSubpagePoolHead(i10);
                i10++;
            } else {
                PoolChunkList poolChunkList = new PoolChunkList(this, (PoolChunkList) null, 100, Integer.MAX_VALUE, sizeClasses2.chunkSize);
                this.q100 = poolChunkList;
                PoolChunkList poolChunkList2 = new PoolChunkList(this, poolChunkList, 75, 100, sizeClasses2.chunkSize);
                this.q075 = poolChunkList2;
                PoolChunkList poolChunkList3 = new PoolChunkList(this, poolChunkList2, 50, 100, sizeClasses2.chunkSize);
                this.q050 = poolChunkList3;
                PoolChunkList poolChunkList4 = new PoolChunkList(this, poolChunkList3, 25, 75, sizeClasses2.chunkSize);
                this.q025 = poolChunkList4;
                PoolChunkList poolChunkList5 = new PoolChunkList(this, poolChunkList4, 1, 50, sizeClasses2.chunkSize);
                this.q000 = poolChunkList5;
                PoolChunkList poolChunkList6 = new PoolChunkList(this, poolChunkList5, Integer.MIN_VALUE, 25, sizeClasses2.chunkSize);
                this.qInit = poolChunkList6;
                poolChunkList.prevList(poolChunkList2);
                poolChunkList2.prevList(poolChunkList3);
                poolChunkList3.prevList(poolChunkList4);
                poolChunkList4.prevList(poolChunkList5);
                poolChunkList5.prevList((PoolChunkList) null);
                poolChunkList6.prevList(poolChunkList6);
                ArrayList arrayList = new ArrayList(6);
                arrayList.add(poolChunkList6);
                arrayList.add(poolChunkList5);
                arrayList.add(poolChunkList4);
                arrayList.add(poolChunkList3);
                arrayList.add(poolChunkList2);
                arrayList.add(poolChunkList);
                this.chunkListMetrics = Collections.unmodifiableList(arrayList);
                return;
            }
        }
    }

    private void allocate(PoolThreadCache poolThreadCache, PooledByteBuf<T> pooledByteBuf, int i10) {
        int size2SizeIdx = this.sizeClass.size2SizeIdx(i10);
        SizeClasses sizeClasses = this.sizeClass;
        if (size2SizeIdx <= sizeClasses.smallMaxSizeIdx) {
            tcacheAllocateSmall(poolThreadCache, pooledByteBuf, i10, size2SizeIdx);
        } else if (size2SizeIdx < sizeClasses.nSizes) {
            tcacheAllocateNormal(poolThreadCache, pooledByteBuf, i10, size2SizeIdx);
        } else {
            if (sizeClasses.directMemoryCacheAlignment > 0) {
                i10 = sizeClasses.normalizeSize(i10);
            }
            allocateHuge(pooledByteBuf, i10);
        }
    }

    private void allocateHuge(PooledByteBuf<T> pooledByteBuf, int i10) {
        PoolChunk newUnpooledChunk = newUnpooledChunk(i10);
        this.activeBytesHuge.add((long) newUnpooledChunk.chunkSize());
        pooledByteBuf.initUnpooled(newUnpooledChunk, i10);
        this.allocationsHuge.increment();
    }

    private void allocateNormal(PooledByteBuf<T> pooledByteBuf, int i10, int i11, PoolThreadCache poolThreadCache) {
        if (!this.q050.allocate(pooledByteBuf, i10, i11, poolThreadCache) && !this.q025.allocate(pooledByteBuf, i10, i11, poolThreadCache) && !this.q000.allocate(pooledByteBuf, i10, i11, poolThreadCache) && !this.qInit.allocate(pooledByteBuf, i10, i11, poolThreadCache) && !this.q075.allocate(pooledByteBuf, i10, i11, poolThreadCache)) {
            SizeClasses sizeClasses = this.sizeClass;
            PoolChunk newChunk = newChunk(sizeClasses.pageSize, sizeClasses.nPSizes, sizeClasses.pageShifts, sizeClasses.chunkSize);
            newChunk.allocate(pooledByteBuf, i10, i11, poolThreadCache);
            this.qInit.add(newChunk);
        }
    }

    private static void appendPoolSubPages(StringBuilder sb2, PoolSubpage<?>[] poolSubpageArr) {
        for (int i10 = 0; i10 < poolSubpageArr.length; i10++) {
            PoolSubpage<T> poolSubpage = poolSubpageArr[i10];
            PoolSubpage<T> poolSubpage2 = poolSubpage.next;
            if (poolSubpage2 != poolSubpage && poolSubpage2 != null) {
                sb2.append(StringUtil.NEWLINE);
                sb2.append(i10);
                sb2.append(a.f87086c);
                PoolSubpage<T> poolSubpage3 = poolSubpage.next;
                while (poolSubpage3 != null) {
                    sb2.append(poolSubpage3);
                    poolSubpage3 = poolSubpage3.next;
                    if (poolSubpage3 == poolSubpage) {
                        break;
                    }
                }
            }
        }
    }

    private void destroyPoolChunkLists(PoolChunkList<T>... poolChunkListArr) {
        for (PoolChunkList<T> destroy : poolChunkListArr) {
            destroy.destroy(this);
        }
    }

    private static void destroyPoolSubPages(PoolSubpage<?>[] poolSubpageArr) {
        for (PoolSubpage<?> destroy : poolSubpageArr) {
            destroy.destroy();
        }
    }

    private void incSmallAllocation() {
        this.allocationsSmall.increment();
    }

    private PoolSubpage<T>[] newSubpagePoolArray(int i10) {
        return new PoolSubpage[i10];
    }

    private PoolSubpage<T> newSubpagePoolHead(int i10) {
        PoolSubpage<T> poolSubpage = new PoolSubpage<>(i10);
        poolSubpage.prev = poolSubpage;
        poolSubpage.next = poolSubpage;
        return poolSubpage;
    }

    private static SizeClass sizeClass(long j10) {
        return PoolChunk.isSubpage(j10) ? SizeClass.Small : SizeClass.Normal;
    }

    private static List<PoolSubpageMetric> subPageMetricList(PoolSubpage<?>[] poolSubpageArr) {
        ArrayList arrayList = new ArrayList();
        for (PoolSubpage<T> poolSubpage : poolSubpageArr) {
            PoolSubpage<T> poolSubpage2 = poolSubpage.next;
            if (poolSubpage2 != poolSubpage) {
                do {
                    arrayList.add(poolSubpage2);
                    poolSubpage2 = poolSubpage2.next;
                } while (poolSubpage2 != poolSubpage);
            }
        }
        return arrayList;
    }

    private void tcacheAllocateNormal(PoolThreadCache poolThreadCache, PooledByteBuf<T> pooledByteBuf, int i10, int i11) {
        if (!poolThreadCache.allocateNormal(this, pooledByteBuf, i10, i11)) {
            lock();
            try {
                allocateNormal(pooledByteBuf, i10, i11, poolThreadCache);
                this.allocationsNormal++;
            } finally {
                unlock();
            }
        }
    }

    private void tcacheAllocateSmall(PoolThreadCache poolThreadCache, PooledByteBuf<T> pooledByteBuf, int i10, int i11) {
        if (!poolThreadCache.allocateSmall(this, pooledByteBuf, i10, i11)) {
            PoolSubpage<T> poolSubpage = this.smallSubpagePools[i11];
            poolSubpage.lock();
            try {
                PoolSubpage<T> poolSubpage2 = poolSubpage.next;
                boolean z10 = poolSubpage2 == poolSubpage;
                if (!z10) {
                    poolSubpage2.chunk.initBufWithSubpage(pooledByteBuf, (ByteBuffer) null, poolSubpage2.allocate(), i10, poolThreadCache);
                }
                if (z10) {
                    lock();
                    try {
                        allocateNormal(pooledByteBuf, i10, i11, poolThreadCache);
                    } finally {
                        unlock();
                    }
                }
                incSmallAllocation();
            } finally {
                poolSubpage.unlock();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public PooledByteBuf<T> allocate(PoolThreadCache poolThreadCache, int i10, int i11) {
        PooledByteBuf<T> newByteBuf = newByteBuf(i11);
        allocate(poolThreadCache, newByteBuf, i10);
        return newByteBuf;
    }

    public List<PoolChunkListMetric> chunkLists() {
        return this.chunkListMetrics;
    }

    /* access modifiers changed from: protected */
    public abstract void destroyChunk(PoolChunk<T> poolChunk);

    /* access modifiers changed from: protected */
    public final void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            destroyPoolSubPages(this.smallSubpagePools);
            destroyPoolChunkLists(this.qInit, this.q000, this.q025, this.q050, this.q075, this.q100);
        }
    }

    /* access modifiers changed from: package-private */
    public void free(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, int i10, PoolThreadCache poolThreadCache) {
        poolChunk.decrementPinnedMemory(i10);
        if (poolChunk.unpooled) {
            int chunkSize = poolChunk.chunkSize();
            destroyChunk(poolChunk);
            this.activeBytesHuge.add((long) (-chunkSize));
            this.deallocationsHuge.increment();
            return;
        }
        SizeClass sizeClass2 = sizeClass(j10);
        if (poolThreadCache == null || !poolThreadCache.add(this, poolChunk, byteBuffer, j10, i10, sizeClass2)) {
            freeChunk(poolChunk, j10, i10, sizeClass2, byteBuffer, false);
        }
    }

    /* access modifiers changed from: package-private */
    public void freeChunk(PoolChunk<T> poolChunk, long j10, int i10, SizeClass sizeClass2, ByteBuffer byteBuffer, boolean z10) {
        lock();
        if (!z10) {
            try {
                int i11 = AnonymousClass1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass[sizeClass2.ordinal()];
                if (i11 == 1) {
                    this.deallocationsNormal++;
                } else if (i11 == 2) {
                    this.deallocationsSmall++;
                } else {
                    throw new Error();
                }
            } catch (Throwable th2) {
                unlock();
                throw th2;
            }
        }
        boolean z11 = !poolChunk.parent.free(poolChunk, j10, i10, byteBuffer);
        unlock();
        if (z11) {
            destroyChunk(poolChunk);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract boolean isDirect();

    /* access modifiers changed from: package-private */
    public void lock() {
        this.lock.lock();
    }

    /* access modifiers changed from: protected */
    public abstract void memoryCopy(T t10, int i10, PooledByteBuf<T> pooledByteBuf, int i11);

    /* access modifiers changed from: protected */
    public abstract PooledByteBuf<T> newByteBuf(int i10);

    /* access modifiers changed from: protected */
    public abstract PoolChunk<T> newChunk(int i10, int i11, int i12, int i13);

    /* access modifiers changed from: protected */
    public abstract PoolChunk<T> newUnpooledChunk(int i10);

    public int normalizeSize(int i10) {
        return this.sizeClass.normalizeSize(i10);
    }

    /* JADX INFO: finally extract failed */
    public long numActiveAllocations() {
        long value = (this.allocationsSmall.value() + this.allocationsHuge.value()) - this.deallocationsHuge.value();
        lock();
        try {
            long j10 = this.allocationsNormal;
            unlock();
            return Math.max(value + (j10 - (this.deallocationsSmall + this.deallocationsNormal)), 0);
        } catch (Throwable th2) {
            unlock();
            throw th2;
        }
    }

    /* JADX INFO: finally extract failed */
    public long numActiveBytes() {
        long value = this.activeBytesHuge.value();
        lock();
        int i10 = 0;
        while (i10 < this.chunkListMetrics.size()) {
            try {
                for (PoolChunkMetric chunkSize : this.chunkListMetrics.get(i10)) {
                    value += (long) chunkSize.chunkSize();
                }
                i10++;
            } catch (Throwable th2) {
                unlock();
                throw th2;
            }
        }
        unlock();
        return Math.max(0, value);
    }

    public long numActiveHugeAllocations() {
        return Math.max(numHugeAllocations() - numHugeDeallocations(), 0);
    }

    /* JADX INFO: finally extract failed */
    public long numActiveNormalAllocations() {
        lock();
        try {
            long j10 = this.allocationsNormal - this.deallocationsNormal;
            unlock();
            return Math.max(j10, 0);
        } catch (Throwable th2) {
            unlock();
            throw th2;
        }
    }

    public long numActiveSmallAllocations() {
        return Math.max(numSmallAllocations() - numSmallDeallocations(), 0);
    }

    public long numActiveTinyAllocations() {
        return 0;
    }

    /* JADX INFO: finally extract failed */
    public long numAllocations() {
        lock();
        try {
            long j10 = this.allocationsNormal;
            unlock();
            return this.allocationsSmall.value() + j10 + this.allocationsHuge.value();
        } catch (Throwable th2) {
            unlock();
            throw th2;
        }
    }

    public int numChunkLists() {
        return this.chunkListMetrics.size();
    }

    /* JADX INFO: finally extract failed */
    public long numDeallocations() {
        lock();
        try {
            long j10 = this.deallocationsSmall + this.deallocationsNormal;
            unlock();
            return j10 + this.deallocationsHuge.value();
        } catch (Throwable th2) {
            unlock();
            throw th2;
        }
    }

    public long numHugeAllocations() {
        return this.allocationsHuge.value();
    }

    public long numHugeDeallocations() {
        return this.deallocationsHuge.value();
    }

    public long numNormalAllocations() {
        lock();
        try {
            return this.allocationsNormal;
        } finally {
            unlock();
        }
    }

    public long numNormalDeallocations() {
        lock();
        try {
            return this.deallocationsNormal;
        } finally {
            unlock();
        }
    }

    public long numPinnedBytes() {
        long value = this.activeBytesHuge.value();
        for (int i10 = 0; i10 < this.chunkListMetrics.size(); i10++) {
            for (PoolChunkMetric poolChunkMetric : this.chunkListMetrics.get(i10)) {
                value += (long) ((PoolChunk) poolChunkMetric).pinnedBytes();
            }
        }
        return Math.max(0, value);
    }

    public long numSmallAllocations() {
        return this.allocationsSmall.value();
    }

    public long numSmallDeallocations() {
        lock();
        try {
            return this.deallocationsSmall;
        } finally {
            unlock();
        }
    }

    public int numSmallSubpages() {
        return this.smallSubpagePools.length;
    }

    public int numThreadCaches() {
        return this.numThreadCaches.get();
    }

    public long numTinyAllocations() {
        return 0;
    }

    public long numTinyDeallocations() {
        return 0;
    }

    public int numTinySubpages() {
        return 0;
    }

    public long pageIdx2size(int i10) {
        return this.sizeClass.pageIdx2size(i10);
    }

    public long pageIdx2sizeCompute(int i10) {
        return this.sizeClass.pageIdx2sizeCompute(i10);
    }

    public int pages2pageIdx(int i10) {
        return this.sizeClass.pages2pageIdx(i10);
    }

    public int pages2pageIdxFloor(int i10) {
        return this.sizeClass.pages2pageIdxFloor(i10);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0023, code lost:
        r11.trimIndicesToCapacity(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0026, code lost:
        memoryCopy(r5, r6, r11, r12);
        free(r1, r2, r3, r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        if (r12 <= r0) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        r12 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void reallocate(io.netty.buffer.PooledByteBuf<T> r11, int r12) {
        /*
            r10 = this;
            monitor-enter(r11)
            int r0 = r11.length     // Catch:{ all -> 0x0030 }
            if (r0 != r12) goto L_0x0007
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            return
        L_0x0007:
            io.netty.buffer.PoolChunk<T> r1 = r11.chunk     // Catch:{ all -> 0x0030 }
            java.nio.ByteBuffer r2 = r11.tmpNioBuf     // Catch:{ all -> 0x0030 }
            long r3 = r11.handle     // Catch:{ all -> 0x0030 }
            T r5 = r11.memory     // Catch:{ all -> 0x0030 }
            int r6 = r11.offset     // Catch:{ all -> 0x0030 }
            int r7 = r11.maxLength     // Catch:{ all -> 0x0030 }
            io.netty.buffer.PoolThreadCache r8 = r11.cache     // Catch:{ all -> 0x0030 }
            io.netty.buffer.PooledByteBufAllocator r9 = r10.parent     // Catch:{ all -> 0x0030 }
            io.netty.buffer.PoolThreadCache r9 = r9.threadCache()     // Catch:{ all -> 0x0030 }
            r10.allocate((io.netty.buffer.PoolThreadCache) r9, r11, (int) r12)     // Catch:{ all -> 0x0030 }
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            if (r12 <= r0) goto L_0x0023
            r12 = r0
            goto L_0x0026
        L_0x0023:
            r11.trimIndicesToCapacity(r12)
        L_0x0026:
            r10.memoryCopy(r5, r6, r11, r12)
            r0 = r10
            r5 = r7
            r6 = r8
            r0.free(r1, r2, r3, r5, r6)
            return
        L_0x0030:
            r12 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.PoolArena.reallocate(io.netty.buffer.PooledByteBuf, int):void");
    }

    public int size2SizeIdx(int i10) {
        return this.sizeClass.size2SizeIdx(i10);
    }

    public int sizeIdx2size(int i10) {
        return this.sizeClass.sizeIdx2size(i10);
    }

    public int sizeIdx2sizeCompute(int i10) {
        return this.sizeClass.sizeIdx2sizeCompute(i10);
    }

    public List<PoolSubpageMetric> smallSubpages() {
        return subPageMetricList(this.smallSubpagePools);
    }

    public List<PoolSubpageMetric> tinySubpages() {
        return Collections.emptyList();
    }

    public String toString() {
        lock();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chunk(s) at 0~25%:");
            String str = StringUtil.NEWLINE;
            sb2.append(str);
            sb2.append(this.qInit);
            sb2.append(str);
            sb2.append("Chunk(s) at 0~50%:");
            sb2.append(str);
            sb2.append(this.q000);
            sb2.append(str);
            sb2.append("Chunk(s) at 25~75%:");
            sb2.append(str);
            sb2.append(this.q025);
            sb2.append(str);
            sb2.append("Chunk(s) at 50~100%:");
            sb2.append(str);
            sb2.append(this.q050);
            sb2.append(str);
            sb2.append("Chunk(s) at 75~100%:");
            sb2.append(str);
            sb2.append(this.q075);
            sb2.append(str);
            sb2.append("Chunk(s) at 100%:");
            sb2.append(str);
            sb2.append(this.q100);
            sb2.append(str);
            sb2.append("small subpages:");
            appendPoolSubPages(sb2, this.smallSubpagePools);
            sb2.append(str);
            return sb2.toString();
        } finally {
            unlock();
        }
    }

    /* access modifiers changed from: package-private */
    public void unlock() {
        this.lock.unlock();
    }
}
