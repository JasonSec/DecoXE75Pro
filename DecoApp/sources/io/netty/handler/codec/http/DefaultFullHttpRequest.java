package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;

public class DefaultFullHttpRequest extends DefaultHttpRequest implements FullHttpRequest {
    private final ByteBuf content;
    private int hash;
    private final HttpHeaders trailingHeader;

    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str) {
        this(httpVersion, httpMethod, str, Unpooled.buffer(0), (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory(), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory());
    }

    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str, ByteBuf byteBuf) {
        this(httpVersion, httpMethod, str, byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory(), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory());
    }

    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str, ByteBuf byteBuf, HttpHeaders httpHeaders, HttpHeaders httpHeaders2) {
        super(httpVersion, httpMethod, str, httpHeaders);
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
        this.trailingHeader = (HttpHeaders) ObjectUtil.checkNotNull(httpHeaders2, "trailingHeader");
    }

    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str, ByteBuf byteBuf, HttpHeadersFactory httpHeadersFactory, HttpHeadersFactory httpHeadersFactory2) {
        this(httpVersion, httpMethod, str, byteBuf, httpHeadersFactory.newHeaders(), httpHeadersFactory2.newHeaders());
    }

    @Deprecated
    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str, ByteBuf byteBuf, boolean z10) {
        this(httpVersion, httpMethod, str, byteBuf, (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    @Deprecated
    public DefaultFullHttpRequest(HttpVersion httpVersion, HttpMethod httpMethod, String str, boolean z10) {
        this(httpVersion, httpMethod, str, Unpooled.buffer(0), (HttpHeadersFactory) DefaultHttpHeadersFactory.headersFactory().withValidation(z10), (HttpHeadersFactory) DefaultHttpHeadersFactory.trailersFactory().withValidation(z10));
    }

    public ByteBuf content() {
        return this.content;
    }

    public FullHttpRequest copy() {
        return replace(content().copy());
    }

    public FullHttpRequest duplicate() {
        return replace(content().duplicate());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultFullHttpRequest)) {
            return false;
        }
        DefaultFullHttpRequest defaultFullHttpRequest = (DefaultFullHttpRequest) obj;
        return super.equals(defaultFullHttpRequest) && content().equals(defaultFullHttpRequest.content()) && trailingHeaders().equals(defaultFullHttpRequest.trailingHeaders());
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

    public FullHttpRequest replace(ByteBuf byteBuf) {
        DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(protocolVersion(), method(), uri(), byteBuf, headers().copy(), trailingHeaders().copy());
        defaultFullHttpRequest.setDecoderResult(decoderResult());
        return defaultFullHttpRequest;
    }

    public FullHttpRequest retain() {
        this.content.retain();
        return this;
    }

    public FullHttpRequest retain(int i10) {
        this.content.retain(i10);
        return this;
    }

    public FullHttpRequest retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public FullHttpRequest setMethod(HttpMethod httpMethod) {
        super.setMethod(httpMethod);
        return this;
    }

    public FullHttpRequest setProtocolVersion(HttpVersion httpVersion) {
        super.setProtocolVersion(httpVersion);
        return this;
    }

    public FullHttpRequest setUri(String str) {
        super.setUri(str);
        return this;
    }

    public String toString() {
        return HttpMessageUtil.appendFullRequest(new StringBuilder(256), this).toString();
    }

    public FullHttpRequest touch() {
        this.content.touch();
        return this;
    }

    public FullHttpRequest touch(Object obj) {
        this.content.touch(obj);
        return this;
    }

    public HttpHeaders trailingHeaders() {
        return this.trailingHeader;
    }
}
