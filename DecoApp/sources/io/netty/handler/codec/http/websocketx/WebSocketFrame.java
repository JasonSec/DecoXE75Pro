package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.util.internal.StringUtil;

public abstract class WebSocketFrame extends DefaultByteBufHolder {
    private final boolean finalFragment;
    private final int rsv;

    protected WebSocketFrame(ByteBuf byteBuf) {
        this(true, 0, byteBuf);
    }

    protected WebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(byteBuf);
        this.finalFragment = z10;
        this.rsv = i10;
    }

    public WebSocketFrame copy() {
        return (WebSocketFrame) super.copy();
    }

    public WebSocketFrame duplicate() {
        return (WebSocketFrame) super.duplicate();
    }

    public boolean isFinalFragment() {
        return this.finalFragment;
    }

    public abstract WebSocketFrame replace(ByteBuf byteBuf);

    public WebSocketFrame retain() {
        super.retain();
        return this;
    }

    public WebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    public WebSocketFrame retainedDuplicate() {
        return (WebSocketFrame) super.retainedDuplicate();
    }

    public int rsv() {
        return this.rsv;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + "(data: " + contentToString() + ')';
    }

    public WebSocketFrame touch() {
        super.touch();
        return this;
    }

    public WebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
