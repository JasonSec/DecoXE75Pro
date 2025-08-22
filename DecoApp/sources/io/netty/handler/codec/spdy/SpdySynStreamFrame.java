package io.netty.handler.codec.spdy;

public interface SpdySynStreamFrame extends SpdyHeadersFrame {
    int associatedStreamId();

    boolean isUnidirectional();

    byte priority();

    SpdySynStreamFrame setAssociatedStreamId(int i10);

    SpdySynStreamFrame setInvalid();

    SpdySynStreamFrame setLast(boolean z10);

    SpdySynStreamFrame setPriority(byte b10);

    SpdySynStreamFrame setStreamId(int i10);

    SpdySynStreamFrame setUnidirectional(boolean z10);
}
