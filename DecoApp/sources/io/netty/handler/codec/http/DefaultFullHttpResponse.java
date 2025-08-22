package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;

public class DefaultFullHttpResponse extends DefaultHttpResponse implements FullHttpResponse {
    private final ByteBuf content;
    private int hash;
    private final HttpHeaders trailingHeaders;

    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus) {
        this(httpVersion, httpResponseStatus, Unpooled.buffer(0), (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory(), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory());
    }

    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, ByteBuf byteBuf) {
        this(httpVersion, httpResponseStatus, byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory(), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory());
    }

    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, ByteBuf byteBuf, HttpHeaders httpHeaders, HttpHeaders httpHeaders2) {
        super(httpVersion, httpResponseStatus, httpHeaders);
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
        this.trailingHeaders = (HttpHeaders) ObjectUtil.checkNotNull(httpHeaders2, "trailingHeaders");
    }

    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, ByteBuf byteBuf, HttpHeadersFactory httpHeadersFactory, HttpHeadersFactory httpHeadersFactory2) {
        this(httpVersion, httpResponseStatus, byteBuf, httpHeadersFactory.newHeaders(), httpHeadersFactory2.newHeaders());
    }

    @Deprecated
    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, ByteBuf byteBuf, boolean z10) {
        this(httpVersion, httpResponseStatus, byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    @Deprecated
    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, ByteBuf byteBuf, boolean z10, boolean z11) {
        this(httpVersion, httpResponseStatus, byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10).withCombiningHeaders(z11), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10).withCombiningHeaders(z11));
    }

    @Deprecated
    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, boolean z10) {
        this(httpVersion, httpResponseStatus, Unpooled.buffer(0), (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    @Deprecated
    public DefaultFullHttpResponse(HttpVersion httpVersion, HttpResponseStatus httpResponseStatus, boolean z10, boolean z11) {
        this(httpVersion, httpResponseStatus, Unpooled.buffer(0), (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10).withCombiningHeaders(z11), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10).withCombiningHeaders(z11));
    }

    public ByteBuf content() {
        return this.content;
    }

    public FullHttpResponse copy() {
        return replace(content().copy());
    }

    public FullHttpResponse duplicate() {
        return replace(content().duplicate());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultFullHttpResponse)) {
            return false;
        }
        DefaultFullHttpResponse defaultFullHttpResponse = (DefaultFullHttpResponse) obj;
        return super.equals(defaultFullHttpResponse) && content().equals(defaultFullHttpResponse.content()) && trailingHeaders().equals(defaultFullHttpResponse.trailingHeaders());
    }

    public int hashCode() {
        int i10;
        int i11 = this.hash;
        if (i11 != 0) {
            return i11;
        }
        if (ByteBufUtil.isAccessible(content())) {
            try {
                i10 = content().hashCode() + 31;
            } catch (IllegalReferenceCountException unused) {
            }
            int hashCode = (((i10 * 31) + trailingHeaders().hashCode()) * 31) + super.hashCode();
            this.hash = hashCode;
            return hashCode;
        }
        i10 = 31;
        int hashCode2 = (((i10 * 31) + trailingHeaders().hashCode()) * 31) + super.hashCode();
        this.hash = hashCode2;
        return hashCode2;
    }

    public int refCnt() {
        return this.content.refCnt();
    }

    public boolean release() {
        return this.content.release();
    }

    public boolean release(int i10) {
        return this.content.release(i10);
    }

    public FullHttpResponse replace(ByteBuf byteBuf) {
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(protocolVersion(), status(), byteBuf, headers().copy(), trailingHeaders().copy());
        defaultFullHttpResponse.setDecoderResult(decoderResult());
        return defaultFullHttpResponse;
    }

    public FullHttpResponse retain() {
        this.content.retain();
        return this;
    }

    public FullHttpResponse retain(int i10) {
        this.content.retain(i10);
        return this;
    }

    public FullHttpResponse retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public FullHttpResponse setProtocolVersion(HttpVersion httpVersion) {
        super.setProtocolVersion(httpVersion);
        return this;
    }

    public FullHttpResponse setStatus(HttpResponseStatus httpResponseStatus) {
        super.setStatus(httpResponseStatus);
        return this;
    }

    public String toString() {
        return HttpMessageUtil.appendFullResponse(new StringBuilder(256), this).toString();
    }

    public FullHttpResponse touch() {
        this.content.touch();
        return this;
    }

    public FullHttpResponse touch(Object obj) {
        this.content.touch(obj);
        return this;
    }

    public HttpHeaders trailingHeaders() {
        return this.trailingHeaders;
    }
}
