package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpHeaderValidationUtil;
import io.netty.handler.codec.http2.HpackUtil;
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import org.xbill.DNS.TTL;

final class HpackDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Http2Exception DECODE_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception INVALID_MAX_DYNAMIC_TABLE_SIZE;
    private static final Http2Exception MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
    private static final byte READ_HEADER_REPRESENTATION = 0;
    private static final byte READ_INDEXED_HEADER = 1;
    private static final byte READ_INDEXED_HEADER_NAME = 2;
    private static final byte READ_LITERAL_HEADER_NAME = 5;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH = 4;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH_PREFIX = 3;
    private static final byte READ_LITERAL_HEADER_VALUE = 8;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH = 7;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH_PREFIX = 6;
    private static final Http2Exception READ_NAME_ILLEGAL_INDEX_VALUE;
    private long encoderMaxDynamicTableSize;
    private final HpackDynamicTable hpackDynamicTable;
    private final HpackHuffmanDecoder huffmanDecoder;
    private long maxDynamicTableSize;
    private boolean maxDynamicTableSizeChangeRequired;
    private long maxHeaderListSize;

    /* renamed from: io.netty.handler.codec.http2.HpackDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                io.netty.handler.codec.http2.HpackUtil$IndexType[] r0 = io.netty.handler.codec.http2.HpackUtil.IndexType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType = r0
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.NEVER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http2.HpackUtil$IndexType r1 = io.netty.handler.codec.http2.HpackUtil.IndexType.INCREMENTAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HpackDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    private enum HeaderType {
        REGULAR_HEADER,
        REQUEST_PSEUDO_HEADER,
        RESPONSE_PSEUDO_HEADER
    }

    private static final class Http2HeadersSink {
        private boolean exceededMaxLength;
        private final Http2Headers headers;
        private long headersLength;
        private final long maxHeaderListSize;
        private HeaderType previousType;
        private final int streamId;
        private final boolean validateHeaders;
        private Http2Exception validationException;

        Http2HeadersSink(int i10, Http2Headers http2Headers, long j10, boolean z10) {
            this.headers = http2Headers;
            this.maxHeaderListSize = j10;
            this.streamId = i10;
            this.validateHeaders = z10;
        }

        /* access modifiers changed from: package-private */
        public void appendToHeaderList(AsciiString asciiString, AsciiString asciiString2) {
            Http2Exception http2Exception;
            long sizeOf = this.headersLength + HpackHeaderField.sizeOf(asciiString, asciiString2);
            this.headersLength = sizeOf;
            boolean z10 = (sizeOf > this.maxHeaderListSize) | this.exceededMaxLength;
            this.exceededMaxLength = z10;
            if (!z10 && this.validationException == null) {
                try {
                    this.headers.add(asciiString, asciiString2);
                    if (this.validateHeaders) {
                        this.previousType = HpackDecoder.validateHeader(this.streamId, asciiString, asciiString2, this.previousType);
                    }
                } catch (IllegalArgumentException e10) {
                    http2Exception = Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, e10, "Validation failed for header '%s': %s", asciiString, e10.getMessage());
                    this.validationException = http2Exception;
                } catch (Http2Exception e11) {
                    http2Exception = Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, e11, e11.getMessage(), new Object[0]);
                    this.validationException = http2Exception;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void finish() throws Http2Exception {
            if (this.exceededMaxLength) {
                Http2CodecUtil.headerListSizeExceeded(this.streamId, this.maxHeaderListSize, true);
                return;
            }
            Http2Exception http2Exception = this.validationException;
            if (http2Exception != null) {
                throw http2Exception;
            }
        }
    }

    static {
        Http2Error http2Error = Http2Error.COMPRESSION_ERROR;
        Http2Exception.ShutdownHint shutdownHint = Http2Exception.ShutdownHint.HARD_SHUTDOWN;
        Class<HpackDecoder> cls = HpackDecoder.class;
        DECODE_ULE_128_DECOMPRESSION_EXCEPTION = Http2Exception.newStatic(http2Error, "HPACK - decompression failure", shutdownHint, cls, "decodeULE128(..)");
        DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION = Http2Exception.newStatic(http2Error, "HPACK - long overflow", shutdownHint, cls, "decodeULE128(..)");
        DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION = Http2Exception.newStatic(http2Error, "HPACK - int overflow", shutdownHint, cls, "decodeULE128ToInt(..)");
        DECODE_ILLEGAL_INDEX_VALUE = Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint, cls, "decode(..)");
        INDEX_HEADER_ILLEGAL_INDEX_VALUE = Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint, cls, "indexHeader(..)");
        READ_NAME_ILLEGAL_INDEX_VALUE = Http2Exception.newStatic(http2Error, "HPACK - illegal index value", shutdownHint, cls, "readName(..)");
        INVALID_MAX_DYNAMIC_TABLE_SIZE = Http2Exception.newStatic(http2Error, "HPACK - invalid max dynamic table size", shutdownHint, cls, "setDynamicTableSize(..)");
        MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED = Http2Exception.newStatic(http2Error, "HPACK - max dynamic table size change required", shutdownHint, cls, "decode(..)");
    }

    HpackDecoder(long j10) {
        this(j10, 4096);
    }

    HpackDecoder(long j10, int i10) {
        this.huffmanDecoder = new HpackHuffmanDecoder();
        this.maxHeaderListSize = ObjectUtil.checkPositive(j10, "maxHeaderListSize");
        long j11 = (long) i10;
        this.encoderMaxDynamicTableSize = j11;
        this.maxDynamicTableSize = j11;
        this.maxDynamicTableSizeChangeRequired = false;
        this.hpackDynamicTable = new HpackDynamicTable(j11);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        insertHeader(r2, r5, r6, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004e, code lost:
        r6 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009b, code lost:
        r8 = r5.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x009f, code lost:
        r6 = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b5, code lost:
        r6 = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void decode(io.netty.buffer.ByteBuf r17, io.netty.handler.codec.http2.HpackDecoder.Http2HeadersSink r18) throws io.netty.handler.codec.http2.Http2Exception {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            io.netty.handler.codec.http2.HpackUtil$IndexType r3 = io.netty.handler.codec.http2.HpackUtil.IndexType.NONE
            r4 = 0
            r5 = 0
            r6 = r4
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
        L_0x000f:
            boolean r11 = r17.isReadable()
            if (r11 == 0) goto L_0x0126
            r12 = 5
            r13 = 1
            r14 = 128(0x80, float:1.794E-43)
            r15 = 6
            r11 = 127(0x7f, float:1.78E-43)
            switch(r6) {
                case 0: goto L_0x00b8;
                case 1: goto L_0x00a2;
                case 2: goto L_0x0093;
                case 3: goto L_0x007f;
                case 4: goto L_0x0079;
                case 5: goto L_0x0069;
                case 6: goto L_0x0051;
                case 7: goto L_0x004a;
                case 8: goto L_0x0036;
                default: goto L_0x001f;
            }
        L_0x001f:
            java.lang.Error r1 = new java.lang.Error
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "should not reach here state: "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0036:
            int r6 = r17.readableBytes()
            if (r6 < r9) goto L_0x0045
            io.netty.util.AsciiString r6 = r0.readStringLiteral(r1, r9, r10)
        L_0x0040:
            r0.insertHeader(r2, r5, r6, r3)
            goto L_0x00b5
        L_0x0045:
            java.lang.IllegalArgumentException r1 = notEnoughDataException(r17)
            throw r1
        L_0x004a:
            int r9 = decodeULE128((io.netty.buffer.ByteBuf) r1, (int) r7)
        L_0x004e:
            r6 = 8
            goto L_0x000f
        L_0x0051:
            byte r6 = r17.readByte()
            r7 = r6 & 128(0x80, float:1.794E-43)
            if (r7 != r14) goto L_0x005b
            r10 = r13
            goto L_0x005c
        L_0x005b:
            r10 = r4
        L_0x005c:
            r7 = r6 & 127(0x7f, float:1.78E-43)
            if (r7 == 0) goto L_0x0066
            if (r7 == r11) goto L_0x0064
            r9 = r7
            goto L_0x004e
        L_0x0064:
            r6 = 7
            goto L_0x000f
        L_0x0066:
            io.netty.util.AsciiString r6 = io.netty.util.AsciiString.EMPTY_STRING
            goto L_0x0040
        L_0x0069:
            int r5 = r17.readableBytes()
            if (r5 < r8) goto L_0x0074
            io.netty.util.AsciiString r5 = r0.readStringLiteral(r1, r8, r10)
            goto L_0x009f
        L_0x0074:
            java.lang.IllegalArgumentException r1 = notEnoughDataException(r17)
            throw r1
        L_0x0079:
            int r8 = decodeULE128((io.netty.buffer.ByteBuf) r1, (int) r7)
        L_0x007d:
            r6 = r12
            goto L_0x000f
        L_0x007f:
            byte r6 = r17.readByte()
            r7 = r6 & 128(0x80, float:1.794E-43)
            if (r7 != r14) goto L_0x0089
            r10 = r13
            goto L_0x008a
        L_0x0089:
            r10 = r4
        L_0x008a:
            r7 = r6 & 127(0x7f, float:1.78E-43)
            if (r7 != r11) goto L_0x0091
            r6 = 4
            goto L_0x000f
        L_0x0091:
            r8 = r7
            goto L_0x007d
        L_0x0093:
            int r5 = decodeULE128((io.netty.buffer.ByteBuf) r1, (int) r7)
            io.netty.util.AsciiString r5 = r0.readName(r5)
        L_0x009b:
            int r8 = r5.length()
        L_0x009f:
            r6 = r15
            goto L_0x000f
        L_0x00a2:
            int r6 = decodeULE128((io.netty.buffer.ByteBuf) r1, (int) r7)
            io.netty.handler.codec.http2.HpackHeaderField r6 = r0.getIndexedHeader(r6)
            java.lang.CharSequence r11 = r6.name
            io.netty.util.AsciiString r11 = (io.netty.util.AsciiString) r11
            java.lang.CharSequence r6 = r6.value
            io.netty.util.AsciiString r6 = (io.netty.util.AsciiString) r6
            r2.appendToHeaderList(r11, r6)
        L_0x00b5:
            r6 = r4
            goto L_0x000f
        L_0x00b8:
            byte r7 = r17.readByte()
            boolean r12 = r0.maxDynamicTableSizeChangeRequired
            r14 = 32
            if (r12 == 0) goto L_0x00ca
            r12 = r7 & 224(0xe0, float:3.14E-43)
            if (r12 != r14) goto L_0x00c7
            goto L_0x00ca
        L_0x00c7:
            io.netty.handler.codec.http2.Http2Exception r1 = MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED
            throw r1
        L_0x00ca:
            if (r7 >= 0) goto L_0x00e9
            r7 = r7 & 127(0x7f, float:1.78E-43)
            if (r7 == 0) goto L_0x00e6
            if (r7 == r11) goto L_0x00e3
            io.netty.handler.codec.http2.HpackHeaderField r11 = r0.getIndexedHeader(r7)
            java.lang.CharSequence r12 = r11.name
            io.netty.util.AsciiString r12 = (io.netty.util.AsciiString) r12
            java.lang.CharSequence r11 = r11.value
            io.netty.util.AsciiString r11 = (io.netty.util.AsciiString) r11
            r2.appendToHeaderList(r12, r11)
            goto L_0x000f
        L_0x00e3:
            r6 = r13
            goto L_0x000f
        L_0x00e6:
            io.netty.handler.codec.http2.Http2Exception r1 = DECODE_ILLEGAL_INDEX_VALUE
            throw r1
        L_0x00e9:
            r3 = r7 & 64
            r6 = 2
            r11 = 3
            r12 = 64
            if (r3 != r12) goto L_0x0103
            io.netty.handler.codec.http2.HpackUtil$IndexType r3 = io.netty.handler.codec.http2.HpackUtil.IndexType.INCREMENTAL
            r7 = r7 & 63
            if (r7 == 0) goto L_0x0100
            r11 = 63
            if (r7 == r11) goto L_0x000f
        L_0x00fb:
            io.netty.util.AsciiString r5 = r0.readName(r7)
            goto L_0x009b
        L_0x0100:
            r6 = r11
            goto L_0x000f
        L_0x0103:
            r3 = r7 & 32
            if (r3 == r14) goto L_0x011b
            r3 = r7 & 16
            r12 = 16
            if (r3 != r12) goto L_0x0110
            io.netty.handler.codec.http2.HpackUtil$IndexType r3 = io.netty.handler.codec.http2.HpackUtil.IndexType.NEVER
            goto L_0x0112
        L_0x0110:
            io.netty.handler.codec.http2.HpackUtil$IndexType r3 = io.netty.handler.codec.http2.HpackUtil.IndexType.NONE
        L_0x0112:
            r7 = r7 & 15
            if (r7 == 0) goto L_0x0100
            r11 = 15
            if (r7 == r11) goto L_0x000f
            goto L_0x00fb
        L_0x011b:
            io.netty.handler.codec.http2.Http2Error r1 = io.netty.handler.codec.http2.Http2Error.COMPRESSION_ERROR
            java.lang.String r2 = "Dynamic table size update must happen at the beginning of the header block"
            java.lang.Object[] r3 = new java.lang.Object[r4]
            io.netty.handler.codec.http2.Http2Exception r1 = io.netty.handler.codec.http2.Http2Exception.connectionError(r1, r2, r3)
            throw r1
        L_0x0126:
            if (r6 != 0) goto L_0x0129
            return
        L_0x0129:
            io.netty.handler.codec.http2.Http2Error r1 = io.netty.handler.codec.http2.Http2Error.COMPRESSION_ERROR
            java.lang.String r2 = "Incomplete header block fragment."
            java.lang.Object[] r3 = new java.lang.Object[r4]
            io.netty.handler.codec.http2.Http2Exception r1 = io.netty.handler.codec.http2.Http2Exception.connectionError(r1, r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.HpackDecoder.decode(io.netty.buffer.ByteBuf, io.netty.handler.codec.http2.HpackDecoder$Http2HeadersSink):void");
    }

    private void decodeDynamicTableSizeUpdates(ByteBuf byteBuf) throws Http2Exception {
        while (byteBuf.isReadable()) {
            byte b10 = byteBuf.getByte(byteBuf.readerIndex());
            if ((b10 & 32) == 32 && (b10 & 192) == 0) {
                byteBuf.readByte();
                byte b11 = b10 & 31;
                setDynamicTableSize(b11 == 31 ? decodeULE128(byteBuf, (long) b11) : (long) b11);
            } else {
                return;
            }
        }
    }

    static int decodeULE128(ByteBuf byteBuf, int i10) throws Http2Exception {
        int readerIndex = byteBuf.readerIndex();
        long decodeULE128 = decodeULE128(byteBuf, (long) i10);
        if (decodeULE128 <= TTL.MAX_VALUE) {
            return (int) decodeULE128;
        }
        byteBuf.readerIndex(readerIndex);
        throw DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    }

    static long decodeULE128(ByteBuf byteBuf, long j10) throws Http2Exception {
        int i10 = 0;
        boolean z10 = j10 == 0;
        int writerIndex = byteBuf.writerIndex();
        int readerIndex = byteBuf.readerIndex();
        while (readerIndex < writerIndex) {
            byte b10 = byteBuf.getByte(readerIndex);
            if (i10 == 56 && ((b10 & 128) != 0 || (b10 == Byte.MAX_VALUE && !z10))) {
                throw DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
            } else if ((b10 & 128) == 0) {
                byteBuf.readerIndex(readerIndex + 1);
                return j10 + ((((long) b10) & 127) << i10);
            } else {
                j10 += (((long) b10) & 127) << i10;
                readerIndex++;
                i10 += 7;
            }
        }
        throw DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    }

    private HpackHeaderField getIndexedHeader(int i10) throws Http2Exception {
        int i11 = HpackStaticTable.length;
        if (i10 <= i11) {
            return HpackStaticTable.getEntry(i10);
        }
        if (i10 - i11 <= this.hpackDynamicTable.length()) {
            return this.hpackDynamicTable.getEntry(i10 - i11);
        }
        throw INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    }

    private void insertHeader(Http2HeadersSink http2HeadersSink, AsciiString asciiString, AsciiString asciiString2, HpackUtil.IndexType indexType) {
        http2HeadersSink.appendToHeaderList(asciiString, asciiString2);
        int i10 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[indexType.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                this.hpackDynamicTable.add(new HpackHeaderField(asciiString, asciiString2));
                return;
            }
            throw new Error("should not reach here");
        }
    }

    private static IllegalArgumentException notEnoughDataException(ByteBuf byteBuf) {
        return new IllegalArgumentException("decode only works with an entire header block! " + byteBuf);
    }

    private AsciiString readName(int i10) throws Http2Exception {
        HpackHeaderField entry;
        int i11 = HpackStaticTable.length;
        if (i10 <= i11) {
            entry = HpackStaticTable.getEntry(i10);
        } else if (i10 - i11 <= this.hpackDynamicTable.length()) {
            entry = this.hpackDynamicTable.getEntry(i10 - i11);
        } else {
            throw READ_NAME_ILLEGAL_INDEX_VALUE;
        }
        return (AsciiString) entry.name;
    }

    private AsciiString readStringLiteral(ByteBuf byteBuf, int i10, boolean z10) throws Http2Exception {
        if (z10) {
            return this.huffmanDecoder.decode(byteBuf, i10);
        }
        byte[] bArr = new byte[i10];
        byteBuf.readBytes(bArr);
        return new AsciiString(bArr, false);
    }

    private void setDynamicTableSize(long j10) throws Http2Exception {
        if (j10 <= this.maxDynamicTableSize) {
            this.encoderMaxDynamicTableSize = j10;
            this.maxDynamicTableSizeChangeRequired = false;
            this.hpackDynamicTable.setCapacity(j10);
            return;
        }
        throw INVALID_MAX_DYNAMIC_TABLE_SIZE;
    }

    /* access modifiers changed from: private */
    public static HeaderType validateHeader(int i10, AsciiString asciiString, CharSequence charSequence, HeaderType headerType) throws Http2Exception {
        if (Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(asciiString)) {
            if (headerType != HeaderType.REGULAR_HEADER) {
                HeaderType headerType2 = Http2Headers.PseudoHeaderName.getPseudoHeader(asciiString).isRequestOnly() ? HeaderType.REQUEST_PSEUDO_HEADER : HeaderType.RESPONSE_PSEUDO_HEADER;
                if (headerType == null || headerType2 == headerType) {
                    return headerType2;
                }
                throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Mix of request and response pseudo-headers.", new Object[0]);
            }
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Pseudo-header field '%s' found after regular header.", asciiString);
        } else if (HttpHeaderValidationUtil.isConnectionHeader(asciiString, true)) {
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Illegal connection-specific header '%s' encountered.", asciiString);
        } else if (!HttpHeaderValidationUtil.isTeNotTrailers(asciiString, charSequence)) {
            return HeaderType.REGULAR_HEADER;
        } else {
            throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Illegal value specified for the 'TE' header (only 'trailers' is allowed).", new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    public void decode(int i10, ByteBuf byteBuf, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        Http2HeadersSink http2HeadersSink = new Http2HeadersSink(i10, http2Headers, this.maxHeaderListSize, z10);
        decodeDynamicTableSizeUpdates(byteBuf);
        decode(byteBuf, http2HeadersSink);
        http2HeadersSink.finish();
    }

    /* access modifiers changed from: package-private */
    public HpackHeaderField getHeaderField(int i10) {
        return this.hpackDynamicTable.getEntry(i10 + 1);
    }

    /* access modifiers changed from: package-private */
    public long getMaxHeaderListSize() {
        return this.maxHeaderListSize;
    }

    /* access modifiers changed from: package-private */
    public long getMaxHeaderTableSize() {
        return this.hpackDynamicTable.capacity();
    }

    /* access modifiers changed from: package-private */
    public int length() {
        return this.hpackDynamicTable.length();
    }

    /* access modifiers changed from: package-private */
    public void setMaxHeaderListSize(long j10) throws Http2Exception {
        if (j10 < 0 || j10 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j10));
        }
        this.maxHeaderListSize = j10;
    }

    /* access modifiers changed from: package-private */
    public void setMaxHeaderTableSize(long j10) throws Http2Exception {
        if (j10 < 0 || j10 > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j10));
        }
        this.maxDynamicTableSize = j10;
        if (j10 < this.encoderMaxDynamicTableSize) {
            this.maxDynamicTableSizeChangeRequired = true;
            this.hpackDynamicTable.setCapacity(j10);
        }
    }

    /* access modifiers changed from: package-private */
    public long size() {
        return this.hpackDynamicTable.size();
    }
}
