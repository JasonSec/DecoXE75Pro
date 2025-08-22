package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;
import java.util.List;

@ChannelHandler.Sharable
public class LengthFieldPrepender extends MessageToMessageEncoder<ByteBuf> {
    private final ByteOrder byteOrder;
    private final int lengthAdjustment;
    private final int lengthFieldLength;
    private final boolean lengthIncludesLengthFieldLength;

    public LengthFieldPrepender(int i10) {
        this(i10, false);
    }

    public LengthFieldPrepender(int i10, int i11) {
        this(i10, i11, false);
    }

    public LengthFieldPrepender(int i10, int i11, boolean z10) {
        this(ByteOrder.BIG_ENDIAN, i10, i11, z10);
    }

    public LengthFieldPrepender(int i10, boolean z10) {
        this(i10, 0, z10);
    }

    public LengthFieldPrepender(ByteOrder byteOrder2, int i10, int i11, boolean z10) {
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 8) {
            this.byteOrder = (ByteOrder) ObjectUtil.checkNotNull(byteOrder2, "byteOrder");
            this.lengthFieldLength = i10;
            this.lengthIncludesLengthFieldLength = z10;
            this.lengthAdjustment = i11;
            return;
        }
        throw new IllegalArgumentException("lengthFieldLength must be either 1, 2, 3, 4, or 8: " + i10);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        ByteBuf writeByte;
        int readableBytes = byteBuf.readableBytes() + this.lengthAdjustment;
        if (this.lengthIncludesLengthFieldLength) {
            readableBytes += this.lengthFieldLength;
        }
        ObjectUtil.checkPositiveOrZero(readableBytes, "length");
        int i10 = this.lengthFieldLength;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        writeByte = channelHandlerContext.alloc().buffer(4).order(this.byteOrder).writeInt(readableBytes);
                    } else if (i10 == 8) {
                        writeByte = channelHandlerContext.alloc().buffer(8).order(this.byteOrder).writeLong((long) readableBytes);
                    } else {
                        throw new Error("should not reach here");
                    }
                } else if (readableBytes < 16777216) {
                    writeByte = channelHandlerContext.alloc().buffer(3).order(this.byteOrder).writeMedium(readableBytes);
                } else {
                    throw new IllegalArgumentException("length does not fit into a medium integer: " + readableBytes);
                }
            } else if (readableBytes < 65536) {
                writeByte = channelHandlerContext.alloc().buffer(2).order(this.byteOrder).writeShort((short) readableBytes);
            } else {
                throw new IllegalArgumentException("length does not fit into a short integer: " + readableBytes);
            }
        } else if (readableBytes < 256) {
            writeByte = channelHandlerContext.alloc().buffer(1).order(this.byteOrder).writeByte((byte) readableBytes);
        } else {
            throw new IllegalArgumentException("length does not fit into a byte: " + readableBytes);
        }
        list.add(writeByte);
        list.add(byteBuf.retain());
    }
}
