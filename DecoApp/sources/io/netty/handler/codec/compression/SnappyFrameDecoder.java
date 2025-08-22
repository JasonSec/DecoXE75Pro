package io.netty.handler.codec.compression;

import io.netty.handler.codec.ByteToMessageDecoder;

public class SnappyFrameDecoder extends ByteToMessageDecoder {
    private static final int MAX_COMPRESSED_CHUNK_SIZE = 16777215;
    private static final int MAX_DECOMPRESSED_DATA_SIZE = 65536;
    private static final int MAX_UNCOMPRESSED_DATA_SIZE = 65540;
    private static final int SNAPPY_IDENTIFIER_LEN = 6;
    private boolean corrupted;
    private int numBytesToSkip;
    private final Snappy snappy;
    private boolean started;
    private final boolean validateChecksums;

    /* renamed from: io.netty.handler.codec.compression.SnappyFrameDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType[] r0 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType = r0
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r1 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.STREAM_IDENTIFIER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r1 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.RESERVED_SKIPPABLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r1 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.RESERVED_UNSKIPPABLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r1 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.UNCOMPRESSED_DATA     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r1 = io.netty.handler.codec.compression.SnappyFrameDecoder.ChunkType.COMPRESSED_DATA     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.SnappyFrameDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    private enum ChunkType {
        STREAM_IDENTIFIER,
        COMPRESSED_DATA,
        UNCOMPRESSED_DATA,
        RESERVED_UNSKIPPABLE,
        RESERVED_SKIPPABLE
    }

    public SnappyFrameDecoder() {
        this(false);
    }

    public SnappyFrameDecoder(boolean z10) {
        this.snappy = new Snappy();
        this.validateChecksums = z10;
    }

    private static void checkByte(byte b10, byte b11) {
        if (b10 != b11) {
            throw new DecompressionException("Unexpected stream identifier contents. Mismatched snappy protocol version?");
        }
    }

    private static ChunkType mapChunkType(byte b10) {
        return b10 == 0 ? ChunkType.COMPRESSED_DATA : b10 == 1 ? ChunkType.UNCOMPRESSED_DATA : b10 == -1 ? ChunkType.STREAM_IDENTIFIER : (b10 & 128) == 128 ? ChunkType.RESERVED_SKIPPABLE : ChunkType.RESERVED_UNSKIPPABLE;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r8, io.netty.buffer.ByteBuf r9, java.util.List<java.lang.Object> r10) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r7.corrupted
            if (r0 == 0) goto L_0x000c
            int r8 = r9.readableBytes()
            r9.skipBytes(r8)
            return
        L_0x000c:
            int r0 = r7.numBytesToSkip
            if (r0 == 0) goto L_0x0021
            int r8 = r9.readableBytes()
            int r8 = java.lang.Math.min(r0, r8)
            r9.skipBytes(r8)
            int r9 = r7.numBytesToSkip
            int r9 = r9 - r8
            r7.numBytesToSkip = r9
            return
        L_0x0021:
            r0 = 1
            int r1 = r9.readerIndex()     // Catch:{ Exception -> 0x01bb }
            int r2 = r9.readableBytes()     // Catch:{ Exception -> 0x01bb }
            r3 = 4
            if (r2 >= r3) goto L_0x002e
            return
        L_0x002e:
            short r4 = r9.getUnsignedByte(r1)     // Catch:{ Exception -> 0x01bb }
            byte r5 = (byte) r4     // Catch:{ Exception -> 0x01bb }
            io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType r5 = mapChunkType(r5)     // Catch:{ Exception -> 0x01bb }
            int r1 = r1 + r0
            int r1 = r9.getUnsignedMediumLE(r1)     // Catch:{ Exception -> 0x01bb }
            int[] r6 = io.netty.handler.codec.compression.SnappyFrameDecoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType     // Catch:{ Exception -> 0x01bb }
            int r5 = r5.ordinal()     // Catch:{ Exception -> 0x01bb }
            r5 = r6[r5]     // Catch:{ Exception -> 0x01bb }
            if (r5 == r0) goto L_0x014f
            r6 = 2
            if (r5 == r6) goto L_0x012f
            r6 = 3
            if (r5 == r6) goto L_0x0114
            if (r5 == r3) goto L_0x00d4
            r4 = 5
            if (r5 == r4) goto L_0x0053
            goto L_0x01a3
        L_0x0053:
            boolean r4 = r7.started     // Catch:{ Exception -> 0x01bb }
            if (r4 == 0) goto L_0x00cc
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            if (r1 > r4) goto L_0x00c4
            int r4 = r1 + 4
            if (r2 >= r4) goto L_0x0061
            return
        L_0x0061:
            r9.skipBytes(r3)     // Catch:{ Exception -> 0x01bb }
            int r2 = r9.readIntLE()     // Catch:{ Exception -> 0x01bb }
            io.netty.handler.codec.compression.Snappy r4 = r7.snappy     // Catch:{ Exception -> 0x01bb }
            int r4 = r4.getPreamble(r9)     // Catch:{ Exception -> 0x01bb }
            r5 = 65536(0x10000, float:9.18355E-41)
            if (r4 > r5) goto L_0x00bc
            io.netty.buffer.ByteBufAllocator r8 = r8.alloc()     // Catch:{ Exception -> 0x01bb }
            io.netty.buffer.ByteBuf r8 = r8.buffer(r4, r5)     // Catch:{ Exception -> 0x01bb }
            boolean r4 = r7.validateChecksums     // Catch:{ all -> 0x00b5 }
            if (r4 == 0) goto L_0x00a1
            int r4 = r9.writerIndex()     // Catch:{ all -> 0x00b5 }
            int r5 = r9.readerIndex()     // Catch:{ all -> 0x009c }
            int r5 = r5 + r1
            int r5 = r5 - r3
            r9.writerIndex(r5)     // Catch:{ all -> 0x009c }
            io.netty.handler.codec.compression.Snappy r1 = r7.snappy     // Catch:{ all -> 0x009c }
            r1.decode(r9, r8)     // Catch:{ all -> 0x009c }
            r9.writerIndex(r4)     // Catch:{ all -> 0x00b5 }
            int r9 = r8.writerIndex()     // Catch:{ all -> 0x00b5 }
            r1 = 0
            io.netty.handler.codec.compression.Snappy.validateChecksum(r2, r8, r1, r9)     // Catch:{ all -> 0x00b5 }
            goto L_0x00ab
        L_0x009c:
            r10 = move-exception
            r9.writerIndex(r4)     // Catch:{ all -> 0x00b5 }
            throw r10     // Catch:{ all -> 0x00b5 }
        L_0x00a1:
            io.netty.handler.codec.compression.Snappy r2 = r7.snappy     // Catch:{ all -> 0x00b5 }
            int r1 = r1 - r3
            io.netty.buffer.ByteBuf r9 = r9.readSlice(r1)     // Catch:{ all -> 0x00b5 }
            r2.decode(r9, r8)     // Catch:{ all -> 0x00b5 }
        L_0x00ab:
            r10.add(r8)     // Catch:{ all -> 0x00b5 }
            io.netty.handler.codec.compression.Snappy r8 = r7.snappy     // Catch:{ Exception -> 0x01bb }
            r8.reset()     // Catch:{ Exception -> 0x01bb }
            goto L_0x01a3
        L_0x00b5:
            r9 = move-exception
            if (r8 == 0) goto L_0x00bb
            r8.release()     // Catch:{ Exception -> 0x01bb }
        L_0x00bb:
            throw r9     // Catch:{ Exception -> 0x01bb }
        L_0x00bc:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received COMPRESSED_DATA that contains uncompressed data that exceeds 65536 bytes"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x00c4:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received COMPRESSED_DATA that contains chunk that exceeds 16777215 bytes"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x00cc:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received COMPRESSED_DATA tag before STREAM_IDENTIFIER"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x00d4:
            boolean r8 = r7.started     // Catch:{ Exception -> 0x01bb }
            if (r8 == 0) goto L_0x010c
            r8 = 65540(0x10004, float:9.1841E-41)
            if (r1 > r8) goto L_0x0104
            int r8 = r1 + 4
            if (r2 >= r8) goto L_0x00e2
            return
        L_0x00e2:
            r9.skipBytes(r3)     // Catch:{ Exception -> 0x01bb }
            boolean r8 = r7.validateChecksums     // Catch:{ Exception -> 0x01bb }
            if (r8 == 0) goto L_0x00f7
            int r8 = r9.readIntLE()     // Catch:{ Exception -> 0x01bb }
            int r2 = r9.readerIndex()     // Catch:{ Exception -> 0x01bb }
            int r4 = r1 + -4
            io.netty.handler.codec.compression.Snappy.validateChecksum(r8, r9, r2, r4)     // Catch:{ Exception -> 0x01bb }
            goto L_0x00fa
        L_0x00f7:
            r9.skipBytes(r3)     // Catch:{ Exception -> 0x01bb }
        L_0x00fa:
            int r1 = r1 - r3
            io.netty.buffer.ByteBuf r8 = r9.readRetainedSlice(r1)     // Catch:{ Exception -> 0x01bb }
            r10.add(r8)     // Catch:{ Exception -> 0x01bb }
            goto L_0x01a3
        L_0x0104:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received UNCOMPRESSED_DATA larger than 65540 bytes"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x010c:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received UNCOMPRESSED_DATA tag before STREAM_IDENTIFIER"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x0114:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01bb }
            r9.<init>()     // Catch:{ Exception -> 0x01bb }
            java.lang.String r10 = "Found reserved unskippable chunk type: 0x"
            r9.append(r10)     // Catch:{ Exception -> 0x01bb }
            java.lang.String r10 = java.lang.Integer.toHexString(r4)     // Catch:{ Exception -> 0x01bb }
            r9.append(r10)     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x01bb }
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x012f:
            boolean r8 = r7.started     // Catch:{ Exception -> 0x01bb }
            if (r8 == 0) goto L_0x0147
            r9.skipBytes(r3)     // Catch:{ Exception -> 0x01bb }
            int r8 = r9.readableBytes()     // Catch:{ Exception -> 0x01bb }
            int r8 = java.lang.Math.min(r1, r8)     // Catch:{ Exception -> 0x01bb }
            r9.skipBytes(r8)     // Catch:{ Exception -> 0x01bb }
            if (r8 == r1) goto L_0x01a3
            int r1 = r1 - r8
            r7.numBytesToSkip = r1     // Catch:{ Exception -> 0x01bb }
            goto L_0x01a3
        L_0x0147:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = "Received RESERVED_SKIPPABLE tag before STREAM_IDENTIFIER"
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x014f:
            r8 = 6
            if (r1 != r8) goto L_0x01a4
            r10 = 10
            if (r2 >= r10) goto L_0x0157
            goto L_0x01a3
        L_0x0157:
            r9.skipBytes(r3)     // Catch:{ Exception -> 0x01bb }
            int r10 = r9.readerIndex()     // Catch:{ Exception -> 0x01bb }
            r9.skipBytes(r8)     // Catch:{ Exception -> 0x01bb }
            int r8 = r10 + 1
            byte r10 = r9.getByte(r10)     // Catch:{ Exception -> 0x01bb }
            r1 = 115(0x73, float:1.61E-43)
            checkByte(r10, r1)     // Catch:{ Exception -> 0x01bb }
            int r10 = r8 + 1
            byte r8 = r9.getByte(r8)     // Catch:{ Exception -> 0x01bb }
            r1 = 78
            checkByte(r8, r1)     // Catch:{ Exception -> 0x01bb }
            int r8 = r10 + 1
            byte r10 = r9.getByte(r10)     // Catch:{ Exception -> 0x01bb }
            r1 = 97
            checkByte(r10, r1)     // Catch:{ Exception -> 0x01bb }
            int r10 = r8 + 1
            byte r8 = r9.getByte(r8)     // Catch:{ Exception -> 0x01bb }
            r1 = 80
            checkByte(r8, r1)     // Catch:{ Exception -> 0x01bb }
            int r8 = r10 + 1
            byte r10 = r9.getByte(r10)     // Catch:{ Exception -> 0x01bb }
            r1 = 112(0x70, float:1.57E-43)
            checkByte(r10, r1)     // Catch:{ Exception -> 0x01bb }
            byte r8 = r9.getByte(r8)     // Catch:{ Exception -> 0x01bb }
            r9 = 89
            checkByte(r8, r9)     // Catch:{ Exception -> 0x01bb }
            r7.started = r0     // Catch:{ Exception -> 0x01bb }
        L_0x01a3:
            return
        L_0x01a4:
            io.netty.handler.codec.compression.DecompressionException r8 = new io.netty.handler.codec.compression.DecompressionException     // Catch:{ Exception -> 0x01bb }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01bb }
            r9.<init>()     // Catch:{ Exception -> 0x01bb }
            java.lang.String r10 = "Unexpected length of stream identifier: "
            r9.append(r10)     // Catch:{ Exception -> 0x01bb }
            r9.append(r1)     // Catch:{ Exception -> 0x01bb }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x01bb }
            r8.<init>((java.lang.String) r9)     // Catch:{ Exception -> 0x01bb }
            throw r8     // Catch:{ Exception -> 0x01bb }
        L_0x01bb:
            r8 = move-exception
            r7.corrupted = r0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.SnappyFrameDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }
}
