package io.netty.buffer;

import i.c;
import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.ReentrantLock;
import kl.a;

final class PoolChunk<T> implements PoolChunkMetric {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BITMAP_IDX_BIT_LENGTH = 32;
    private static final int INUSED_BIT_LENGTH = 1;
    static final int IS_SUBPAGE_SHIFT = 32;
    static final int IS_USED_SHIFT = 33;
    static final int RUN_OFFSET_SHIFT = 49;
    private static final int SIZE_BIT_LENGTH = 15;
    static final int SIZE_SHIFT = 34;
    private static final int SUBPAGE_BIT_LENGTH = 1;
    final PoolArena<T> arena;
    final Object base;
    private final Deque<ByteBuffer> cachedNioBuffers;
    private final int chunkSize;
    int freeBytes;
    final T memory;
    PoolChunk<T> next;
    private final int pageShifts;
    private final int pageSize;
    PoolChunkList<T> parent;
    private final LongCounter pinnedBytes = PlatformDependent.newLongCounter();
    PoolChunk<T> prev;
    private final IntPriorityQueue[] runsAvail;
    private final ReentrantLock runsAvailLock;
    private final LongLongHashMap runsAvailMap;
    private final PoolSubpage<T>[] subpages;
    final boolean unpooled = true;

    PoolChunk(PoolArena<T> poolArena, Object obj, T t10, int i10) {
        this.arena = poolArena;
        this.base = obj;
        this.memory = t10;
        this.pageSize = 0;
        this.pageShifts = 0;
        this.runsAvailMap = null;
        this.runsAvail = null;
        this.runsAvailLock = null;
        this.subpages = null;
        this.chunkSize = i10;
        this.cachedNioBuffers = null;
    }

    PoolChunk(PoolArena<T> poolArena, Object obj, T t10, int i10, int i11, int i12, int i13) {
        this.arena = poolArena;
        this.base = obj;
        this.memory = t10;
        this.pageSize = i10;
        this.pageShifts = i11;
        this.chunkSize = i12;
        this.freeBytes = i12;
        this.runsAvail = newRunsAvailqueueArray(i13);
        this.runsAvailLock = new ReentrantLock();
        this.runsAvailMap = new LongLongHashMap(-1);
        int i14 = i12 >> i11;
        this.subpages = new PoolSubpage[i14];
        insertAvailRun(0, i14, ((long) i14) << 34);
        this.cachedNioBuffers = new ArrayDeque(8);
    }

    /* JADX INFO: finally extract failed */
    private long allocateRun(int i10) {
        int i11 = i10 >> this.pageShifts;
        int pages2pageIdx = this.arena.sizeClass.pages2pageIdx(i11);
        this.runsAvailLock.lock();
        try {
            int runFirstBestFit = runFirstBestFit(pages2pageIdx);
            if (runFirstBestFit == -1) {
                this.runsAvailLock.unlock();
                return -1;
            }
            long poll = ((long) this.runsAvail[runFirstBestFit].poll()) << 32;
            removeAvailRun0(poll);
            long splitLargeRun = splitLargeRun(poll, i11);
            this.freeBytes -= runSize(this.pageShifts, splitLargeRun);
            this.runsAvailLock.unlock();
            return splitLargeRun;
        } catch (Throwable th2) {
            this.runsAvailLock.unlock();
            throw th2;
        }
    }

    private long allocateSubpage(int i10, PoolSubpage<T> poolSubpage) {
        long allocateRun = allocateRun(calculateRunSize(i10));
        if (allocateRun < 0) {
            return -1;
        }
        int runOffset = runOffset(allocateRun);
        int sizeIdx2size = this.arena.sizeClass.sizeIdx2size(i10);
        int i11 = this.pageShifts;
        PoolSubpage<T> poolSubpage2 = new PoolSubpage<>(poolSubpage, this, i11, runOffset, runSize(i11, allocateRun), sizeIdx2size);
        this.subpages[runOffset] = poolSubpage2;
        return poolSubpage2.allocate();
    }

    static int bitmapIdx(long j10) {
        return (int) j10;
    }

    private int calculateRunSize(int i10) {
        int i11;
        int i12 = 1 << (this.pageShifts - 4);
        int sizeIdx2size = this.arena.sizeClass.sizeIdx2size(i10);
        int i13 = 0;
        do {
            i13 += this.pageSize;
            i11 = i13 / sizeIdx2size;
            if (i11 >= i12 || i13 == i11 * sizeIdx2size) {
            }
            i13 += this.pageSize;
            i11 = i13 / sizeIdx2size;
            break;
        } while (i13 == i11 * sizeIdx2size);
        while (i11 > i12) {
            i13 -= this.pageSize;
            i11 = i13 / sizeIdx2size;
        }
        return i13;
    }

