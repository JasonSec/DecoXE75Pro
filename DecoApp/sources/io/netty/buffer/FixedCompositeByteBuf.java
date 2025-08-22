package io.netty.buffer;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;
import kotlin.z0;
import org.xbill.DNS.TTL;

final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
    private static final ByteBuf[] EMPTY = {Unpooled.EMPTY_BUFFER};
    private final ByteBufAllocator allocator;
    private final ByteBuf[] buffers;
    private final int capacity;
    private final boolean direct;
    private final int nioBufferCount;
    private final ByteOrder order;

    private static final class Component extends WrappedByteBuf {
        /* access modifiers changed from: private */
        public final int endOffset;
        /* access modifiers changed from: private */
        public final int index;
        /* access modifiers changed from: private */
        public final int offset;

        Component(int i10, int i11, ByteBuf byteBuf) {
            super(byteBuf);
            this.index = i10;
            this.offset = i11;
            this.endOffset = i11 + byteBuf.readableBytes();
        }
    }

    FixedCompositeByteBuf(ByteBufAllocator byteBufAllocator, ByteBuf... byteBufArr) {
        super(Integer.MAX_VALUE);
        int i10 = 1;
        if (byteBufArr.length == 0) {
            this.buffers = EMPTY;
            this.order = ByteOrder.BIG_ENDIAN;
            this.nioBufferCount = 1;
            this.capacity = 0;
            this.direct = Unpooled.EMPTY_BUFFER.isDirect();
        } else {
            ByteBuf byteBuf = byteBufArr[0];
            this.buffers = byteBufArr;
            int nioBufferCount2 = byteBuf.nioBufferCount();
            int readableBytes = byteBuf.readableBytes();
            this.order = byteBuf.order();
            boolean z10 = true;
            while (i10 < byteBufArr.length) {
                ByteBuf byteBuf2 = byteBufArr[i10];
                if (byteBuf2.order() == this.order) {
                    nioBufferCount2 += byteBuf2.nioBufferCount();
                    readableBytes += byteBuf2.readableBytes();
                    if (!byteBuf2.isDirect()) {
                        z10 = false;
                    }
                    i10++;
                } else {
                    throw new IllegalArgumentException("All ByteBufs need to have same ByteOrder");
                }
            }
            this.nioBufferCount = nioBufferCount2;
            this.capacity = readableBytes;
            this.direct = z10;
        }
        setIndex(0, capacity());
        this.allocator = byteBufAllocator;
    }

    private ByteBuf buffer(int i10) {
        ByteBuf byteBuf = this.buffers[i10];
        return byteBuf instanceof Component ? ((Component) byteBuf).buf : byteBuf;
    }

    private Component findComponent(int i10) {
        Component component;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            ByteBuf[] byteBufArr = this.buffers;
            if (i11 < byteBufArr.length) {
                ByteBuf byteBuf = byteBufArr[i11];
                if (byteBuf instanceof Component) {
                    Component component2 = (Component) byteBuf;
                    component = component2;
                    byteBuf = component2.buf;
                } else {
                    component = null;
                }
                i12 += byteBuf.readableBytes();
                if (i10 >= i12) {
                    i11++;
                } else if (component != null) {
                    return component;
                } else {
                    Component component3 = new Component(i11, i12 - byteBuf.readableBytes(), byteBuf);
                    this.buffers[i11] = component3;
                    return component3;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        Component findComponent = findComponent(i10);
        return findComponent.buf.getByte(i10 - findComponent.offset);
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 4 <= findComponent.endOffset) {
            return findComponent.buf.getInt(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i10 + 2) & z0.f92958d) | ((_getShort(i10) & z0.f92958d) << 16);
        }
        return ((_getShort(i10 + 2) & z0.f92958d) << 16) | (_getShort(i10) & z0.f92958d);
    }

    /* access modifiers changed from: protected */
    public int _getIntLE(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 4 <= findComponent.endOffset) {
            return findComponent.buf.getIntLE(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i10 + 2) & z0.f92958d) << 16) | (_getShortLE(i10) & z0.f92958d);
        }
        return (_getShortLE(i10 + 2) & z0.f92958d) | ((_getShortLE(i10) & z0.f92958d) << 16);
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        Component findComponent = findComponent(i10);
        return i10 + 8 <= findComponent.endOffset ? findComponent.buf.getLong(i10 - findComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? ((((long) _getInt(i10)) & 4294967295L) << 32) | (((long) _getInt(i10 + 4)) & 4294967295L) : (((long) _getInt(i10)) & 4294967295L) | ((4294967295L & ((long) _getInt(i10 + 4))) << 32);
    }

    /* access modifiers changed from: protected */
    public long _getLongLE(int i10) {
        Component findComponent = findComponent(i10);
        return i10 + 8 <= findComponent.endOffset ? findComponent.buf.getLongLE(i10 - findComponent.offset) : order() == ByteOrder.BIG_ENDIAN ? (((long) _getIntLE(i10)) & 4294967295L) | ((4294967295L & ((long) _getIntLE(i10 + 4))) << 32) : ((((long) _getIntLE(i10)) & 4294967295L) << 32) | (((long) _getIntLE(i10 + 4)) & 4294967295L);
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 2 <= findComponent.endOffset) {
            return findComponent.buf.getShort(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i10 + 1) & 255) | ((_getByte(i10) & 255) << 8));
        }
        return (short) (((_getByte(i10 + 1) & 255) << 8) | (_getByte(i10) & 255));
    }

    /* access modifiers changed from: protected */
    public short _getShortLE(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 2 <= findComponent.endOffset) {
            return findComponent.buf.getShortLE(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i10 + 1) & 255) << 8) | (_getByte(i10) & 255));
        }
        return (short) ((_getByte(i10 + 1) & 255) | ((_getByte(i10) & 255) << 8));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 3 <= findComponent.endOffset) {
            return findComponent.buf.getUnsignedMedium(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i10 + 2) & 255) | ((_getShort(i10) & z0.f92958d) << 8);
        }
        return ((_getByte(i10 + 2) & 255) << 16) | (_getShort(i10) & z0.f92958d);
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMediumLE(int i10) {
        Component findComponent = findComponent(i10);
        if (i10 + 3 <= findComponent.endOffset) {
            return findComponent.buf.getUnsignedMediumLE(i10 - findComponent.offset);
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i10 + 2) & 255) << 16) | (_getShortLE(i10) & z0.f92958d);
        }
        return (_getByte(i10 + 2) & 255) | ((_getShortLE(i10) & z0.f92958d) << 8);
    }

    /* access modifiers changed from: protected */
    public void _setByte(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setInt(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setIntLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setLong(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setLongLE(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setMedium(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setMediumLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setShort(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    /* access modifiers changed from: protected */
    public void _setShortLE(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    public byte[] array() {
        int length = this.buffers.length;
        if (length == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (length == 1) {
            return buffer(0).array();
        }
        throw new UnsupportedOperationException();
    }

    public int arrayOffset() {
        int length = this.buffers.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return buffer(0).arrayOffset();
        }
        throw new UnsupportedOperationException();
    }

    public int capacity() {
        return this.capacity;
    }

    public ByteBuf capacity(int i10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        ByteBuf buffer = alloc().buffer(i11);
        try {
            buffer.writeBytes((ByteBuf) this, i10, i11);
            return buffer;
        } catch (Throwable th2) {
            buffer.release();
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        for (int i10 = 0; i10 < this.buffers.length; i10++) {
            buffer(i10).release();
        }
    }

    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    public byte getByte(int i10) {
        return _getByte(i10);
    }

    public int getBytes(int i10, FileChannel fileChannel, long j10, int i11) throws IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i10, i11), j10);
        }
        long j11 = 0;
        for (ByteBuffer write : nioBuffers(i10, i11)) {
            j11 += (long) fileChannel.write(write, j10 + j11);
        }
        if (j11 > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) j11;
    }

    public int getBytes(int i10, GatheringByteChannel gatheringByteChannel, int i11) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i10, i11));
        }
        long write = gatheringByteChannel.write(nioBuffers(i10, i11));
        if (write > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) write;
    }

    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkDstIndex(i10, i12, i11, byteBuf.capacity());
        if (i12 == 0) {
            return this;
        }
        Component findComponent = findComponent(i10);
        int access$200 = findComponent.index;
        int access$000 = findComponent.offset;
        ByteBuf byteBuf2 = findComponent.buf;
        while (true) {
            int i13 = i10 - access$000;
            int min = Math.min(i12, byteBuf2.readableBytes() - i13);
            byteBuf2.getBytes(i13, byteBuf, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            access$000 += byteBuf2.readableBytes();
            if (i12 <= 0) {
                return this;
            }
            access$200++;
            byteBuf2 = buffer(access$200);
        }
    }

    public ByteBuf getBytes(int i10, OutputStream outputStream, int i11) throws IOException {
        checkIndex(i10, i11);
        if (i11 == 0) {
            return this;
        }
        Component findComponent = findComponent(i10);
        int access$200 = findComponent.index;
        int access$000 = findComponent.offset;
        ByteBuf byteBuf = findComponent.buf;
        while (true) {
            int i12 = i10 - access$000;
            int min = Math.min(i11, byteBuf.readableBytes() - i12);
            byteBuf.getBytes(i12, outputStream, min);
            i10 += min;
            i11 -= min;
            access$000 += byteBuf.readableBytes();
            if (i11 <= 0) {
                return this;
            }
            access$200++;
            byteBuf = buffer(access$200);
        }
    }

    /* JADX INFO: finally extract failed */
    public ByteBuf getBytes(int i10, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int remaining = byteBuffer.remaining();
        checkIndex(i10, remaining);
        if (remaining == 0) {
            return this;
        }
        try {
            Component findComponent = findComponent(i10);
            int access$200 = findComponent.index;
            int access$000 = findComponent.offset;
            ByteBuf byteBuf = findComponent.buf;
            while (true) {
                int i11 = i10 - access$000;
                int min = Math.min(remaining, byteBuf.readableBytes() - i11);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuf.getBytes(i11, byteBuffer);
                i10 += min;
                remaining -= min;
                access$000 += byteBuf.readableBytes();
                if (remaining <= 0) {
                    byteBuffer.limit(limit);
                    return this;
                }
                access$200++;
                byteBuf = buffer(access$200);
            }
        } catch (Throwable th2) {
            byteBuffer.limit(limit);
            throw th2;
        }
    }

    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkDstIndex(i10, i12, i11, bArr.length);
        if (i12 == 0) {
            return this;
        }
        Component findComponent = findComponent(i10);
        int access$200 = findComponent.index;
        int access$000 = findComponent.offset;
        ByteBuf byteBuf = findComponent.buf;
        while (true) {
            int i13 = i10 - access$000;
            int min = Math.min(i12, byteBuf.readableBytes() - i13);
            byteBuf.getBytes(i13, bArr, i11, min);
            i10 += min;
            i11 += min;
            i12 -= min;
            access$000 += byteBuf.readableBytes();
            if (i12 <= 0) {
                return this;
            }
            access$200++;
            byteBuf = buffer(access$200);
        }
    }

    public boolean hasArray() {
        int length = this.buffers.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasArray();
    }

    public boolean hasMemoryAddress() {
        ByteBuf byteBuf;
        int length = this.buffers.length;
        if (length == 0) {
            byteBuf = Unpooled.EMPTY_BUFFER;
        } else if (length != 1) {
            return false;
        } else {
            byteBuf = buffer(0);
        }
        return byteBuf.hasMemoryAddress();
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        if (this.buffers.length == 1) {
            return buffer(0).internalNioBuffer(i10, i11);
        }
        throw new UnsupportedOperationException();
    }

    public boolean isDirect() {
        return this.direct;
    }

    public boolean isWritable() {
        return false;
    }

    public boolean isWritable(int i10) {
        return false;
    }

    public int maxCapacity() {
        return this.capacity;
    }

    public long memoryAddress() {
        ByteBuf byteBuf;
        int length = this.buffers.length;
        if (length == 0) {
            byteBuf = Unpooled.EMPTY_BUFFER;
        } else if (length == 1) {
            byteBuf = buffer(0);
        } else {
            throw new UnsupportedOperationException();
        }
        return byteBuf.memoryAddress();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        checkIndex(i10, i11);
        if (this.buffers.length == 1) {
            ByteBuf buffer = buffer(0);
            if (buffer.nioBufferCount() == 1) {
                return buffer.nioBuffer(i10, i11);
            }
        }
        ByteBuffer order2 = ByteBuffer.allocate(i11).order(order());
        ByteBuffer[] nioBuffers = nioBuffers(i10, i11);
        for (ByteBuffer put : nioBuffers) {
            order2.put(put);
        }
        order2.flip();
        return order2;
    }

    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    public ByteBuffer[] nioBuffers(int i10, int i11) {
        checkIndex(i10, i11);
        if (i11 == 0) {
            return EmptyArrays.EMPTY_BYTE_BUFFERS;
        }
        RecyclableArrayList newInstance = RecyclableArrayList.newInstance(this.buffers.length);
        try {
            Component findComponent = findComponent(i10);
            int access$200 = findComponent.index;
            int access$000 = findComponent.offset;
            ByteBuf byteBuf = findComponent.buf;
            while (true) {
                int i12 = i10 - access$000;
                int min = Math.min(i11, byteBuf.readableBytes() - i12);
                int nioBufferCount2 = byteBuf.nioBufferCount();
                if (nioBufferCount2 != 0) {
                    if (nioBufferCount2 != 1) {
                        Collections.addAll(newInstance, byteBuf.nioBuffers(i12, min));
                    } else {
                        newInstance.add(byteBuf.nioBuffer(i12, min));
                    }
                    i10 += min;
                    i11 -= min;
                    access$000 += byteBuf.readableBytes();
                    if (i11 <= 0) {
                        return (ByteBuffer[]) newInstance.toArray(EmptyArrays.EMPTY_BYTE_BUFFERS);
                    }
                    access$200++;
                    byteBuf = buffer(access$200);
                } else {
                    throw new UnsupportedOperationException();
                }
            }
        } finally {
            newInstance.recycle();
        }
    }

    public ByteOrder order() {
        return this.order;
    }

    public ByteBuf setByte(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, InputStream inputStream, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, FileChannel fileChannel, long j10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i10, ScatteringByteChannel scatteringByteChannel, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i10, byte[] bArr, int i11, int i12) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setInt(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setLong(int i10, long j10) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMedium(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShort(int i10, int i11) {
        throw new ReadOnlyBufferException();
    }

    public String toString() {
        String abstractByteBuf = super.toString();
        String substring = abstractByteBuf.substring(0, abstractByteBuf.length() - 1);
        return substring + ", components=" + this.buffers.length + ')';
    }

    public ByteBuf unwrap() {
        return null;
    }
}
