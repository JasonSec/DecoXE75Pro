package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.util.AsciiString;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.URI;

public class WebSocketClientHandshaker13 extends WebSocketClientHandshaker {
    public static final String MAGIC_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) WebSocketClientHandshaker13.class);
    private final boolean allowExtensions;
    private final boolean allowMaskMismatch;
    private String expectedChallengeResponseString;
    private final boolean performMasking;

    public WebSocketClientHandshaker13(URI uri, WebSocketVersion webSocketVersion, String str, boolean z10, HttpHeaders httpHeaders, int i10) {
        this(uri, webSocketVersion, str, z10, httpHeaders, i10, true, false);
    }

    public WebSocketClientHandshaker13(URI uri, WebSocketVersion webSocketVersion, String str, boolean z10, HttpHeaders httpHeaders, int i10, boolean z11, boolean z12) {
        this(uri, webSocketVersion, str, z10, httpHeaders, i10, z11, z12, 10000);
    }

    public WebSocketClientHandshaker13(URI uri, WebSocketVersion webSocketVersion, String str, boolean z10, HttpHeaders httpHeaders, int i10, boolean z11, boolean z12, long j10) {
        this(uri, webSocketVersion, str, z10, httpHeaders, i10, z11, z12, j10, false);
    }

    WebSocketClientHandshaker13(URI uri, WebSocketVersion webSocketVersion, String str, boolean z10, HttpHeaders httpHeaders, int i10, boolean z11, boolean z12, long j10, boolean z13) {
        this(uri, webSocketVersion, str, z10, httpHeaders, i10, z11, z12, j10, z13, true);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WebSocketClientHandshaker13(URI uri, WebSocketVersion webSocketVersion, String str, boolean z10, HttpHeaders httpHeaders, int i10, boolean z11, boolean z12, long j10, boolean z13, boolean z14) {
        super(uri, webSocketVersion, str, httpHeaders, i10, j10, z13, z14);
        this.allowExtensions = z10;
        this.performMasking = z11;
        this.allowMaskMismatch = z12;
    }

    public boolean isAllowExtensions() {
        return this.allowExtensions;
    }

    public boolean isAllowMaskMismatch() {
        return this.allowMaskMismatch;
    }

    public boolean isPerformMasking() {
        return this.performMasking;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x005e, code lost:
        if (r3.contains((java.lang.CharSequence) r4) == false) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.netty.handler.codec.http.FullHttpRequest newHandshakeRequest() {
        /*
            r7 = this;
            java.net.URI r0 = r7.uri()
            r1 = 16
            byte[] r1 = io.netty.handler.codec.http.websocketx.WebSocketUtil.randomBytes(r1)
            java.lang.String r1 = io.netty.handler.codec.http.websocketx.WebSocketUtil.base64(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r3 = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.nio.charset.Charset r3 = io.netty.util.CharsetUtil.US_ASCII
            byte[] r2 = r2.getBytes(r3)
            byte[] r2 = io.netty.handler.codec.http.websocketx.WebSocketUtil.sha1(r2)
            java.lang.String r2 = io.netty.handler.codec.http.websocketx.WebSocketUtil.base64(r2)
            r7.expectedChallengeResponseString = r2
            io.netty.util.internal.logging.InternalLogger r2 = logger
            boolean r3 = r2.isDebugEnabled()
            if (r3 == 0) goto L_0x003e
            java.lang.String r3 = "WebSocket version 13 client handshake key: {}, expected response: {}"
            java.lang.String r4 = r7.expectedChallengeResponseString
            r2.debug(r3, r1, r4)
        L_0x003e:
            io.netty.handler.codec.http.DefaultFullHttpRequest r2 = new io.netty.handler.codec.http.DefaultFullHttpRequest
            io.netty.handler.codec.http.HttpVersion r3 = io.netty.handler.codec.http.HttpVersion.HTTP_1_1
            io.netty.handler.codec.http.HttpMethod r4 = io.netty.handler.codec.http.HttpMethod.GET
            java.lang.String r5 = r7.upgradeUrl(r0)
            io.netty.buffer.ByteBuf r6 = io.netty.buffer.Unpooled.EMPTY_BUFFER
            r2.<init>((io.netty.handler.codec.http.HttpVersion) r3, (io.netty.handler.codec.http.HttpMethod) r4, (java.lang.String) r5, (io.netty.buffer.ByteBuf) r6)
            io.netty.handler.codec.http.HttpHeaders r3 = r2.headers()
            io.netty.handler.codec.http.HttpHeaders r4 = r7.customHeaders
            if (r4 == 0) goto L_0x0061
            r3.add(r4)
            io.netty.util.AsciiString r4 = io.netty.handler.codec.http.HttpHeaderNames.HOST
            boolean r5 = r3.contains((java.lang.CharSequence) r4)
            if (r5 != 0) goto L_0x006a
            goto L_0x0063
        L_0x0061:
            io.netty.util.AsciiString r4 = io.netty.handler.codec.http.HttpHeaderNames.HOST
        L_0x0063:
            java.lang.CharSequence r5 = io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.websocketHostValue(r0)
            r3.set((java.lang.CharSequence) r4, (java.lang.Object) r5)
        L_0x006a:
            io.netty.util.AsciiString r4 = io.netty.handler.codec.http.HttpHeaderNames.UPGRADE
            io.netty.util.AsciiString r5 = io.netty.handler.codec.http.HttpHeaderValues.WEBSOCKET
            io.netty.handler.codec.http.HttpHeaders r4 = r3.set((java.lang.CharSequence) r4, (java.lang.Object) r5)
            io.netty.util.AsciiString r5 = io.netty.handler.codec.http.HttpHeaderNames.CONNECTION
            io.netty.util.AsciiString r6 = io.netty.handler.codec.http.HttpHeaderValues.UPGRADE
            io.netty.handler.codec.http.HttpHeaders r4 = r4.set((java.lang.CharSequence) r5, (java.lang.Object) r6)
            io.netty.util.AsciiString r5 = io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_KEY
            r4.set((java.lang.CharSequence) r5, (java.lang.Object) r1)
            boolean r1 = r7.generateOriginHeader
            if (r1 == 0) goto L_0x0092
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.ORIGIN
            boolean r4 = r3.contains((java.lang.CharSequence) r1)
            if (r4 != 0) goto L_0x0092
            java.lang.CharSequence r0 = io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.websocketOriginValue(r0)
            r3.set((java.lang.CharSequence) r1, (java.lang.Object) r0)
        L_0x0092:
            java.lang.String r0 = r7.expectedSubprotocol()
            if (r0 == 0) goto L_0x00a3
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x00a3
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL
            r3.set((java.lang.CharSequence) r1, (java.lang.Object) r0)
        L_0x00a3:
            io.netty.util.AsciiString r0 = io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_VERSION
            io.netty.handler.codec.http.websocketx.WebSocketVersion r1 = r7.version()
            io.netty.util.AsciiString r1 = r1.toAsciiString()
            r3.set((java.lang.CharSequence) r0, (java.lang.Object) r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker13.newHandshakeRequest():io.netty.handler.codec.http.FullHttpRequest");
    }

    /* access modifiers changed from: protected */
    public b newWebSocketEncoder() {
        return new WebSocket13FrameEncoder(this.performMasking);
    }

    /* access modifiers changed from: protected */
    public a newWebsocketDecoder() {
        return new WebSocket13FrameDecoder(false, this.allowExtensions, maxFramePayloadLength(), this.allowMaskMismatch);
    }

    public WebSocketClientHandshaker13 setForceCloseTimeoutMillis(long j10) {
        super.setForceCloseTimeoutMillis(j10);
        return this;
    }

    /* access modifiers changed from: protected */
    public void verify(FullHttpResponse fullHttpResponse) {
        HttpResponseStatus status = fullHttpResponse.status();
        if (HttpResponseStatus.SWITCHING_PROTOCOLS.equals(status)) {
            HttpHeaders headers = fullHttpResponse.headers();
            String str = headers.get((CharSequence) HttpHeaderNames.UPGRADE);
            if (HttpHeaderValues.WEBSOCKET.contentEqualsIgnoreCase(str)) {
                AsciiString asciiString = HttpHeaderNames.CONNECTION;
                if (headers.containsValue(asciiString, HttpHeaderValues.UPGRADE, true)) {
                    String str2 = headers.get((CharSequence) HttpHeaderNames.SEC_WEBSOCKET_ACCEPT);
                    if (str2 == null || !str2.equals(this.expectedChallengeResponseString)) {
                        throw new WebSocketClientHandshakeException(String.format("Invalid challenge. Actual: %s. Expected: %s", new Object[]{str2, this.expectedChallengeResponseString}), fullHttpResponse);
                    }
                    return;
                }
                throw new WebSocketClientHandshakeException("Invalid handshake response connection: " + headers.get((CharSequence) asciiString), fullHttpResponse);
            }
            throw new WebSocketClientHandshakeException("Invalid handshake response upgrade: " + str, fullHttpResponse);
        }
        throw new WebSocketClientHandshakeException("Invalid handshake response getStatus: " + status, fullHttpResponse);
    }
}