    private long collapseNext(long j10) {
        while (true) {
            int runOffset = runOffset(j10);
            int runPages = runPages(j10);
            int i10 = runOffset + runPages;
            long availRunByOffset = getAvailRunByOffset(i10);
            if (availRunByOffset == -1) {
                return j10;
            }
            int runOffset2 = runOffset(availRunByOffset);
            int runPages2 = runPages(availRunByOffset);
            if (availRunByOffset == j10 || i10 != runOffset2) {
                return j10;
            }
            removeAvailRun(availRunByOffset);
            j10 = toRunHandle(runOffset, runPages + runPages2, 0);
        }
        return j10;
    }

    private long collapsePast(long j10) {
        while (true) {
            int runOffset = runOffset(j10);
            int runPages = runPages(j10);
            long availRunByOffset = getAvailRunByOffset(runOffset - 1);
            if (availRunByOffset == -1) {
                return j10;
            }
            int runOffset2 = runOffset(availRunByOffset);
            int runPages2 = runPages(availRunByOffset);
            if (availRunByOffset == j10 || runOffset2 + runPages2 != runOffset) {
                return j10;
            }
            removeAvailRun(availRunByOffset);
            j10 = toRunHandle(runOffset2, runPages2 + runPages, 0);
        }
        return j10;
    }

    private long collapseRuns(long j10) {
        return collapseNext(collapsePast(j10));
    }

    private long getAvailRunByOffset(int i10) {
        return this.runsAvailMap.get((long) i10);
    }

    private void insertAvailRun(int i10, int i11, long j10) {
        this.runsAvail[this.arena.sizeClass.pages2pageIdxFloor(i11)].offer((int) (j10 >> 32));
        insertAvailRun0(i10, j10);
        if (i11 > 1) {
            insertAvailRun0(lastPage(i10, i11), j10);
        }
    }

    private void insertAvailRun0(int i10, long j10) {
        this.runsAvailMap.put((long) i10, j10);
    }

    static boolean isRun(long j10) {
        return !isSubpage(j10);
    }

    static boolean isSubpage(long j10) {
        return ((j10 >> 32) & 1) == 1;
    }

    static boolean isUsed(long j10) {
        return ((j10 >> 33) & 1) == 1;
    }

    private static int lastPage(int i10, int i11) {
        return (i10 + i11) - 1;
    }

    private static IntPriorityQueue[] newRunsAvailqueueArray(int i10) {
        IntPriorityQueue[] intPriorityQueueArr = new IntPriorityQueue[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            intPriorityQueueArr[i11] = new IntPriorityQueue();
        }
        return intPriorityQueueArr;
    }

    private void removeAvailRun(long j10) {
        this.runsAvail[this.arena.sizeClass.pages2pageIdxFloor(runPages(j10))].remove((int) (j10 >> 32));
        removeAvailRun0(j10);
    }

    private void removeAvailRun0(long j10) {
        int runOffset = runOffset(j10);
        int runPages = runPages(j10);
        this.runsAvailMap.remove((long) runOffset);
        if (runPages > 1) {
            this.runsAvailMap.remove((long) lastPage(runOffset, runPages));
        }
    }

