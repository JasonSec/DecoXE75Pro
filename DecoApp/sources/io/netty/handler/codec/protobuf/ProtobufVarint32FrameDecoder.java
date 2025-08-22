package io.netty.handler.codec.protobuf;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;
import kotlin.jvm.internal.n;

public class ProtobufVarint32FrameDecoder extends ByteToMessageDecoder {
    private static int readRawVarint24(ByteBuf byteBuf) {
        int i10;
        if (!byteBuf.isReadable()) {
            return 0;
        }
        byteBuf.markReaderIndex();
        byte readByte = byteBuf.readByte();
        if (readByte >= 0) {
            return readByte;
        }
        byte b10 = readByte & n.f92537c;
        if (!byteBuf.isReadable()) {
            byteBuf.resetReaderIndex();
            return 0;
        }
        byte readByte2 = byteBuf.readByte();
        if (readByte2 >= 0) {
            i10 = readByte2 << 7;
        } else {
            b10 |= (readByte2 & n.f92537c) << 7;
            if (!byteBuf.isReadable()) {
                byteBuf.resetReaderIndex();
                return 0;
            }
            byte readByte3 = byteBuf.readByte();
            if (readByte3 < 0) {
                readByte3 &= n.f92537c;
            }
            i10 = readByte3 << BinaryMemcacheOpcodes.APPEND;
        }
        return i10 | b10;
    }

    static int readRawVarint32(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 4) {
            return readRawVarint24(byteBuf);
        }
        int intLE = byteBuf.getIntLE(byteBuf.readerIndex());
        int i10 = (~intLE) & -2139062144;
        if (i10 == 0) {
            return readRawVarint40(byteBuf, intLE);
        }
        byteBuf.skipBytes((Integer.numberOfTrailingZeros(i10) + 1) >> 3);
        int i11 = ((i10 - 1) ^ i10) & intLE;
        int i12 = ((i11 & 2130738944) >> 1) | (8323199 & i11);
        return ((i12 & 1073676288) >> 2) | (i12 & 16383);
    }

    private static int readRawVarint40(ByteBuf byteBuf, int i10) {
        byte b10;
        if (byteBuf.readableBytes() == 4 || (b10 = byteBuf.getByte(byteBuf.readerIndex() + 4)) < 0) {
            throw new CorruptedFrameException("malformed varint.");
        }
        byteBuf.skipBytes(5);
        return (i10 & 127) | (((i10 >> 8) & 127) << 7) | (((i10 >> 16) & 127) << 14) | (((i10 >> 24) & 127) << 21) | (b10 << BinaryMemcacheOpcodes.TOUCH);
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        byteBuf.markReaderIndex();
        int readerIndex = byteBuf.readerIndex();
        int readRawVarint32 = readRawVarint32(byteBuf);
        if (readerIndex != byteBuf.readerIndex()) {
            if (readRawVarint32 < 0) {
                throw new CorruptedFrameException("negative length: " + readRawVarint32);
            } else if (byteBuf.readableBytes() < readRawVarint32) {
                byteBuf.resetReaderIndex();
            } else {
                list.add(byteBuf.readRetainedSlice(readRawVarint32));
            }
        }
    }
}
