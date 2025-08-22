package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

public class RedisEncoder extends MessageToMessageEncoder<a> {
    private final RedisMessagePool messagePool;

    public RedisEncoder() {
        this(FixedRedisMessagePool.INSTANCE);
    }

    public RedisEncoder(RedisMessagePool redisMessagePool) {
        this.messagePool = (RedisMessagePool) ObjectUtil.checkNotNull(redisMessagePool, "messagePool");
    }

    private byte[] numberToBytes(long j10) {
        byte[] byteBufOfInteger = this.messagePool.getByteBufOfInteger(j10);
        return byteBufOfInteger != null ? byteBufOfInteger : RedisCodecUtil.longToAsciiBytes(j10);
    }

    private void writeArrayHeader(ByteBufAllocator byteBufAllocator, ArrayHeaderRedisMessage arrayHeaderRedisMessage, List<Object> list) {
        writeArrayHeader(byteBufAllocator, arrayHeaderRedisMessage.isNull(), arrayHeaderRedisMessage.length(), list);
    }

    private void writeArrayHeader(ByteBufAllocator byteBufAllocator, boolean z10, long j10, List<Object> list) {
        ByteBuf byteBuf;
        if (z10) {
            byteBuf = byteBufAllocator.ioBuffer(5);
            RedisMessageType.ARRAY_HEADER.writeTo(byteBuf);
            byteBuf.writeShort(RedisConstants.NULL_SHORT);
        } else {
            byteBuf = byteBufAllocator.ioBuffer(23);
            RedisMessageType.ARRAY_HEADER.writeTo(byteBuf);
            byteBuf.writeBytes(numberToBytes(j10));
        }
        byteBuf.writeShort(RedisConstants.EOL_SHORT);
        list.add(byteBuf);
    }

    private void writeArrayMessage(ByteBufAllocator byteBufAllocator, ArrayRedisMessage arrayRedisMessage, List<Object> list) {
        if (arrayRedisMessage.isNull()) {
            writeArrayHeader(byteBufAllocator, arrayRedisMessage.isNull(), -1, list);
            return;
        }
        writeArrayHeader(byteBufAllocator, arrayRedisMessage.isNull(), (long) arrayRedisMessage.children().size(), list);
        for (a writeRedisMessage : arrayRedisMessage.children()) {
            writeRedisMessage(byteBufAllocator, writeRedisMessage, list);
        }
    }

    private static void writeBulkStringContent(ByteBufAllocator byteBufAllocator, BulkStringRedisContent bulkStringRedisContent, List<Object> list) {
        list.add(bulkStringRedisContent.content().retain());
        if (bulkStringRedisContent instanceof LastBulkStringRedisContent) {
            list.add(byteBufAllocator.ioBuffer(2).writeShort(RedisConstants.EOL_SHORT));
        }
    }

    private void writeBulkStringHeader(ByteBufAllocator byteBufAllocator, BulkStringHeaderRedisMessage bulkStringHeaderRedisMessage, List<Object> list) {
        short s10;
        ByteBuf ioBuffer = byteBufAllocator.ioBuffer((bulkStringHeaderRedisMessage.isNull() ? 2 : 22) + 1);
        RedisMessageType.BULK_STRING.writeTo(ioBuffer);
        if (bulkStringHeaderRedisMessage.isNull()) {
            s10 = RedisConstants.NULL_SHORT;
        } else {
            ioBuffer.writeBytes(numberToBytes((long) bulkStringHeaderRedisMessage.bulkStringLength()));
            s10 = RedisConstants.EOL_SHORT;
        }
        ioBuffer.writeShort(s10);
        list.add(ioBuffer);
    }

    private static void writeErrorMessage(ByteBufAllocator byteBufAllocator, ErrorRedisMessage errorRedisMessage, List<Object> list) {
        writeString(byteBufAllocator, RedisMessageType.ERROR, errorRedisMessage.content(), list);
    }

