package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http2.Http2HeadersDecoder;
import io.netty.util.internal.ObjectUtil;

public class DefaultHttp2HeadersDecoder implements Http2HeadersDecoder, Http2HeadersDecoder.Configuration {
    private static final float HEADERS_COUNT_WEIGHT_HISTORICAL = 0.8f;
    private static final float HEADERS_COUNT_WEIGHT_NEW = 0.2f;
    private float headerArraySizeAccumulator;
    private final HpackDecoder hpackDecoder;
    private long maxHeaderListSizeGoAway;
    private final boolean validateHeaderValues;
    private final boolean validateHeaders;

    public DefaultHttp2HeadersDecoder() {
        this(true);
    }

    public DefaultHttp2HeadersDecoder(boolean z10) {
        this(z10, 8192);
    }

    public DefaultHttp2HeadersDecoder(boolean z10, long j10) {
        this(z10, false, new HpackDecoder(j10));
    }

    public DefaultHttp2HeadersDecoder(boolean z10, long j10, @Deprecated int i10) {
        this(z10, false, new HpackDecoder(j10));
    }

    public DefaultHttp2HeadersDecoder(boolean z10, boolean z11) {
        this(z10, z11, 8192);
    }

    public DefaultHttp2HeadersDecoder(boolean z10, boolean z11, long j10) {
        this(z10, z11, new HpackDecoder(j10));
    }

    DefaultHttp2HeadersDecoder(boolean z10, boolean z11, HpackDecoder hpackDecoder2) {
        this.headerArraySizeAccumulator = 8.0f;
        this.hpackDecoder = (HpackDecoder) ObjectUtil.checkNotNull(hpackDecoder2, "hpackDecoder");
        this.validateHeaders = z10;
        this.validateHeaderValues = z11;
        this.maxHeaderListSizeGoAway = Http2CodecUtil.calculateMaxHeaderListSizeGoAway(hpackDecoder2.getMaxHeaderListSize());
    }

    public Http2HeadersDecoder.Configuration configuration() {
        return this;
    }

    public Http2Headers decodeHeaders(int i10, ByteBuf byteBuf) throws Http2Exception {
        try {
            Http2Headers newHeaders = newHeaders();
            this.hpackDecoder.decode(i10, byteBuf, newHeaders, this.validateHeaders);
            this.headerArraySizeAccumulator = (((float) newHeaders.size()) * 0.2f) + (this.headerArraySizeAccumulator * 0.8f);
            return newHeaders;
        } catch (Http2Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, th2, "Error decoding headers: %s", th2.getMessage());
        }
    }

    public long maxHeaderListSize() {
        return this.hpackDecoder.getMaxHeaderListSize();
    }

    public void maxHeaderListSize(long j10, long j11) throws Http2Exception {
        if (j11 < j10 || j11 < 0) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Header List Size GO_AWAY %d must be non-negative and >= %d", Long.valueOf(j11), Long.valueOf(j10));
        }
        this.hpackDecoder.setMaxHeaderListSize(j10);
        this.maxHeaderListSizeGoAway = j11;
    }

    public long maxHeaderListSizeGoAway() {
        return this.maxHeaderListSizeGoAway;
    }

    public long maxHeaderTableSize() {
        return this.hpackDecoder.getMaxHeaderTableSize();
    }

    public void maxHeaderTableSize(long j10) throws Http2Exception {
        this.hpackDecoder.setMaxHeaderTableSize(j10);
    }

    /* access modifiers changed from: protected */
    public Http2Headers newHeaders() {
        return new DefaultHttp2Headers(this.validateHeaders, this.validateHeaderValues, (int) this.headerArraySizeAccumulator);
    }

    /* access modifiers changed from: protected */
    public final int numberOfHeadersGuess() {
        return (int) this.headerArraySizeAccumulator;
    }

    /* access modifiers changed from: protected */
    public boolean validateHeaderValues() {
        return this.validateHeaderValues;
    }

    /* access modifiers changed from: protected */
    public final boolean validateHeaders() {
        return this.validateHeaders;
    }
}
