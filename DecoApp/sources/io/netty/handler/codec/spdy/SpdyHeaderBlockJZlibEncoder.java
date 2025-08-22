package io.netty.handler.codec.spdy;

import androidx.constraintlayout.core.motion.utils.v;
import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.compression.CompressionException;
import io.netty.util.internal.ObjectUtil;

class SpdyHeaderBlockJZlibEncoder extends SpdyHeaderBlockRawEncoder {
    private boolean finished;

    /* renamed from: z  reason: collision with root package name */
    private final Deflater f87900z;

    SpdyHeaderBlockJZlibEncoder(SpdyVersion spdyVersion, int i10, int i11, int i12) {
        super(spdyVersion);
        Deflater deflater = new Deflater();
        this.f87900z = deflater;
        if (i10 < 0 || i10 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i10 + " (expected: 0-9)");
        } else if (i11 < 9 || i11 > 15) {
            throw new IllegalArgumentException("windowBits: " + i11 + " (expected: 9-15)");
        } else if (i12 < 1 || i12 > 9) {
            throw new IllegalArgumentException("memLevel: " + i12 + " (expected: 1-9)");
        } else {
            int deflateInit = deflater.deflateInit(i10, i11, i12, JZlib.W_ZLIB);
            if (deflateInit == 0) {
                byte[] bArr = SpdyCodecUtil.SPDY_DICT;
                int deflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
                if (deflateSetDictionary != 0) {
                    throw new CompressionException("failed to set the SPDY dictionary: " + deflateSetDictionary);
                }
                return;
            }
            throw new CompressionException("failed to initialize an SPDY header block deflater: " + deflateInit);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator r8) {
        /*
            r7 = this;
            r0 = 0
            com.jcraft.jzlib.Deflater r1 = r7.f87900z     // Catch:{ all -> 0x0085 }
            int r1 = r1.next_in_index     // Catch:{ all -> 0x0085 }
            com.jcraft.jzlib.Deflater r2 = r7.f87900z     // Catch:{ all -> 0x0085 }
            int r2 = r2.next_out_index     // Catch:{ all -> 0x0085 }
            com.jcraft.jzlib.Deflater r3 = r7.f87900z     // Catch:{ all -> 0x0085 }
            byte[] r3 = r3.next_in     // Catch:{ all -> 0x0085 }
            int r3 = r3.length     // Catch:{ all -> 0x0085 }
            double r3 = (double) r3     // Catch:{ all -> 0x0085 }
            r5 = 4607186922399644778(0x3ff004189374bc6a, double:1.001)
            double r3 = r3 * r5
            double r3 = java.lang.Math.ceil(r3)     // Catch:{ all -> 0x0085 }
            int r3 = (int) r3     // Catch:{ all -> 0x0085 }
            int r3 = r3 + 12
            io.netty.buffer.ByteBuf r8 = r8.heapBuffer(r3)     // Catch:{ all -> 0x0085 }
            com.jcraft.jzlib.Deflater r4 = r7.f87900z     // Catch:{ all -> 0x0083 }
            byte[] r5 = r8.array()     // Catch:{ all -> 0x0083 }
            r4.next_out = r5     // Catch:{ all -> 0x0083 }
            com.jcraft.jzlib.Deflater r4 = r7.f87900z     // Catch:{ all -> 0x0083 }
            int r5 = r8.arrayOffset()     // Catch:{ all -> 0x0083 }
            int r6 = r8.writerIndex()     // Catch:{ all -> 0x0083 }
            int r5 = r5 + r6
            r4.next_out_index = r5     // Catch:{ all -> 0x0083 }
            com.jcraft.jzlib.Deflater r4 = r7.f87900z     // Catch:{ all -> 0x0083 }
            r4.avail_out = r3     // Catch:{ all -> 0x0083 }
            com.jcraft.jzlib.Deflater r3 = r7.f87900z     // Catch:{ all -> 0x0079 }
            r4 = 2
            int r3 = r3.deflate(r4)     // Catch:{ all -> 0x0079 }
            com.jcraft.jzlib.Deflater r4 = r7.f87900z     // Catch:{ all -> 0x0083 }
            int r4 = r4.next_in_index     // Catch:{ all -> 0x0083 }
            int r4 = r4 - r1
            r8.skipBytes(r4)     // Catch:{ all -> 0x0083 }
            if (r3 != 0) goto L_0x0062
            com.jcraft.jzlib.Deflater r1 = r7.f87900z     // Catch:{ all -> 0x0083 }
            int r1 = r1.next_out_index     // Catch:{ all -> 0x0083 }
            int r1 = r1 - r2
            if (r1 <= 0) goto L_0x0059
            int r2 = r8.writerIndex()     // Catch:{ all -> 0x0083 }
            int r2 = r2 + r1
            r8.writerIndex(r2)     // Catch:{ all -> 0x0083 }
        L_0x0059:
            com.jcraft.jzlib.Deflater r1 = r7.f87900z
            r1.next_in = r0
            com.jcraft.jzlib.Deflater r1 = r7.f87900z
            r1.next_out = r0
            return r8
        L_0x0062:
            io.netty.handler.codec.compression.CompressionException r1 = new io.netty.handler.codec.compression.CompressionException     // Catch:{ all -> 0x0083 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0083 }
            r2.<init>()     // Catch:{ all -> 0x0083 }
            java.lang.String r4 = "compression failure: "
            r2.append(r4)     // Catch:{ all -> 0x0083 }
            r2.append(r3)     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0083 }
            r1.<init>((java.lang.String) r2)     // Catch:{ all -> 0x0083 }
            throw r1     // Catch:{ all -> 0x0083 }
        L_0x0079:
            r2 = move-exception
            com.jcraft.jzlib.Deflater r3 = r7.f87900z     // Catch:{ all -> 0x0083 }
            int r3 = r3.next_in_index     // Catch:{ all -> 0x0083 }
            int r3 = r3 - r1
            r8.skipBytes(r3)     // Catch:{ all -> 0x0083 }
            throw r2     // Catch:{ all -> 0x0083 }
        L_0x0083:
            r1 = move-exception
            goto L_0x0087
        L_0x0085:
            r1 = move-exception
            r8 = r0
        L_0x0087:
            com.jcraft.jzlib.Deflater r2 = r7.f87900z
            r2.next_in = r0
            com.jcraft.jzlib.Deflater r2 = r7.f87900z
            r2.next_out = r0
            if (r8 == 0) goto L_0x0094
            r8.release()
        L_0x0094:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.encode(io.netty.buffer.ByteBufAllocator):io.netty.buffer.ByteBuf");
    }

    private void setInput(ByteBuf byteBuf) {
        int i10;
        byte[] bArr;
        int readableBytes = byteBuf.readableBytes();
        if (byteBuf.hasArray()) {
            bArr = byteBuf.array();
            i10 = byteBuf.arrayOffset() + byteBuf.readerIndex();
        } else {
            bArr = new byte[readableBytes];
            byteBuf.getBytes(byteBuf.readerIndex(), bArr);
            i10 = 0;
        }
        this.f87900z.next_in = bArr;
        this.f87900z.next_in_index = i10;
        this.f87900z.avail_in = readableBytes;
    }

    public ByteBuf encode(ByteBufAllocator byteBufAllocator, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        ObjectUtil.checkNotNullWithIAE(byteBufAllocator, "alloc");
        ObjectUtil.checkNotNullWithIAE(spdyHeadersFrame, v.a.L);
        if (this.finished) {
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBuf encode = super.encode(byteBufAllocator, spdyHeadersFrame);
        try {
            if (!encode.isReadable()) {
                return Unpooled.EMPTY_BUFFER;
            }
            setInput(encode);
            ByteBuf encode2 = encode(byteBufAllocator);
            encode.release();
            return encode2;
        } finally {
            encode.release();
        }
    }

    public void end() {
        if (!this.finished) {
            this.finished = true;
            this.f87900z.deflateEnd();
            this.f87900z.next_in = null;
            this.f87900z.next_out = null;
        }
    }
}
