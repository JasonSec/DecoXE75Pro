package io.netty.handler.codec.spdy;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultSpdyWindowUpdateFrame implements SpdyWindowUpdateFrame {
    private int deltaWindowSize;
    private int streamId;

    public DefaultSpdyWindowUpdateFrame(int i10, int i11) {
        setStreamId(i10);
        setDeltaWindowSize(i11);
    }

    public int deltaWindowSize() {
        return this.deltaWindowSize;
    }

    public SpdyWindowUpdateFrame setDeltaWindowSize(int i10) {
        ObjectUtil.checkPositive(i10, "deltaWindowSize");
        this.deltaWindowSize = i10;
        return this;
    }

    public SpdyWindowUpdateFrame setStreamId(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "streamId");
        this.streamId = i10;
        return this;
    }

    public int streamId() {
        return this.streamId;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Stream-ID = ");
        sb2.append(streamId());
        sb2.append(str);
        sb2.append("--> Delta-Window-Size = ");
        sb2.append(deltaWindowSize());
        return sb2.toString();
    }
}
