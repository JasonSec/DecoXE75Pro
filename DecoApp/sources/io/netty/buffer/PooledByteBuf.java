package io.netty.buffer;

import io.netty.util.Recycler;
import io.netty.util.internal.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

abstract class PooledByteBuf<T> extends AbstractReferenceCountedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBufAllocator allocator;
    PoolThreadCache cache;
    protected PoolChunk<T> chunk;
    protected long handle;
    protected int length;
    int maxLength;
    protected T memory;
    protected int offset;
    private final Recycler.EnhancedHandle<PooledByteBuf<T>> recyclerHandle;
    ByteBuffer tmpNioBuf;

    protected PooledByteBuf(ObjectPool.Handle<? extends PooledByteBuf<T>> handle2, int i10) {
        super(i10);
        this.recyclerHandle = (Recycler.EnhancedHandle) handle2;
    }

    private void init0(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, PoolThreadCache poolThreadCache) {
        poolChunk.incrementPinnedMemory(i12);
        this.chunk = poolChunk;
        this.memory = poolChunk.memory;
        this.tmpNioBuf = byteBuffer;
        this.allocator = poolChunk.arena.parent;
        this.cache = poolThreadCache;
        this.handle = j10;
        this.offset = i10;
        this.length = i11;
        this.maxLength = i12;
    }

    /* access modifiers changed from: package-private */
    public final ByteBuffer _internalNioBuffer(int i10, int i11, boolean z10) {
        int idx = idx(i10);
        ByteBuffer newInternalNioBuffer = z10 ? newInternalNioBuffer(this.memory) : internalNioBuffer();
        newInternalNioBuffer.limit(i11 + idx).position(idx);
        return newInternalNioBuffer;
    }

    public final ByteBufAllocator alloc() {
        return this.allocator;
    }

    public final int capacity() {
        return this.length;
    }

    public final ByteBuf capacity(int i10) {
        if (i10 == this.length) {
            ensureAccessible();
            return this;
        }
        checkNewCapacity(i10);
        PoolChunk<T> poolChunk = this.chunk;
        if (!poolChunk.unpooled) {
            if (i10 <= this.length) {
                int i11 = this.maxLength;
                if (i10 > (i11 >>> 1) && (i11 > 512 || i10 > i11 - 16)) {
                    this.length = i10;
                    trimIndicesToCapacity(i10);
                    return this;
                }
            } else if (i10 <= this.maxLength) {
                this.length = i10;
                return this;
            }
        }
        poolChunk.arena.reallocate(this, i10);
        return this;
    }

    /* access modifiers changed from: protected */
    public final void deallocate() {
        long j10 = this.handle;
        if (j10 >= 0) {
            this.handle = -1;
            this.memory = null;
            PoolChunk<T> poolChunk = this.chunk;
            poolChunk.arena.free(poolChunk, this.tmpNioBuf, j10, this.maxLength, this.cache);
            this.tmpNioBuf = null;
            this.chunk = null;
            this.cache = null;
            this.recyclerHandle.unguardedRecycle(this);
        }
    }

    /* access modifiers changed from: package-private */
    public ByteBuffer duplicateInternalNioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return _internalNioBuffer(i10, i11, true);
    }

    public final int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        return fileChannel.write(duplicateInternalNioBuffer(i10, i11), j10);
    }

    public final int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        return gatheringByteChannel.write(duplicateInternalNioBuffer(i10, i11));
    }

    /* access modifiers changed from: protected */
    public final int idx(int i10) {
        return this.offset + i10;
    }

    /* access modifiers changed from: package-private */
    public void init(PoolChunk<T> poolChunk, ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, PoolThreadCache poolThreadCache) {
        init0(poolChunk, byteBuffer, j10, i10, i11, i12, poolThreadCache);
    }

    /* access modifiers changed from: package-private */
    public void initUnpooled(PoolChunk<T> poolChunk, int i10) {
        init0(poolChunk, (ByteBuffer) null, 0, 0, i10, i10, (PoolThreadCache) null);
    }

    /* access modifiers changed from: protected */
    public final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer == null) {
            ByteBuffer newInternalNioBuffer = newInternalNioBuffer(this.memory);
            this.tmpNioBuf = newInternalNioBuffer;
            return newInternalNioBuffer;
        }
        byteBuffer.clear();
        return byteBuffer;
    }

    public final ByteBuffer internalNioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        return _internalNioBuffer(i10, i11, false);
    }

    public final boolean isContiguous() {
        return true;
    }

    public int maxFastWritableBytes() {
        return Math.min(this.maxLength, maxCapacity()) - this.writerIndex;
    }

    /* access modifiers changed from: protected */
    public abstract ByteBuffer newInternalNioBuffer(T t10);

    public final ByteBuffer nioBuffer(int i10, int i11) {
        return duplicateInternalNioBuffer(i10, i11).slice();
    }

    public final int nioBufferCount() {
        return 1;
    }

    public final ByteBuffer[] nioBuffers(int i10, int i11) {
        return new ByteBuffer[]{nioBuffer(i10, i11)};
    }

    public final ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    public final int readBytes(FileChannel fileChannel, long j10, int i10) throws IOException {
        checkReadableBytes(i10);
        int write = fileChannel.write(_internalNioBuffer(this.readerIndex, i10, false), j10);
        this.readerIndex += write;
        return write;
    }

    public final int readBytes(GatheringByteChannel gatheringByteChannel, int i10) throws IOException {
        checkReadableBytes(i10);
        int write = gatheringByteChannel.write(_internalNioBuffer(this.readerIndex, i10, false));
        this.readerIndex += write;
        return write;
    }

    public final ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(this, this, readerIndex(), writerIndex());
    }

    public final ByteBuf retainedSlice() {
        int readerIndex = readerIndex();
        return retainedSlice(readerIndex, writerIndex() - readerIndex);
    }

    public final ByteBuf retainedSlice(int i10, int i11) {
        return PooledSlicedByteBuf.newInstance(this, this, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final void reuse(int i10) {
        maxCapacity(i10);
        resetRefCnt();
        setIndex0(0, 0);
        discardMarks();
    }

    public final int setBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        try {
            return fileChannel.read(internalNioBuffer(i10, i11), j10);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    public final int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) throws IOException {
        try {
            return scatteringByteChannel.read(internalNioBuffer(i10, i11));
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    public final ByteBuf unwrap() {
        return null;
    }
}
