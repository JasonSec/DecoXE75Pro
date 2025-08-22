package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;

public class TextWebSocketFrame extends WebSocketFrame {
    public TextWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    public TextWebSocketFrame(ByteBuf byteBuf) {
        super(byteBuf);
    }

    public TextWebSocketFrame(String str) {
        super(fromText(str));
    }

    public TextWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    public TextWebSocketFrame(boolean z10, int i10, String str) {
        super(z10, i10, fromText(str));
    }

    private static ByteBuf fromText(String str) {
        return (str == null || str.isEmpty()) ? Unpooled.EMPTY_BUFFER : Unpooled.copiedBuffer((CharSequence) str, CharsetUtil.UTF_8);
    }

    public TextWebSocketFrame copy() {
        return (TextWebSocketFrame) super.copy();
    }

    public TextWebSocketFrame duplicate() {
        return (TextWebSocketFrame) super.duplicate();
    }

    public TextWebSocketFrame replace(ByteBuf byteBuf) {
        return new TextWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    public TextWebSocketFrame retain() {
        super.retain();
        return this;
    }

    public TextWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    public TextWebSocketFrame retainedDuplicate() {
        return (TextWebSocketFrame) super.retainedDuplicate();
    }

    public String text() {
        return content().toString(CharsetUtil.UTF_8);
    }

    public TextWebSocketFrame touch() {
        super.touch();
        return this;
    }

    public TextWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
