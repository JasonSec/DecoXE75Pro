package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.util.internal.ObjectUtil;

public final class PreferHeapByteBufAllocator implements ByteBufAllocator {
    private final ByteBufAllocator allocator;

    public PreferHeapByteBufAllocator(ByteBufAllocator byteBufAllocator) {
        this.allocator = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "allocator");
    }

    public ByteBuf buffer() {
        return this.allocator.heapBuffer();
    }

    public ByteBuf buffer(int i10) {
        return this.allocator.heapBuffer(i10);
    }

    public ByteBuf buffer(int i10, int i11) {
        return this.allocator.heapBuffer(i10, i11);
    }

    public int calculateNewCapacity(int i10, int i11) {
        return this.allocator.calculateNewCapacity(i10, i11);
    }

    public CompositeByteBuf compositeBuffer() {
        return this.allocator.compositeHeapBuffer();
    }

    public CompositeByteBuf compositeBuffer(int i10) {
        return this.allocator.compositeHeapBuffer(i10);
    }

    public CompositeByteBuf compositeDirectBuffer() {
        return this.allocator.compositeDirectBuffer();
    }

    public CompositeByteBuf compositeDirectBuffer(int i10) {
        return this.allocator.compositeDirectBuffer(i10);
    }

    public CompositeByteBuf compositeHeapBuffer() {
        return this.allocator.compositeHeapBuffer();
    }

    public CompositeByteBuf compositeHeapBuffer(int i10) {
        return this.allocator.compositeHeapBuffer(i10);
    }

    public ByteBuf directBuffer() {
        return this.allocator.directBuffer();
    }

    public ByteBuf directBuffer(int i10) {
        return this.allocator.directBuffer(i10);
    }

    public ByteBuf directBuffer(int i10, int i11) {
        return this.allocator.directBuffer(i10, i11);
    }

    public ByteBuf heapBuffer() {
        return this.allocator.heapBuffer();
    }

    public ByteBuf heapBuffer(int i10) {
        return this.allocator.heapBuffer(i10);
    }

    public ByteBuf heapBuffer(int i10, int i11) {
        return this.allocator.heapBuffer(i10, i11);
    }

    public ByteBuf ioBuffer() {
        return this.allocator.heapBuffer();
    }

    public ByteBuf ioBuffer(int i10) {
        return this.allocator.heapBuffer(i10);
    }

    public ByteBuf ioBuffer(int i10, int i11) {
        return this.allocator.heapBuffer(i10, i11);
    }

    public boolean isDirectBufferPooled() {
        return this.allocator.isDirectBufferPooled();
    }
}
