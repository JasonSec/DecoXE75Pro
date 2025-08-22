package io.netty.handler.codec.spdy;

public interface SpdyGoAwayFrame extends a {
    int lastGoodStreamId();

    SpdyGoAwayFrame setLastGoodStreamId(int i10);

    SpdyGoAwayFrame setStatus(SpdySessionStatus spdySessionStatus);

    SpdySessionStatus status();
}
