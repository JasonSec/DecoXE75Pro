package io.netty.handler.codec.spdy;

import io.netty.channel.CombinedChannelDuplexHandler;
import io.netty.handler.codec.http.HttpHeadersFactory;
import java.util.HashMap;

public final class SpdyHttpCodec extends CombinedChannelDuplexHandler<SpdyHttpDecoder, SpdyHttpEncoder> {
    public SpdyHttpCodec(SpdyVersion spdyVersion, int i10) {
        super(new SpdyHttpDecoder(spdyVersion, i10), new SpdyHttpEncoder(spdyVersion));
    }

    public SpdyHttpCodec(SpdyVersion spdyVersion, int i10, HttpHeadersFactory httpHeadersFactory, HttpHeadersFactory httpHeadersFactory2) {
        super(new SpdyHttpDecoder(spdyVersion, i10, new HashMap(), httpHeadersFactory, httpHeadersFactory2), new SpdyHttpEncoder(spdyVersion));
    }

    @Deprecated
    public SpdyHttpCodec(SpdyVersion spdyVersion, int i10, boolean z10) {
        super(new SpdyHttpDecoder(spdyVersion, i10, z10), new SpdyHttpEncoder(spdyVersion));
    }
}
