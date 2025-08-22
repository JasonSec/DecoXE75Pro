package io.netty.handler.codec.spdy;

public interface SpdyRstStreamFrame extends SpdyStreamFrame {
    SpdyRstStreamFrame setLast(boolean z10);

    SpdyRstStreamFrame setStatus(SpdyStreamStatus spdyStreamStatus);

    SpdyRstStreamFrame setStreamId(int i10);

    SpdyStreamStatus status();
}
