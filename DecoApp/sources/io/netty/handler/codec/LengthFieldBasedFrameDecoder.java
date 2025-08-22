package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;
import kl.a;

public class LengthFieldBasedFrameDecoder extends ByteToMessageDecoder {
    private final ByteOrder byteOrder;
    private long bytesToDiscard;
    private boolean discardingTooLongFrame;
    private final boolean failFast;
    private int frameLengthInt;
    private final int initialBytesToStrip;
    private final int lengthAdjustment;
    private final int lengthFieldEndOffset;
    private final int lengthFieldLength;
    private final int lengthFieldOffset;
    private final int maxFrameLength;
    private long tooLongFrameLength;

    public LengthFieldBasedFrameDecoder(int i10, int i11, int i12) {
        this(i10, i11, i12, 0, 0);
    }

    public LengthFieldBasedFrameDecoder(int i10, int i11, int i12, int i13, int i14) {
        this(i10, i11, i12, i13, i14, true);
    }

    public LengthFieldBasedFrameDecoder(int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this(ByteOrder.BIG_ENDIAN, i10, i11, i12, i13, i14, z10);
    }

    public LengthFieldBasedFrameDecoder(ByteOrder byteOrder2, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this.frameLengthInt = -1;
        this.byteOrder = (ByteOrder) ObjectUtil.checkNotNull(byteOrder2, "byteOrder");
        ObjectUtil.checkPositive(i10, "maxFrameLength");
        ObjectUtil.checkPositiveOrZero(i11, "lengthFieldOffset");
        ObjectUtil.checkPositiveOrZero(i14, "initialBytesToStrip");
        if (i11 <= i10 - i12) {
            this.maxFrameLength = i10;
            this.lengthFieldOffset = i11;
            this.lengthFieldLength = i12;
            this.lengthAdjustment = i13;
            this.lengthFieldEndOffset = i11 + i12;
            this.initialBytesToStrip = i14;
            this.failFast = z10;
            return;
        }
        throw new IllegalArgumentException("maxFrameLength (" + i10 + ") must be equal to or greater than lengthFieldOffset (" + i11 + ") + lengthFieldLength (" + i12 + ").");
    }

    private void discardingTooLongFrame(ByteBuf byteBuf) {
        long j10 = this.bytesToDiscard;
        int min = (int) Math.min(j10, (long) byteBuf.readableBytes());
        byteBuf.skipBytes(min);
        this.bytesToDiscard = j10 - ((long) min);
        failIfNecessary(false);
    }

    private void exceededFrameLength(ByteBuf byteBuf, long j10) {
        int i10;
        long readableBytes = j10 - ((long) byteBuf.readableBytes());
        this.tooLongFrameLength = j10;
        if (readableBytes < 0) {
            i10 = (int) j10;
        } else {
            this.discardingTooLongFrame = true;
            this.bytesToDiscard = readableBytes;
            i10 = byteBuf.readableBytes();
        }
        byteBuf.skipBytes(i10);
        failIfNecessary(true);
    }

    private void fail(long j10) {
        if (j10 > 0) {
            throw new TooLongFrameException("Adjusted frame length exceeds " + this.maxFrameLength + a.f87086c + j10 + " - discarded");
        }
        throw new TooLongFrameException("Adjusted frame length exceeds " + this.maxFrameLength + " - discarding");
    }

    private void failIfNecessary(boolean z10) {
        long j10;
        if (this.bytesToDiscard == 0) {
            j10 = this.tooLongFrameLength;
            this.tooLongFrameLength = 0;
            this.discardingTooLongFrame = false;
            if (this.failFast && !z10) {
                return;
            }
        } else if (this.failFast && z10) {
            j10 = this.tooLongFrameLength;
        } else {
            return;
        }
        fail(j10);
    }

