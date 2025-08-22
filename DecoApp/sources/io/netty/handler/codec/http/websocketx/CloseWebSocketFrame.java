package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;

public class CloseWebSocketFrame extends WebSocketFrame {
    public CloseWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    public CloseWebSocketFrame(int i10, String str) {
        this(true, 0, requireValidStatusCode(i10), str);
    }

    public CloseWebSocketFrame(WebSocketCloseStatus webSocketCloseStatus) {
        this(requireValidStatusCode(webSocketCloseStatus.code()), webSocketCloseStatus.reasonText());
    }

    public CloseWebSocketFrame(WebSocketCloseStatus webSocketCloseStatus, String str) {
        this(requireValidStatusCode(webSocketCloseStatus.code()), str);
    }

    public CloseWebSocketFrame(boolean z10, int i10) {
        this(z10, i10, Unpooled.buffer(0));
    }

    public CloseWebSocketFrame(boolean z10, int i10, int i11, String str) {
        super(z10, i10, newBinaryData(requireValidStatusCode(i11), str));
    }

    public CloseWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    private static ByteBuf newBinaryData(int i10, String str) {
        if (str == null) {
            str = "";
        }
        ByteBuf buffer = Unpooled.buffer(str.length() + 2);
        buffer.writeShort(i10);
        if (!str.isEmpty()) {
            buffer.writeCharSequence(str, CharsetUtil.UTF_8);
        }
        return buffer;
    }

    static int requireValidStatusCode(int i10) {
        if (WebSocketCloseStatus.isValidStatusCode(i10)) {
            return i10;
        }
        throw new IllegalArgumentException("WebSocket close status code does NOT comply with RFC-6455: " + i10);
    }

    public CloseWebSocketFrame copy() {
        return (CloseWebSocketFrame) super.copy();
    }

    public CloseWebSocketFrame duplicate() {
        return (CloseWebSocketFrame) super.duplicate();
    }

    public String reasonText() {
        ByteBuf content = content();
        return (content == null || content.readableBytes() <= 2) ? "" : content.toString(content.readerIndex() + 2, content.readableBytes() - 2, CharsetUtil.UTF_8);
    }

    public CloseWebSocketFrame replace(ByteBuf byteBuf) {
        return new CloseWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    public CloseWebSocketFrame retain() {
        super.retain();
        return this;
    }

    public CloseWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    public CloseWebSocketFrame retainedDuplicate() {
        return (CloseWebSocketFrame) super.retainedDuplicate();
    }

    public int statusCode() {
        ByteBuf content = content();
        if (content == null || content.readableBytes() < 2) {
            return -1;
        }
        return content.getUnsignedShort(content.readerIndex());
    }

    public CloseWebSocketFrame touch() {
        super.touch();
        return this;
    }

    public CloseWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
