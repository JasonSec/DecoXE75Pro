package io.netty.handler.codec.spdy;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultSpdySynStreamFrame extends DefaultSpdyHeadersFrame implements SpdySynStreamFrame {
    private int associatedStreamId;
    private byte priority;
    private boolean unidirectional;

    public DefaultSpdySynStreamFrame(int i10, int i11, byte b10) {
        this(i10, i11, b10, true);
    }

    public DefaultSpdySynStreamFrame(int i10, int i11, byte b10, boolean z10) {
        super(i10, z10);
        setAssociatedStreamId(i11);
        setPriority(b10);
    }

    public int associatedStreamId() {
        return this.associatedStreamId;
    }

    public boolean isUnidirectional() {
        return this.unidirectional;
    }

    public byte priority() {
        return this.priority;
    }

    public SpdySynStreamFrame setAssociatedStreamId(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "associatedStreamId");
        this.associatedStreamId = i10;
        return this;
    }

    public SpdySynStreamFrame setInvalid() {
        super.setInvalid();
        return this;
    }

    public SpdySynStreamFrame setLast(boolean z10) {
        super.setLast(z10);
        return this;
    }

    public SpdySynStreamFrame setPriority(byte b10) {
        if (b10 < 0 || b10 > 7) {
            throw new IllegalArgumentException("Priority must be between 0 and 7 inclusive: " + b10);
        }
        this.priority = b10;
        return this;
    }

    public SpdySynStreamFrame setStreamId(int i10) {
        super.setStreamId(i10);
        return this;
    }

    public SpdySynStreamFrame setUnidirectional(boolean z10) {
        this.unidirectional = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append("(last: ");
        sb2.append(isLast());
        sb2.append("; unidirectional: ");
        sb2.append(isUnidirectional());
        sb2.append(')');
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Stream-ID = ");
        sb2.append(streamId());
        sb2.append(str);
        if (this.associatedStreamId != 0) {
            sb2.append("--> Associated-To-Stream-ID = ");
            sb2.append(associatedStreamId());
            sb2.append(str);
        }
        sb2.append("--> Priority = ");
        sb2.append(priority());
        sb2.append(str);
        sb2.append("--> Headers:");
        sb2.append(str);
        appendHeaders(sb2);
        sb2.setLength(sb2.length() - str.length());
        return sb2.toString();
    }
}
