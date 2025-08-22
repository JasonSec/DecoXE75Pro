package io.netty.handler.codec.http.websocketx;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOutboundInvoker;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequestEncoder;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseDecoder;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.NetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.c;
import io.netty.util.internal.ObjectUtil;
import java.net.URI;
import java.nio.channels.ClosedChannelException;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class WebSocketClientHandshaker {
    protected static final int DEFAULT_FORCE_CLOSE_TIMEOUT_MILLIS = 10000;
    /* access modifiers changed from: private */
    public static final AtomicIntegerFieldUpdater<WebSocketClientHandshaker> FORCE_CLOSE_INIT_UPDATER = AtomicIntegerFieldUpdater.newUpdater(WebSocketClientHandshaker.class, "forceCloseInit");
    private static final String HTTPS_SCHEME_PREFIX = (HttpScheme.HTTPS + "://");
    private static final String HTTP_SCHEME_PREFIX = (HttpScheme.HTTP + "://");
    private final boolean absoluteUpgradeUrl;
    private volatile String actualSubprotocol;
    protected final HttpHeaders customHeaders;
    private final String expectedSubprotocol;
    /* access modifiers changed from: private */
    public volatile boolean forceCloseComplete;
    private volatile int forceCloseInit;
    private volatile long forceCloseTimeoutMillis;
    protected final boolean generateOriginHeader;
    private volatile boolean handshakeComplete;
    private final int maxFramePayloadLength;
    private final URI uri;
    private final WebSocketVersion version;

    protected WebSocketClientHandshaker(URI uri2, WebSocketVersion webSocketVersion, String str, HttpHeaders httpHeaders, int i10) {
        this(uri2, webSocketVersion, str, httpHeaders, i10, 10000);
    }

    protected WebSocketClientHandshaker(URI uri2, WebSocketVersion webSocketVersion, String str, HttpHeaders httpHeaders, int i10, long j10) {
        this(uri2, webSocketVersion, str, httpHeaders, i10, j10, false);
    }

    protected WebSocketClientHandshaker(URI uri2, WebSocketVersion webSocketVersion, String str, HttpHeaders httpHeaders, int i10, long j10, boolean z10) {
        this(uri2, webSocketVersion, str, httpHeaders, i10, j10, z10, true);
    }

    protected WebSocketClientHandshaker(URI uri2, WebSocketVersion webSocketVersion, String str, HttpHeaders httpHeaders, int i10, long j10, boolean z10, boolean z11) {
        this.forceCloseTimeoutMillis = 10000;
        this.uri = uri2;
        this.version = webSocketVersion;
        this.expectedSubprotocol = str;
        this.customHeaders = httpHeaders;
        this.maxFramePayloadLength = i10;
        this.forceCloseTimeoutMillis = j10;
        this.absoluteUpgradeUrl = z10;
        this.generateOriginHeader = z11;
    }

    private ChannelFuture close0(ChannelOutboundInvoker channelOutboundInvoker, Channel channel, CloseWebSocketFrame closeWebSocketFrame, ChannelPromise channelPromise) {
        channelOutboundInvoker.writeAndFlush(closeWebSocketFrame, channelPromise);
        final long j10 = this.forceCloseTimeoutMillis;
        if (j10 > 0 && channel.isActive() && this.forceCloseInit == 0) {
            final Channel channel2 = channel;
            final ChannelOutboundInvoker channelOutboundInvoker2 = channelOutboundInvoker;
            channelPromise.addListener(new ChannelFutureListener() {
                public void operationComplete(ChannelFuture channelFuture) {
                    if (channelFuture.isSuccess() && channel2.isActive() && WebSocketClientHandshaker.FORCE_CLOSE_INIT_UPDATER.compareAndSet(this, 0, 1)) {
                        final c<?> schedule = channel2.eventLoop().schedule((Runnable) new Runnable() {
                            public void run() {
                                if (channel2.isActive()) {
                                    channelOutboundInvoker2.close();
                                    boolean unused = WebSocketClientHandshaker.this.forceCloseComplete = true;
                                }
                            }
                        }, j10, TimeUnit.MILLISECONDS);
                        channel2.closeFuture().addListener(new ChannelFutureListener() {
                            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                                schedule.cancel(false);
                            }
                        });
                    }
                }
            });
        }
        return channelPromise;
    }

    private void setActualSubprotocol(String str) {
        this.actualSubprotocol = str;
    }

    private void setHandshakeComplete() {
        this.handshakeComplete = true;
    }

    static CharSequence websocketHostValue(URI uri2) {
        int port = uri2.getPort();
        if (port == -1) {
            return uri2.getHost();
        }
        String host = uri2.getHost();
        String scheme = uri2.getScheme();
        HttpScheme httpScheme = HttpScheme.HTTP;
        if (port == httpScheme.port()) {
            return (httpScheme.name().contentEquals(scheme) || WebSocketScheme.WS.name().contentEquals(scheme)) ? host : NetUtil.toSocketAddressString(host, port);
        }
        HttpScheme httpScheme2 = HttpScheme.HTTPS;
        return port == httpScheme2.port() ? (httpScheme2.name().contentEquals(scheme) || WebSocketScheme.WSS.name().contentEquals(scheme)) ? host : NetUtil.toSocketAddressString(host, port) : NetUtil.toSocketAddressString(host, port);
    }

    static CharSequence websocketOriginValue(URI uri2) {
        String str;
        String scheme = uri2.getScheme();
        int port = uri2.getPort();
        WebSocketScheme webSocketScheme = WebSocketScheme.WSS;
        if (webSocketScheme.name().contentEquals(scheme) || HttpScheme.HTTPS.name().contentEquals(scheme) || (scheme == null && port == webSocketScheme.port())) {
            str = HTTPS_SCHEME_PREFIX;
        } else {
            str = HTTP_SCHEME_PREFIX;
            webSocketScheme = WebSocketScheme.WS;
        }
        int port2 = webSocketScheme.port();
        String lowerCase = uri2.getHost().toLowerCase(Locale.US);
        if (port == port2 || port == -1) {
            return str + lowerCase;
        }
        return str + NetUtil.toSocketAddressString(lowerCase, port);
    }

    public String actualSubprotocol() {
        return this.actualSubprotocol;
    }

    public ChannelFuture close(Channel channel, CloseWebSocketFrame closeWebSocketFrame) {
        ObjectUtil.checkNotNull(channel, "channel");
        return close(channel, closeWebSocketFrame, channel.newPromise());
    }

    public ChannelFuture close(Channel channel, CloseWebSocketFrame closeWebSocketFrame, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(channel, "channel");
        return close0(channel, channel, closeWebSocketFrame, channelPromise);
    }

    public ChannelFuture close(ChannelHandlerContext channelHandlerContext, CloseWebSocketFrame closeWebSocketFrame) {
        ObjectUtil.checkNotNull(channelHandlerContext, "ctx");
        return close(channelHandlerContext, closeWebSocketFrame, channelHandlerContext.newPromise());
    }

    public ChannelFuture close(ChannelHandlerContext channelHandlerContext, CloseWebSocketFrame closeWebSocketFrame, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(channelHandlerContext, "ctx");
        return close0(channelHandlerContext, channelHandlerContext.channel(), closeWebSocketFrame, channelPromise);
    }

    public String expectedSubprotocol() {
        return this.expectedSubprotocol;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void finishHandshake(io.netty.channel.Channel r8, io.netty.handler.codec.http.FullHttpResponse r9) {
        /*
            r7 = this;
            r7.verify(r9)
            io.netty.handler.codec.http.HttpHeaders r0 = r9.headers()
            io.netty.util.AsciiString r1 = io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL
            java.lang.String r0 = r0.get((java.lang.CharSequence) r1)
            if (r0 == 0) goto L_0x0014
            java.lang.String r0 = r0.trim()
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            java.lang.String r1 = r7.expectedSubprotocol
            if (r1 == 0) goto L_0x001a
            goto L_0x001c
        L_0x001a:
            java.lang.String r1 = ""
        L_0x001c:
            boolean r2 = r1.isEmpty()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x002d
            if (r0 != 0) goto L_0x002d
            java.lang.String r1 = r7.expectedSubprotocol
            r7.setActualSubprotocol(r1)
        L_0x002b:
            r1 = r4
            goto L_0x0059
        L_0x002d:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x0058
            if (r0 == 0) goto L_0x0058
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0058
            java.lang.String r2 = ","
            java.lang.String[] r1 = r1.split(r2)
            int r2 = r1.length
            r5 = r3
        L_0x0043:
            if (r5 >= r2) goto L_0x0058
            r6 = r1[r5]
            java.lang.String r6 = r6.trim()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0055
            r7.setActualSubprotocol(r0)
            goto L_0x002b
        L_0x0055:
            int r5 = r5 + 1
            goto L_0x0043
        L_0x0058:
            r1 = r3
        L_0x0059:
            if (r1 == 0) goto L_0x00da
            r7.setHandshakeComplete()
            io.netty.channel.ChannelPipeline r9 = r8.pipeline()
            java.lang.Class<io.netty.handler.codec.http.HttpContentDecompressor> r0 = io.netty.handler.codec.http.HttpContentDecompressor.class
            io.netty.channel.ChannelHandler r0 = r9.get(r0)
            io.netty.handler.codec.http.HttpContentDecompressor r0 = (io.netty.handler.codec.http.HttpContentDecompressor) r0
            if (r0 == 0) goto L_0x006f
            r9.remove((io.netty.channel.ChannelHandler) r0)
        L_0x006f:
            java.lang.Class<io.netty.handler.codec.http.HttpObjectAggregator> r0 = io.netty.handler.codec.http.HttpObjectAggregator.class
            io.netty.channel.ChannelHandler r0 = r9.get(r0)
            io.netty.handler.codec.http.HttpObjectAggregator r0 = (io.netty.handler.codec.http.HttpObjectAggregator) r0
            if (r0 == 0) goto L_0x007c
            r9.remove((io.netty.channel.ChannelHandler) r0)
        L_0x007c:
            java.lang.Class<io.netty.handler.codec.http.HttpResponseDecoder> r0 = io.netty.handler.codec.http.HttpResponseDecoder.class
            io.netty.channel.ChannelHandlerContext r0 = r9.context((java.lang.Class<? extends io.netty.channel.ChannelHandler>) r0)
            java.lang.String r1 = "ws-decoder"
            if (r0 != 0) goto L_0x00b7
            java.lang.Class<io.netty.handler.codec.http.HttpClientCodec> r0 = io.netty.handler.codec.http.HttpClientCodec.class
            io.netty.channel.ChannelHandlerContext r0 = r9.context((java.lang.Class<? extends io.netty.channel.ChannelHandler>) r0)
            if (r0 == 0) goto L_0x00af
            io.netty.channel.ChannelHandler r2 = r0.handler()
            io.netty.handler.codec.http.HttpClientCodec r2 = (io.netty.handler.codec.http.HttpClientCodec) r2
            r2.removeOutboundHandler()
            java.lang.String r0 = r0.name()
            io.netty.handler.codec.http.websocketx.a r3 = r7.newWebsocketDecoder()
            r9.addAfter(r0, r1, r3)
            io.netty.channel.EventLoop r8 = r8.eventLoop()
            io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$2 r0 = new io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$2
            r0.<init>(r9, r2)
            r8.execute(r0)
            goto L_0x00d9
        L_0x00af:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "ChannelPipeline does not contain an HttpRequestEncoder or HttpClientCodec"
            r8.<init>(r9)
            throw r8
        L_0x00b7:
            java.lang.Class<io.netty.handler.codec.http.HttpRequestEncoder> r2 = io.netty.handler.codec.http.HttpRequestEncoder.class
            io.netty.channel.ChannelHandler r3 = r9.get(r2)
            if (r3 == 0) goto L_0x00c2
            r9.remove(r2)
        L_0x00c2:
            java.lang.String r2 = r0.name()
            io.netty.handler.codec.http.websocketx.a r3 = r7.newWebsocketDecoder()
            r9.addAfter(r2, r1, r3)
            io.netty.channel.EventLoop r8 = r8.eventLoop()
            io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$3 r1 = new io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$3
            r1.<init>(r9, r0)
            r8.execute(r1)
        L_0x00d9:
            return
        L_0x00da:
            io.netty.handler.codec.http.websocketx.WebSocketClientHandshakeException r8 = new io.netty.handler.codec.http.websocketx.WebSocketClientHandshakeException
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r3] = r0
            java.lang.String r0 = r7.expectedSubprotocol
            r1[r4] = r0
            java.lang.String r0 = "Invalid subprotocol. Actual: %s. Expected one of: %s"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r8.<init>(r0, r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.finishHandshake(io.netty.channel.Channel, io.netty.handler.codec.http.FullHttpResponse):void");
    }

    public long forceCloseTimeoutMillis() {
        return this.forceCloseTimeoutMillis;
    }

    public ChannelFuture handshake(Channel channel) {
        ObjectUtil.checkNotNull(channel, "channel");
        return handshake(channel, channel.newPromise());
    }

    public final ChannelFuture handshake(Channel channel, final ChannelPromise channelPromise) {
        ChannelPipeline pipeline = channel.pipeline();
        if (((HttpResponseDecoder) pipeline.get(HttpResponseDecoder.class)) == null && ((HttpClientCodec) pipeline.get(HttpClientCodec.class)) == null) {
            channelPromise.setFailure(new IllegalStateException("ChannelPipeline does not contain an HttpResponseDecoder or HttpClientCodec"));
            return channelPromise;
        }
        if (this.uri.getHost() == null) {
            HttpHeaders httpHeaders = this.customHeaders;
            if (httpHeaders == null || !httpHeaders.contains((CharSequence) HttpHeaderNames.HOST)) {
                channelPromise.setFailure(new IllegalArgumentException("Cannot generate the 'host' header value, webSocketURI should contain host or passed through customHeaders"));
                return channelPromise;
            } else if (this.generateOriginHeader) {
                HttpHeaders httpHeaders2 = this.customHeaders;
                AsciiString asciiString = HttpHeaderNames.ORIGIN;
                if (!httpHeaders2.contains((CharSequence) asciiString)) {
                    WebSocketVersion webSocketVersion = this.version;
                    String asciiString2 = (webSocketVersion == WebSocketVersion.V07 || webSocketVersion == WebSocketVersion.V08) ? HttpHeaderNames.SEC_WEBSOCKET_ORIGIN.toString() : asciiString.toString();
                    channelPromise.setFailure(new IllegalArgumentException("Cannot generate the '" + asciiString2 + "' header value, webSocketURI should contain host or disable generateOriginHeader or pass value through customHeaders"));
                    return channelPromise;
                }
            }
        }
        channel.writeAndFlush(newHandshakeRequest()).addListener(new ChannelFutureListener() {
            public void operationComplete(ChannelFuture channelFuture) {
                if (channelFuture.isSuccess()) {
                    ChannelPipeline pipeline = channelFuture.channel().pipeline();
                    ChannelHandlerContext context = pipeline.context((Class<? extends ChannelHandler>) HttpRequestEncoder.class);
                    if (context == null) {
                        context = pipeline.context((Class<? extends ChannelHandler>) HttpClientCodec.class);
                    }
                    if (context == null) {
                        channelPromise.setFailure(new IllegalStateException("ChannelPipeline does not contain an HttpRequestEncoder or HttpClientCodec"));
                        return;
                    }
                    pipeline.addAfter(context.name(), "ws-encoder", WebSocketClientHandshaker.this.newWebSocketEncoder());
                    channelPromise.setSuccess();
                    return;
                }
                channelPromise.setFailure(channelFuture.cause());
            }
        });
        return channelPromise;
    }

    /* access modifiers changed from: protected */
    public boolean isForceCloseComplete() {
        return this.forceCloseComplete;
    }

    public boolean isHandshakeComplete() {
        return this.handshakeComplete;
    }

    public int maxFramePayloadLength() {
        return this.maxFramePayloadLength;
    }

    /* access modifiers changed from: protected */
    public abstract FullHttpRequest newHandshakeRequest();

    /* access modifiers changed from: protected */
    public abstract b newWebSocketEncoder();

    /* access modifiers changed from: protected */
    public abstract a newWebsocketDecoder();

    public final ChannelFuture processHandshake(Channel channel, HttpResponse httpResponse) {
        return processHandshake(channel, httpResponse, channel.newPromise());
    }

    public final ChannelFuture processHandshake(final Channel channel, HttpResponse httpResponse, final ChannelPromise channelPromise) {
        if (httpResponse instanceof FullHttpResponse) {
            try {
                finishHandshake(channel, (FullHttpResponse) httpResponse);
                channelPromise.setSuccess();
            } catch (Throwable th2) {
                channelPromise.setFailure(th2);
            }
        } else {
            ChannelPipeline pipeline = channel.pipeline();
            ChannelHandlerContext context = pipeline.context((Class<? extends ChannelHandler>) HttpResponseDecoder.class);
            if (context == null && (context = pipeline.context((Class<? extends ChannelHandler>) HttpClientCodec.class)) == null) {
                return channelPromise.setFailure(new IllegalStateException("ChannelPipeline does not contain an HttpResponseDecoder or HttpClientCodec"));
            }
            String name = context.name();
            if (this.version == WebSocketVersion.V00) {
                pipeline.addAfter(context.name(), "httpAggregator", new HttpObjectAggregator(8192));
                name = "httpAggregator";
            }
            pipeline.addAfter(name, "handshaker", new ChannelInboundHandlerAdapter() {
                static final /* synthetic */ boolean $assertionsDisabled = false;
                private FullHttpResponse fullHttpResponse;

                private void handleHandshakeResponse(ChannelHandlerContext channelHandlerContext, HttpObject httpObject) {
                    if (httpObject instanceof FullHttpResponse) {
                        channelHandlerContext.pipeline().remove((ChannelHandler) this);
                        tryFinishHandshake((FullHttpResponse) httpObject);
                    } else if (httpObject instanceof LastHttpContent) {
                        FullHttpResponse fullHttpResponse2 = this.fullHttpResponse;
                        this.fullHttpResponse = null;
                        try {
                            channelHandlerContext.pipeline().remove((ChannelHandler) this);
                            tryFinishHandshake(fullHttpResponse2);
                        } finally {
                            fullHttpResponse2.release();
                        }
                    } else if (httpObject instanceof HttpResponse) {
                        HttpResponse httpResponse = (HttpResponse) httpObject;
                        this.fullHttpResponse = new DefaultFullHttpResponse(httpResponse.protocolVersion(), httpResponse.status(), Unpooled.EMPTY_BUFFER, httpResponse.headers(), (HttpHeaders) EmptyHttpHeaders.INSTANCE);
                        if (httpResponse.decoderResult().isFailure()) {
                            this.fullHttpResponse.setDecoderResult(httpResponse.decoderResult());
                        }
                    }
                }

                private void releaseFullHttpResponse() {
                    FullHttpResponse fullHttpResponse2 = this.fullHttpResponse;
                    if (fullHttpResponse2 != null) {
                        fullHttpResponse2.release();
                        this.fullHttpResponse = null;
                    }
                }

                private void tryFinishHandshake(FullHttpResponse fullHttpResponse2) {
                    try {
                        WebSocketClientHandshaker.this.finishHandshake(channel, fullHttpResponse2);
                        channelPromise.setSuccess();
                    } catch (Throwable th2) {
                        channelPromise.setFailure(th2);
                    }
                }

                public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
                    try {
                        if (!channelPromise.isDone()) {
                            channelPromise.tryFailure(new ClosedChannelException());
                        }
                        channelHandlerContext.fireChannelInactive();
                    } finally {
                        releaseFullHttpResponse();
                    }
                }

                public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
                    if (obj instanceof HttpObject) {
                        try {
                            handleHandshakeResponse(channelHandlerContext, (HttpObject) obj);
                        } finally {
                            ReferenceCountUtil.release(obj);
                        }
                    } else {
                        super.channelRead(channelHandlerContext, obj);
                    }
                }

                public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
                    channelHandlerContext.pipeline().remove((ChannelHandler) this);
                    channelPromise.setFailure(th2);
                }

                public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
                    releaseFullHttpResponse();
                }
            });
            context.fireChannelRead(ReferenceCountUtil.retain(httpResponse));
        }
        return channelPromise;
    }

    public WebSocketClientHandshaker setForceCloseTimeoutMillis(long j10) {
        this.forceCloseTimeoutMillis = j10;
        return this;
    }

    /* access modifiers changed from: protected */
    public String upgradeUrl(URI uri2) {
        if (this.absoluteUpgradeUrl) {
            return uri2.toString();
        }
        String rawPath = uri2.getRawPath();
        if (rawPath == null || rawPath.isEmpty()) {
            rawPath = b.K;
        }
        String rawQuery = uri2.getRawQuery();
        if (rawQuery == null || rawQuery.isEmpty()) {
            return rawPath;
        }
        return rawPath + '?' + rawQuery;
    }

    public URI uri() {
        return this.uri;
    }

    /* access modifiers changed from: protected */
    public abstract void verify(FullHttpResponse fullHttpResponse);

    public WebSocketVersion version() {
        return this.version;
    }
}