    private int runFirstBestFit(int i10) {
        if (this.freeBytes == this.chunkSize) {
            return this.arena.sizeClass.nPSizes - 1;
        }
        while (i10 < this.arena.sizeClass.nPSizes) {
            IntPriorityQueue intPriorityQueue = this.runsAvail[i10];
            if (intPriorityQueue != null && !intPriorityQueue.isEmpty()) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static int runOffset(long j10) {
        return (int) (j10 >> 49);
    }

    static int runPages(long j10) {
        return (int) ((j10 >> 34) & 32767);
    }

    static int runSize(int i10, long j10) {
        return runPages(j10) << i10;
    }

    private long splitLargeRun(long j10, int i10) {
        int runPages = runPages(j10) - i10;
        if (runPages <= 0) {
            return j10 | 8589934592L;
        }
        int runOffset = runOffset(j10);
        int i11 = runOffset + i10;
        insertAvailRun(i11, runPages, toRunHandle(i11, runPages, 0));
        return toRunHandle(runOffset, i10, 1);
    }

    private static long toRunHandle(int i10, int i11, int i12) {
        return (((long) i11) << 34) | (((long) i10) << 49) | (((long) i12) << 33);
    }

    private int usage(int i10) {
        if (i10 == 0) {
            return 100;
        }
        int i11 = (int) ((((long) i10) * 100) / ((long) this.chunkSize));
        if (i11 == 0) {
            return 99;
        }
        return 100 - i11;
    }

    /* access modifiers changed from: package-private */
    public boolean allocate(PooledByteBuf<T> pooledByteBuf, int i10, int i11, PoolThreadCache poolThreadCache) {
        long j10;
        int i12 = i11;
        PoolArena<T> poolArena = this.arena;
        SizeClasses sizeClasses = poolArena.sizeClass;
        if (i12 <= sizeClasses.smallMaxSizeIdx) {
            PoolSubpage<T> poolSubpage = poolArena.smallSubpagePools[i12];
            poolSubpage.lock();
            try {
                PoolSubpage<T> poolSubpage2 = poolSubpage.next;
                if (poolSubpage2 != poolSubpage) {
                    poolSubpage2.chunk.initBufWithSubpage(pooledByteBuf, (ByteBuffer) null, poolSubpage2.allocate(), i10, poolThreadCache);
                    return true;
                }
                long allocateSubpage = allocateSubpage(i12, poolSubpage);
                int i13 = (allocateSubpage > 0 ? 1 : (allocateSubpage == 0 ? 0 : -1));
                poolSubpage.unlock();
                if (i13 < 0) {
                    return false;
                }
                j10 = allocateSubpage;
            } finally {
                poolSubpage.unlock();
            }
        } else {
            long allocateRun = allocateRun(sizeClasses.sizeIdx2size(i12));
            if (allocateRun < 0) {
                return false;
            }
            j10 = allocateRun;
        }
        Deque<ByteBuffer> deque = this.cachedNioBuffers;
        initBuf(pooledByteBuf, deque != null ? deque.pollLast() : null, j10, i10, poolThreadCache);
        return true;
    }

    public int chunkSize() {
        return this.chunkSize;
    }

    /* access modifiers changed from: package-private */
    public void decrementPinnedMemory(int i10) {
        this.pinnedBytes.add((long) (-i10));
    }

    /* access modifiers changed from: package-private */
    public void destroy() {
        this.arena.destroyChunk(this);
    }

    /* access modifiers changed from: package-private */
    public void free(long j10, int i10, ByteBuffer byteBuffer) {
        Deque<ByteBuffer> deque;
        if (isSubpage(j10)) {
            int runOffset = runOffset(j10);
            PoolSubpage<T> poolSubpage = this.subpages[runOffset];
            PoolSubpage<T> poolSubpage2 = poolSubpage.chunk.arena.smallSubpagePools[poolSubpage.headIndex];
            poolSubpage2.lock();
            try {
                if (!poolSubpage.free(poolSubpage2, bitmapIdx(j10))) {
                    this.subpages[runOffset] = null;
                    poolSubpage2.unlock();
                } else {
                    return;
                }
            } finally {
                poolSubpage2.unlock();
            }
        }
        int runSize = runSize(this.pageShifts, j10);
        this.runsAvailLock.lock();
        try {
            long collapseRuns = collapseRuns(j10) & -8589934593L & -4294967297L;
            insertAvailRun(runOffset(collapseRuns), runPages(collapseRuns), collapseRuns);
            this.freeBytes += runSize;
            if (byteBuffer != null && (deque = this.cachedNioBuffers) != null && deque.size() < PooledByteBufAllocator.DEFAULT_MAX_CACHED_BYTEBUFFERS_PER_CHUNK) {
                this.cachedNioBuffers.offer(byteBuffer);
            }
        } finally {
            this.runsAvailLock.unlock();
        }
    }

    public int freeBytes() {
        if (this.unpooled) {
            return this.freeBytes;
        }
        this.runsAvailLock.lock();
        try {
            return this.freeBytes;
        } finally {
            this.runsAvailLock.unlock();
        }
    }

    /* access modifiers changed from: package-private */
    public void incrementPinnedMemory(int i10) {
        this.pinnedBytes.add((long) i10);
    }

    /* access modifiers changed from: package-private */
    public void initBuf(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j10, int i10, PoolThreadCache poolThreadCache) {
        if (isSubpage(j10)) {
            initBufWithSubpage(pooledByteBuf, byteBuffer, j10, i10, poolThreadCache);
            return;
        }
        PooledByteBuf<T> pooledByteBuf2 = pooledByteBuf;
        ByteBuffer byteBuffer2 = byteBuffer;
        long j11 = j10;
        int i11 = i10;
        pooledByteBuf2.init(this, byteBuffer2, j11, runOffset(j10) << this.pageShifts, i11, runSize(this.pageShifts, j10), this.arena.parent.threadCache());
    }

    /* access modifiers changed from: package-private */
    public void initBufWithSubpage(PooledByteBuf<T> pooledByteBuf, ByteBuffer byteBuffer, long j10, int i10, PoolThreadCache poolThreadCache) {
        int runOffset = runOffset(j10);
        int bitmapIdx = bitmapIdx(j10);
        int i11 = this.subpages[runOffset].elemSize;
        pooledByteBuf.init(this, byteBuffer, j10, (runOffset << this.pageShifts) + (bitmapIdx * i11), i10, i11, poolThreadCache);
    }

    public int pinnedBytes() {
        return (int) this.pinnedBytes.value();
    }

    public String toString() {
        int i10;
        if (this.unpooled) {
            i10 = this.freeBytes;
        } else {
            this.runsAvailLock.lock();
            try {
                i10 = this.freeBytes;
            } finally {
                this.runsAvailLock.unlock();
            }
        }
        return "Chunk(" + Integer.toHexString(System.identityHashCode(this)) + a.f87086c + usage(i10) + "%, " + (this.chunkSize - i10) + c.f16177b + this.chunkSize + ')';
    }

    public int usage() {
        int i10;
        if (this.unpooled) {
            i10 = this.freeBytes;
        } else {
            this.runsAvailLock.lock();
            try {
                i10 = this.freeBytes;
            } finally {
                this.runsAvailLock.unlock();
            }
        }
        return usage(i10);
    }
}