    private static void failOnFrameLengthLessThanInitialBytesToStrip(ByteBuf byteBuf, long j10, int i10) {
        byteBuf.skipBytes((int) j10);
        throw new CorruptedFrameException("Adjusted frame length (" + j10 + ") is less than initialBytesToStrip: " + i10);
    }

    private static void failOnFrameLengthLessThanLengthFieldEndOffset(ByteBuf byteBuf, long j10, int i10) {
        byteBuf.skipBytes(i10);
        throw new CorruptedFrameException("Adjusted frame length (" + j10 + ") is less than lengthFieldEndOffset: " + i10);
    }

    private static void failOnNegativeLengthField(ByteBuf byteBuf, long j10, int i10) {
        byteBuf.skipBytes(i10);
        throw new CorruptedFrameException("negative pre-adjustment length field: " + j10);
    }

    /* access modifiers changed from: protected */
    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        long j10 = 0;
        if (this.frameLengthInt == -1) {
            if (this.discardingTooLongFrame) {
                discardingTooLongFrame(byteBuf);
            }
            if (byteBuf.readableBytes() < this.lengthFieldEndOffset) {
                return null;
            }
            long unadjustedFrameLength = getUnadjustedFrameLength(byteBuf, byteBuf.readerIndex() + this.lengthFieldOffset, this.lengthFieldLength, this.byteOrder);
            if (unadjustedFrameLength < 0) {
                failOnNegativeLengthField(byteBuf, unadjustedFrameLength, this.lengthFieldEndOffset);
            }
            int i10 = this.lengthAdjustment;
            int i11 = this.lengthFieldEndOffset;
            long j11 = unadjustedFrameLength + ((long) (i10 + i11));
            if (j11 < ((long) i11)) {
                failOnFrameLengthLessThanLengthFieldEndOffset(byteBuf, j11, i11);
            }
            if (j11 > ((long) this.maxFrameLength)) {
                exceededFrameLength(byteBuf, j11);
                return null;
            }
            this.frameLengthInt = (int) j11;
            j10 = j11;
        }
        int readableBytes = byteBuf.readableBytes();
        int i12 = this.frameLengthInt;
        if (readableBytes < i12) {
            return null;
        }
        int i13 = this.initialBytesToStrip;
        if (i13 > i12) {
            failOnFrameLengthLessThanInitialBytesToStrip(byteBuf, j10, i13);
        }
        byteBuf.skipBytes(this.initialBytesToStrip);
        int readerIndex = byteBuf.readerIndex();
        int i14 = this.frameLengthInt - this.initialBytesToStrip;
        ByteBuf extractFrame = extractFrame(channelHandlerContext, byteBuf, readerIndex, i14);
        byteBuf.readerIndex(readerIndex + i14);
        this.frameLengthInt = -1;
        return extractFrame;
    }

    /* access modifiers changed from: protected */
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object decode = decode(channelHandlerContext, byteBuf);
        if (decode != null) {
            list.add(decode);
        }
    }

    /* access modifiers changed from: protected */
    public ByteBuf extractFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i10, int i11) {
        return byteBuf.retainedSlice(i10, i11);
    }

    /* access modifiers changed from: protected */
    public long getUnadjustedFrameLength(ByteBuf byteBuf, int i10, int i11, ByteOrder byteOrder2) {
        int i12;
        ByteBuf order = byteBuf.order(byteOrder2);
        if (i11 == 1) {
            i12 = order.getUnsignedByte(i10);
        } else if (i11 == 2) {
            i12 = order.getUnsignedShort(i10);
        } else if (i11 == 3) {
            i12 = order.getUnsignedMedium(i10);
        } else if (i11 == 4) {
            return order.getUnsignedInt(i10);
        } else {
            if (i11 == 8) {
                return order.getLong(i10);
            }
            throw new DecoderException("unsupported lengthFieldLength: " + this.lengthFieldLength + " (expected: 1, 2, 3, 4, or 8)");
        }
        return (long) i12;
    }
}
