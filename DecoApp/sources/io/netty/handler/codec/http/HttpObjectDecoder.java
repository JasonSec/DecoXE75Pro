package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class HttpObjectDecoder extends ByteToMessageDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean DEFAULT_ALLOW_DUPLICATE_CONTENT_LENGTHS = false;
    public static final boolean DEFAULT_ALLOW_PARTIAL_CHUNKS = true;
    public static final boolean DEFAULT_CHUNKED_SUPPORTED = true;
    public static final int DEFAULT_INITIAL_BUFFER_SIZE = 128;
    public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
    public static final int DEFAULT_MAX_HEADER_SIZE = 8192;
    public static final int DEFAULT_MAX_INITIAL_LINE_LENGTH = 4096;
    public static final boolean DEFAULT_VALIDATE_HEADERS = true;
    /* access modifiers changed from: private */
    public static final boolean[] ISO_CONTROL_OR_WHITESPACE = new boolean[256];
    private static final boolean[] LATIN_WHITESPACE = new boolean[256];
    /* access modifiers changed from: private */
    public static final ByteProcessor SKIP_CONTROL_CHARS_BYTES = new ByteProcessor() {
        public boolean process(byte b10) {
            return HttpObjectDecoder.ISO_CONTROL_OR_WHITESPACE[b10 + 128];
        }
    };
    private static final boolean[] SP_LENIENT_BYTES;
    private final boolean allowDuplicateContentLengths;
    private final boolean allowPartialChunks;
    private long chunkSize;
    private boolean chunked;
    private final boolean chunkedSupported;
    private long contentLength;
    /* access modifiers changed from: private */
    public State currentState;
    private final HeaderParser headerParser;
    protected final HttpHeadersFactory headersFactory;
    private boolean isSwitchingToNonHttp1Protocol;
    private final LineParser lineParser;
    private final int maxChunkSize;
    private HttpMessage message;
    private AsciiString name;
    private final ByteBuf parserScratchBuffer;
    private final AtomicBoolean resetRequested;
    private LastHttpContent trailer;
    protected final HttpHeadersFactory trailersFactory;
    @Deprecated
    protected final boolean validateHeaders;
    private String value;

    /* renamed from: io.netty.handler.codec.http.HttpObjectDecoder$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.http.HttpObjectDecoder$State[] r0 = io.netty.handler.codec.http.HttpObjectDecoder.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State = r0
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.SKIP_CONTROL_CHARS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_SIZE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_INITIAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_HEADER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_VARIABLE_LENGTH_CONTENT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0049 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_FIXED_LENGTH_CONTENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0054 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNKED_CONTENT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0060 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_DELIMITER     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x006c }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_FOOTER     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0078 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.BAD_MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State     // Catch:{ NoSuchFieldError -> 0x0084 }
                io.netty.handler.codec.http.HttpObjectDecoder$State r1 = io.netty.handler.codec.http.HttpObjectDecoder.State.UPGRADED     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpObjectDecoder.AnonymousClass2.<clinit>():void");
        }
    }

    private static class HeaderParser {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        protected final int maxLength;
        protected final ByteBuf seq;
        int size;

        HeaderParser(ByteBuf byteBuf, int i10) {
            this.seq = byteBuf;
            this.maxLength = i10;
        }

        /* access modifiers changed from: protected */
        public TooLongFrameException newException(int i10) {
            return new TooLongHttpHeaderException("HTTP header is larger than " + i10 + " bytes.");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0036, code lost:
            if (r8.getByte(r0) == 13) goto L_0x003a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public io.netty.buffer.ByteBuf parse(io.netty.buffer.ByteBuf r8) {
            /*
                r7 = this;
                int r0 = r8.readableBytes()
                int r1 = r8.readerIndex()
                int r2 = r7.maxLength
                int r3 = r7.size
                int r2 = r2 - r3
                long r3 = (long) r2
                r5 = 2
                long r3 = r3 + r5
                long r5 = (long) r0
                long r3 = java.lang.Math.min(r3, r5)
                int r3 = (int) r3
                int r3 = r3 + r1
                r4 = 10
                int r3 = r8.indexOf(r1, r3, r4)
                r4 = -1
                if (r3 != r4) goto L_0x002c
                if (r0 > r2) goto L_0x0025
                r8 = 0
                return r8
            L_0x0025:
                int r8 = r7.maxLength
                io.netty.handler.codec.TooLongFrameException r8 = r7.newException(r8)
                throw r8
            L_0x002c:
                if (r3 <= r1) goto L_0x0039
                int r0 = r3 + -1
                byte r2 = r8.getByte(r0)
                r4 = 13
                if (r2 != r4) goto L_0x0039
                goto L_0x003a
            L_0x0039:
                r0 = r3
            L_0x003a:
                int r0 = r0 - r1
                if (r0 != 0) goto L_0x004a
                io.netty.buffer.ByteBuf r0 = r7.seq
                r0.clear()
            L_0x0042:
                int r3 = r3 + 1
                r8.readerIndex(r3)
                io.netty.buffer.ByteBuf r8 = r7.seq
                return r8
            L_0x004a:
                int r2 = r7.size
                int r2 = r2 + r0
                int r4 = r7.maxLength
                if (r2 > r4) goto L_0x005e
                r7.size = r2
                io.netty.buffer.ByteBuf r2 = r7.seq
                r2.clear()
                io.netty.buffer.ByteBuf r2 = r7.seq
                r2.writeBytes((io.netty.buffer.ByteBuf) r8, (int) r1, (int) r0)
                goto L_0x0042
            L_0x005e:
                io.netty.handler.codec.TooLongFrameException r8 = r7.newException(r4)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpObjectDecoder.HeaderParser.parse(io.netty.buffer.ByteBuf):io.netty.buffer.ByteBuf");
        }

        public void reset() {
            this.size = 0;
        }
    }

    private final class LineParser extends HeaderParser {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        LineParser(ByteBuf byteBuf, int i10) {
            super(byteBuf, i10);
        }

        private boolean skipControlChars(ByteBuf byteBuf, int i10, int i11) {
            int min = Math.min(this.maxLength, i10);
            int forEachByte = byteBuf.forEachByte(i11, min, HttpObjectDecoder.SKIP_CONTROL_CHARS_BYTES);
            if (forEachByte == -1) {
                byteBuf.skipBytes(min);
                int i12 = this.maxLength;
                if (i10 <= i12) {
                    return true;
                }
                throw newException(i12);
            }
            byteBuf.readerIndex(forEachByte);
            State unused = HttpObjectDecoder.this.currentState = State.READ_INITIAL;
            return false;
        }

        /* access modifiers changed from: protected */
        public TooLongFrameException newException(int i10) {
            return new TooLongHttpLineException("An HTTP line is larger than " + i10 + " bytes.");
        }

        public ByteBuf parse(ByteBuf byteBuf) {
            reset();
            int readableBytes = byteBuf.readableBytes();
            if (readableBytes == 0) {
                return null;
            }
            int readerIndex = byteBuf.readerIndex();
            if (HttpObjectDecoder.this.currentState != State.SKIP_CONTROL_CHARS || !skipControlChars(byteBuf, readableBytes, readerIndex)) {
                return super.parse(byteBuf);
            }
            return null;
        }
    }

    private enum State {
        SKIP_CONTROL_CHARS,
        READ_INITIAL,
        READ_HEADER,
        READ_VARIABLE_LENGTH_CONTENT,
        READ_FIXED_LENGTH_CONTENT,
        READ_CHUNK_SIZE,
        READ_CHUNKED_CONTENT,
        READ_CHUNK_DELIMITER,
        READ_CHUNK_FOOTER,
        BAD_MESSAGE,
        UPGRADED
    }

    static {
        boolean[] zArr = new boolean[256];
        SP_LENIENT_BYTES = zArr;
        zArr[160] = true;
        zArr[137] = true;
        zArr[139] = true;
        zArr[140] = true;
        zArr[141] = true;
        for (byte b10 = Byte.MIN_VALUE; b10 < Byte.MAX_VALUE; b10 = (byte) (b10 + 1)) {
            LATIN_WHITESPACE[b10 + 128] = Character.isWhitespace(b10);
        }
        for (byte b11 = Byte.MIN_VALUE; b11 < Byte.MAX_VALUE; b11 = (byte) (b11 + 1)) {
            ISO_CONTROL_OR_WHITESPACE[b11 + 128] = Character.isISOControl(b11) || isWhitespace(b11);
        }
    }

    protected HttpObjectDecoder() {
        this(new HttpDecoderConfig());
    }

    @Deprecated
    protected HttpObjectDecoder(int i10, int i11, int i12, boolean z10) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setChunkedSupported(z10));
    }

    @Deprecated
    protected HttpObjectDecoder(int i10, int i11, int i12, boolean z10, boolean z11) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setChunkedSupported(z10).setValidateHeaders(z11));
    }

    @Deprecated
    protected HttpObjectDecoder(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setChunkedSupported(z10).setValidateHeaders(z11).setInitialBufferSize(i13));
    }

    @Deprecated
    protected HttpObjectDecoder(int i10, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setChunkedSupported(z10).setValidateHeaders(z11).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z12));
    }

    @Deprecated
    protected HttpObjectDecoder(int i10, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12, boolean z13) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setChunkedSupported(z10).setValidateHeaders(z11).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z12).setAllowPartialChunks(z13));
    }

    protected HttpObjectDecoder(HttpDecoderConfig httpDecoderConfig) {
        this.contentLength = Long.MIN_VALUE;
        this.resetRequested = new AtomicBoolean();
        this.currentState = State.SKIP_CONTROL_CHARS;
        ObjectUtil.checkNotNull(httpDecoderConfig, "config");
        ByteBuf buffer = Unpooled.buffer(httpDecoderConfig.getInitialBufferSize());
        this.parserScratchBuffer = buffer;
        this.lineParser = new LineParser(buffer, httpDecoderConfig.getMaxInitialLineLength());
        this.headerParser = new HeaderParser(buffer, httpDecoderConfig.getMaxHeaderSize());
        this.maxChunkSize = httpDecoderConfig.getMaxChunkSize();
        this.chunkedSupported = httpDecoderConfig.isChunkedSupported();
        HttpHeadersFactory headersFactory2 = httpDecoderConfig.getHeadersFactory();
        this.headersFactory = headersFactory2;
        this.trailersFactory = httpDecoderConfig.getTrailersFactory();
        this.validateHeaders = isValidating(headersFactory2);
        this.allowDuplicateContentLengths = httpDecoderConfig.isAllowDuplicateContentLengths();
        this.allowPartialChunks = httpDecoderConfig.isAllowPartialChunks();
    }

    private void addCurrentMessage(List<Object> list) {
        HttpMessage httpMessage = this.message;
        this.message = null;
        list.add(httpMessage);
    }

    private static int findEndOfString(byte[] bArr, int i10, int i11) {
        for (int i12 = i11 - 1; i12 > i10; i12--) {
            if (!isWhitespace(bArr[i12])) {
                return i12 + 1;
            }
        }
        return 0;
    }

    private static int findNonSPLenient(byte[] bArr, int i10, int i11) {
        while (i10 < i11) {
            byte b10 = bArr[i10];
            if (isSPLenient(b10)) {
                i10++;
            } else if (!isWhitespace(b10)) {
                return i10;
            } else {
                throw new IllegalArgumentException("Invalid separator");
            }
        }
        return i11;
    }

    private static int findNonWhitespace(byte[] bArr, int i10, int i11) {
        while (i10 < i11) {
            byte b10 = bArr[i10];
            if (!isWhitespace(b10)) {
                return i10;
            }
            if (isOWS(b10)) {
                i10++;
            } else {
                throw new IllegalArgumentException("Invalid separator, only a single space or horizontal tab allowed, but received a '" + b10 + "' (0x" + Integer.toHexString(b10) + ")");
            }
        }
        return i11;
    }

    private static int findSPLenient(byte[] bArr, int i10, int i11) {
        while (i10 < i11) {
            if (isSPLenient(bArr[i10])) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    private static int getChunkSize(byte[] bArr, int i10, int i11) {
        int skipWhiteSpaces = skipWhiteSpaces(bArr, i10, i11);
        if (skipWhiteSpaces != i11) {
            int i12 = i10 + skipWhiteSpaces;
            int i13 = i11 - skipWhiteSpaces;
            int i14 = 0;
            int i15 = 0;
            while (i14 < i13) {
                int i16 = i12 + i14;
                int decodeHexNibble = StringUtil.decodeHexNibble(bArr[i16]);
                if (decodeHexNibble == -1) {
                    byte b10 = bArr[i16];
                    if (b10 != 59 && !isControlOrWhitespaceAsciiChar(b10)) {
                        throw new NumberFormatException("Invalid character in chunk size");
                    } else if (i14 != 0) {
                        return i15;
                    } else {
                        throw new NumberFormatException("Empty chunk size");
                    }
                } else {
                    i15 = (i15 * 16) + decodeHexNibble;
                    if (i15 >= 0) {
                        i14++;
                    } else {
                        throw new NumberFormatException("Chunk size overflow: " + i15);
                    }
                }
            }
            return i15;
        }
        throw new NumberFormatException();
    }

    private HttpContent invalidChunk(ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        this.message = null;
        this.trailer = null;
        byteBuf.skipBytes(byteBuf.readableBytes());
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
        defaultLastHttpContent.setDecoderResult(DecoderResult.failure(exc));
        return defaultLastHttpContent;
    }

    private HttpMessage invalidMessage(HttpMessage httpMessage, ByteBuf byteBuf, Exception exc) {
        this.currentState = State.BAD_MESSAGE;
        this.message = null;
        this.trailer = null;
        byteBuf.skipBytes(byteBuf.readableBytes());
        if (httpMessage == null) {
            httpMessage = createInvalidMessage();
        }
        httpMessage.setDecoderResult(DecoderResult.failure(exc));
        return httpMessage;
    }

    private static boolean isControlOrWhitespaceAsciiChar(byte b10) {
        return ISO_CONTROL_OR_WHITESPACE[b10 + 128];
    }

    private static boolean isOWS(byte b10) {
        return b10 == 32 || b10 == 9;
    }

    private static boolean isSPLenient(byte b10) {
        return SP_LENIENT_BYTES[b10 + 128];
    }

    private static boolean isWhitespace(byte b10) {
        return LATIN_WHITESPACE[b10 + 128];
    }

    private static String langAsciiString(byte[] bArr, int i10, int i11) {
        return i11 == 0 ? "" : i10 == 0 ? i11 == bArr.length ? new String(bArr, 0, 0, bArr.length) : new String(bArr, 0, 0, i11) : new String(bArr, 0, i10, i11);
    }

    private State readHeaders(ByteBuf byteBuf) {
        HttpMessage httpMessage = this.message;
        HttpHeaders headers = httpMessage.headers();
        HeaderParser headerParser2 = this.headerParser;
        ByteBuf parse = headerParser2.parse(byteBuf);
        if (parse == null) {
            return null;
        }
        do {
            int readableBytes = parse.readableBytes();
            if (readableBytes > 0) {
                byte[] array = parse.array();
                int arrayOffset = parse.arrayOffset() + parse.readerIndex();
                byte b10 = array[arrayOffset];
                AsciiString asciiString = this.name;
                if (asciiString == null || !(b10 == 32 || b10 == 9)) {
                    if (asciiString != null) {
                        headers.add((CharSequence) asciiString, (Object) this.value);
                    }
                    splitHeader(array, arrayOffset, readableBytes);
                } else {
                    String trim = langAsciiString(array, arrayOffset, readableBytes).trim();
                    String str = this.value;
                    this.value = str + ' ' + trim;
                }
                parse = headerParser2.parse(byteBuf);
            } else {
                AsciiString asciiString2 = this.name;
                if (asciiString2 != null) {
                    headers.add((CharSequence) asciiString2, (Object) this.value);
                }
                this.name = null;
                this.value = null;
                httpMessage.setDecoderResult(new HttpMessageDecoderResult(this.lineParser.size, headerParser2.size));
                AsciiString asciiString3 = HttpHeaderNames.CONTENT_LENGTH;
                List<String> all = headers.getAll((CharSequence) asciiString3);
                if (!all.isEmpty()) {
                    HttpVersion protocolVersion = httpMessage.protocolVersion();
                    long normalizeAndGetContentLength = HttpUtil.normalizeAndGetContentLength(all, protocolVersion.majorVersion() < 1 || (protocolVersion.majorVersion() == 1 && protocolVersion.minorVersion() == 0), this.allowDuplicateContentLengths);
                    this.contentLength = normalizeAndGetContentLength;
                    if (normalizeAndGetContentLength != -1) {
                        String trim2 = all.get(0).trim();
                        if (all.size() > 1 || !trim2.equals(Long.toString(this.contentLength))) {
                            headers.set((CharSequence) asciiString3, (Object) Long.valueOf(this.contentLength));
                        }
                    }
                } else {
                    this.contentLength = (long) HttpUtil.getWebSocketContentLength(httpMessage);
                }
                if (!isDecodingRequest() && (httpMessage instanceof HttpResponse)) {
                    this.isSwitchingToNonHttp1Protocol = isSwitchingToNonHttp1Protocol((HttpResponse) httpMessage);
                }
                if (isContentAlwaysEmpty(httpMessage)) {
                    HttpUtil.setTransferEncodingChunked(httpMessage, false);
                    return State.SKIP_CONTROL_CHARS;
                } else if (!HttpUtil.isTransferEncodingChunked(httpMessage)) {
                    return this.contentLength >= 0 ? State.READ_FIXED_LENGTH_CONTENT : State.READ_VARIABLE_LENGTH_CONTENT;
                } else {
                    this.chunked = true;
                    if (!all.isEmpty() && httpMessage.protocolVersion() == HttpVersion.HTTP_1_1) {
                        handleTransferEncodingChunkedWithContentLength(httpMessage);
                    }
                    return State.READ_CHUNK_SIZE;
                }
            }
        } while (parse != null);
        return null;
    }

    private LastHttpContent readTrailingHeaders(ByteBuf byteBuf) {
        HeaderParser headerParser2 = this.headerParser;
        ByteBuf parse = headerParser2.parse(byteBuf);
        if (parse == null) {
            return null;
        }
        LastHttpContent lastHttpContent = this.trailer;
        int readableBytes = parse.readableBytes();
        if (readableBytes == 0 && lastHttpContent == null) {
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }
        if (lastHttpContent == null) {
            lastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.trailersFactory);
            this.trailer = lastHttpContent;
        }
        AsciiString asciiString = null;
        while (readableBytes > 0) {
            byte[] array = parse.array();
            int arrayOffset = parse.arrayOffset() + parse.readerIndex();
            byte b10 = array[arrayOffset];
            if (asciiString == null || !(b10 == 32 || b10 == 9)) {
                splitHeader(array, arrayOffset, readableBytes);
                AsciiString asciiString2 = this.name;
                if (!HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(asciiString2) && !HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(asciiString2) && !HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(asciiString2)) {
                    lastHttpContent.trailingHeaders().add((CharSequence) asciiString2, (Object) this.value);
                }
                asciiString = this.name;
                this.name = null;
                this.value = null;
            } else {
                List<String> all = lastHttpContent.trailingHeaders().getAll((CharSequence) asciiString);
                if (!all.isEmpty()) {
                    int size = all.size() - 1;
                    all.set(size, all.get(size) + langAsciiString(array, arrayOffset, parse.readableBytes()).trim());
                }
            }
            parse = headerParser2.parse(byteBuf);
            if (parse == null) {
                return null;
            }
            readableBytes = parse.readableBytes();
        }
        this.trailer = null;
        return lastHttpContent;
    }

    private void resetNow() {
        State state;
        this.message = null;
        this.name = null;
        this.value = null;
        this.contentLength = Long.MIN_VALUE;
        this.chunked = false;
        this.lineParser.reset();
        this.headerParser.reset();
        this.trailer = null;
        if (this.isSwitchingToNonHttp1Protocol) {
            this.isSwitchingToNonHttp1Protocol = false;
            state = State.UPGRADED;
        } else {
            this.resetRequested.lazySet(false);
            state = State.SKIP_CONTROL_CHARS;
        }
        this.currentState = state;
    }

    private static int skipWhiteSpaces(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!isWhitespace(bArr[i10 + i12])) {
                return i12;
            }
        }
        return i11;
    }

    private void splitHeader(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        int findNonWhitespace = findNonWhitespace(bArr, i10, i12);
        boolean isDecodingRequest = isDecodingRequest();
        int i13 = findNonWhitespace;
        while (i13 < i12 && (r4 = bArr[i13]) != 58 && (isDecodingRequest || !isOWS(r4))) {
            i13++;
        }
        if (i13 != i12) {
            int i14 = i13;
            while (i14 < i12) {
                byte b10 = bArr[i14];
                i14++;
                if (b10 == 58) {
                    break;
                }
            }
            this.name = splitHeaderName(bArr, findNonWhitespace, i13 - findNonWhitespace);
            int findNonWhitespace2 = findNonWhitespace(bArr, i14, i12);
            this.value = findNonWhitespace2 == i12 ? "" : langAsciiString(bArr, findNonWhitespace2, findEndOfString(bArr, i10, i12) - findNonWhitespace2);
            return;
        }
        throw new IllegalArgumentException("No colon found");
    }

    private String[] splitInitialLine(ByteBuf byteBuf) {
        byte[] array = byteBuf.array();
        int arrayOffset = byteBuf.arrayOffset() + byteBuf.readerIndex();
        int readableBytes = byteBuf.readableBytes() + arrayOffset;
        int findNonSPLenient = findNonSPLenient(array, arrayOffset, readableBytes);
        int findSPLenient = findSPLenient(array, findNonSPLenient, readableBytes);
        int findNonSPLenient2 = findNonSPLenient(array, findSPLenient, readableBytes);
        int findSPLenient2 = findSPLenient(array, findNonSPLenient2, readableBytes);
        int findNonSPLenient3 = findNonSPLenient(array, findSPLenient2, readableBytes);
        int findEndOfString = findEndOfString(array, Math.max(findNonSPLenient3 - 1, arrayOffset), readableBytes);
        String[] strArr = new String[3];
        strArr[0] = splitFirstWordInitialLine(array, findNonSPLenient, findSPLenient - findNonSPLenient);
        strArr[1] = splitSecondWordInitialLine(array, findNonSPLenient2, findSPLenient2 - findNonSPLenient2);
        strArr[2] = findNonSPLenient3 < findEndOfString ? splitThirdWordInitialLine(array, findNonSPLenient3, findEndOfString - findNonSPLenient3) : "";
        return strArr;
    }

    /* access modifiers changed from: protected */
    public abstract HttpMessage createInvalidMessage();

    /* access modifiers changed from: protected */
    public abstract HttpMessage createMessage(String[] strArr) throws Exception;

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ca, code lost:
        r8 = java.lang.Math.min((int) r7.chunkSize, r7.maxChunkSize);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d5, code lost:
        if (r7.allowPartialChunks != false) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00db, code lost:
        if (r9.readableBytes() >= r8) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dd, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00de, code lost:
        r8 = java.lang.Math.min(r8, r9.readableBytes());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e6, code lost:
        if (r8 != 0) goto L_0x00e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e8, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e9, code lost:
        r0 = new io.netty.handler.codec.http.DefaultHttpContent(r9.readRetainedSlice(r8));
        r7.chunkSize -= (long) r8;
        r10.add(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ff, code lost:
        if (r7.chunkSize == 0) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0101, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0102, code lost:
        r7.currentState = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_DELIMITER;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0106, code lost:
        r8 = r9.writerIndex();
        r10 = r9.readerIndex();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x010e, code lost:
        if (r8 <= r10) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0110, code lost:
        r0 = r10 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0118, code lost:
        if (r9.getByte(r10) != 10) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x011a, code lost:
        r7.currentState = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_SIZE;
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0120, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0122, code lost:
        r9.readerIndex(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0125, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x013d, code lost:
        r0 = readHeaders(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0141, code lost:
        if (r0 != null) goto L_0x0144;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0143, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0144, code lost:
        r7.currentState = r0;
        r8 = r8[r0.ordinal()];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x014d, code lost:
        if (r8 == 1) goto L_0x018d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0150, code lost:
        if (r8 == 2) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0152, code lost:
        r3 = r7.contentLength;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0156, code lost:
        if (r3 == 0) goto L_0x0171;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x015c, code lost:
        if (r3 != -1) goto L_0x0165;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0162, code lost:
        if (isDecodingRequest() == false) goto L_0x0165;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0165, code lost:
        addCurrentMessage(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x016a, code lost:
        if (r0 != io.netty.handler.codec.http.HttpObjectDecoder.State.READ_FIXED_LENGTH_CONTENT) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x016c, code lost:
        r7.chunkSize = r7.contentLength;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0171, code lost:
        addCurrentMessage(r10);
        r10.add(io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT);
        resetNow();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x017c, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x017f, code lost:
        if (r7.chunkedSupported == false) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0181, code lost:
        addCurrentMessage(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0184, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x018c, code lost:
        throw new java.lang.IllegalArgumentException("Chunked messages not supported");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x018d, code lost:
        addCurrentMessage(r10);
        r10.add(io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT);
        resetNow();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0198, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r8, io.netty.buffer.ByteBuf r9, java.util.List<java.lang.Object> r10) throws java.lang.Exception {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.resetRequested
            boolean r8 = r8.get()
            if (r8 == 0) goto L_0x000b
            r7.resetNow()
        L_0x000b:
            int[] r8 = io.netty.handler.codec.http.HttpObjectDecoder.AnonymousClass2.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State
            io.netty.handler.codec.http.HttpObjectDecoder$State r0 = r7.currentState
            int r0 = r0.ordinal()
            r0 = r8[r0]
            r1 = 0
            switch(r0) {
                case 1: goto L_0x0126;
                case 2: goto L_0x009e;
                case 3: goto L_0x0126;
                case 4: goto L_0x013d;
                case 5: goto L_0x0085;
                case 6: goto L_0x004b;
                case 7: goto L_0x00ca;
                case 8: goto L_0x0106;
                case 9: goto L_0x0034;
                case 10: goto L_0x002b;
                case 11: goto L_0x001c;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x01a2
        L_0x001c:
            int r8 = r9.readableBytes()
            if (r8 <= 0) goto L_0x01a2
            io.netty.buffer.ByteBuf r8 = r9.readBytes((int) r8)
            r10.add(r8)
            goto L_0x01a2
        L_0x002b:
            int r8 = r9.readableBytes()
            r9.skipBytes(r8)
            goto L_0x01a2
        L_0x0034:
            io.netty.handler.codec.http.LastHttpContent r8 = r7.readTrailingHeaders(r9)     // Catch:{ Exception -> 0x0042 }
            if (r8 != 0) goto L_0x003b
            return
        L_0x003b:
            r10.add(r8)     // Catch:{ Exception -> 0x0042 }
            r7.resetNow()     // Catch:{ Exception -> 0x0042 }
            return
        L_0x0042:
            r8 = move-exception
            io.netty.handler.codec.http.HttpContent r8 = r7.invalidChunk(r9, r8)
        L_0x0047:
            r10.add(r8)
            return
        L_0x004b:
            int r8 = r9.readableBytes()
            if (r8 != 0) goto L_0x0052
            return
        L_0x0052:
            int r0 = r7.maxChunkSize
            int r8 = java.lang.Math.min(r8, r0)
            long r3 = (long) r8
            long r5 = r7.chunkSize
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0060
            int r8 = (int) r5
        L_0x0060:
            io.netty.buffer.ByteBuf r9 = r9.readRetainedSlice(r8)
            long r3 = r7.chunkSize
            long r5 = (long) r8
            long r3 = r3 - r5
            r7.chunkSize = r3
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x007c
            io.netty.handler.codec.http.DefaultLastHttpContent r8 = new io.netty.handler.codec.http.DefaultLastHttpContent
            io.netty.handler.codec.http.HttpHeadersFactory r0 = r7.trailersFactory
            r8.<init>((io.netty.buffer.ByteBuf) r9, (io.netty.handler.codec.http.HttpHeadersFactory) r0)
            r10.add(r8)
            r7.resetNow()
            goto L_0x0084
        L_0x007c:
            io.netty.handler.codec.http.DefaultHttpContent r8 = new io.netty.handler.codec.http.DefaultHttpContent
            r8.<init>(r9)
            r10.add(r8)
        L_0x0084:
            return
        L_0x0085:
            int r8 = r9.readableBytes()
            int r0 = r7.maxChunkSize
            int r8 = java.lang.Math.min(r8, r0)
            if (r8 <= 0) goto L_0x009d
            io.netty.buffer.ByteBuf r8 = r9.readRetainedSlice(r8)
            io.netty.handler.codec.http.DefaultHttpContent r9 = new io.netty.handler.codec.http.DefaultHttpContent
            r9.<init>(r8)
            r10.add(r9)
        L_0x009d:
            return
        L_0x009e:
            io.netty.handler.codec.http.HttpObjectDecoder$LineParser r8 = r7.lineParser     // Catch:{ Exception -> 0x0042 }
            io.netty.buffer.ByteBuf r8 = r8.parse(r9)     // Catch:{ Exception -> 0x0042 }
            if (r8 != 0) goto L_0x00a7
            return
        L_0x00a7:
            byte[] r0 = r8.array()     // Catch:{ Exception -> 0x0042 }
            int r3 = r8.arrayOffset()     // Catch:{ Exception -> 0x0042 }
            int r4 = r8.readerIndex()     // Catch:{ Exception -> 0x0042 }
            int r3 = r3 + r4
            int r8 = r8.readableBytes()     // Catch:{ Exception -> 0x0042 }
            int r8 = getChunkSize(r0, r3, r8)     // Catch:{ Exception -> 0x0042 }
            long r3 = (long) r8     // Catch:{ Exception -> 0x0042 }
            r7.chunkSize = r3     // Catch:{ Exception -> 0x0042 }
            if (r8 != 0) goto L_0x00c6
            io.netty.handler.codec.http.HttpObjectDecoder$State r8 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_FOOTER     // Catch:{ Exception -> 0x0042 }
            r7.currentState = r8     // Catch:{ Exception -> 0x0042 }
            return
        L_0x00c6:
            io.netty.handler.codec.http.HttpObjectDecoder$State r8 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNKED_CONTENT     // Catch:{ Exception -> 0x0042 }
            r7.currentState = r8     // Catch:{ Exception -> 0x0042 }
        L_0x00ca:
            long r3 = r7.chunkSize
            int r8 = (int) r3
            int r0 = r7.maxChunkSize
            int r8 = java.lang.Math.min(r8, r0)
            boolean r0 = r7.allowPartialChunks
            if (r0 != 0) goto L_0x00de
            int r0 = r9.readableBytes()
            if (r0 >= r8) goto L_0x00de
            return
        L_0x00de:
            int r0 = r9.readableBytes()
            int r8 = java.lang.Math.min(r8, r0)
            if (r8 != 0) goto L_0x00e9
            return
        L_0x00e9:
            io.netty.handler.codec.http.DefaultHttpContent r0 = new io.netty.handler.codec.http.DefaultHttpContent
            io.netty.buffer.ByteBuf r3 = r9.readRetainedSlice(r8)
            r0.<init>(r3)
            long r3 = r7.chunkSize
            long r5 = (long) r8
            long r3 = r3 - r5
            r7.chunkSize = r3
            r10.add(r0)
            long r3 = r7.chunkSize
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 == 0) goto L_0x0102
            return
        L_0x0102:
            io.netty.handler.codec.http.HttpObjectDecoder$State r8 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_DELIMITER
            r7.currentState = r8
        L_0x0106:
            int r8 = r9.writerIndex()
            int r10 = r9.readerIndex()
        L_0x010e:
            if (r8 <= r10) goto L_0x0122
            int r0 = r10 + 1
            byte r10 = r9.getByte(r10)
            r1 = 10
            if (r10 != r1) goto L_0x0120
            io.netty.handler.codec.http.HttpObjectDecoder$State r8 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_CHUNK_SIZE
            r7.currentState = r8
            r10 = r0
            goto L_0x0122
        L_0x0120:
            r10 = r0
            goto L_0x010e
        L_0x0122:
            r9.readerIndex(r10)
            return
        L_0x0126:
            io.netty.handler.codec.http.HttpObjectDecoder$LineParser r0 = r7.lineParser     // Catch:{ Exception -> 0x0199 }
            io.netty.buffer.ByteBuf r0 = r0.parse(r9)     // Catch:{ Exception -> 0x0199 }
            if (r0 != 0) goto L_0x012f
            return
        L_0x012f:
            java.lang.String[] r0 = r7.splitInitialLine(r0)     // Catch:{ Exception -> 0x0199 }
            io.netty.handler.codec.http.HttpMessage r0 = r7.createMessage(r0)     // Catch:{ Exception -> 0x0199 }
            r7.message = r0     // Catch:{ Exception -> 0x0199 }
            io.netty.handler.codec.http.HttpObjectDecoder$State r0 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_HEADER     // Catch:{ Exception -> 0x0199 }
            r7.currentState = r0     // Catch:{ Exception -> 0x0199 }
        L_0x013d:
            io.netty.handler.codec.http.HttpObjectDecoder$State r0 = r7.readHeaders(r9)     // Catch:{ Exception -> 0x0199 }
            if (r0 != 0) goto L_0x0144
            return
        L_0x0144:
            r7.currentState = r0     // Catch:{ Exception -> 0x0199 }
            int r3 = r0.ordinal()     // Catch:{ Exception -> 0x0199 }
            r8 = r8[r3]     // Catch:{ Exception -> 0x0199 }
            r3 = 1
            if (r8 == r3) goto L_0x018d
            r3 = 2
            if (r8 == r3) goto L_0x017d
            long r3 = r7.contentLength     // Catch:{ Exception -> 0x0199 }
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 == 0) goto L_0x0171
            r1 = -1
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x0165
            boolean r8 = r7.isDecodingRequest()     // Catch:{ Exception -> 0x0199 }
            if (r8 == 0) goto L_0x0165
            goto L_0x0171
        L_0x0165:
            r7.addCurrentMessage(r10)     // Catch:{ Exception -> 0x0199 }
            io.netty.handler.codec.http.HttpObjectDecoder$State r8 = io.netty.handler.codec.http.HttpObjectDecoder.State.READ_FIXED_LENGTH_CONTENT     // Catch:{ Exception -> 0x0199 }
            if (r0 != r8) goto L_0x0170
            long r0 = r7.contentLength     // Catch:{ Exception -> 0x0199 }
            r7.chunkSize = r0     // Catch:{ Exception -> 0x0199 }
        L_0x0170:
            return
        L_0x0171:
            r7.addCurrentMessage(r10)     // Catch:{ Exception -> 0x0199 }
            io.netty.handler.codec.http.LastHttpContent r8 = io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT     // Catch:{ Exception -> 0x0199 }
            r10.add(r8)     // Catch:{ Exception -> 0x0199 }
            r7.resetNow()     // Catch:{ Exception -> 0x0199 }
            return
        L_0x017d:
            boolean r8 = r7.chunkedSupported     // Catch:{ Exception -> 0x0199 }
            if (r8 == 0) goto L_0x0185
            r7.addCurrentMessage(r10)     // Catch:{ Exception -> 0x0199 }
            return
        L_0x0185:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0199 }
            java.lang.String r0 = "Chunked messages not supported"
            r8.<init>(r0)     // Catch:{ Exception -> 0x0199 }
            throw r8     // Catch:{ Exception -> 0x0199 }
        L_0x018d:
            r7.addCurrentMessage(r10)     // Catch:{ Exception -> 0x0199 }
            io.netty.handler.codec.http.LastHttpContent r8 = io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT     // Catch:{ Exception -> 0x0199 }
            r10.add(r8)     // Catch:{ Exception -> 0x0199 }
            r7.resetNow()     // Catch:{ Exception -> 0x0199 }
            return
        L_0x0199:
            r8 = move-exception
            io.netty.handler.codec.http.HttpMessage r0 = r7.message
            io.netty.handler.codec.http.HttpMessage r8 = r7.invalidMessage(r0, r9, r8)
            goto L_0x0047
        L_0x01a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.HttpObjectDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        super.decodeLast(channelHandlerContext, byteBuf, list);
        if (this.resetRequested.get()) {
            resetNow();
        }
        switch (AnonymousClass2.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) {
            case 1:
            case 3:
            case 10:
            case 11:
                return;
            case 2:
            case 6:
            case 7:
            case 8:
            case 9:
                boolean z10 = true;
                if (!isDecodingRequest() && !this.chunked && this.contentLength <= 0) {
                    z10 = false;
                }
                if (!z10) {
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                }
                resetNow();
                return;
            case 4:
                list.add(invalidMessage(this.message, Unpooled.EMPTY_BUFFER, new PrematureChannelClosureException("Connection closed before received headers")));
                resetNow();
                return;
            case 5:
                if (!this.chunked && !byteBuf.isReadable()) {
                    list.add(LastHttpContent.EMPTY_LAST_CONTENT);
                    resetNow();
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unhandled state " + this.currentState);
        }
    }

    /* access modifiers changed from: protected */
    public void handleTransferEncodingChunkedWithContentLength(HttpMessage httpMessage) {
        httpMessage.headers().remove((CharSequence) HttpHeaderNames.CONTENT_LENGTH);
        this.contentLength = Long.MIN_VALUE;
    }

    /* access modifiers changed from: protected */
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            this.parserScratchBuffer.release();
        } finally {
            super.handlerRemoved0(channelHandlerContext);
        }
    }

    /* access modifiers changed from: protected */
    public boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        if (!(httpMessage instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) httpMessage;
        HttpResponseStatus status = httpResponse.status();
        int code = status.code();
        return status.codeClass() == HttpStatusClass.INFORMATIONAL ? code != 101 || httpResponse.headers().contains((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_ACCEPT) || !httpResponse.headers().contains((CharSequence) HttpHeaderNames.UPGRADE, (CharSequence) HttpHeaderValues.WEBSOCKET, true) : code == 204 || code == 304;
    }

    /* access modifiers changed from: protected */
    public abstract boolean isDecodingRequest();

    /* access modifiers changed from: protected */
    public boolean isSwitchingToNonHttp1Protocol(HttpResponse httpResponse) {
        if (httpResponse.status().code() != HttpResponseStatus.SWITCHING_PROTOCOLS.code()) {
            return false;
        }
        String str = httpResponse.headers().get((CharSequence) HttpHeaderNames.UPGRADE);
        return str == null || (!str.contains(HttpVersion.HTTP_1_0.text()) && !str.contains(HttpVersion.HTTP_1_1.text()));
    }

    /* access modifiers changed from: protected */
    public boolean isValidating(HttpHeadersFactory httpHeadersFactory) {
        if (!(httpHeadersFactory instanceof DefaultHttpHeadersFactory)) {
            return true;
        }
        DefaultHttpHeadersFactory defaultHttpHeadersFactory = (DefaultHttpHeadersFactory) httpHeadersFactory;
        return defaultHttpHeadersFactory.isValidatingHeaderNames() || defaultHttpHeadersFactory.isValidatingHeaderValues();
    }

    public void reset() {
        this.resetRequested.lazySet(true);
    }

    /* access modifiers changed from: protected */
    public String splitFirstWordInitialLine(byte[] bArr, int i10, int i11) {
        return langAsciiString(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public AsciiString splitHeaderName(byte[] bArr, int i10, int i11) {
        return new AsciiString(bArr, i10, i11, true);
    }

    /* access modifiers changed from: protected */
    public String splitSecondWordInitialLine(byte[] bArr, int i10, int i11) {
        return langAsciiString(bArr, i10, i11);
    }

    /* access modifiers changed from: protected */
    public String splitThirdWordInitialLine(byte[] bArr, int i10, int i11) {
        return langAsciiString(bArr, i10, i11);
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        int i10;
        if ((obj instanceof HttpExpectationFailedEvent) && ((i10 = AnonymousClass2.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) == 2 || i10 == 5 || i10 == 6)) {
            reset();
        }
        super.userEventTriggered(channelHandlerContext, obj);
    }
}
