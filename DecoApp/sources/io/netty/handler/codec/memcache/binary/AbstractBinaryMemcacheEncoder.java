package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.memcache.AbstractMemcacheObjectEncoder;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage;

public abstract class AbstractBinaryMemcacheEncoder<M extends BinaryMemcacheMessage> extends AbstractMemcacheObjectEncoder<M> {
    private static final int MINIMUM_HEADER_SIZE = 24;

    private static void encodeExtras(ByteBuf byteBuf, ByteBuf byteBuf2) {
        if (byteBuf2 != null && byteBuf2.isReadable()) {
            byteBuf.writeBytes(byteBuf2);
        }
    }

    private static void encodeKey(ByteBuf byteBuf, ByteBuf byteBuf2) {
        if (byteBuf2 != null && byteBuf2.isReadable()) {
            byteBuf.writeBytes(byteBuf2);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void encodeHeader(ByteBuf byteBuf, M m10);

    /* access modifiers changed from: protected */
    public ByteBuf encodeMessage(ChannelHandlerContext channelHandlerContext, M m10) {
        ByteBuf buffer = channelHandlerContext.alloc().buffer(m10.extrasLength() + BinaryMemcacheOpcodes.FLUSHQ + m10.keyLength());
        encodeHeader(buffer, m10);
        encodeExtras(buffer, m10.extras());
        encodeKey(buffer, m10.key());
        return buffer;
    }
}
