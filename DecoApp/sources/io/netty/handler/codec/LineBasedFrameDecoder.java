package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

public class LineBasedFrameDecoder extends ByteToMessageDecoder {
    private int discardedBytes;
    private boolean discarding;
    private final boolean failFast;
    private final int maxLength;
    private int offset;
    private final boolean stripDelimiter;

    public LineBasedFrameDecoder(int i10) {
        this(i10, true, false);
    }

    public LineBasedFrameDecoder(int i10, boolean z10, boolean z11) {
        this.maxLength = i10;
        this.failFast = z11;
        this.stripDelimiter = z10;
    }

    private void fail(ChannelHandlerContext channelHandlerContext, int i10) {
        fail(channelHandlerContext, String.valueOf(i10));
    }

    private void fail(ChannelHandlerContext channelHandlerContext, String str) {
        channelHandlerContext.fireExceptionCaught(new TooLongFrameException("frame length (" + str + ") exceeds the allowed maximum (" + this.maxLength + ')'));
    }

    private int findEndOfLine(ByteBuf byteBuf) {
        int readableBytes = byteBuf.readableBytes();
        int indexOf = byteBuf.indexOf(byteBuf.readerIndex() + this.offset, byteBuf.readerIndex() + readableBytes, (byte) 10);
        if (indexOf >= 0) {
            this.offset = 0;
            return (indexOf <= 0 || byteBuf.getByte(indexOf + -1) != 13) ? indexOf : indexOf - 1;
        }
        this.offset = readableBytes;
        return indexOf;
    }

    /* access modifiers changed from: protected */
    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        int findEndOfLine = findEndOfLine(byteBuf);
        int i10 = 2;
        if (this.discarding) {
            if (findEndOfLine >= 0) {
                int readerIndex = (this.discardedBytes + findEndOfLine) - byteBuf.readerIndex();
                if (byteBuf.getByte(findEndOfLine) != 13) {
                    i10 = 1;
                }
                byteBuf.readerIndex(findEndOfLine + i10);
                this.discardedBytes = 0;
                this.discarding = false;
                if (!this.failFast) {
                    fail(channelHandlerContext, readerIndex);
                }
            } else {
                this.discardedBytes += byteBuf.readableBytes();
                byteBuf.readerIndex(byteBuf.writerIndex());
                this.offset = 0;
            }
            return null;
        } else if (findEndOfLine >= 0) {
            int readerIndex2 = findEndOfLine - byteBuf.readerIndex();
            if (byteBuf.getByte(findEndOfLine) != 13) {
                i10 = 1;
            }
            if (readerIndex2 > this.maxLength) {
                byteBuf.readerIndex(findEndOfLine + i10);
                fail(channelHandlerContext, readerIndex2);
                return null;
            } else if (!this.stripDelimiter) {
                return byteBuf.readRetainedSlice(readerIndex2 + i10);
            } else {
                ByteBuf readRetainedSlice = byteBuf.readRetainedSlice(readerIndex2);
                byteBuf.skipBytes(i10);
                return readRetainedSlice;
            }
        } else {
            int readableBytes = byteBuf.readableBytes();
            if (readableBytes > this.maxLength) {
                this.discardedBytes = readableBytes;
                byteBuf.readerIndex(byteBuf.writerIndex());
                this.discarding = true;
                this.offset = 0;
                if (this.failFast) {
                    fail(channelHandlerContext, "over " + this.discardedBytes);
                }
            }
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public final void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Object decode = decode(channelHandlerContext, byteBuf);
        if (decode != null) {
            list.add(decode);
        }
    }
}
