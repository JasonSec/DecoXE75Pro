package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2GoAwayFrame extends DefaultByteBufHolder implements Http2GoAwayFrame {
    private final long errorCode;
    private int extraStreamIds;
    private final int lastStreamId;

    DefaultHttp2GoAwayFrame(int i10, long j10, ByteBuf byteBuf) {
        super(byteBuf);
        this.errorCode = j10;
        this.lastStreamId = i10;
    }

    public DefaultHttp2GoAwayFrame(long j10) {
        this(j10, Unpooled.EMPTY_BUFFER);
    }

    public DefaultHttp2GoAwayFrame(long j10, ByteBuf byteBuf) {
        this(-1, j10, byteBuf);
    }

    public DefaultHttp2GoAwayFrame(Http2Error http2Error) {
        this(http2Error.code());
    }

    public DefaultHttp2GoAwayFrame(Http2Error http2Error, ByteBuf byteBuf) {
        this(http2Error.code(), byteBuf);
    }

    public Http2GoAwayFrame copy() {
        return new DefaultHttp2GoAwayFrame(this.lastStreamId, this.errorCode, content().copy());
    }

    public Http2GoAwayFrame duplicate() {
        return (Http2GoAwayFrame) super.duplicate();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultHttp2GoAwayFrame)) {
            return false;
        }
        DefaultHttp2GoAwayFrame defaultHttp2GoAwayFrame = (DefaultHttp2GoAwayFrame) obj;
        return this.errorCode == defaultHttp2GoAwayFrame.errorCode && this.extraStreamIds == defaultHttp2GoAwayFrame.extraStreamIds && super.equals(defaultHttp2GoAwayFrame);
    }

    public long errorCode() {
        return this.errorCode;
    }

    public int extraStreamIds() {
        return this.extraStreamIds;
    }

    public int hashCode() {
        long j10 = this.errorCode;
        return (((super.hashCode() * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.extraStreamIds;
    }

    public int lastStreamId() {
        return this.lastStreamId;
    }

    public String name() {
        return "GOAWAY";
    }

    public Http2GoAwayFrame replace(ByteBuf byteBuf) {
        return new DefaultHttp2GoAwayFrame(this.errorCode, byteBuf).setExtraStreamIds(this.extraStreamIds);
    }

    public Http2GoAwayFrame retain() {
        super.retain();
        return this;
    }

    public Http2GoAwayFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    public Http2GoAwayFrame retainedDuplicate() {
        return (Http2GoAwayFrame) super.retainedDuplicate();
    }

    public Http2GoAwayFrame setExtraStreamIds(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "extraStreamIds");
        this.extraStreamIds = i10;
        return this;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + "(errorCode=" + this.errorCode + ", content=" + content() + ", extraStreamIds=" + this.extraStreamIds + ", lastStreamId=" + this.lastStreamId + ')';
    }

    public Http2GoAwayFrame touch() {
        super.touch();
        return this;
    }

    public Http2GoAwayFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
