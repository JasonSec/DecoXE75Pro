package io.netty.handler.codec.spdy;

import androidx.constraintlayout.core.motion.utils.v;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;

public class SpdyHeaderBlockRawDecoder extends SpdyHeaderBlockDecoder {
    private static final int LENGTH_FIELD_SIZE = 4;
    private ByteBuf cumulation;
    private int headerSize;
    private int length;
    private final int maxHeaderSize;
    private String name;
    private int numHeaders;
    private State state = State.READ_NUM_HEADERS;

    /* renamed from: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State[] r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State = r0
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NUM_HEADERS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NAME     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.SKIP_NAME     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_VALUE_LENGTH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x0049 }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_VALUE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x0054 }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.SKIP_VALUE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x0060 }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State     // Catch:{ NoSuchFieldError -> 0x006c }
                io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.ERROR     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    private enum State {
        READ_NUM_HEADERS,
        READ_NAME_LENGTH,
        READ_NAME,
        SKIP_NAME,
        READ_VALUE_LENGTH,
        READ_VALUE,
        SKIP_VALUE,
        END_HEADER_BLOCK,
        ERROR
    }

    public SpdyHeaderBlockRawDecoder(SpdyVersion spdyVersion, int i10) {
        ObjectUtil.checkNotNull(spdyVersion, "spdyVersion");
        this.maxHeaderSize = i10;
    }

    private static int readLengthField(ByteBuf byteBuf) {
        int signedInt = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex());
        byteBuf.skipBytes(4);
        return signedInt;
    }

    private void releaseBuffer() {
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf != null) {
            byteBuf.release();
            this.cumulation = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void decode(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        ObjectUtil.checkNotNull(byteBuf, "headerBlock");
        ObjectUtil.checkNotNull(spdyHeadersFrame, v.a.L);
        ByteBuf byteBuf2 = this.cumulation;
        if (byteBuf2 == null) {
            decodeHeaderBlock(byteBuf, spdyHeadersFrame);
            if (byteBuf.isReadable()) {
                ByteBuf buffer = byteBufAllocator.buffer(byteBuf.readableBytes());
                this.cumulation = buffer;
                buffer.writeBytes(byteBuf);
                return;
            }
            return;
        }
        byteBuf2.writeBytes(byteBuf);
        decodeHeaderBlock(this.cumulation, spdyHeadersFrame);
        if (this.cumulation.isReadable()) {
            this.cumulation.discardReadBytes();
        } else {
            releaseBuffer();
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0049, code lost:
        if (r0 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004b, code lost:
        r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ab, code lost:
        if (r0 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00da, code lost:
        if (r0 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x010c, code lost:
        r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_VALUE_LENGTH;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010e, code lost:
        r8.state = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0131, code lost:
        if (r10.headers().contains(r8.name) != false) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x015d, code lost:
        r8.state = r0;
        r10.setTruncated();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0175, code lost:
        if (r0 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        r8.state = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.ERROR;
        r10.setInvalid();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decodeHeaderBlock(io.netty.buffer.ByteBuf r9, io.netty.handler.codec.spdy.SpdyHeadersFrame r10) throws java.lang.Exception {
        /*
            r8 = this;
        L_0x0000:
            boolean r0 = r9.isReadable()
            if (r0 == 0) goto L_0x0179
            int[] r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = r8.state
            int r1 = r1.ordinal()
            r0 = r0[r1]
            java.lang.String r1 = "UTF-8"
            r2 = 0
            r3 = 4
            switch(r0) {
                case 1: goto L_0x0164;
                case 2: goto L_0x0135;
                case 3: goto L_0x0112;
                case 4: goto L_0x00f8;
                case 5: goto L_0x00ae;
                case 6: goto L_0x0053;
                case 7: goto L_0x002f;
                case 8: goto L_0x0027;
                case 9: goto L_0x001f;
                default: goto L_0x0017;
            }
        L_0x0017:
            java.lang.Error r9 = new java.lang.Error
            java.lang.String r10 = "Shouldn't reach here."
            r9.<init>(r10)
            throw r9
        L_0x001f:
            int r10 = r9.readableBytes()
            r9.skipBytes(r10)
            return
        L_0x0027:
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.ERROR
            r8.state = r0
            r10.setInvalid()
            goto L_0x0000
        L_0x002f:
            int r0 = r9.readableBytes()
            int r1 = r8.length
            int r0 = java.lang.Math.min(r0, r1)
            r9.skipBytes(r0)
            int r1 = r8.length
            int r1 = r1 - r0
            r8.length = r1
            if (r1 != 0) goto L_0x0000
            int r0 = r8.numHeaders
            int r0 = r0 + -1
            r8.numHeaders = r0
            if (r0 != 0) goto L_0x004f
        L_0x004b:
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.END_HEADER_BLOCK
            goto L_0x010e
        L_0x004f:
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NAME_LENGTH
            goto L_0x010e
        L_0x0053:
            int r0 = r9.readableBytes()
            int r3 = r8.length
            if (r0 >= r3) goto L_0x005c
            return
        L_0x005c:
            byte[] r0 = new byte[r3]
            r9.readBytes((byte[]) r0)
            r4 = 0
            byte r5 = r0[r4]
            if (r5 != 0) goto L_0x0067
            goto L_0x0027
        L_0x0067:
            r5 = r4
        L_0x0068:
            int r6 = r8.length
            if (r4 >= r6) goto L_0x009b
        L_0x006c:
            if (r4 >= r3) goto L_0x0075
            byte r6 = r0[r4]
            if (r6 == 0) goto L_0x0075
            int r4 = r4 + 1
            goto L_0x006c
        L_0x0075:
            if (r4 >= r3) goto L_0x0087
            int r6 = r4 + 1
            if (r6 == r3) goto L_0x007f
            byte r6 = r0[r6]
            if (r6 != 0) goto L_0x0087
        L_0x007f:
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.ERROR
            r8.state = r0
            r10.setInvalid()
            goto L_0x009b
        L_0x0087:
            java.lang.String r6 = new java.lang.String
            int r7 = r4 - r5
            r6.<init>(r0, r5, r7, r1)
            io.netty.handler.codec.spdy.SpdyHeaders r5 = r10.headers()     // Catch:{ IllegalArgumentException -> 0x007f }
            java.lang.String r7 = r8.name     // Catch:{ IllegalArgumentException -> 0x007f }
            r5.add(r7, r6)     // Catch:{ IllegalArgumentException -> 0x007f }
            int r5 = r4 + 1
            r4 = r5
            goto L_0x0068
        L_0x009b:
            r8.name = r2
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = r8.state
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r1 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.ERROR
            if (r0 != r1) goto L_0x00a5
            goto L_0x0000
        L_0x00a5:
            int r0 = r8.numHeaders
            int r0 = r0 + -1
            r8.numHeaders = r0
            if (r0 != 0) goto L_0x004f
            goto L_0x004b
        L_0x00ae:
            int r0 = r9.readableBytes()
            if (r0 >= r3) goto L_0x00b5
            return
        L_0x00b5:
            int r0 = readLengthField(r9)
            r8.length = r0
            if (r0 >= 0) goto L_0x00bf
            goto L_0x0027
        L_0x00bf:
            if (r0 != 0) goto L_0x00de
            boolean r0 = r10.isTruncated()
            if (r0 != 0) goto L_0x00d2
            io.netty.handler.codec.spdy.SpdyHeaders r0 = r10.headers()
            java.lang.String r1 = r8.name
            java.lang.String r3 = ""
            r0.add(r1, r3)
        L_0x00d2:
            r8.name = r2
            int r0 = r8.numHeaders
            int r0 = r0 + -1
            r8.numHeaders = r0
            if (r0 != 0) goto L_0x004f
            goto L_0x004b
        L_0x00de:
            int r1 = r8.maxHeaderSize
            if (r0 > r1) goto L_0x00ef
            int r3 = r8.headerSize
            int r4 = r1 - r0
            if (r3 <= r4) goto L_0x00e9
            goto L_0x00ef
        L_0x00e9:
            int r3 = r3 + r0
            r8.headerSize = r3
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_VALUE
            goto L_0x010e
        L_0x00ef:
            int r1 = r1 + 1
            r8.headerSize = r1
            r8.name = r2
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.SKIP_VALUE
            goto L_0x015d
        L_0x00f8:
            int r0 = r9.readableBytes()
            int r1 = r8.length
            int r0 = java.lang.Math.min(r0, r1)
            r9.skipBytes(r0)
            int r1 = r8.length
            int r1 = r1 - r0
            r8.length = r1
            if (r1 != 0) goto L_0x0000
        L_0x010c:
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_VALUE_LENGTH
        L_0x010e:
            r8.state = r0
            goto L_0x0000
        L_0x0112:
            int r0 = r9.readableBytes()
            int r2 = r8.length
            if (r0 >= r2) goto L_0x011b
            return
        L_0x011b:
            byte[] r0 = new byte[r2]
            r9.readBytes((byte[]) r0)
            java.lang.String r2 = new java.lang.String
            r2.<init>(r0, r1)
            r8.name = r2
            io.netty.handler.codec.spdy.SpdyHeaders r0 = r10.headers()
            java.lang.String r1 = r8.name
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x010c
            goto L_0x0027
        L_0x0135:
            int r0 = r9.readableBytes()
            if (r0 >= r3) goto L_0x013c
            return
        L_0x013c:
            int r0 = readLengthField(r9)
            r8.length = r0
            if (r0 > 0) goto L_0x0146
            goto L_0x0027
        L_0x0146:
            int r1 = r8.maxHeaderSize
            if (r0 > r1) goto L_0x0157
            int r2 = r8.headerSize
            int r3 = r1 - r0
            if (r2 <= r3) goto L_0x0151
            goto L_0x0157
        L_0x0151:
            int r2 = r2 + r0
            r8.headerSize = r2
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.READ_NAME
            goto L_0x010e
        L_0x0157:
            int r1 = r1 + 1
            r8.headerSize = r1
            io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State r0 = io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.State.SKIP_NAME
        L_0x015d:
            r8.state = r0
            r10.setTruncated()
            goto L_0x0000
        L_0x0164:
            int r0 = r9.readableBytes()
            if (r0 >= r3) goto L_0x016b
            return
        L_0x016b:
            int r0 = readLengthField(r9)
            r8.numHeaders = r0
            if (r0 >= 0) goto L_0x0175
            goto L_0x0027
        L_0x0175:
            if (r0 != 0) goto L_0x004f
            goto L_0x004b
        L_0x0179:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.decodeHeaderBlock(io.netty.buffer.ByteBuf, io.netty.handler.codec.spdy.SpdyHeadersFrame):void");
    }

    /* access modifiers changed from: package-private */
    public void end() {
        releaseBuffer();
    }

    /* access modifiers changed from: package-private */
    public void endHeaderBlock(SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        if (this.state != State.END_HEADER_BLOCK) {
            spdyHeadersFrame.setInvalid();
        }
        releaseBuffer();
        this.headerSize = 0;
        this.name = null;
        this.state = State.READ_NUM_HEADERS;
    }
}
