package io.netty.handler.codec.spdy;

import io.netty.util.internal.ObjectUtil;

public abstract class DefaultSpdyStreamFrame implements SpdyStreamFrame {
    private boolean last;
    private int streamId;

    protected DefaultSpdyStreamFrame(int i10) {
        setStreamId(i10);
    }

    public boolean isLast() {
        return this.last;
    }

    public SpdyStreamFrame setLast(boolean z10) {
        this.last = z10;
        return this;
    }

    public SpdyStreamFrame setStreamId(int i10) {
        ObjectUtil.checkPositive(i10, "streamId");
        this.streamId = i10;
        return this;
    }

    public int streamId() {
        return this.streamId;
    }
}
