package io.netty.handler.codec.spdy;

public interface SpdyStreamFrame extends a {
    boolean isLast();

    SpdyStreamFrame setLast(boolean z10);

    SpdyStreamFrame setStreamId(int i10);

    int streamId();
}
