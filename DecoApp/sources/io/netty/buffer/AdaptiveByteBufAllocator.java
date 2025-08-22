package io.netty.buffer;

import io.netty.buffer.AdaptivePoolingAllocator;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

public final class AdaptiveByteBufAllocator extends AbstractByteBufAllocator implements ByteBufAllocatorMetricProvider, ByteBufAllocatorMetric {
    private static final boolean DEFAULT_USE_CACHED_MAGAZINES_FOR_NON_EVENT_LOOP_THREADS;
    private static final InternalLogger logger;
    private final AdaptiveAllocatorApi direct;
    private final AdaptiveAllocatorApi heap;

    interface AdaptiveAllocatorApi {
        ByteBuf allocate(int i10, int i11);

        long usedMemory();
    }

    private static final class DirectChunkAllocator implements AdaptivePoolingAllocator.ChunkAllocator {
        private final ByteBufAllocator allocator;

        private DirectChunkAllocator(ByteBufAllocator byteBufAllocator) {
            this.allocator = byteBufAllocator;
        }

        public ByteBuf allocate(int i10, int i11) {
            return PlatformDependent.hasUnsafe() ? UnsafeByteBufUtil.newUnsafeDirectByteBuf(this.allocator, i10, i11) : new UnpooledDirectByteBuf(this.allocator, i10, i11);
        }
    }

    private static final class HeapChunkAllocator implements AdaptivePoolingAllocator.ChunkAllocator {
        private final ByteBufAllocator allocator;

        private HeapChunkAllocator(ByteBufAllocator byteBufAllocator) {
            this.allocator = byteBufAllocator;
        }

        public ByteBuf allocate(int i10, int i11) {
            return PlatformDependent.hasUnsafe() ? new UnpooledUnsafeHeapByteBuf(this.allocator, i10, i11) : new UnpooledHeapByteBuf(this.allocator, i10, i11);
        }
    }

    static {
        InternalLogger instance = InternalLoggerFactory.getInstance((Class<?>) AdaptiveByteBufAllocator.class);
        logger = instance;
        boolean z10 = SystemPropertyUtil.getBoolean("io.netty.allocator.useCachedMagazinesForNonEventLoopThreads", false);
        DEFAULT_USE_CACHED_MAGAZINES_FOR_NON_EVENT_LOOP_THREADS = z10;
        instance.debug("-Dio.netty.allocator.useCachedMagazinesForNonEventLoopThreads: {}", (Object) Boolean.valueOf(z10));
    }

    public AdaptiveByteBufAllocator() {
        this(PlatformDependent.directBufferPreferred());
    }

    public AdaptiveByteBufAllocator(boolean z10) {
        this(z10, DEFAULT_USE_CACHED_MAGAZINES_FOR_NON_EVENT_LOOP_THREADS);
    }

    public AdaptiveByteBufAllocator(boolean z10, boolean z11) {
        super(z10);
        if (PlatformDependent.javaVersion() >= 8) {
            AdaptivePoolingAllocator.MagazineCaching magazineCaching = z11 ? AdaptivePoolingAllocator.MagazineCaching.FastThreadLocalThreads : AdaptivePoolingAllocator.MagazineCaching.EventLoopThreads;
            this.direct = new AdaptivePoolingAllocator(new DirectChunkAllocator(this), magazineCaching);
            this.heap = new AdaptivePoolingAllocator(new HeapChunkAllocator(this), magazineCaching);
            return;
        }
        throw new IllegalStateException("This allocator require Java 8 or newer.");
    }

    public boolean isDirectBufferPooled() {
        return true;
    }

    public ByteBufAllocatorMetric metric() {
        return this;
    }

    /* access modifiers changed from: protected */
    public ByteBuf newDirectBuffer(int i10, int i11) {
        return this.direct.allocate(i10, i11);
    }

    /* access modifiers changed from: protected */
    public ByteBuf newHeapBuffer(int i10, int i11) {
        return this.heap.allocate(i10, i11);
    }

    public long usedDirectMemory() {
        return this.direct.usedMemory();
    }

    public long usedHeapMemory() {
        return this.heap.usedMemory();
    }
}
