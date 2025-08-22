package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.http.HttpClientUpgradeHandler;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public final class HttpClientCodec extends CombinedChannelDuplexHandler<HttpResponseDecoder, HttpRequestEncoder> implements HttpClientUpgradeHandler.SourceCodec {
    public static final boolean DEFAULT_FAIL_ON_MISSING_RESPONSE = false;
    public static final boolean DEFAULT_PARSE_HTTP_AFTER_CONNECT_REQUEST = false;
    /* access modifiers changed from: private */
    public boolean done;
    /* access modifiers changed from: private */
    public final boolean failOnMissingResponse;
    /* access modifiers changed from: private */
    public final boolean parseHttpAfterConnectRequest;
    /* access modifiers changed from: private */
    public final Queue<HttpMethod> queue;
    /* access modifiers changed from: private */
    public final AtomicLong requestResponseCounter;

    private final class Decoder extends HttpResponseDecoder {
        Decoder(HttpDecoderConfig httpDecoderConfig) {
            super(httpDecoderConfig);
        }

        private void decrement(Object obj) {
            if (obj != null && (obj instanceof LastHttpContent)) {
                HttpClientCodec.this.requestResponseCounter.decrementAndGet();
            }
        }

        public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
            super.channelInactive(channelHandlerContext);
            if (HttpClientCodec.this.failOnMissingResponse) {
                long j10 = HttpClientCodec.this.requestResponseCounter.get();
                if (j10 > 0) {
                    channelHandlerContext.fireExceptionCaught(new PrematureChannelClosureException("channel gone inactive with " + j10 + " missing response(s)"));
                }
            }
        }

        /* access modifiers changed from: protected */
        public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
            if (HttpClientCodec.this.done) {
                int actualReadableBytes = actualReadableBytes();
                if (actualReadableBytes != 0) {
                    list.add(byteBuf.readBytes(actualReadableBytes));
                    return;
                }
                return;
            }
            super.decode(channelHandlerContext, byteBuf, list);
            if (HttpClientCodec.this.failOnMissingResponse) {
                int size = list.size();
                for (int size2 = list.size(); size2 < size; size2++) {
                    decrement(list.get(size2));
                }
            }
        }

        /* access modifiers changed from: protected */
        public boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
            HttpMethod httpMethod = (HttpMethod) HttpClientCodec.this.queue.poll();
            HttpResponseStatus status = ((HttpResponse) httpMessage).status();
            HttpStatusClass codeClass = status.codeClass();
            int code = status.code();
            if (codeClass == HttpStatusClass.INFORMATIONAL) {
                return super.isContentAlwaysEmpty(httpMessage);
            }
            if (httpMethod != null) {
                char charAt = httpMethod.name().charAt(0);
                if (charAt != 'C') {
                    if (charAt == 'H' && HttpMethod.HEAD.equals(httpMethod)) {
                        return true;
                    }
                } else if (code == 200 && HttpMethod.CONNECT.equals(httpMethod)) {
                    if (!HttpClientCodec.this.parseHttpAfterConnectRequest) {
                        boolean unused = HttpClientCodec.this.done = true;
                        HttpClientCodec.this.queue.clear();
                    }
                    return true;
                }
            }
            return super.isContentAlwaysEmpty(httpMessage);
        }
    }

    private final class Encoder extends HttpRequestEncoder {
        boolean upgraded;

        private Encoder() {
        }

        /* access modifiers changed from: protected */
        public void encode(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
            if (this.upgraded) {
                list.add(obj);
                return;
            }
            if (obj instanceof HttpRequest) {
                HttpClientCodec.this.queue.offer(((HttpRequest) obj).method());
            }
            super.encode(channelHandlerContext, obj, list);
            if (HttpClientCodec.this.failOnMissingResponse && !HttpClientCodec.this.done && (obj instanceof LastHttpContent)) {
                HttpClientCodec.this.requestResponseCounter.incrementAndGet();
            }
        }
    }

    public HttpClientCodec() {
        this(new HttpDecoderConfig(), false, false);
    }

    public HttpClientCodec(int i10, int i11, int i12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12), false, false);
    }

    public HttpClientCodec(int i10, int i11, int i12, boolean z10) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12), false, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11), false, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11).setInitialBufferSize(i13), false, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11).setInitialBufferSize(i13), z12, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12, boolean z13) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z13), z12, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12, boolean z13, boolean z14) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11).setInitialBufferSize(i13).setAllowDuplicateContentLengths(z13).setAllowPartialChunks(z14), z12, z10);
    }

    @Deprecated
    public HttpClientCodec(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12) {
        this(new HttpDecoderConfig().setMaxInitialLineLength(i10).setMaxHeaderSize(i11).setMaxChunkSize(i12).setValidateHeaders(z11), z12, z10);
    }

    public HttpClientCodec(HttpDecoderConfig httpDecoderConfig, boolean z10, boolean z11) {
        this.queue = new ArrayDeque();
        this.requestResponseCounter = new AtomicLong();
        init(new Decoder(httpDecoderConfig), new Encoder());
        this.parseHttpAfterConnectRequest = z10;
        this.failOnMissingResponse = z11;
    }

    public boolean isSingleDecode() {
        return ((HttpResponseDecoder) inboundHandler()).isSingleDecode();
    }

    public void prepareUpgradeFrom(ChannelHandlerContext channelHandlerContext) {
        ((Encoder) outboundHandler()).upgraded = true;
    }

    public void setSingleDecode(boolean z10) {
        ((HttpResponseDecoder) inboundHandler()).setSingleDecode(z10);
    }

    public void upgradeFrom(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.pipeline().remove((ChannelHandler) this);
    }
}
