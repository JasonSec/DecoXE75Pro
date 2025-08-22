package io.netty.handler.codec.http2;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http2.Http2Connection;
import io.netty.handler.codec.http2.Http2FrameReader;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2HeadersDecoder;
import io.netty.handler.codec.http2.Http2Stream;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xbill.DNS.TTL;

public class DefaultHttp2ConnectionDecoder implements Http2ConnectionDecoder {
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2ConnectionDecoder.class);
    /* access modifiers changed from: private */
    public final boolean autoAckPing;
    /* access modifiers changed from: private */
    public final Http2Connection connection;
    /* access modifiers changed from: private */
    public final Http2Connection.a contentLengthKey;
    /* access modifiers changed from: private */
    public final Http2ConnectionEncoder encoder;
    /* access modifiers changed from: private */
    public final Http2FrameReader frameReader;
    /* access modifiers changed from: private */
    public Http2FrameListener internalFrameListener;
    /* access modifiers changed from: private */
    public Http2LifecycleManager lifecycleManager;
    /* access modifiers changed from: private */
    public Http2FrameListener listener;
    /* access modifiers changed from: private */
    public final Http2PromisedRequestVerifier requestVerifier;
    /* access modifiers changed from: private */
    public final Http2SettingsReceivedConsumer settingsReceivedConsumer;
    /* access modifiers changed from: private */
    public final boolean validateHeaders;

    /* renamed from: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                io.netty.handler.codec.http2.Http2Stream$State[] r0 = io.netty.handler.codec.http2.Http2Stream.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = r0
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.OPEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.HALF_CLOSED_LOCAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0028 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.HALF_CLOSED_REMOTE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0033 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.CLOSED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x003e }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.RESERVED_REMOTE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State     // Catch:{ NoSuchFieldError -> 0x0049 }
                io.netty.handler.codec.http2.Http2Stream$State r1 = io.netty.handler.codec.http2.Http2Stream.State.IDLE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    private static final class ContentLength {
        private final long expected;
        private long seen;

        ContentLength(long j10) {
            this.expected = j10;
        }

        /* access modifiers changed from: package-private */
        public void increaseReceivedBytes(boolean z10, int i10, int i11, boolean z11) throws Http2Exception {
            long j10 = this.seen + ((long) i11);
            this.seen = j10;
            if (j10 >= 0) {
                long j11 = this.expected;
                if (j10 > j11) {
                    throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Received amount of data %d does not match content-length header %d", Long.valueOf(j10), Long.valueOf(this.expected));
                } else if (!z11) {
                } else {
                    if ((j10 != 0 || z10) && j11 > j10) {
                        throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Received amount of data %d does not match content-length header %d", Long.valueOf(j10), Long.valueOf(this.expected));
                    }
                }
            } else {
                throw Http2Exception.streamError(i10, Http2Error.PROTOCOL_ERROR, "Received amount of data did overflow and so not match content-length header %d", Long.valueOf(this.expected));
            }
        }
    }

    private final class FrameReadListener implements Http2FrameListener {
        private FrameReadListener() {
        }

        /* synthetic */ FrameReadListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, AnonymousClass1 r22) {
            this();
        }

        private void applyLocalSettings(Http2Settings http2Settings) throws Http2Exception {
            Boolean pushEnabled = http2Settings.pushEnabled();
            Http2FrameReader.Configuration configuration = DefaultHttp2ConnectionDecoder.this.frameReader.configuration();
            Http2HeadersDecoder.Configuration headersConfiguration = configuration.headersConfiguration();
            Http2FrameSizePolicy frameSizePolicy = configuration.frameSizePolicy();
            if (pushEnabled != null) {
                if (!DefaultHttp2ConnectionDecoder.this.connection.isServer()) {
                    DefaultHttp2ConnectionDecoder.this.connection.local().allowPushTo(pushEnabled.booleanValue());
                } else {
                    throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server sending SETTINGS frame with ENABLE_PUSH specified", new Object[0]);
                }
            }
            Long maxConcurrentStreams = http2Settings.maxConcurrentStreams();
            if (maxConcurrentStreams != null) {
                DefaultHttp2ConnectionDecoder.this.connection.remote().maxActiveStreams((int) Math.min(maxConcurrentStreams.longValue(), TTL.MAX_VALUE));
            }
            Long headerTableSize = http2Settings.headerTableSize();
            if (headerTableSize != null) {
                headersConfiguration.maxHeaderTableSize(headerTableSize.longValue());
            }
            Long maxHeaderListSize = http2Settings.maxHeaderListSize();
            if (maxHeaderListSize != null) {
                headersConfiguration.maxHeaderListSize(maxHeaderListSize.longValue(), DefaultHttp2ConnectionDecoder.this.calculateMaxHeaderListSizeGoAway(maxHeaderListSize.longValue()));
            }
            Integer maxFrameSize = http2Settings.maxFrameSize();
            if (maxFrameSize != null) {
                frameSizePolicy.maxFrameSize(maxFrameSize.intValue());
            }
            Integer initialWindowSize = http2Settings.initialWindowSize();
            if (initialWindowSize != null) {
                DefaultHttp2ConnectionDecoder.this.flowController().initialWindowSize(initialWindowSize.intValue());
            }
        }

        private boolean shouldIgnoreHeadersOrDataFrame(ChannelHandlerContext channelHandlerContext, int i10, Http2Stream http2Stream, boolean z10, String str) throws Http2Exception {
            String str2;
            if (http2Stream == null) {
                if (streamCreatedAfterGoAwaySent(i10)) {
                    DefaultHttp2ConnectionDecoder.logger.info("{} ignoring {} frame for stream {}. Stream sent after GOAWAY sent", channelHandlerContext.channel(), str, Integer.valueOf(i10));
                    return true;
                }
                verifyStreamMayHaveExisted(i10, z10, str);
                throw Http2Exception.streamError(i10, Http2Error.STREAM_CLOSED, "Received %s frame for an unknown stream %d", str, Integer.valueOf(i10));
            } else if (!http2Stream.isResetSent() && !streamCreatedAfterGoAwaySent(i10)) {
                return false;
            } else {
                if (DefaultHttp2ConnectionDecoder.logger.isInfoEnabled()) {
                    InternalLogger access$1300 = DefaultHttp2ConnectionDecoder.logger;
                    Object[] objArr = new Object[3];
                    objArr[0] = channelHandlerContext.channel();
                    objArr[1] = str;
                    if (http2Stream.isResetSent()) {
                        str2 = "RST_STREAM sent.";
                    } else {
                        str2 = "Stream created after GOAWAY sent. Last known stream by peer " + DefaultHttp2ConnectionDecoder.this.connection.remote().lastStreamKnownByPeer();
                    }
                    objArr[2] = str2;
                    access$1300.info("{} ignoring {} frame for stream {}", objArr);
                }
                return true;
            }
        }

        private boolean streamCreatedAfterGoAwaySent(int i10) {
            Http2Connection.Endpoint<Http2RemoteFlowController> remote = DefaultHttp2ConnectionDecoder.this.connection.remote();
            return DefaultHttp2ConnectionDecoder.this.connection.goAwaySent() && remote.isValidStreamId(i10) && i10 > remote.lastStreamKnownByPeer();
        }

        private void verifyStreamMayHaveExisted(int i10, boolean z10, String str) throws Http2Exception {
            if (!DefaultHttp2ConnectionDecoder.this.connection.streamMayHaveExisted(i10)) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d does not exist for inbound frame %s, endOfStream = %b", Integer.valueOf(i10), str, Boolean.valueOf(z10));
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:46:0x0109, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x010a, code lost:
            r13.receiveFlowControlledFrame(r12, r9, r10, r11);
            r13.consumeBytes(r12, r14);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x0110, code lost:
            throw r0;
         */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0109 A[ExcHandler: Http2Exception (r0v4 'e' io.netty.handler.codec.http2.Http2Exception A[CUSTOM_DECLARE]), Splitter:B:1:0x002f] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int onDataRead(io.netty.channel.ChannelHandlerContext r18, int r19, io.netty.buffer.ByteBuf r20, int r21, boolean r22) throws io.netty.handler.codec.http2.Http2Exception {
            /*
                r17 = this;
                r7 = r17
                r8 = r19
                r9 = r20
                r10 = r21
                r11 = r22
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r0 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this
                io.netty.handler.codec.http2.Http2Connection r0 = r0.connection
                io.netty.handler.codec.http2.Http2Stream r12 = r0.stream(r8)
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r0 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this
                io.netty.handler.codec.http2.Http2LocalFlowController r13 = r0.flowController()
                int r0 = r20.readableBytes()
                int r14 = r0 + r10
                r6 = 1
                java.lang.String r16 = "DATA"
                r1 = r17
                r2 = r18
                r3 = r19
                r4 = r12
                r5 = r22
                r15 = r6
                r6 = r16
                boolean r1 = r1.shouldIgnoreHeadersOrDataFrame(r2, r3, r4, r5, r6)     // Catch:{ Http2Exception -> 0x0109, all -> 0x00f3 }
                if (r1 == 0) goto L_0x0041
                r13.receiveFlowControlledFrame(r12, r9, r10, r11)
                r13.consumeBytes(r12, r14)
                java.lang.String r0 = "DATA"
                r7.verifyStreamMayHaveExisted(r8, r11, r0)
                return r14
            L_0x0041:
                int[] r1 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
                io.netty.handler.codec.http2.Http2Stream$State r2 = r12.state()
                int r2 = r2.ordinal()
                r1 = r1[r2]
                if (r1 == r15) goto L_0x0096
                r2 = 2
                if (r1 == r2) goto L_0x0096
                r3 = 3
                java.lang.String r4 = "Stream %d in unexpected state: %s"
                if (r1 == r3) goto L_0x0078
                r3 = 4
                if (r1 == r3) goto L_0x0078
                int r1 = r12.id()
                io.netty.handler.codec.http2.Http2Error r3 = io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
                java.lang.Object[] r2 = new java.lang.Object[r2]
                int r5 = r12.id()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r6 = 0
                r2[r6] = r5
                io.netty.handler.codec.http2.Http2Stream$State r5 = r12.state()
                r2[r15] = r5
                io.netty.handler.codec.http2.Http2Exception r1 = io.netty.handler.codec.http2.Http2Exception.streamError(r1, r3, r4, r2)
                goto L_0x0097
            L_0x0078:
                int r1 = r12.id()
                io.netty.handler.codec.http2.Http2Error r3 = io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED
                java.lang.Object[] r2 = new java.lang.Object[r2]
                int r5 = r12.id()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r6 = 0
                r2[r6] = r5
                io.netty.handler.codec.http2.Http2Stream$State r5 = r12.state()
                r2[r15] = r5
                io.netty.handler.codec.http2.Http2Exception r1 = io.netty.handler.codec.http2.Http2Exception.streamError(r1, r3, r4, r2)
                goto L_0x0097
            L_0x0096:
                r1 = 0
            L_0x0097:
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r2 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this
                int r2 = r2.unconsumedBytes(r12)
                r13.receiveFlowControlledFrame(r12, r9, r10, r11)     // Catch:{ Http2Exception -> 0x00e7, RuntimeException -> 0x00dd }
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r3 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ Http2Exception -> 0x00e7, RuntimeException -> 0x00dd }
                int r15 = r3.unconsumedBytes(r12)     // Catch:{ Http2Exception -> 0x00e7, RuntimeException -> 0x00dd }
                if (r1 != 0) goto L_0x00da
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r1 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                r1.verifyContentLength(r12, r0, r11)     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r0 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                io.netty.handler.codec.http2.Http2FrameListener r1 = r0.listener     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                r2 = r18
                r3 = r19
                r4 = r20
                r5 = r21
                r6 = r22
                int r14 = r1.onDataRead(r2, r3, r4, r5, r6)     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                if (r11 == 0) goto L_0x00d0
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r0 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                io.netty.handler.codec.http2.Http2LifecycleManager r0 = r0.lifecycleManager     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                io.netty.channel.ChannelFuture r1 = r18.newSucceededFuture()     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
                r0.closeStreamRemote(r12, r1)     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
            L_0x00d0:
                r13.consumeBytes(r12, r14)
                return r14
            L_0x00d4:
                r0 = move-exception
                r2 = r15
                goto L_0x00de
            L_0x00d7:
                r0 = move-exception
                r2 = r15
                goto L_0x00e8
            L_0x00da:
                throw r1     // Catch:{ Http2Exception -> 0x00d7, RuntimeException -> 0x00d4 }
            L_0x00db:
                r0 = move-exception
                goto L_0x00ef
            L_0x00dd:
                r0 = move-exception
            L_0x00de:
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r1 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ all -> 0x00db }
                int r1 = r1.unconsumedBytes(r12)     // Catch:{ all -> 0x00db }
            L_0x00e4:
                int r2 = r2 - r1
                int r14 = r14 - r2
                throw r0     // Catch:{ all -> 0x00db }
            L_0x00e7:
                r0 = move-exception
            L_0x00e8:
                io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder r1 = io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.this     // Catch:{ all -> 0x00db }
                int r1 = r1.unconsumedBytes(r12)     // Catch:{ all -> 0x00db }
                goto L_0x00e4
            L_0x00ef:
                r13.consumeBytes(r12, r14)
                throw r0
            L_0x00f3:
                r0 = move-exception
                goto L_0x00f7
            L_0x00f5:
                r0 = move-exception
                r15 = r6
            L_0x00f7:
                io.netty.handler.codec.http2.Http2Error r1 = io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
                java.lang.Object[] r2 = new java.lang.Object[r15]
                java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
                r4 = 0
                r2[r4] = r3
                java.lang.String r3 = "Unhandled error on data stream id %d"
                io.netty.handler.codec.http2.Http2Exception r0 = io.netty.handler.codec.http2.Http2Exception.connectionError(r1, r0, r3, r2)
                throw r0
            L_0x0109:
                r0 = move-exception
                r13.receiveFlowControlledFrame(r12, r9, r10, r11)
                r13.consumeBytes(r12, r14)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.FrameReadListener.onDataRead(io.netty.channel.ChannelHandlerContext, int, io.netty.buffer.ByteBuf, int, boolean):int");
        }

        public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.onGoAwayRead0(channelHandlerContext, i10, j10, byteBuf);
        }

        public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, short s10, boolean z10, int i12, boolean z11) throws Http2Exception {
            Http2Stream http2Stream;
            boolean z12;
            boolean z13;
            int i13 = i10;
            Http2Headers http2Headers2 = http2Headers;
            boolean z14 = z11;
            Http2Stream stream = DefaultHttp2ConnectionDecoder.this.connection.stream(i13);
            if (stream == null && !DefaultHttp2ConnectionDecoder.this.connection.streamMayHaveExisted(i13)) {
                Http2Stream createStream = DefaultHttp2ConnectionDecoder.this.connection.remote().createStream(i13, z14);
                http2Stream = createStream;
                z13 = createStream.state() == Http2Stream.State.HALF_CLOSED_REMOTE;
                z12 = false;
            } else if (stream != null) {
                http2Stream = stream;
                z12 = stream.isHeadersReceived();
                z13 = false;
            } else {
                http2Stream = stream;
                z13 = false;
                z12 = false;
            }
            if (!shouldIgnoreHeadersOrDataFrame(channelHandlerContext, i10, http2Stream, z11, "HEADERS")) {
                boolean z15 = !DefaultHttp2ConnectionDecoder.this.connection.isServer() && HttpStatusClass.valueOf(http2Headers.status()) == HttpStatusClass.INFORMATIONAL;
                if (((z15 || !z14) && http2Stream.isHeadersReceived()) || http2Stream.isTrailersReceived()) {
                    throw Http2Exception.streamError(i13, Http2Error.PROTOCOL_ERROR, "Stream %d received too many headers EOS: %s state: %s", Integer.valueOf(i10), Boolean.valueOf(z11), http2Stream.state());
                }
                int i14 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
                if (!(i14 == 1 || i14 == 2)) {
                    if (i14 != 3) {
                        if (i14 == 4) {
                            throw Http2Exception.streamError(http2Stream.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
                        } else if (i14 == 5) {
                            http2Stream.open(z14);
                        } else {
                            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
                        }
                    } else if (!z13) {
                        throw Http2Exception.streamError(http2Stream.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
                    }
                }
                if (!z12) {
                    AsciiString asciiString = HttpHeaderNames.CONTENT_LENGTH;
                    List all = http2Headers2.getAll(asciiString);
                    if (all != null && !all.isEmpty()) {
                        try {
                            long normalizeAndGetContentLength = HttpUtil.normalizeAndGetContentLength(all, false, true);
                            if (normalizeAndGetContentLength != -1) {
                                http2Headers2.setLong(asciiString, normalizeAndGetContentLength);
                                http2Stream.setProperty(DefaultHttp2ConnectionDecoder.this.contentLengthKey, new ContentLength(normalizeAndGetContentLength));
                            }
                        } catch (IllegalArgumentException e10) {
                            throw Http2Exception.streamError(http2Stream.id(), Http2Error.PROTOCOL_ERROR, e10, "Multiple content-length headers received", new Object[0]);
                        }
                    }
                } else if (DefaultHttp2ConnectionDecoder.this.validateHeaders && http2Headers.size() > 0) {
                    Iterator<Map.Entry<CharSequence, CharSequence>> it2 = http2Headers.iterator();
                    while (it2.hasNext()) {
                        CharSequence charSequence = (CharSequence) it2.next().getKey();
                        if (Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(charSequence)) {
                            throw Http2Exception.streamError(http2Stream.id(), Http2Error.PROTOCOL_ERROR, "Found invalid Pseudo-Header in trailers: %s", charSequence);
                        }
                    }
                }
                http2Stream.headersReceived(z15);
                DefaultHttp2ConnectionDecoder.this.verifyContentLength(http2Stream, 0, z14);
                DefaultHttp2ConnectionDecoder.this.encoder.flowController().updateDependencyTree(i13, i11, s10, z10);
                Http2Stream http2Stream2 = http2Stream;
                DefaultHttp2ConnectionDecoder.this.listener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z11);
                if (z11) {
                    DefaultHttp2ConnectionDecoder.this.lifecycleManager.closeStreamRemote(http2Stream2, channelHandlerContext.newSucceededFuture());
                }
            }
        }

        public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, boolean z10) throws Http2Exception {
            onHeadersRead(channelHandlerContext, i10, http2Headers, 0, 16, false, i11, z10);
        }

        public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.listener.onPingAckRead(channelHandlerContext, j10);
        }

        public void onPingRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
            if (DefaultHttp2ConnectionDecoder.this.autoAckPing) {
                DefaultHttp2ConnectionDecoder.this.encoder.writePing(channelHandlerContext, true, j10, channelHandlerContext.newPromise());
            }
            DefaultHttp2ConnectionDecoder.this.listener.onPingRead(channelHandlerContext, j10);
        }

        public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, short s10, boolean z10) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.encoder.flowController().updateDependencyTree(i10, i11, s10, z10);
            DefaultHttp2ConnectionDecoder.this.listener.onPriorityRead(channelHandlerContext, i10, i11, s10, z10);
        }

        public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, Http2Headers http2Headers, int i12) throws Http2Exception {
            if (!DefaultHttp2ConnectionDecoder.this.connection().isServer()) {
                Http2Stream stream = DefaultHttp2ConnectionDecoder.this.connection.stream(i10);
                if (!shouldIgnoreHeadersOrDataFrame(channelHandlerContext, i10, stream, false, "PUSH_PROMISE")) {
                    int i13 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[stream.state().ordinal()];
                    if (i13 != 1 && i13 != 2) {
                        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state for receiving push promise: %s", Integer.valueOf(stream.id()), stream.state());
                    } else if (!DefaultHttp2ConnectionDecoder.this.requestVerifier.isAuthoritative(channelHandlerContext, http2Headers)) {
                        throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not authoritative", Integer.valueOf(i10), Integer.valueOf(i11));
                    } else if (!DefaultHttp2ConnectionDecoder.this.requestVerifier.isCacheable(http2Headers)) {
                        throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be cacheable", Integer.valueOf(i10), Integer.valueOf(i11));
                    } else if (DefaultHttp2ConnectionDecoder.this.requestVerifier.isSafe(http2Headers)) {
                        DefaultHttp2ConnectionDecoder.this.connection.remote().reservePushStream(i11, stream);
                        DefaultHttp2ConnectionDecoder.this.listener.onPushPromiseRead(channelHandlerContext, i10, i11, http2Headers, i12);
                    } else {
                        throw Http2Exception.streamError(i11, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be safe", Integer.valueOf(i10), Integer.valueOf(i11));
                    }
                }
            } else {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A client cannot push.", new Object[0]);
            }
        }

        public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i10, long j10) throws Http2Exception {
            Http2Stream stream = DefaultHttp2ConnectionDecoder.this.connection.stream(i10);
            if (stream == null) {
                verifyStreamMayHaveExisted(i10, false, "RST_STREAM");
                return;
            }
            int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[stream.state().ordinal()];
            if (i11 == 4) {
                return;
            }
            if (i11 != 6) {
                DefaultHttp2ConnectionDecoder.this.listener.onRstStreamRead(channelHandlerContext, i10, j10);
                DefaultHttp2ConnectionDecoder.this.lifecycleManager.closeStream(stream, channelHandlerContext.newSucceededFuture());
                return;
            }
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "RST_STREAM received for IDLE stream %d", Integer.valueOf(i10));
        }

        public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
            Http2Settings pollSentSettings = DefaultHttp2ConnectionDecoder.this.encoder.pollSentSettings();
            if (pollSentSettings != null) {
                applyLocalSettings(pollSentSettings);
            }
            DefaultHttp2ConnectionDecoder.this.listener.onSettingsAckRead(channelHandlerContext);
        }

        public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
            if (DefaultHttp2ConnectionDecoder.this.settingsReceivedConsumer == null) {
                DefaultHttp2ConnectionDecoder.this.encoder.writeSettingsAck(channelHandlerContext, channelHandlerContext.newPromise());
                DefaultHttp2ConnectionDecoder.this.encoder.remoteSettings(http2Settings);
            } else {
                DefaultHttp2ConnectionDecoder.this.settingsReceivedConsumer.consumeReceivedSettings(http2Settings);
            }
            DefaultHttp2ConnectionDecoder.this.listener.onSettingsRead(channelHandlerContext, http2Settings);
        }

        public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i10, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.onUnknownFrame0(channelHandlerContext, b10, i10, http2Flags, byteBuf);
        }

        public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i10, int i11) throws Http2Exception {
            Http2Stream stream = DefaultHttp2ConnectionDecoder.this.connection.stream(i10);
            if (stream == null || stream.state() == Http2Stream.State.CLOSED || streamCreatedAfterGoAwaySent(i10)) {
                verifyStreamMayHaveExisted(i10, false, "WINDOW_UPDATE");
                return;
            }
            DefaultHttp2ConnectionDecoder.this.encoder.flowController().incrementWindowSize(stream, i11);
            DefaultHttp2ConnectionDecoder.this.listener.onWindowUpdateRead(channelHandlerContext, i10, i11);
        }
    }

    private final class PrefaceFrameListener implements Http2FrameListener {
        private PrefaceFrameListener() {
        }

        /* synthetic */ PrefaceFrameListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, AnonymousClass1 r22) {
            this();
        }

        private void verifyPrefaceReceived() throws Http2Exception {
            if (!DefaultHttp2ConnectionDecoder.this.prefaceReceived()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Received non-SETTINGS as first frame.", new Object[0]);
            }
        }

        public int onDataRead(ChannelHandlerContext channelHandlerContext, int i10, ByteBuf byteBuf, int i11, boolean z10) throws Http2Exception {
            verifyPrefaceReceived();
            return DefaultHttp2ConnectionDecoder.this.internalFrameListener.onDataRead(channelHandlerContext, i10, byteBuf, i11, z10);
        }

        public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.onGoAwayRead0(channelHandlerContext, i10, j10, byteBuf);
        }

        public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, short s10, boolean z10, int i12, boolean z11) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, s10, z10, i12, z11);
        }

        public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i10, Http2Headers http2Headers, int i11, boolean z10) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onHeadersRead(channelHandlerContext, i10, http2Headers, i11, z10);
        }

        public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onPingAckRead(channelHandlerContext, j10);
        }

        public void onPingRead(ChannelHandlerContext channelHandlerContext, long j10) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onPingRead(channelHandlerContext, j10);
        }

        public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, short s10, boolean z10) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onPriorityRead(channelHandlerContext, i10, i11, s10, z10);
        }

        public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i10, int i11, Http2Headers http2Headers, int i12) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onPushPromiseRead(channelHandlerContext, i10, i11, http2Headers, i12);
        }

        public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i10, long j10) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onRstStreamRead(channelHandlerContext, i10, j10);
        }

        public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onSettingsAckRead(channelHandlerContext);
        }

        public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
            if (!DefaultHttp2ConnectionDecoder.this.prefaceReceived()) {
                DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder = DefaultHttp2ConnectionDecoder.this;
                Http2FrameListener unused = defaultHttp2ConnectionDecoder.internalFrameListener = new FrameReadListener(defaultHttp2ConnectionDecoder, (AnonymousClass1) null);
            }
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onSettingsRead(channelHandlerContext, http2Settings);
        }

        public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b10, int i10, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
            DefaultHttp2ConnectionDecoder.this.onUnknownFrame0(channelHandlerContext, b10, i10, http2Flags, byteBuf);
        }

        public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i10, int i11) throws Http2Exception {
            verifyPrefaceReceived();
            DefaultHttp2ConnectionDecoder.this.internalFrameListener.onWindowUpdateRead(channelHandlerContext, i10, i11);
        }
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, Http2PromisedRequestVerifier.ALWAYS_VERIFY);
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, http2PromisedRequestVerifier, true);
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier, boolean z10) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, http2PromisedRequestVerifier, z10, true);
    }

    @Deprecated
    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier, boolean z10, boolean z11) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, http2PromisedRequestVerifier, z10, true, true);
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier, boolean z10, boolean z11, boolean z12) {
        this.internalFrameListener = new PrefaceFrameListener(this, (AnonymousClass1) null);
        this.validateHeaders = z12;
        this.autoAckPing = z11;
        if (z10) {
            this.settingsReceivedConsumer = null;
        } else if (http2ConnectionEncoder instanceof Http2SettingsReceivedConsumer) {
            this.settingsReceivedConsumer = (Http2SettingsReceivedConsumer) http2ConnectionEncoder;
        } else {
            throw new IllegalArgumentException("disabling autoAckSettings requires the encoder to be a " + Http2SettingsReceivedConsumer.class);
        }
        Http2Connection http2Connection2 = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        this.connection = http2Connection2;
        this.contentLengthKey = http2Connection2.newKey();
        this.frameReader = (Http2FrameReader) ObjectUtil.checkNotNull(http2FrameReader, "frameReader");
        this.encoder = (Http2ConnectionEncoder) ObjectUtil.checkNotNull(http2ConnectionEncoder, "encoder");
        this.requestVerifier = (Http2PromisedRequestVerifier) ObjectUtil.checkNotNull(http2PromisedRequestVerifier, "requestVerifier");
        if (http2Connection.local().flowController() == null) {
            http2Connection.local().flowController(new DefaultHttp2LocalFlowController(http2Connection));
        }
        http2Connection.local().flowController().frameWriter(http2ConnectionEncoder.frameWriter());
    }

    /* access modifiers changed from: private */
    public int unconsumedBytes(Http2Stream http2Stream) {
        return flowController().unconsumedBytes(http2Stream);
    }

    /* access modifiers changed from: private */
    public void verifyContentLength(Http2Stream http2Stream, int i10, boolean z10) throws Http2Exception {
        ContentLength contentLength = (ContentLength) http2Stream.getProperty(this.contentLengthKey);
        if (contentLength != null) {
            try {
                contentLength.increaseReceivedBytes(this.connection.isServer(), http2Stream.id(), i10, z10);
            } finally {
                if (z10) {
                    http2Stream.removeProperty(this.contentLengthKey);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public long calculateMaxHeaderListSizeGoAway(long j10) {
        return Http2CodecUtil.calculateMaxHeaderListSizeGoAway(j10);
    }

    public void close() {
        this.frameReader.close();
    }

    public Http2Connection connection() {
        return this.connection;
    }

    public void decodeFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Http2Exception {
        this.frameReader.readFrame(channelHandlerContext, byteBuf, this.internalFrameListener);
    }

    public final Http2LocalFlowController flowController() {
        return this.connection.local().flowController();
    }

    public Http2FrameListener frameListener() {
        return this.listener;
    }

    public void frameListener(Http2FrameListener http2FrameListener) {
        this.listener = (Http2FrameListener) ObjectUtil.checkNotNull(http2FrameListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public void lifecycleManager(Http2LifecycleManager http2LifecycleManager) {
        this.lifecycleManager = (Http2LifecycleManager) ObjectUtil.checkNotNull(http2LifecycleManager, "lifecycleManager");
    }

    public Http2Settings localSettings() {
        Http2Settings http2Settings = new Http2Settings();
        Http2FrameReader.Configuration configuration = this.frameReader.configuration();
        Http2HeadersDecoder.Configuration headersConfiguration = configuration.headersConfiguration();
        Http2FrameSizePolicy frameSizePolicy = configuration.frameSizePolicy();
        http2Settings.initialWindowSize(flowController().initialWindowSize());
        http2Settings.maxConcurrentStreams((long) this.connection.remote().maxActiveStreams());
        http2Settings.headerTableSize(headersConfiguration.maxHeaderTableSize());
        http2Settings.maxFrameSize(frameSizePolicy.maxFrameSize());
        http2Settings.maxHeaderListSize(headersConfiguration.maxHeaderListSize());
        if (!this.connection.isServer()) {
            http2Settings.pushEnabled(this.connection.local().allowPushTo());
        }
        return http2Settings;
    }

    /* access modifiers changed from: package-private */
    public void onGoAwayRead0(ChannelHandlerContext channelHandlerContext, int i10, long j10, ByteBuf byteBuf) throws Http2Exception {
        this.listener.onGoAwayRead(channelHandlerContext, i10, j10, byteBuf);
        this.connection.goAwayReceived(i10, j10, byteBuf);
    }

    /* access modifiers changed from: package-private */
    public void onUnknownFrame0(ChannelHandlerContext channelHandlerContext, byte b10, int i10, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
        this.listener.onUnknownFrame(channelHandlerContext, b10, i10, http2Flags, byteBuf);
    }

    public boolean prefaceReceived() {
        return FrameReadListener.class == this.internalFrameListener.getClass();
    }
}
