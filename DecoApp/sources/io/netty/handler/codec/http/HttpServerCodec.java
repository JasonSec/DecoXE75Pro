package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import io.netty.handler.codec.http.HttpServerUpgradeHandler;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public final class HttpServerCodec extends CombinedChannelDuplexHandler<HttpRequestDecoder, HttpResponseEncoder> implements HttpServerUpgradeHandler.SourceCodec {
    /* access modifiers changed from: private */
    public final Queue<HttpMethod> queue;

    private final class HttpServerRequestDecoder extends HttpRequestDecoder {
        HttpServerRequestDecoder(HttpDecoderConfig httpDecoderConfig) {
            super(httpDecoderConfig);
        }

        /* access modifiers changed from: protected */
        public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
            super.decode(channelHandlerContext, byteBuf, list);
            int size = list.size();
            for (int size2 = list.size(); size2 < size; size2++) {
                Object obj = list.get(size2);
                if (obj instanceof HttpRequest) {
                    HttpServerCodec.this.queue.add(((HttpRequest) obj).method());
                }
            }
        }
    }

    private final class HttpServerResponseEncoder extends HttpResponseEncoder {
        private HttpMethod method;

        private HttpServerResponseEncoder() {
        }

        /* access modifiers changed from: protected */
        public boolean isContentAlwaysEmpty(HttpResponse httpResponse) {
            HttpMethod httpMethod = (HttpMethod) HttpServerCodec.this.queue.poll();
            this.method = httpMethod;
            return HttpMethod.HEAD.equals(httpMethod) || super.isContentAlwaysEmpty(httpResponse);
        }

        /* access modifiers changed from: protected */
        public void sanitizeHeadersBeforeEncode(HttpResponse httpResponse, boolean z10) {
            if (z10 || !HttpMethod.CONNECT.equals(this.method) || httpResponse.status().codeClass() != HttpStatusClass.SUCCESS) {
                super.sanitizeHeadersBeforeEncode(httpResponse, z10);
            } else {
                httpResponse.headers().remove((CharSequence) HttpHeaderNames.TRANSFER_ENCODING);
            }
        }
    }

    public HttpServerCodec() {
        this(4096, 8192, 8192);
    }

    public HttpServerCodec(int i10, int i11, int i12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12));
    }

    @Deprecated
    public HttpServerCodec(int i10, int i11, int i12, boolean z10) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z10));
    }

    @Deprecated
    public HttpServerCodec(int i10, int i11, int i12, boolean z10, int i13) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z10).setInitialBufferSize(i13));
    }

    @Deprecated
    public HttpServerCodec(int i10, int i11, int i12, boolean z10, int i13, boolean z11) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z10).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z11));
    }

    @Deprecated
    public HttpServerCodec(int i10, int i11, int i12, boolean z10, int i13, boolean z11, boolean z12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z10).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z11).setAllowPartialChunks(z12));
    }

    public HttpServerCodec(HttpDecoderConfig httpDecoderConfig) {
        this.queue = new ArrayDeque();
        init(new HttpServerRequestDecoder(httpDecoderConfig), new HttpServerResponseEncoder());
    }

    public void upgradeFrom(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.pipeline().remove((ChannelHandler) this);
    }
}
