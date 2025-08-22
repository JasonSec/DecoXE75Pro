package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

class Bzip2BitReader {
    private static final int MAX_COUNT_OF_READABLE_BYTES = 268435455;
    private long bitBuffer;
    private int bitCount;

    /* renamed from: in  reason: collision with root package name */
    private ByteBuf f87873in;

    Bzip2BitReader() {
    }

    /* access modifiers changed from: package-private */
    public boolean hasReadableBits(int i10) {
        if (i10 >= 0) {
            return this.bitCount >= i10 || ((this.f87873in.readableBytes() << 3) & Integer.MAX_VALUE) >= i10 - this.bitCount;
        }
        throw new IllegalArgumentException("count: " + i10 + " (expected value greater than 0)");
    }

    /* access modifiers changed from: package-private */
    public boolean hasReadableBytes(int i10) {
        if (i10 >= 0 && i10 <= 268435455) {
            return hasReadableBits(i10 << 3);
        }
        throw new IllegalArgumentException("count: " + i10 + " (expected: 0-" + 268435455 + ')');
    }

    /* access modifiers changed from: package-private */
    public boolean isReadable() {
        return this.bitCount > 0 || this.f87873in.isReadable();
    }

    /* access modifiers changed from: package-private */
    public int readBits(int i10) {
        int i11;
        long j10;
        if (i10 < 0 || i10 > 32) {
            throw new IllegalArgumentException("count: " + i10 + " (expected: 0-32 )");
        }
        int i12 = this.bitCount;
        long j11 = this.bitBuffer;
        if (i12 < i10) {
            int readableBytes = this.f87873in.readableBytes();
            if (readableBytes == 1) {
                j10 = (long) this.f87873in.readUnsignedByte();
                i11 = 8;
            } else if (readableBytes == 2) {
                j10 = (long) this.f87873in.readUnsignedShort();
                i11 = 16;
            } else if (readableBytes != 3) {
                j10 = this.f87873in.readUnsignedInt();
                i11 = 32;
            } else {
                j10 = (long) this.f87873in.readUnsignedMedium();
                i11 = 24;
            }
            j11 = (j11 << i11) | j10;
            i12 += i11;
            this.bitBuffer = j11;
        }
        int i13 = i12 - i10;
        this.bitCount = i13;
        return (int) ((j11 >>> i13) & (i10 != 32 ? (long) ((1 << i10) - 1) : 4294967295L));
    }

    /* access modifiers changed from: package-private */
    public boolean readBoolean() {
        return readBits(1) != 0;
    }

    /* access modifiers changed from: package-private */
    public int readInt() {
        return readBits(32);
    }

    /* access modifiers changed from: package-private */
    public void refill() {
        this.bitBuffer = (this.bitBuffer << 8) | ((long) this.f87873in.readUnsignedByte());
        this.bitCount += 8;
    }

    /* access modifiers changed from: package-private */
    public void setByteBuf(ByteBuf byteBuf) {
        this.f87873in = byteBuf;
    }
}
