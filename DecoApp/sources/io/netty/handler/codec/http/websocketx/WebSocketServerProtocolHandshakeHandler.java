package io.netty.handler.codec.http.websocketx;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.ssl.SslHandler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.a;
import io.netty.util.concurrent.c;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

class WebSocketServerProtocolHandshakeHandler extends ChannelInboundHandlerAdapter {
    /* access modifiers changed from: private */
    public ChannelHandlerContext ctx;
    private ChannelPromise handshakePromise;
    private boolean isWebSocketPath;
    private final WebSocketServerProtocolConfig serverConfig;

    WebSocketServerProtocolHandshakeHandler(WebSocketServerProtocolConfig webSocketServerProtocolConfig) {
        this.serverConfig = (WebSocketServerProtocolConfig) ObjectUtil.checkNotNull(webSocketServerProtocolConfig, "serverConfig");
    }

    private void applyHandshakeTimeout() {
        final ChannelPromise channelPromise = this.handshakePromise;
        long handshakeTimeoutMillis = this.serverConfig.handshakeTimeoutMillis();
        if (handshakeTimeoutMillis > 0 && !channelPromise.isDone()) {
            final c<?> schedule = this.ctx.executor().schedule((Runnable) new Runnable() {
                public void run() {
                    if (!channelPromise.isDone() && channelPromise.tryFailure(new WebSocketServerHandshakeException("handshake timed out"))) {
                        WebSocketServerProtocolHandshakeHandler.this.ctx.flush().fireUserEventTriggered(WebSocketServerProtocolHandler.ServerHandshakeStateEvent.HANDSHAKE_TIMEOUT).close();
                    }
                }
            }, handshakeTimeoutMillis, TimeUnit.MILLISECONDS);
            channelPromise.addListener(new a<Void>() {
                public void operationComplete(Future<Void> future) {
                    schedule.cancel(false);
                }
            });
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r3 = r3.charAt(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean checkNextUri(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            int r4 = r4.length()
            int r0 = r3.length()
            r1 = 1
            if (r0 <= r4) goto L_0x0019
            char r3 = r3.charAt(r4)
            r4 = 47
            if (r3 == r4) goto L_0x0019
            r4 = 63
            if (r3 != r4) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r1 = 0
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.checkNextUri(java.lang.String, java.lang.String):boolean");
    }

    private static String getWebSocketLocation(ChannelPipeline channelPipeline, HttpRequest httpRequest, String str) {
        String str2 = channelPipeline.get(SslHandler.class) != null ? "wss" : "ws";
        String str3 = httpRequest.headers().get((CharSequence) HttpHeaderNames.HOST);
        return str2 + "://" + str3 + str;
    }

    private boolean isWebSocketPath(HttpRequest httpRequest) {
        String websocketPath = this.serverConfig.websocketPath();
        String uri = httpRequest.uri();
        return this.serverConfig.checkStartsWith() ? uri.startsWith(websocketPath) && (b.K.equals(websocketPath) || checkNextUri(uri, websocketPath)) : uri.equals(websocketPath);
    }

    private static void sendHttpResponse(ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, HttpResponse httpResponse) {
        ChannelFuture writeAndFlush = channelHandlerContext.writeAndFlush(httpResponse);
        if (!HttpUtil.isKeepAlive(httpRequest) || httpResponse.status().code() != 200) {
            writeAndFlush.addListener(ChannelFutureListener.CLOSE);
        }
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        HttpObject httpObject = (HttpObject) obj;
        if (httpObject instanceof HttpRequest) {
            HttpRequest httpRequest = (HttpRequest) httpObject;
            boolean isWebSocketPath2 = isWebSocketPath(httpRequest);
            this.isWebSocketPath = isWebSocketPath2;
            if (!isWebSocketPath2) {
                channelHandlerContext.fireChannelRead(obj);
                return;
            }
            try {
                final WebSocketServerHandshaker newHandshaker = new WebSocketServerHandshakerFactory(getWebSocketLocation(channelHandlerContext.pipeline(), httpRequest, this.serverConfig.websocketPath()), this.serverConfig.subprotocols(), this.serverConfig.decoderConfig()).newHandshaker(httpRequest);
                final ChannelPromise channelPromise = this.handshakePromise;
                if (newHandshaker == null) {
                    WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(channelHandlerContext.channel());
                } else {
                    WebSocketServerProtocolHandler.setHandshaker(channelHandlerContext.channel(), newHandshaker);
                    channelHandlerContext.pipeline().remove((ChannelHandler) this);
                    final ChannelHandlerContext channelHandlerContext2 = channelHandlerContext;
                    final HttpRequest httpRequest2 = httpRequest;
                    newHandshaker.handshake(channelHandlerContext.channel(), httpRequest).addListener(new ChannelFutureListener() {
                        public void operationComplete(ChannelFuture channelFuture) {
                            if (!channelFuture.isSuccess()) {
                                channelPromise.tryFailure(channelFuture.cause());
                                channelHandlerContext2.fireExceptionCaught(channelFuture.cause());
                                return;
                            }
                            channelPromise.trySuccess();
                            channelHandlerContext2.fireUserEventTriggered(WebSocketServerProtocolHandler.ServerHandshakeStateEvent.HANDSHAKE_COMPLETE);
                            channelHandlerContext2.fireUserEventTriggered(new WebSocketServerProtocolHandler.HandshakeComplete(httpRequest2.uri(), httpRequest2.headers(), newHandshaker.selectedSubprotocol()));
                        }
                    });
                    applyHandshakeTimeout();
                }
            } finally {
                ReferenceCountUtil.release(httpRequest);
            }
        } else if (!this.isWebSocketPath) {
            channelHandlerContext.fireChannelRead(obj);
        } else {
            ReferenceCountUtil.release(obj);
        }
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
        this.handshakePromise = channelHandlerContext.newPromise();
    }
}
