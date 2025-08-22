package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFChunk;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.PlatformDependent;
import org.apache.commons.codec.language.l;

public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final boolean DEFAULT_SAFE = (!PlatformDependent.hasUnsafe());
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final int compressThreshold;
    private final ChunkEncoder encoder;
    private final BufferRecycler recycler;

    public LzfEncoder() {
        this(DEFAULT_SAFE);
    }

    public LzfEncoder(int i10) {
        this(DEFAULT_SAFE, i10);
    }

    public LzfEncoder(int i10, int i11) {
        this(DEFAULT_SAFE, i10, i11);
    }

    @Deprecated
    public LzfEncoder(boolean z10) {
        this(z10, 65535);
    }

    @Deprecated
    public LzfEncoder(boolean z10, int i10) {
        this(z10, i10, 16);
    }

    @Deprecated
    public LzfEncoder(boolean z10, int i10, int i11) {
        super(false);
        if (i10 < 16 || i10 > 65535) {
            throw new IllegalArgumentException("totalLength: " + i10 + " (expected: " + 16 + l.f94698d + 65535 + ')');
        } else if (i11 >= 16) {
            this.compressThreshold = i11;
            this.encoder = z10 ? ChunkEncoderFactory.safeNonAllocatingInstance(i10) : ChunkEncoderFactory.optimalNonAllocatingInstance(i10);
            this.recycler = BufferRecycler.instance();
        } else {
            throw new IllegalArgumentException("compressThreshold:" + i11 + " expected >=" + 16);
        }
    }

    private int encodeCompress(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        return LZFEncoder.appendEncoded(this.encoder, bArr, i10, i11, bArr2, i12) - i12;
    }

    private static int encodeNonCompress(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        return lzfEncodeNonCompress(bArr, i10, i11, bArr2, i12) - i12;
    }

    private static int lzfEncodeNonCompress(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int min = Math.min(65535, i11);
        int appendNonCompressed = LZFChunk.appendNonCompressed(bArr, i10, min, bArr2, i12);
        int i13 = i11 - min;
        if (i13 < 1) {
            return appendNonCompressed;
        }
        int i14 = i10 + min;
        do {
            int min2 = Math.min(i13, 65535);
            appendNonCompressed = LZFChunk.appendNonCompressed(bArr, i14, min2, bArr2, appendNonCompressed);
            i14 += min2;
            i13 -= min2;
        } while (i13 > 0);
        return appendNonCompressed;
    }

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        byte[] bArr;
        int i10;
        byte[] bArr2;
        int i11;
        int readableBytes = byteBuf.readableBytes();
        int readerIndex = byteBuf.readerIndex();
        if (byteBuf.hasArray()) {
            byte[] array = byteBuf.array();
            i10 = byteBuf.arrayOffset() + readerIndex;
            bArr = array;
        } else {
            byte[] allocInputBuffer = this.recycler.allocInputBuffer(readableBytes);
            byteBuf.getBytes(readerIndex, allocInputBuffer, 0, readableBytes);
            bArr = allocInputBuffer;
            i10 = 0;
        }
        int estimateMaxWorkspaceSize = LZFEncoder.estimateMaxWorkspaceSize(readableBytes) + 1;
        byteBuf2.ensureWritable(estimateMaxWorkspaceSize);
        if (byteBuf2.hasArray()) {
            bArr2 = byteBuf2.array();
            i11 = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
        } else {
            bArr2 = new byte[estimateMaxWorkspaceSize];
            i11 = 0;
        }
        int encodeCompress = readableBytes >= this.compressThreshold ? encodeCompress(bArr, i10, readableBytes, bArr2, i11) : encodeNonCompress(bArr, i10, readableBytes, bArr2, i11);
        if (byteBuf2.hasArray()) {
            byteBuf2.writerIndex(byteBuf2.writerIndex() + encodeCompress);
        } else {
            byteBuf2.writeBytes(bArr2, 0, encodeCompress);
        }
        byteBuf.skipBytes(readableBytes);
        if (!byteBuf.hasArray()) {
            this.recycler.releaseInputBuffer(bArr);
        }
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.encoder.close();
        super.handlerRemoved(channelHandlerContext);
    }
}
