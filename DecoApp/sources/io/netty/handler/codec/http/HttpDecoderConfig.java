package io.netty.handler.codec.http;

import io.netty.util.internal.ObjectUtil;

public final class HttpDecoderConfig implements Cloneable {
    private boolean allowDuplicateContentLengths = false;
    private boolean allowPartialChunks = true;
    private boolean chunkedSupported = true;
    private HttpHeadersFactory headersFactory = DefaultHttpHeadersFactory.headersFactory();
    private int initialBufferSize = 128;
    private int maxChunkSize = 8192;
    private int maxHeaderSize = 8192;
    private int maxInitialLineLength = 4096;
    private HttpHeadersFactory trailersFactory = DefaultHttpHeadersFactory.trailersFactory();

    public HttpDecoderConfig clone() {
        try {
            return (HttpDecoderConfig) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public HttpHeadersFactory getHeadersFactory() {
        return this.headersFactory;
    }

    public int getInitialBufferSize() {
        return this.initialBufferSize;
    }

    public int getMaxChunkSize() {
        return this.maxChunkSize;
    }

    public int getMaxHeaderSize() {
        return this.maxHeaderSize;
    }

    public int getMaxInitialLineLength() {
        return this.maxInitialLineLength;
    }

    public HttpHeadersFactory getTrailersFactory() {
        return this.trailersFactory;
    }

    public boolean isAllowDuplicateContentLengths() {
        return this.allowDuplicateContentLengths;
    }

    public boolean isAllowPartialChunks() {
        return this.allowPartialChunks;
    }

    public boolean isChunkedSupported() {
        return this.chunkedSupported;
    }

    public HttpDecoderConfig setAllowDuplicateContentLengths(boolean z10) {
        this.allowDuplicateContentLengths = z10;
        return this;
    }

    public HttpDecoderConfig setAllowPartialChunks(boolean z10) {
        this.allowPartialChunks = z10;
        return this;
    }

    public HttpDecoderConfig setChunkedSupported(boolean z10) {
        this.chunkedSupported = z10;
        return this;
    }

    public HttpDecoderConfig setHeadersFactory(HttpHeadersFactory httpHeadersFactory) {
        ObjectUtil.checkNotNull(httpHeadersFactory, "headersFactory");
        this.headersFactory = httpHeadersFactory;
        return this;
    }

    public HttpDecoderConfig setInitialBufferSize(int i10) {
        ObjectUtil.checkPositive(i10, "initialBufferSize");
        this.initialBufferSize = i10;
        return this;
    }

    public HttpDecoderConfig setMaxChunkSize(int i10) {
        ObjectUtil.checkPositive(i10, "maxChunkSize");
        this.maxChunkSize = i10;
        return this;
    }

    public HttpDecoderConfig setMaxHeaderSize(int i10) {
        ObjectUtil.checkPositive(i10, "maxHeaderSize");
        this.maxHeaderSize = i10;
        return this;
    }

    public HttpDecoderConfig setMaxInitialLineLength(int i10) {
        ObjectUtil.checkPositive(i10, "maxInitialLineLength");
        this.maxInitialLineLength = i10;
        return this;
    }

    public HttpDecoderConfig setTrailersFactory(HttpHeadersFactory httpHeadersFactory) {
        ObjectUtil.checkNotNull(httpHeadersFactory, "trailersFactory");
        this.trailersFactory = httpHeadersFactory;
        return this;
    }

    public HttpDecoderConfig setValidateHeaders(boolean z10) {
        DefaultHttpHeadersFactory withValidation = DefaultHttpHeadersFactory.headersFactory().withValidation(false);
        this.headersFactory = z10 ? DefaultHttpHeadersFactory.headersFactory() : withValidation;
        if (z10) {
            withValidation = DefaultHttpHeadersFactory.trailersFactory();
        }
        this.trailersFactory = withValidation;
        return this;
    }
}
