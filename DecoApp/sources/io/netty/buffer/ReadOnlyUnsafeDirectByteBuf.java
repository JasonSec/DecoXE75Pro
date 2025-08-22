package io.netty.buffer;

import com.tplink.apps.network.kasa.base.devices.TimeZoneInfo;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

final class ReadOnlyUnsafeDirectByteBuf extends ReadOnlyByteBufferBuf {
    private final long memoryAddress = PlatformDependent.directBufferAddress(this.buffer);

    ReadOnlyUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer) {
        super(byteBufAllocator, byteBuffer);
    }

    private long addr(int i10) {
        return this.memoryAddress + ((long) i10);
    }

    /* access modifiers changed from: protected */
    public byte _getByte(int i10) {
        return UnsafeByteBufUtil.getByte(addr(i10));
    }

    /* access modifiers changed from: protected */
    public int _getInt(int i10) {
        return UnsafeByteBufUtil.getInt(addr(i10));
    }

    /* access modifiers changed from: protected */
    public long _getLong(int i10) {
        return UnsafeByteBufUtil.getLong(addr(i10));
    }

    /* access modifiers changed from: protected */
    public short _getShort(int i10) {
        return UnsafeByteBufUtil.getShort(addr(i10));
    }

    /* access modifiers changed from: protected */
    public int _getUnsignedMedium(int i10) {
        return UnsafeByteBufUtil.getUnsignedMedium(addr(i10));
    }

    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        ByteBuf directBuffer = alloc().directBuffer(i11, maxCapacity());
        if (i11 != 0) {
            if (directBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(addr(i10), directBuffer.memoryAddress(), (long) i11);
                directBuffer.setIndex(0, i11);
            } else {
                directBuffer.writeBytes((ByteBuf) this, i10, i11);
            }
        }
        return directBuffer;
    }

    /* access modifiers changed from: protected */
    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12, boolean z10) {
        checkIndex(i10, i12);
        ObjectUtil.checkNotNull(byteBuf, TimeZoneInfo.TIMEZONE_KEY_DST);
        if (i11 < 0 || i11 > byteBuf.capacity() - i12) {
            throw new IndexOutOfBoundsException("dstIndex: " + i11);
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(addr(i10), ((long) i11) + byteBuf.memoryAddress(), (long) i12);
        } else if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(addr(i10), byteBuf.array(), byteBuf.arrayOffset() + i11, (long) i12);
        } else {
            byteBuf.setBytes(i11, (ByteBuf) this, i10, i12);
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12, boolean z10) {
        checkIndex(i10, i12);
        ObjectUtil.checkNotNull(bArr, TimeZoneInfo.TIMEZONE_KEY_DST);
        if (i11 < 0 || i11 > bArr.length - i12) {
            throw new IndexOutOfBoundsException(String.format("dstIndex: %d, length: %d (expected: range(0, %d))", new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(bArr.length)}));
        }
        if (i12 != 0) {
            PlatformDependent.copyMemory(addr(i10), bArr, i11, (long) i12);
        }
        return this;
    }

    public boolean hasMemoryAddress() {
        return true;
    }

    public long memoryAddress() {
        return this.memoryAddress;
    }
}