    private void writeFullBulkStringMessage(ByteBufAllocator byteBufAllocator, FullBulkStringRedisMessage fullBulkStringRedisMessage, List<Object> list) {
        ByteBuf byteBuf;
        if (fullBulkStringRedisMessage.isNull()) {
            byteBuf = byteBufAllocator.ioBuffer(5);
            RedisMessageType.BULK_STRING.writeTo(byteBuf);
            byteBuf.writeShort(RedisConstants.NULL_SHORT);
            byteBuf.writeShort(RedisConstants.EOL_SHORT);
        } else {
            ByteBuf ioBuffer = byteBufAllocator.ioBuffer(23);
            RedisMessageType.BULK_STRING.writeTo(ioBuffer);
            ioBuffer.writeBytes(numberToBytes((long) fullBulkStringRedisMessage.content().readableBytes()));
            short s10 = RedisConstants.EOL_SHORT;
            ioBuffer.writeShort(s10);
            list.add(ioBuffer);
            list.add(fullBulkStringRedisMessage.content().retain());
            byteBuf = byteBufAllocator.ioBuffer(2).writeShort(s10);
        }
        list.add(byteBuf);
    }

    private static void writeInlineCommandMessage(ByteBufAllocator byteBufAllocator, InlineCommandRedisMessage inlineCommandRedisMessage, List<Object> list) {
        writeString(byteBufAllocator, RedisMessageType.INLINE_COMMAND, inlineCommandRedisMessage.content(), list);
    }

    private void writeIntegerMessage(ByteBufAllocator byteBufAllocator, IntegerRedisMessage integerRedisMessage, List<Object> list) {
        ByteBuf ioBuffer = byteBufAllocator.ioBuffer(23);
        RedisMessageType.INTEGER.writeTo(ioBuffer);
        ioBuffer.writeBytes(numberToBytes(integerRedisMessage.value()));
        ioBuffer.writeShort(RedisConstants.EOL_SHORT);
        list.add(ioBuffer);
    }

    private void writeRedisMessage(ByteBufAllocator byteBufAllocator, a aVar, List<Object> list) {
        if (aVar instanceof InlineCommandRedisMessage) {
            writeInlineCommandMessage(byteBufAllocator, (InlineCommandRedisMessage) aVar, list);
        } else if (aVar instanceof SimpleStringRedisMessage) {
            writeSimpleStringMessage(byteBufAllocator, (SimpleStringRedisMessage) aVar, list);
        } else if (aVar instanceof ErrorRedisMessage) {
            writeErrorMessage(byteBufAllocator, (ErrorRedisMessage) aVar, list);
        } else if (aVar instanceof IntegerRedisMessage) {
            writeIntegerMessage(byteBufAllocator, (IntegerRedisMessage) aVar, list);
        } else if (aVar instanceof FullBulkStringRedisMessage) {
            writeFullBulkStringMessage(byteBufAllocator, (FullBulkStringRedisMessage) aVar, list);
        } else if (aVar instanceof BulkStringRedisContent) {
            writeBulkStringContent(byteBufAllocator, (BulkStringRedisContent) aVar, list);
        } else if (aVar instanceof BulkStringHeaderRedisMessage) {
            writeBulkStringHeader(byteBufAllocator, (BulkStringHeaderRedisMessage) aVar, list);
        } else if (aVar instanceof ArrayHeaderRedisMessage) {
            writeArrayHeader(byteBufAllocator, (ArrayHeaderRedisMessage) aVar, list);
        } else if (aVar instanceof ArrayRedisMessage) {
            writeArrayMessage(byteBufAllocator, (ArrayRedisMessage) aVar, list);
        } else {
            throw new CodecException("unknown message type: " + aVar);
        }
    }

    private static void writeSimpleStringMessage(ByteBufAllocator byteBufAllocator, SimpleStringRedisMessage simpleStringRedisMessage, List<Object> list) {
        writeString(byteBufAllocator, RedisMessageType.SIMPLE_STRING, simpleStringRedisMessage.content(), list);
    }

    private static void writeString(ByteBufAllocator byteBufAllocator, RedisMessageType redisMessageType, String str, List<Object> list) {
        ByteBuf ioBuffer = byteBufAllocator.ioBuffer(redisMessageType.length() + ByteBufUtil.utf8MaxBytes((CharSequence) str) + 2);
        redisMessageType.writeTo(ioBuffer);
        ByteBufUtil.writeUtf8(ioBuffer, (CharSequence) str);
        ioBuffer.writeShort(RedisConstants.EOL_SHORT);
        list.add(ioBuffer);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, a aVar, List<Object> list) throws Exception {
        try {
            writeRedisMessage(channelHandlerContext.alloc(), aVar, list);
        } catch (CodecException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new CodecException((Throwable) e11);
        }
    }
}
