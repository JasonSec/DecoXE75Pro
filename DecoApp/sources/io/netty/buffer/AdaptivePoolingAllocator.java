package io.netty.buffer;

import androidx.concurrent.futures.a;
import io.netty.buffer.AdaptiveByteBufAllocator;
import io.netty.util.ByteProcessor;
import io.netty.util.NettyRuntime;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.FastThreadLocalThread;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThreadExecutorMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Arrays;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.StampedLock;
import kotlin.z0;

@SuppressJava6Requirement(reason = "Guarded by version check")
final class AdaptivePoolingAllocator implements AdaptiveByteBufAllocator.AdaptiveAllocatorApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BUFS_PER_CHUNK = 10;
    private static final int CENTRAL_QUEUE_CAPACITY = SystemPropertyUtil.getInt("io.netty.allocator.centralQueueCapacity", NettyRuntime.availableProcessors());
    private static final int EXPANSION_ATTEMPTS = 3;
    private static final int INITIAL_MAGAZINES = 4;
    private static final int MAX_CHUNK_SIZE = 10485760;
    private static final int MAX_STRIPES = (NettyRuntime.availableProcessors() * 2);
    private static final int MIN_CHUNK_SIZE = 131072;
    /* access modifiers changed from: private */
    public static final Object NO_MAGAZINE = Boolean.TRUE;
    private static final int RETIRE_CAPACITY = 4096;
    /* access modifiers changed from: private */
    public final Queue<Chunk> centralQueue = ((Queue) ObjectUtil.checkNotNull(createSharedChunkQueue(), "centralQueue"));
    /* access modifiers changed from: private */
    public final ChunkAllocator chunkAllocator;
    private final Set<Magazine> liveCachedMagazines;
    private final StampedLock magazineExpandLock = new StampedLock();
    /* access modifiers changed from: private */
    public volatile Magazine[] magazines;
    private final FastThreadLocal<Object> threadLocalMagazine;

    static final class AdaptiveByteBuf extends AbstractReferenceCountedByteBuf {
        static final ObjectPool<AdaptiveByteBuf> RECYCLER = ObjectPool.newPool(new ObjectPool.ObjectCreator<AdaptiveByteBuf>() {
            public AdaptiveByteBuf newObject(ObjectPool.Handle<AdaptiveByteBuf> handle) {
                return new AdaptiveByteBuf(handle);
            }
        });
        int adjustment;
        /* access modifiers changed from: private */
        public Chunk chunk;
        private final ObjectPool.Handle<AdaptiveByteBuf> handle;
        private int length;
        private AbstractByteBuf rootParent;
        private ByteBuffer tmpNioBuf;

        AdaptiveByteBuf(ObjectPool.Handle<AdaptiveByteBuf> handle2) {
            super(0);
            this.handle = handle2;
        }

        private int idx(int i10) {
            return i10 + this.adjustment;
        }

        private ByteBuffer internalNioBuffer() {
            return (ByteBuffer) this.tmpNioBuf.clear();
        }

        static AdaptiveByteBuf newInstance(boolean z10) {
            if (!z10) {
                return new AdaptiveByteBuf((ObjectPool.Handle<AdaptiveByteBuf>) null);
            }
            AdaptiveByteBuf adaptiveByteBuf = RECYCLER.get();
            adaptiveByteBuf.resetRefCnt();
            adaptiveByteBuf.discardMarks();
            return adaptiveByteBuf;
        }

        /* access modifiers changed from: protected */
        public byte _getByte(int i10) {
            return this.rootParent._getByte(idx(i10));
        }

        /* access modifiers changed from: protected */
        public int _getInt(int i10) {
            return this.rootParent._getInt(idx(i10));
        }

        /* access modifiers changed from: protected */
        public int _getIntLE(int i10) {
            return this.rootParent._getIntLE(idx(i10));
        }

        /* access modifiers changed from: protected */
        public long _getLong(int i10) {
            return this.rootParent._getLong(idx(i10));
        }

        /* access modifiers changed from: protected */
        public long _getLongLE(int i10) {
            return this.rootParent._getLongLE(idx(i10));
        }

        /* access modifiers changed from: protected */
        public short _getShort(int i10) {
            return this.rootParent._getShort(idx(i10));
        }

        /* access modifiers changed from: protected */
        public short _getShortLE(int i10) {
            return this.rootParent._getShortLE(idx(i10));
        }

        /* access modifiers changed from: protected */
        public int _getUnsignedMedium(int i10) {
            return this.rootParent._getUnsignedMedium(idx(i10));
        }

        /* access modifiers changed from: protected */
        public int _getUnsignedMediumLE(int i10) {
            return this.rootParent._getUnsignedMediumLE(idx(i10));
        }

        /* access modifiers changed from: protected */
        public void _setByte(int i10, int i11) {
            this.rootParent._setByte(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setInt(int i10, int i11) {
            this.rootParent._setInt(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setIntLE(int i10, int i11) {
            this.rootParent._setIntLE(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setLong(int i10, long j10) {
            this.rootParent._setLong(idx(i10), j10);
        }

        /* access modifiers changed from: protected */
        public void _setLongLE(int i10, long j10) {
            this.rootParent.setLongLE(idx(i10), j10);
        }

        /* access modifiers changed from: protected */
        public void _setMedium(int i10, int i11) {
            this.rootParent._setMedium(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setMediumLE(int i10, int i11) {
            this.rootParent._setMediumLE(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setShort(int i10, int i11) {
            this.rootParent._setShort(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void _setShortLE(int i10, int i11) {
            this.rootParent._setShortLE(idx(i10), i11);
        }

        public ByteBufAllocator alloc() {
            return this.rootParent.alloc();
        }

        public byte[] array() {
            ensureAccessible();
            return this.rootParent.array();
        }

        public int arrayOffset() {
            return idx(this.rootParent.arrayOffset());
        }

        public int capacity() {
            return this.length;
        }

        public ByteBuf capacity(int i10) {
            if (i10 == capacity()) {
                ensureAccessible();
                return this;
            }
            checkNewCapacity(i10);
            if (i10 < capacity()) {
                this.length = i10;
                setIndex0(Math.min(readerIndex(), i10), Math.min(writerIndex(), i10));
                return this;
            }
            ByteBuffer byteBuffer = this.tmpNioBuf;
            byteBuffer.clear();
            this.tmpNioBuf = null;
            Chunk chunk2 = this.chunk;
            AdaptivePoolingAllocator adaptivePoolingAllocator = chunk2.magazine.parent;
            int i11 = this.readerIndex;
            int i12 = this.writerIndex;
            adaptivePoolingAllocator.allocate(i10, maxCapacity(), this);
            this.tmpNioBuf.put(byteBuffer);
            this.tmpNioBuf.clear();
            chunk2.release();
            this.readerIndex = i11;
            this.writerIndex = i12;
            return this;
        }

        public ByteBuf copy(int i10, int i11) {
            checkIndex(i10, i11);
            return this.rootParent.copy(idx(i10), i11);
        }

        /* access modifiers changed from: protected */
        public void deallocate() {
            this.tmpNioBuf = null;
            Chunk chunk2 = this.chunk;
            if (chunk2 != null) {
                chunk2.release();
            }
            ObjectPool.Handle<AdaptiveByteBuf> handle2 = this.handle;
            if (handle2 instanceof Recycler.EnhancedHandle) {
                ((Recycler.EnhancedHandle) handle2).unguardedRecycle(this);
            } else if (handle2 != null) {
                handle2.recycle(this);
            }
        }

        public ByteBuf duplicate() {
            ensureAccessible();
            return new PooledNonRetainedDuplicateByteBuf(this, this).setIndex(readerIndex(), writerIndex());
        }

        public int forEachByte(int i10, int i11, ByteProcessor byteProcessor) {
            checkIndex(i10, i11);
            int forEachByte = this.rootParent.forEachByte(idx(i10), i11, byteProcessor);
            int i12 = this.adjustment;
            if (forEachByte < i12) {
                return -1;
            }
            return forEachByte - i12;
        }

        public int forEachByteDesc(int i10, int i11, ByteProcessor byteProcessor) {
            checkIndex(i10, i11);
            int forEachByteDesc = this.rootParent.forEachByteDesc(idx(i10), i11, byteProcessor);
            int i12 = this.adjustment;
            if (forEachByteDesc < i12) {
                return -1;
            }
            return forEachByteDesc - i12;
        }

        public byte getByte(int i10) {
            checkIndex(i10, 1);
            return this.rootParent.getByte(idx(i10));
        }

        public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
            return fileChannel.write(internalNioBuffer(i10, i11).duplicate(), j10);
        }

        public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
            return gatheringByteChannel.write(internalNioBuffer(i10, i11).duplicate());
        }

        public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
            checkIndex(i10, i12);
            this.rootParent.getBytes(idx(i10), byteBuf, i11, i12);
            return this;
        }

        public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
            checkIndex(i10, i11);
            if (i11 != 0) {
                ByteBufUtil.readBytes(alloc(), internalNioBuffer().duplicate(), i10, i11, outputStream);
            }
            return this;
        }

        public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
            checkIndex(i10, byteBuffer.remaining());
            this.rootParent.getBytes(idx(i10), byteBuffer);
            return this;
        }

        public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
            checkIndex(i10, i12);
            this.rootParent.getBytes(idx(i10), bArr, i11, i12);
            return this;
        }

        public int getInt(int i10) {
            checkIndex(i10, 4);
            return this.rootParent.getInt(idx(i10));
        }

        public int getIntLE(int i10) {
            checkIndex(i10, 4);
            return this.rootParent.getIntLE(idx(i10));
        }

        public long getLong(int i10) {
            checkIndex(i10, 8);
            return this.rootParent.getLong(idx(i10));
        }

        public long getLongLE(int i10) {
            checkIndex(i10, 8);
            return this.rootParent.getLongLE(idx(i10));
        }

        public short getShort(int i10) {
            checkIndex(i10, 2);
            return this.rootParent.getShort(idx(i10));
        }

        public short getShortLE(int i10) {
            checkIndex(i10, 2);
            return this.rootParent.getShortLE(idx(i10));
        }

        public int getUnsignedMedium(int i10) {
            checkIndex(i10, 3);
            return this.rootParent.getUnsignedMedium(idx(i10));
        }

        public int getUnsignedMediumLE(int i10) {
            checkIndex(i10, 3);
            return this.rootParent.getUnsignedMediumLE(idx(i10));
        }

        public boolean hasArray() {
            return this.rootParent.hasArray();
        }

        public boolean hasMemoryAddress() {
            return this.rootParent.hasMemoryAddress();
        }

        /* access modifiers changed from: package-private */
        public void init(AbstractByteBuf abstractByteBuf, Chunk chunk2, int i10, int i11, int i12, int i13, int i14) {
            this.adjustment = i12;
            this.chunk = chunk2;
            this.length = i13;
            maxCapacity(i14);
            setIndex0(i10, i11);
            this.rootParent = abstractByteBuf;
            this.tmpNioBuf = abstractByteBuf.internalNioBuffer(i12, i13).slice();
        }

        public ByteBuffer internalNioBuffer(int i10, int i11) {
            checkIndex(i10, i11);
            return (ByteBuffer) internalNioBuffer().position(i10).limit(i10 + i11);
        }

        public boolean isContiguous() {
            return this.rootParent.isContiguous();
        }

        public boolean isDirect() {
            return this.rootParent.isDirect();
        }

        public long memoryAddress() {
            ensureAccessible();
            return this.rootParent.memoryAddress() + ((long) this.adjustment);
        }

        public ByteBuffer nioBuffer(int i10, int i11) {
            checkIndex(i10, i11);
            return this.rootParent.nioBuffer(idx(i10), i11);
        }

        public int nioBufferCount() {
            return this.rootParent.nioBufferCount();
        }

        public ByteBuffer[] nioBuffers(int i10, int i11) {
            checkIndex(i10, i11);
            return this.rootParent.nioBuffers(idx(i10), i11);
        }

        public ByteOrder order() {
            return this.rootParent.order();
        }

        public ByteBuf retainedDuplicate() {
            return duplicate().retain();
        }

        public ByteBuf retainedSlice(int i10, int i11) {
            return slice(i10, i11).retain();
        }

        public ByteBuf setByte(int i10, int i11) {
            checkIndex(i10, 1);
            this.rootParent.setByte(idx(i10), i11);
            return this;
        }

        public int setBytes(int i10, InputStream inputStream, int i11) throws IOException {
            checkIndex(i10, i11);
            if (this.rootParent.hasArray()) {
                return this.rootParent.setBytes(idx(i10), inputStream, i11);
            }
            byte[] threadLocalTempArray = ByteBufUtil.threadLocalTempArray(i11);
            int read = inputStream.read(threadLocalTempArray, 0, i11);
            if (read <= 0) {
                return read;
            }
            setBytes(i10, threadLocalTempArray, 0, read);
            return read;
        }

        public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
            try {
                return fileChannel.read(internalNioBuffer(i10, i11).duplicate(), j10);
            } catch (ClosedChannelException unused) {
                return -1;
            }
        }

        public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
            try {
                return scatteringByteChannel.read(internalNioBuffer(i10, i11).duplicate());
            } catch (ClosedChannelException unused) {
                return -1;
            }
        }

        public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
            checkIndex(i10, i12);
            this.rootParent.setBytes(idx(i10), byteBuf, i11, i12);
            return this;
        }

        public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
            checkIndex(i10, byteBuffer.remaining());
            this.rootParent.setBytes(idx(i10), byteBuffer);
            return this;
        }

        public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
            checkIndex(i10, i12);
            this.rootParent.setBytes(idx(i10), bArr, i11, i12);
            return this;
        }

        public ByteBuf setInt(int i10, int i11) {
            checkIndex(i10, 4);
            this.rootParent.setInt(idx(i10), i11);
            return this;
        }

        public ByteBuf setIntLE(int i10, int i11) {
            checkIndex(i10, 4);
            this.rootParent.setIntLE(idx(i10), i11);
            return this;
        }

        public ByteBuf setLong(int i10, long j10) {
            checkIndex(i10, 8);
            this.rootParent.setLong(idx(i10), j10);
            return this;
        }

        public ByteBuf setLongLE(int i10, long j10) {
            checkIndex(i10, 8);
            this.rootParent.setLongLE(idx(i10), j10);
            return this;
        }

        public ByteBuf setMedium(int i10, int i11) {
            checkIndex(i10, 3);
            this.rootParent.setMedium(idx(i10), i11);
            return this;
        }

        public ByteBuf setMediumLE(int i10, int i11) {
            checkIndex(i10, 3);
            this.rootParent.setMediumLE(idx(i10), i11);
            return this;
        }

        public ByteBuf setShort(int i10, int i11) {
            checkIndex(i10, 2);
            this.rootParent.setShort(idx(i10), i11);
            return this;
        }

        public ByteBuf setShortLE(int i10, int i11) {
            checkIndex(i10, 2);
            this.rootParent.setShortLE(idx(i10), i11);
            return this;
        }

        public ByteBuf slice(int i10, int i11) {
            checkIndex(i10, i11);
            return new PooledNonRetainedSlicedByteBuf(this, this.rootParent, idx(i10), i11);
        }

        public ByteBuf unwrap() {
            return null;
        }
    }

    @SuppressJava6Requirement(reason = "Guarded by version check")
    private static class AllocationStatistics extends StampedLock {
        private static final int HISTO_BUCKET_COUNT = 8;
        private static final int HISTO_MAX_BUCKET_MASK = 7;
        private static final int HISTO_MAX_BUCKET_SHIFT = 20;
        private static final int HISTO_MIN_BUCKET_SHIFT = 13;
        private static final int INIT_DATUM_TARGET = 8192;
        private static final int MAX_DATUM_TARGET = 65534;
        private static final int MIN_DATUM_TARGET = 1024;
        private static final long serialVersionUID = -8319929980932269688L;
        private int datumCount;
        private int datumTarget;
        private short[] histo;
        private int histoIndex;
        private final short[][] histos;
        protected volatile int localPrefChunkSize;
        protected final AdaptivePoolingAllocator parent;
        private final boolean shareable;
        private volatile int sharedPrefChunkSize;
        private final int[] sums;

        private AllocationStatistics(AdaptivePoolingAllocator adaptivePoolingAllocator, boolean z10) {
            short[] sArr = new short[8];
            this.histos = new short[][]{sArr, new short[8], new short[8], new short[8]};
            this.histo = sArr;
            this.sums = new int[8];
            this.datumTarget = 8192;
            this.sharedPrefChunkSize = 131072;
            this.localPrefChunkSize = 131072;
            this.parent = adaptivePoolingAllocator;
            this.shareable = z10;
        }

        private void rotateHistograms() {
            int i10;
            short[][] sArr = this.histos;
            for (int i11 = 0; i11 < 8; i11++) {
                this.sums[i11] = (sArr[0][i11] & z0.f92958d) + (sArr[1][i11] & z0.f92958d) + (sArr[2][i11] & z0.f92958d) + (sArr[3][i11] & z0.f92958d);
            }
            int i12 = 0;
            for (int i13 : this.sums) {
                i12 += i13;
            }
            int i14 = (int) (((double) i12) * 0.99d);
            int i15 = 0;
            while (true) {
                int[] iArr = this.sums;
                if (i15 >= iArr.length || (i10 = iArr[i15]) > i14) {
                    int max = Math.max((1 << (i15 + 13)) * 10, 131072);
                    this.localPrefChunkSize = max;
                } else {
                    i14 -= i10;
                    i15++;
                }
            }
            int max2 = Math.max((1 << (i15 + 13)) * 10, 131072);
            this.localPrefChunkSize = max2;
            if (this.shareable) {
                for (Magazine magazine : this.parent.magazines) {
                    max2 = Math.max(max2, magazine.localPrefChunkSize);
                }
            }
            if (this.sharedPrefChunkSize != max2) {
                this.datumTarget = Math.max(this.datumTarget >> 1, 1024);
                this.sharedPrefChunkSize = max2;
            } else {
                this.datumTarget = Math.min(this.datumTarget << 1, MAX_DATUM_TARGET);
            }
            int i16 = (this.histoIndex + 1) & 3;
            this.histoIndex = i16;
            short[] sArr2 = this.histos[i16];
            this.histo = sArr2;
            this.datumCount = 0;
            Arrays.fill(sArr2, 0);
        }

        static int sizeBucket(int i10) {
            return 32 - Integer.numberOfLeadingZeros(((i10 - 1) >> 13) & 7);
        }

        /* access modifiers changed from: protected */
        public int preferredChunkSize() {
            return this.sharedPrefChunkSize;
        }

        /* access modifiers changed from: protected */
        public void recordAllocationSize(int i10) {
            short[] sArr = this.histo;
            sArr[i10] = (short) (sArr[i10] + 1);
            int i11 = this.datumCount;
            this.datumCount = i11 + 1;
            if (i11 == this.datumTarget) {
                rotateHistograms();
            }
        }
    }

    private static final class Chunk {
        private static final AtomicIntegerFieldUpdater<Chunk> REF_CNT_DOWN_UPDATER;
        private static final AtomicIntegerFieldUpdater<Chunk> REF_CNT_UP_UPDATER;
        private int allocatedBytes;
        private final int capacity;
        private final AbstractByteBuf delegate;
        /* access modifiers changed from: private */
        public final Magazine magazine;
        private final boolean pooled;
        private volatile int refCntDown;
        private volatile int refCntUp;

        static {
            Class<Chunk> cls = Chunk.class;
            REF_CNT_UP_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "refCntUp");
            REF_CNT_DOWN_UPDATER = AtomicIntegerFieldUpdater.newUpdater(cls, "refCntDown");
        }

        Chunk(AbstractByteBuf abstractByteBuf, Magazine magazine2, boolean z10) {
            this.delegate = abstractByteBuf;
            this.magazine = magazine2;
            this.pooled = z10;
            int capacity2 = abstractByteBuf.capacity();
            this.capacity = capacity2;
            magazine2.usedMemory.getAndAdd((long) capacity2);
            REF_CNT_UP_UPDATER.lazySet(this, 1);
        }

        private void unguardedRetain() {
            REF_CNT_UP_UPDATER.lazySet(this, this.refCntUp + 1);
        }

        public int capacity() {
            return this.capacity;
        }

        /* access modifiers changed from: protected */
        public void deallocate() {
            Magazine magazine2 = this.magazine;
            AdaptivePoolingAllocator adaptivePoolingAllocator = magazine2.parent;
            int preferredChunkSize = magazine2.preferredChunkSize();
            int capacity2 = this.delegate.capacity();
            if (!this.pooled || capacity2 < preferredChunkSize || capacity2 > preferredChunkSize + (preferredChunkSize >> 1)) {
                magazine2.usedMemory.getAndAdd((long) (-capacity()));
            } else {
                REF_CNT_UP_UPDATER.lazySet(this, 1);
                REF_CNT_DOWN_UPDATER.lazySet(this, 0);
                this.delegate.setIndex(0, 0);
                this.allocatedBytes = 0;
                if (magazine2.trySetNextInLine(this) || adaptivePoolingAllocator.offerToQueue(this)) {
                    return;
                }
            }
            this.delegate.release();
        }

        public AdaptiveByteBuf readInitInto(AdaptiveByteBuf adaptiveByteBuf, int i10, int i11) {
            int i12 = this.allocatedBytes;
            this.allocatedBytes = i12 + i10;
            unguardedRetain();
            adaptiveByteBuf.init(this.delegate, this, 0, 0, i12, i10, i11);
            return adaptiveByteBuf;
        }

        public void release() {
            int i10;
            boolean z10;
            do {
                int i11 = this.refCntUp;
                i10 = this.refCntDown;
                int i12 = i11 - i10;
                if (i12 > 0) {
                    z10 = true;
                    if (i12 != 1) {
                        z10 = false;
                    }
                } else {
                    throw new IllegalStateException("RefCnt is already 0");
                }
            } while (!REF_CNT_DOWN_UPDATER.compareAndSet(this, i10, i10 + 1));
            if (z10) {
                deallocate();
            }
        }

        public int remainingCapacity() {
            return this.capacity - this.allocatedBytes;
        }
    }

    public interface ChunkAllocator {
        ByteBuf allocate(int i10, int i11);
    }

    private static final class Magazine extends AllocationStatistics {
        private static final AtomicReferenceFieldUpdater<Magazine, Chunk> NEXT_IN_LINE = AtomicReferenceFieldUpdater.newUpdater(Magazine.class, Chunk.class, "nextInLine");
        private static final long serialVersionUID = -4068223712022528165L;
        private Chunk current;
        private volatile Chunk nextInLine;
        /* access modifiers changed from: private */
        public final AtomicLong usedMemory;

        Magazine(AdaptivePoolingAllocator adaptivePoolingAllocator) {
            this(adaptivePoolingAllocator, true);
        }

        Magazine(AdaptivePoolingAllocator adaptivePoolingAllocator, boolean z10) {
            super(z10);
            this.usedMemory = new AtomicLong();
        }

        private Chunk newChunkAllocation(int i10) {
            int max = Math.max(i10 * 10, preferredChunkSize());
            return new Chunk((AbstractByteBuf) this.parent.chunkAllocator.allocate(max, max), this, true);
        }

        public AdaptiveByteBuf allocate(int i10, int i11, int i12, AdaptiveByteBuf adaptiveByteBuf) {
            Chunk chunk;
            recordAllocationSize(i11);
            Chunk chunk2 = this.current;
            if (chunk2 == null || chunk2.remainingCapacity() < i10) {
                if (chunk2 != null) {
                    chunk2.release();
                }
                if (this.nextInLine != null) {
                    chunk = NEXT_IN_LINE.getAndSet(this, (Object) null);
                } else {
                    chunk = (Chunk) this.parent.centralQueue.poll();
                    if (chunk == null) {
                        chunk = newChunkAllocation(i10);
                    }
                }
                this.current = chunk;
                if (chunk.remainingCapacity() > i10) {
                    return chunk.readInitInto(adaptiveByteBuf, i10, i12);
                }
                if (chunk.remainingCapacity() == i10) {
                    AdaptiveByteBuf readInitInto = chunk.readInitInto(adaptiveByteBuf, i10, i12);
                    chunk.release();
                    this.current = null;
                    return readInitInto;
                }
                Chunk newChunkAllocation = newChunkAllocation(i10);
                AdaptiveByteBuf readInitInto2 = newChunkAllocation.readInitInto(adaptiveByteBuf, i10, i12);
                if (chunk.remainingCapacity() < 4096) {
                    chunk.release();
                    this.current = newChunkAllocation;
                    return readInitInto2;
                } else if (a.a(NEXT_IN_LINE, this, (Object) null, newChunkAllocation) || this.parent.offerToQueue(newChunkAllocation)) {
                    return readInitInto2;
                } else {
                    newChunkAllocation.release();
                    return readInitInto2;
                }
            } else if (chunk2.remainingCapacity() != i10) {
                return chunk2.readInitInto(adaptiveByteBuf, i10, i12);
            } else {
                this.current = null;
                try {
                    return chunk2.readInitInto(adaptiveByteBuf, i10, i12);
                } finally {
                    chunk2.release();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean trySetNextInLine(Chunk chunk) {
            return a.a(NEXT_IN_LINE, this, (Object) null, chunk);
        }
    }

    enum MagazineCaching {
        EventLoopThreads,
        FastThreadLocalThreads,
        None
    }

    private static final class PooledNonRetainedDuplicateByteBuf extends UnpooledDuplicatedByteBuf {
        private final ReferenceCounted referenceCountDelegate;

        PooledNonRetainedDuplicateByteBuf(ReferenceCounted referenceCounted, AbstractByteBuf abstractByteBuf) {
            super(abstractByteBuf);
            this.referenceCountDelegate = referenceCounted;
        }

        public ByteBuf duplicate() {
            ensureAccessible();
            return new PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, unwrap());
        }

        /* access modifiers changed from: package-private */
        public boolean isAccessible0() {
            return this.referenceCountDelegate.refCnt() != 0;
        }

        /* access modifiers changed from: package-private */
        public int refCnt0() {
            return this.referenceCountDelegate.refCnt();
        }

        /* access modifiers changed from: package-private */
        public boolean release0() {
            return this.referenceCountDelegate.release();
        }

        /* access modifiers changed from: package-private */
        public boolean release0(int i10) {
            return this.referenceCountDelegate.release(i10);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0() {
            this.referenceCountDelegate.retain();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0(int i10) {
            this.referenceCountDelegate.retain(i10);
            return this;
        }

        public ByteBuf retainedDuplicate() {
            return duplicate().retain();
        }

        public ByteBuf retainedSlice() {
            return retainedSlice(readerIndex(), capacity());
        }

        public ByteBuf retainedSlice(int i10, int i11) {
            return slice(i10, i11).retain();
        }

        public ByteBuf slice(int i10, int i11) {
            checkIndex(i10, i11);
            return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), i10, i11);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0() {
            this.referenceCountDelegate.touch();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0(Object obj) {
            this.referenceCountDelegate.touch(obj);
            return this;
        }
    }

    private static final class PooledNonRetainedSlicedByteBuf extends UnpooledSlicedByteBuf {
        private final ReferenceCounted referenceCountDelegate;

        PooledNonRetainedSlicedByteBuf(ReferenceCounted referenceCounted, AbstractByteBuf abstractByteBuf, int i10, int i11) {
            super(abstractByteBuf, i10, i11);
            this.referenceCountDelegate = referenceCounted;
        }

        public ByteBuf duplicate() {
            ensureAccessible();
            return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), idx(0), capacity()).setIndex(readerIndex(), writerIndex());
        }

        /* access modifiers changed from: package-private */
        public boolean isAccessible0() {
            return this.referenceCountDelegate.refCnt() != 0;
        }

        /* access modifiers changed from: package-private */
        public int refCnt0() {
            return this.referenceCountDelegate.refCnt();
        }

        /* access modifiers changed from: package-private */
        public boolean release0() {
            return this.referenceCountDelegate.release();
        }

        /* access modifiers changed from: package-private */
        public boolean release0(int i10) {
            return this.referenceCountDelegate.release(i10);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0() {
            this.referenceCountDelegate.retain();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf retain0(int i10) {
            this.referenceCountDelegate.retain(i10);
            return this;
        }

        public ByteBuf retainedDuplicate() {
            return duplicate().retain();
        }

        public ByteBuf retainedSlice() {
            return retainedSlice(0, capacity());
        }

        public ByteBuf retainedSlice(int i10, int i11) {
            return slice(i10, i11).retain();
        }

        public ByteBuf slice(int i10, int i11) {
            checkIndex(i10, i11);
            return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), idx(i10), i11);
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0() {
            this.referenceCountDelegate.touch();
            return this;
        }

        /* access modifiers changed from: package-private */
        public ByteBuf touch0(Object obj) {
            this.referenceCountDelegate.touch(obj);
            return this;
        }
    }

    AdaptivePoolingAllocator(ChunkAllocator chunkAllocator2, MagazineCaching magazineCaching) {
        ObjectUtil.checkNotNull(chunkAllocator2, "chunkAllocator");
        ObjectUtil.checkNotNull(magazineCaching, "magazineCaching");
        this.chunkAllocator = chunkAllocator2;
        if (magazineCaching != MagazineCaching.None) {
            final boolean z10 = magazineCaching == MagazineCaching.FastThreadLocalThreads;
            final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.threadLocalMagazine = new FastThreadLocal<Object>() {
                /* access modifiers changed from: protected */
                public Object initialValue() {
                    if (!z10 && ThreadExecutorMap.currentExecutor() == null) {
                        return AdaptivePoolingAllocator.NO_MAGAZINE;
                    }
                    Magazine magazine = new Magazine(AdaptivePoolingAllocator.this, false);
                    copyOnWriteArraySet.add(magazine);
                    return magazine;
                }

                /* access modifiers changed from: protected */
                public void onRemoval(Object obj) throws Exception {
                    if (obj != AdaptivePoolingAllocator.NO_MAGAZINE) {
                        copyOnWriteArraySet.remove(obj);
                    }
                }
            };
            this.liveCachedMagazines = copyOnWriteArraySet;
        } else {
            this.threadLocalMagazine = null;
            this.liveCachedMagazines = null;
        }
        Magazine[] magazineArr = new Magazine[4];
        for (int i10 = 0; i10 < 4; i10++) {
            magazineArr[i10] = new Magazine(this);
        }
        this.magazines = magazineArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.buffer.AdaptivePoolingAllocator.AdaptiveByteBuf allocate(int r19, int r20, java.lang.Thread r21, io.netty.buffer.AdaptivePoolingAllocator.AdaptiveByteBuf r22) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = r20
            r3 = r22
            int r4 = io.netty.buffer.AdaptivePoolingAllocator.AllocationStatistics.sizeBucket(r19)
            io.netty.util.concurrent.FastThreadLocal<java.lang.Object> r5 = r1.threadLocalMagazine
            r6 = r21
            if (r5 == 0) goto L_0x0025
            boolean r7 = r6 instanceof io.netty.util.concurrent.FastThreadLocalThread
            if (r7 == 0) goto L_0x0025
            java.lang.Object r5 = r5.get()
            java.lang.Object r7 = NO_MAGAZINE
            if (r5 == r7) goto L_0x0025
            io.netty.buffer.AdaptivePoolingAllocator$Magazine r5 = (io.netty.buffer.AdaptivePoolingAllocator.Magazine) r5
            io.netty.buffer.AdaptivePoolingAllocator$AdaptiveByteBuf r0 = r5.allocate(r0, r4, r2, r3)
            return r0
        L_0x0025:
            long r5 = r21.getId()
            r8 = 0
        L_0x002a:
            io.netty.buffer.AdaptivePoolingAllocator$Magazine[] r9 = r1.magazines
            int r10 = r9.length
            int r10 = r10 + -1
            long r11 = (long) r10
            long r11 = r11 & r5
            int r11 = (int) r11
            int r12 = ~r10
            int r12 = java.lang.Integer.numberOfTrailingZeros(r12)
            r13 = 0
        L_0x0038:
            if (r13 >= r12) goto L_0x005c
            int r14 = r11 + r13
            r14 = r14 & r10
            r14 = r9[r14]
            r15 = r8
            long r7 = r14.tryWriteLock()
            r16 = 0
            int r16 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r16 == 0) goto L_0x0058
            io.netty.buffer.AdaptivePoolingAllocator$AdaptiveByteBuf r0 = r14.allocate(r0, r4, r2, r3)     // Catch:{ all -> 0x0052 }
            r14.unlockWrite(r7)
            return r0
        L_0x0052:
            r0 = move-exception
            r2 = r0
            r14.unlockWrite(r7)
            throw r2
        L_0x0058:
            int r13 = r13 + 1
            r8 = r15
            goto L_0x0038
        L_0x005c:
            r15 = r8
            int r8 = r15 + 1
            r7 = 3
            if (r8 > r7) goto L_0x0069
            int r7 = r9.length
            boolean r7 = r1.tryExpandMagazines(r7)
            if (r7 != 0) goto L_0x002a
        L_0x0069:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, java.lang.Thread, io.netty.buffer.AdaptivePoolingAllocator$AdaptiveByteBuf):io.netty.buffer.AdaptivePoolingAllocator$AdaptiveByteBuf");
    }

    private static Queue<Chunk> createSharedChunkQueue() {
        return PlatformDependent.newFixedMpmcQueue(CENTRAL_QUEUE_CAPACITY);
    }

    /* access modifiers changed from: private */
    public boolean offerToQueue(Chunk chunk) {
        return this.centralQueue.offer(chunk);
    }

    private boolean tryExpandMagazines(int i10) {
        int i11 = MAX_STRIPES;
        if (i10 >= i11) {
            return true;
        }
        long tryWriteLock = this.magazineExpandLock.tryWriteLock();
        if (tryWriteLock != 0) {
            try {
                Magazine[] magazineArr = this.magazines;
                if (magazineArr.length < i11) {
                    if (magazineArr.length <= i10) {
                        Magazine[] magazineArr2 = (Magazine[]) Arrays.copyOf(magazineArr, magazineArr.length * 2);
                        int length = magazineArr2.length;
                        for (int length2 = magazineArr.length; length2 < length; length2++) {
                            magazineArr2[length2] = new Magazine(this);
                        }
                        this.magazines = magazineArr2;
                        this.magazineExpandLock.unlockWrite(tryWriteLock);
                    }
                }
                return true;
            } finally {
                this.magazineExpandLock.unlockWrite(tryWriteLock);
            }
        }
        return true;
    }

    public ByteBuf allocate(int i10, int i11) {
        if (i10 <= MAX_CHUNK_SIZE) {
            Thread currentThread = Thread.currentThread();
            AdaptiveByteBuf newInstance = AdaptiveByteBuf.newInstance(FastThreadLocalThread.willCleanupFastThreadLocals(currentThread));
            AdaptiveByteBuf allocate = allocate(i10, i11, currentThread, newInstance);
            if (allocate != null) {
                return allocate;
            }
            newInstance.release();
        }
        return this.chunkAllocator.allocate(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void allocate(int i10, int i11, AdaptiveByteBuf adaptiveByteBuf) {
        Magazine access$200 = adaptiveByteBuf.chunk.magazine;
        if (allocate(i10, i11, Thread.currentThread(), adaptiveByteBuf) == null) {
            new Chunk((AbstractByteBuf) this.chunkAllocator.allocate(i10, i11), access$200, false).readInitInto(adaptiveByteBuf, i10, i11);
        }
    }

    public long usedMemory() {
        long j10 = 0;
        for (Chunk capacity : this.centralQueue) {
            j10 += (long) capacity.capacity();
        }
        for (Magazine access$300 : this.magazines) {
            j10 += access$300.usedMemory.get();
        }
        Set<Magazine> set = this.liveCachedMagazines;
        if (set != null) {
            for (Magazine access$3002 : set) {
                j10 += access$3002.usedMemory.get();
            }
        }
        return j10;
    }
}
