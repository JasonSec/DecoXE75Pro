package io.netty.handler.codec.spdy;

public interface SpdyHeadersFrame extends SpdyStreamFrame {
    SpdyHeaders headers();

    boolean isInvalid();

    boolean isTruncated();

    SpdyHeadersFrame setInvalid();

    SpdyHeadersFrame setLast(boolean z10);

    SpdyHeadersFrame setStreamId(int i10);

    SpdyHeadersFrame setTruncated();
}
