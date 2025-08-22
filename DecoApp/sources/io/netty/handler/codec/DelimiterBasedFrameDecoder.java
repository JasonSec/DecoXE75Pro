package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import java.util.List;
import kl.a;

public class DelimiterBasedFrameDecoder extends ByteToMessageDecoder {
    private final ByteBuf[] delimiters;
    private boolean discardingTooLongFrame;
    private final boolean failFast;
    private final LineBasedFrameDecoder lineBasedDecoder;
    private final int maxFrameLength;
    private final boolean stripDelimiter;
    private int tooLongFrameLength;

    public DelimiterBasedFrameDecoder(int i10, ByteBuf byteBuf) {
        this(i10, true, byteBuf);
    }

    public DelimiterBasedFrameDecoder(int i10, boolean z10, ByteBuf byteBuf) {
        this(i10, z10, true, byteBuf);
    }

    public DelimiterBasedFrameDecoder(int i10, boolean z10, boolean z11, ByteBuf byteBuf) {
        this(i10, z10, z11, byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes()));
    }

    public DelimiterBasedFrameDecoder(int i10, boolean z10, boolean z11, ByteBuf... byteBufArr) {
        validateMaxFrameLength(i10);
        ObjectUtil.checkNonEmpty((T[]) byteBufArr, "delimiters");
        if (!isLineBased(byteBufArr) || isSubclass()) {
            this.delimiters = new ByteBuf[byteBufArr.length];
            for (int i11 = 0; i11 < byteBufArr.length; i11++) {
                ByteBuf byteBuf = byteBufArr[i11];
                validateDelimiter(byteBuf);
                this.delimiters[i11] = byteBuf.slice(byteBuf.readerIndex(), byteBuf.readableBytes());
            }
            this.lineBasedDecoder = null;
        } else {
            this.lineBasedDecoder = new LineBasedFrameDecoder(i10, z10, z11);
            this.delimiters = null;
        }
        this.maxFrameLength = i10;
        this.stripDelimiter = z10;
        this.failFast = z11;
    }

    public DelimiterBasedFrameDecoder(int i10, boolean z10, ByteBuf... byteBufArr) {
        this(i10, z10, true, byteBufArr);
    }

    public DelimiterBasedFrameDecoder(int i10, ByteBuf... byteBufArr) {
        this(i10, true, byteBufArr);
    }

    private void fail(long j10) {
        if (j10 > 0) {
            throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + a.f87086c + j10 + " - discarded");
        }
        throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + " - discarding");
    }

    private static int indexOf(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int indexOf = ByteBufUtil.indexOf(byteBuf2, byteBuf);
        if (indexOf == -1) {
            return -1;
        }
        return indexOf - byteBuf.readerIndex();
    }

    private static boolean isLineBased(ByteBuf[] byteBufArr) {
        if (byteBufArr.length != 2) {
            return false;
        }
        ByteBuf byteBuf = byteBufArr[0];
        ByteBuf byteBuf2 = byteBufArr[1];
        if (byteBuf.capacity() < byteBuf2.capacity()) {
            byteBuf = byteBufArr[1];
            byteBuf2 = byteBufArr[0];
        }
        return byteBuf.capacity() == 2 && byteBuf2.capacity() == 1 && byteBuf.getByte(0) == 13 && byteBuf.getByte(1) == 10 && byteBuf2.getByte(0) == 10;
    }

    private boolean isSubclass() {
        return getClass() != DelimiterBasedFrameDecoder.class;
    }

    private static void validateDelimiter(ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "delimiter");
        if (!byteBuf.isReadable()) {
            throw new IllegalArgumentException("empty delimiter");
        }
    }

    private static void validateMaxFrameLength(int i10) {
        ObjectUtil.checkPositive(i10, "maxFrameLength");
    }

    /* access modifiers changed from: protected */
    public Object decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Exception {
        LineBasedFrameDecoder lineBasedFrameDecoder = this.lineBasedDecoder;
        if (lineBasedFrameDecoder != null) {
            return lineBasedFrameDecoder.decode(channelHandlerContext, byteBuf);
        }
        int i10 = Integer.MAX_VALUE;
        ByteBuf byteBuf2 = null;
        for (ByteBuf byteBuf3 : this.delimiters) {
            int indexOf = indexOf(byteBuf, byteBuf3);
            if (indexOf >= 0 && indexOf < i10) {
                byteBuf2 = byteBuf3;
                i10 = indexOf;
            }
        }
        if (byteBuf2 != null) {
            int capacity = byteBuf2.capacity();
            if (this.discardingTooLongFrame) {
                this.discardingTooLongFrame = false;
                byteBuf.skipBytes(i10 + capacity);
                int i11 = this.tooLongFrameLength;
                this.tooLongFrameLength = 0;
                if (!this.failFast) {
                    fail((long) i11);
                }
                return null;
            } else if (i10 > this.maxFrameLength) {
                byteBuf.skipBytes(capacity + i10);
                fail((long) i10);
                return null;
            } else if (!this.stripDelimiter) {
                return byteBuf.readRetainedSlice(i10 + capacity);
            } else {
                ByteBuf readRetainedSlice = byteBuf.readRetainedSlice(i10);
                byteBuf.skipBytes(capacity);
                return readRetainedSlice;
            }
        } else {
            if (this.discardingTooLongFrame) {
                this.tooLongFrameLength += byteBuf.readableBytes();
                byteBuf.skipBytes(byteBuf.readableBytes());
            } else if (byteBuf.readableBytes() > this.maxFrameLength) {
                this.tooLongFrameLength = byteBuf.readableBytes();
                byteBuf.skipBytes(byteBuf.readableBytes());
                this.discardingTooLongFrame = true;
                if (this.failFast) {
                    fail((long) this.tooLongFrameLength);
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
