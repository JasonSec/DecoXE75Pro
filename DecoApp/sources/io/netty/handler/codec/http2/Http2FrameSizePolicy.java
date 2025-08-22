package io.netty.handler.codec.http2;

public interface Http2FrameSizePolicy {
    int maxFrameSize();

    void maxFrameSize(int i10) throws Http2Exception;
}
