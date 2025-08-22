package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultSpdyDataFrame extends DefaultSpdyStreamFrame implements SpdyDataFrame {
    private final ByteBuf data;

    public DefaultSpdyDataFrame(int i10) {
        this(i10, Unpooled.buffer(0));
    }

    public DefaultSpdyDataFrame(int i10, ByteBuf byteBuf) {
        super(i10);
        this.data = validate((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "data"));
    }

    private static ByteBuf validate(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() <= 16777215) {
            return byteBuf;
        }
        throw new IllegalArgumentException("data payload cannot exceed 16777215 bytes");
    }

    public ByteBuf content() {
        return ByteBufUtil.ensureAccessible(this.data);
    }

    public SpdyDataFrame copy() {
        return replace(content().copy());
    }

    public SpdyDataFrame duplicate() {
        return replace(content().duplicate());
    }

    public int refCnt() {
        return this.data.refCnt();
    }

    public boolean release() {
        return this.data.release();
    }

    public boolean release(int i10) {
        return this.data.release(i10);
    }

    public SpdyDataFrame replace(ByteBuf byteBuf) {
        DefaultSpdyDataFrame defaultSpdyDataFrame = new DefaultSpdyDataFrame(streamId(), byteBuf);
        defaultSpdyDataFrame.setLast(isLast());
        return defaultSpdyDataFrame;
    }

    public SpdyDataFrame retain() {
        this.data.retain();
        return this;
    }

    public SpdyDataFrame retain(int i10) {
        this.data.retain(i10);
        return this;
    }

    public SpdyDataFrame retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public SpdyDataFrame setLast(boolean z10) {
        super.setLast(z10);
        return this;
    }

    public SpdyDataFrame setStreamId(int i10) {
        super.setStreamId(i10);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName((Object) this));
        sb2.append("(last: ");
        sb2.append(isLast());
        sb2.append(')');
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        sb2.append("--> Stream-ID = ");
        sb2.append(streamId());
        sb2.append(str);
        sb2.append("--> Size = ");
        if (refCnt() == 0) {
            sb2.append("(freed)");
        } else {
            sb2.append(content().readableBytes());
        }
        return sb2.toString();
    }

    public SpdyDataFrame touch() {
        this.data.touch();
        return this;
    }

    public SpdyDataFrame touch(Object obj) {
        this.data.touch(obj);
        return this;
    }
}
