package io.netty.handler.codec.spdy;

public interface SpdySynReplyFrame extends SpdyHeadersFrame {
    SpdySynReplyFrame setInvalid();

    SpdySynReplyFrame setLast(boolean z10);

    SpdySynReplyFrame setStreamId(int i10);
}
