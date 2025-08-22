package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;

public class DefaultSpdyRstStreamFrame extends DefaultSpdyStreamFrame implements SpdyRstStreamFrame {
    private SpdyStreamStatus status;

    public DefaultSpdyRstStreamFrame(int i10, int i11) {
        this(i10, SpdyStreamStatus.valueOf(i11));
    }

    public DefaultSpdyRstStreamFrame(int i10, SpdyStreamStatus spdyStreamStatus) {
        super(i10);
        setStatus(spdyStreamStatus);
    }

    public SpdyRstStreamFrame setLast(boolean z10) {
        super.setLast(z10);
        return this;
    }

    public SpdyRstStreamFrame setStatus(SpdyStreamStatus spdyStreamStatus) {
        this.status = spdyStreamStatus;
        return this;
    }

    public SpdyRstStreamFrame setStreamId(int i10) {
        super.setStreamId(i10);
        return this;
    }

    public SpdyStreamStatus status() {
        return this.status;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Stream-ID = ");
        sb2.append(streamId());
        sb2.append(str);
        sb2.append("--> Status: ");
        sb2.append(status());
        return sb2.toString();
    }
}
