package io.netty.handler.codec.compression;

import com.github.luben.zstd.ZstdInputStreamNoFinalizer;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class ZstdDecoder extends ByteToMessageDecoder {
    private State currentState;
    private final MutableByteBufInputStream inputStream;
    private ZstdInputStreamNoFinalizer zstdIs;

    private static final class MutableByteBufInputStream extends InputStream {
        ByteBuf current;

        private MutableByteBufInputStream() {
        }

        public int available() {
            ByteBuf byteBuf = this.current;
            if (byteBuf == null) {
                return 0;
            }
            return byteBuf.readableBytes();
        }

        public int read() {
            ByteBuf byteBuf = this.current;
            if (byteBuf == null || !byteBuf.isReadable()) {
                return -1;
            }
            return this.current.readByte() & 255;
        }

        public int read(byte[] bArr, int i10, int i11) {
            int available = available();
            if (available == 0) {
                return -1;
            }
            int min = Math.min(available, i11);
            this.current.readBytes(bArr, i10, min);
            return min;
        }
    }

    private enum State {
        DECOMPRESS_DATA,
        CORRUPTED
    }

    public ZstdDecoder() {
        try {
            Zstd.ensureAvailability();
            this.inputStream = new MutableByteBufInputStream();
            this.currentState = State.DECOMPRESS_DATA;
        } catch (Throwable th2) {
            throw new ExceptionInInitializerError(th2);
        }
    }

    private static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        ByteBuf byteBuf2;
        int writeBytes;
        try {
            if (this.currentState == State.CORRUPTED) {
                byteBuf.skipBytes(byteBuf.readableBytes());
                this.inputStream.current = null;
                return;
            }
            int readableBytes = byteBuf.readableBytes();
            this.inputStream.current = byteBuf;
            byteBuf2 = null;
            do {
                if (byteBuf2 == null) {
                    byteBuf2 = channelHandlerContext.alloc().heapBuffer(readableBytes * 2);
                }
                do {
                    writeBytes = byteBuf2.writeBytes((InputStream) this.zstdIs, byteBuf2.writableBytes());
                    if (writeBytes == -1 || !byteBuf2.isWritable()) {
                    }
                    writeBytes = byteBuf2.writeBytes((InputStream) this.zstdIs, byteBuf2.writableBytes());
                    break;
                } while (!byteBuf2.isWritable());
                if (byteBuf2.isReadable()) {
                    list.add(byteBuf2);
                    byteBuf2 = null;
                    continue;
                }
            } while (writeBytes != -1);
            if (byteBuf2 != null) {
                byteBuf2.release();
            }
            this.inputStream.current = null;
        } catch (Exception e10) {
            try {
                this.currentState = State.CORRUPTED;
                throw new DecompressionException((Throwable) e10);
            } catch (Throwable th2) {
                this.inputStream.current = null;
                throw th2;
            }
        } catch (Throwable th3) {
            if (byteBuf2 != null) {
                byteBuf2.release();
            }
            throw th3;
        }
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerAdded(channelHandlerContext);
        ZstdInputStreamNoFinalizer zstdInputStreamNoFinalizer = new ZstdInputStreamNoFinalizer(this.inputStream);
        this.zstdIs = zstdInputStreamNoFinalizer;
        zstdInputStreamNoFinalizer.setContinuous(true);
    }

    /* access modifiers changed from: protected */
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            closeSilently(this.zstdIs);
        } finally {
            super.handlerRemoved0(channelHandlerContext);
        }
    }
}
