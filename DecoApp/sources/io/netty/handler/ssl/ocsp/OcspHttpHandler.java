package io.netty.handler.ssl.ocsp;

import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.g;

final class OcspHttpHandler extends SimpleChannelInboundHandler<FullHttpResponse> {
    private static final InternalLogger LOGGER = InternalLoggerFactory.getInstance((Class<?>) OcspHttpHandler.class);
    public static final String OCSP_REQUEST_TYPE = "application/ocsp-request";
    public static final String OCSP_RESPONSE_TYPE = "application/ocsp-response";
    private final Promise<g> responseFuture;

    OcspHttpHandler(Promise<g> promise) {
        this.responseFuture = (Promise) ObjectUtil.checkNotNull(promise, "ResponsePromise");
    }

    /* access modifiers changed from: protected */
    public void channelRead0(ChannelHandlerContext channelHandlerContext, FullHttpResponse fullHttpResponse) throws Exception {
        try {
            InternalLogger internalLogger = LOGGER;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Received OCSP HTTP Response: {}", (Object) fullHttpResponse);
            }
            String str = fullHttpResponse.headers().get((CharSequence) HttpHeaderNames.CONTENT_TYPE);
            if (str == null) {
                throw new OCSPException("HTTP Response does not contain 'CONTENT-TYPE' header");
            } else if (!str.equalsIgnoreCase(OCSP_RESPONSE_TYPE)) {
                throw new OCSPException("Response Content-Type was: " + str + "; Expected: " + OCSP_RESPONSE_TYPE);
            } else if (fullHttpResponse.status() == HttpResponseStatus.OK) {
                this.responseFuture.trySuccess(new g(ByteBufUtil.getBytes(fullHttpResponse.content())));
            } else {
                throw new IllegalArgumentException("HTTP Response Code was: " + fullHttpResponse.status().code() + "; Expected: 200");
            }
        } finally {
            channelHandlerContext.channel().close();
        }
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) {
        this.responseFuture.tryFailure(th2);
    }
}
