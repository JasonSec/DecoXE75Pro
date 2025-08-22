package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import jcifs.internal.smb1.c;

public class SnappyFrameEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_COMPRESSIBLE_LENGTH = 18;
    private static final int SNAPPY_SLICE_JUMBO_SIZE = 65535;
    private static final short SNAPPY_SLICE_SIZE = Short.MAX_VALUE;
    private static final byte[] STREAM_START = {-1, 6, 0, 0, c.f91094m1, 78, 97, 80, 112, 89};
    private final int sliceSize;
    private final Snappy snappy;
    private boolean started;

    public SnappyFrameEncoder() {
        this(32767);
    }

    private SnappyFrameEncoder(int i10) {
        this.snappy = new Snappy();
        this.sliceSize = i10;
    }

    private static void calculateAndWriteChecksum(ByteBuf byteBuf, ByteBuf byteBuf2) {
        byteBuf2.writeIntLE(Snappy.calculateChecksum(byteBuf));
    }

    private static void setChunkLength(ByteBuf byteBuf, int i10) {
        int writerIndex = (byteBuf.writerIndex() - i10) - 3;
        if ((writerIndex >>> 24) == 0) {
            byteBuf.setMediumLE(i10, writerIndex);
            return;
        }
        throw new CompressionException("compressed data too large: " + writerIndex);
    }

    public static SnappyFrameEncoder snappyEncoderWithJumboFrames() {
        return new SnappyFrameEncoder(65535);
    }

    private static void writeChunkLength(ByteBuf byteBuf, int i10) {
        byteBuf.writeMediumLE(i10);
    }

    private static void writeUnencodedChunk(ByteBuf byteBuf, ByteBuf byteBuf2, int i10) {
        byteBuf2.writeByte(1);
        writeChunkLength(byteBuf2, i10 + 4);
        calculateAndWriteChecksum(byteBuf, byteBuf2);
        byteBuf2.writeBytes(byteBuf, i10);
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        if (byteBuf.isReadable()) {
            if (!this.started) {
                this.started = true;
                byteBuf2.writeBytes(STREAM_START);
            }
            int readableBytes = byteBuf.readableBytes();
            if (readableBytes > 18) {
                while (true) {
                    int writerIndex = byteBuf2.writerIndex() + 1;
                    if (readableBytes < 18) {
                        byteBuf = byteBuf.readSlice(readableBytes);
                        break;
                    }
                    byteBuf2.writeInt(0);
                    int i10 = this.sliceSize;
                    if (readableBytes > i10) {
                        ByteBuf readSlice = byteBuf.readSlice(i10);
                        calculateAndWriteChecksum(readSlice, byteBuf2);
                        this.snappy.encode(readSlice, byteBuf2, this.sliceSize);
                        setChunkLength(byteBuf2, writerIndex);
                        readableBytes -= this.sliceSize;
                    } else {
                        ByteBuf readSlice2 = byteBuf.readSlice(readableBytes);
                        calculateAndWriteChecksum(readSlice2, byteBuf2);
                        this.snappy.encode(readSlice2, byteBuf2, readableBytes);
                        setChunkLength(byteBuf2, writerIndex);
                        return;
                    }
                }
            }
            writeUnencodedChunk(byteBuf, byteBuf2, readableBytes);
        }
    }
}
