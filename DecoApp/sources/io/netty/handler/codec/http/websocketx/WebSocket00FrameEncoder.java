package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

@ChannelHandler.Sharable
public class WebSocket00FrameEncoder extends MessageToMessageEncoder<WebSocketFrame> implements b {
    private static final ByteBuf _0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(0)).asReadOnly();
    private static final ByteBuf _0XFF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(1, 1).writeByte(-1)).asReadOnly();
    private static final ByteBuf _0XFF_0X00 = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2, 2).writeByte(-1).writeByte(0)).asReadOnly();

    /* access modifiers changed from: protected */
    public void encode(ChannelHandlerContext channelHandlerContext, WebSocketFrame webSocketFrame, List<Object> list) throws Exception {
        ByteBuf byteBuf;
        if (webSocketFrame instanceof TextWebSocketFrame) {
            ByteBuf content = webSocketFrame.content();
            list.add(_0X00.duplicate());
            list.add(content.retain());
            byteBuf = _0XFF;
        } else if (webSocketFrame instanceof CloseWebSocketFrame) {
            byteBuf = _0XFF_0X00;
        } else {
            ByteBuf content2 = webSocketFrame.content();
            int readableBytes = content2.readableBytes();
            ByteBuf buffer = channelHandlerContext.alloc().buffer(5);
            try {
                buffer.writeByte(-128);
                int i10 = (readableBytes >>> 28) & 127;
                int i11 = (readableBytes >>> 14) & 127;
                int i12 = (readableBytes >>> 7) & 127;
                int i13 = readableBytes & 127;
                if (i10 != 0) {
                    buffer.writeByte(i10 | 128);
                    buffer.writeByte(i11 | 128);
                    buffer.writeByte(i12 | 128);
                } else if (i11 != 0) {
                    buffer.writeByte(i11 | 128);
                    buffer.writeByte(i12 | 128);
                } else if (i12 != 0) {
                    buffer.writeByte(i12 | 128);
                }
                buffer.writeByte(i13);
                list.add(buffer);
                list.add(content2.retain());
                return;
            } catch (Throwable th2) {
                buffer.release();
                throw th2;
            }
        }
        list.add(byteBuf.duplicate());
    }
}
